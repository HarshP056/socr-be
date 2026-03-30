package com.smartdocs.smartkey.component;

import java.io.IOException;
import java.time.ZonedDateTime;
import java.util.List;
import java.util.Objects;
import java.util.Properties;
import java.util.UUID;

import javax.mail.Address;
import javax.mail.BodyPart;
import javax.mail.Flags;
import javax.mail.Folder;
import javax.mail.Message;
import javax.mail.MessagingException;
import javax.mail.Multipart;
import javax.mail.NoSuchProviderException;
import javax.mail.Part;
import javax.mail.Session;
import javax.mail.Store;
import javax.mail.internet.ContentType;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeBodyPart;
import javax.mail.internet.MimeMultipart;
import javax.mail.search.FlagTerm;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.smartdocs.document.service.UploadFilesToSmartStoreService;
import com.smartdocs.log.model.ChannelExecutionLog;
import com.smartdocs.log.model.ChannelLog;
import com.smartdocs.model.AlertLog;
import com.smartdocs.model.Channels;
import com.smartdocs.model.helper.ChannelImapConfig;
import com.smartdocs.model.helper.DocumentHelper;
import com.smartdocs.repository.AlertLogRepository;
import com.smartdocs.repository.ChannelExecutionLogRepository;
import com.smartdocs.repository.ChannelLogRepository;
import com.smartdocs.repository.ChannelRepository;
import com.smartdocs.rest.service.ExceptionLogService;
import com.smartdocs.service.SendEmailService;
import com.sun.mail.imap.IMAPFolder;
import com.sun.mail.util.BASE64DecoderStream;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class BasicEmailProcessor {

	@Autowired
	private ChannelLogRepository channelLogRepository;
	
	@Autowired
	private UploadFilesToSmartStoreService uploadFilesToSmartStoreService;
	
	@Autowired
	private MultipartReadEmailService multipartReadEmailService;
	
	@Autowired
	private ChannelExecutionLogRepository channelExLogRepository;
	
	@Autowired
	private ExceptionLogService exceptionLogService;
	
	@Autowired
	private AlertLogRepository alertLogRepository;
	
	@Autowired
	private ChannelRepository channelRepository;
	
	@Autowired
	private SendEmailService sendEmailService;
	
	@Autowired
	private Base64ReadEmailService base64ReadEmailService;

	public boolean readEmail(Channels channel, int executionMode) throws Exception {
		if(!channel.isCheckin()) {
			channel.setCheckinDate(ZonedDateTime.now());
			channel.setCheckin(true);
			channelRepository.save(channel);
			String txId=UUID.randomUUID().toString().substring(0, 13);
			log.info("readEmail >>  " + channel.getUsernameId());
			IMAPFolder folder = null;
	
			ChannelExecutionLog exlog=new ChannelExecutionLog();
			exlog.setTxId(txId);
			exlog.setChanneld(channel.getId());
			exlog.setStartTime(ZonedDateTime.now());
			exlog.setExType(executionMode);
			channelExLogRepository.save(exlog);
	
			ChannelImapConfig imapConfig = channel.getChannelImapConfig();
	
			Store store = authentication(imapConfig);
			try {
				folder = (IMAPFolder) store.getFolder("INBOX");
				if (!folder.isOpen())
					folder.open(Folder.READ_WRITE);
				Message[] messages = folder.search(new FlagTerm(new Flags(Flags.Flag.SEEN), false));
				int totalEmails = messages.length;
				int successfullyProcessed = 0;
				int totalMultipart = 0;
				exlog.setCount(messages.length);
				channelExLogRepository.save(exlog);
				for (int i = 0; i < messages.length; i++) {
					Message msg = messages[i];
					String[] messageId = msg.getHeader("Message-ID");
					String msgId = messageId != null && messageId.length > 0 ? messageId[0] : null;
					log.info("reading message {}", i);
					Address[] fromAddress = msg.getFrom();
					String from = fromAddress == null ? null : ((InternetAddress) fromAddress[0]).getAddress();
					Address[] toAddress = msg.getAllRecipients();
					String to = toAddress == null ? null : ((InternetAddress) toAddress[0]).getAddress();
					String subject = msg.getSubject();
					List<String> blockList = channel.getBlockedEmails();
					int totalAttachments = 0;
					String emailBody = "";
					String invoiceStatus = "";
					String body = readAndMarkEmailAsRead(msg);
					emailBody = body.substring(0, Math.min(body.length(), 200));
					emailBody = emailBody.replaceAll("[^a-zA-Z0-9]", " ").replaceAll("\\s+", " ").trim();
					ChannelLog logger = new ChannelLog(channel.getUsernameId(), txId, from, subject, messages.length + " message is reading from inbox", ChannelLog.RESULT_SUCCESS, ChannelLog.READ_MAIL, null);
					channelLogRepository.save(logger);
					boolean isToMatched = channel.getToAddresses() != null &&
							channel.getToAddresses().stream()
									.filter(Objects::nonNull)
									.anyMatch(addr -> {
										if (to == null) return false;
										return addr.trim().equalsIgnoreCase(to.trim());
									});
					if(isToMatched) {
						if (!blockList.contains(from)) {
							log.info("\t Channgel No Attachment Config {}", channel.isNoAttachment());
							log.info("\t Channel Processor Type {}", channel.getProcessorType());
							DocumentHelper email = null;
							log.info("\t Channel Store Email File {}", channel.isStoreEmlFile());
							if (channel.isStoreEmlFile()) {
								email = uploadFilesToSmartStoreService.uploadEmlToSmartStore(channel.getLogicalSystem(), txId, msg, txId + ".eml");
								if (email != null) {
									email.setUploadedBy(channel.getUsernameId());
									email.setUploadedDate(ZonedDateTime.now());
									email.setDocumentType("eml");
								}
								logger.setEmlFileUpload(ZonedDateTime.now());
							}
							channelLogRepository.save(logger);
							if (msg.getContent() instanceof Multipart) {

								log.info("Message # {}", (i + 1));
								log.info("\t From: {}", from);
								log.info("\t Subject: {}", subject);

								multipartReadEmailService.processMultipartAttachment(txId, msg, email, channel, emailBody, from, to,
										totalAttachments, totalMultipart, invoiceStatus, subject, logger, exlog, null);
							} else if (msg.getContent() instanceof BASE64DecoderStream) {
								base64ReadEmailService.processBase64EmailAttachment(msg, channel, invoiceStatus, emailBody, from, subject, totalMultipart, txId, email, logger, exlog, null);
							} else {
								log.error("email is reading but not seems correct email ERROR: EMAIL8784554");
								readAndMarkEmailAsRead(msg);
								sendNoAttachmentEmail(channel, from, subject, "0", msgId);
							}
						} else {
							log.warn("******* Mail comes from block emails *******");
							msg.setFlag(Flags.Flag.SEEN, true);
							alertLogRepository.save(new AlertLog(from, subject));
						}
					}
					else {
						log.warn("******* Mail to address does not match with channel to email: {} *******");
						msg.setFlag(Flags.Flag.SEEN, true);
						ChannelLog channelLog = new ChannelLog(channel.getUsernameId(),txId, from, subject, "To Address Not Matched or either null", "", ChannelLog.READ_MAIL, null);
						logger.setStatus(ChannelLog.RESULT_SUCCESS);
						channelLogRepository.save(logger);
						channelLogRepository.save(channelLog);
					}
					successfullyProcessed++;
				}
				String title1 = "Total EMails:" + totalEmails + ", successfully Processed:" + successfullyProcessed
						+ ", totalMultipart:" + totalMultipart;
				log.info(title1);
			} catch (MessagingException e) {
				exlog.setStatus("error-auth");
				log.error("MessagingException: {}", e.getMessage());
				e.printStackTrace();
				ChannelLog logger = new ChannelLog(channel.getUsernameId(),txId,  "Authentication Failed", ChannelLog.RESULT_FAILED);
				channelLogRepository.save(logger);
				exceptionLogService.addLog("Channel:"+channel.getId(), e, "ProcessChannel");
			} catch (ClassCastException e) {
				exlog.setStatus("error-1");
				log.error("ClassCastException: {}", e.getMessage());
				e.printStackTrace();
				ChannelLog logger = new ChannelLog(channel.getUsernameId(),txId,  "Class cast Exception", ChannelLog.RESULT_FAILED);
				channelLogRepository.save(logger);
				exceptionLogService.addLog("Channel:"+channel.getId(), e, "ProcessChannel");
			} finally {
				if (folder != null && folder.isOpen()) {
					try {
						folder.close(true);
					} catch (MessagingException e) {
						log.error("MessagingException: {}", e.getMessage());
						e.printStackTrace();
					}
				}
				if (store != null) {
					try {
						store.close();
					} catch (MessagingException e) {
						log.error("MessagingException: {}", e.getMessage());
						e.printStackTrace();
					}
				}
			}
			exlog.setCompletionTime(ZonedDateTime.now());
			channelExLogRepository.save(exlog);
		}	
		channel.setCheckin(false);
		channelRepository.save(channel);
		return true;

	}

	private void sendNoAttachmentEmail(Channels channel, String from, String subject, String bufferId, String msgId) {
		if (channel.getChannelNotificationConfig() != null && channel.getChannelNotificationConfig().isEnabled() && 
				channel.getChannelNotificationConfig().isNoAttachment()) {
			sendEmailService.sendNoAttachmentEmail(channel,channel.getChannelNotificationConfig().getNoAttachmentTemplate(), from, subject, bufferId, msgId);
		}
	}

	private String readAndMarkEmailAsRead(Message msg) throws IOException, MessagingException {
		String messageContent = "";
		if(msg.getContent()!=null) {
			Object content = msg.getContent();  
			if (content instanceof String)  
			{  
			    String body = (String)content;
			    log.info(""+body);
			}  
			else if (content instanceof Multipart)  
			{  
				MimeMultipart mimeMultipart = (MimeMultipart) content;
				int numberOfParts = mimeMultipart.getCount();
				for (int partCount = 0; partCount < numberOfParts; partCount++) {
					MimeBodyPart part = (MimeBodyPart) mimeMultipart.getBodyPart(partCount);
					if(part.getFileName()!=null) {
						log.info("fileName :: "+part.getFileName());
						log.info("disposition value :: "+part.getDisposition());
						
						if (!Part.ATTACHMENT.equalsIgnoreCase(part.getDisposition())) {
							messageContent = getTextFromMimeMultipart(mimeMultipart);
						}
					}
				}
			} 
			
		}
		return messageContent;
	}
	
	private String getTextFromMimeMultipart(MimeMultipart mimeMultipart) throws IOException, MessagingException {

		int count = mimeMultipart.getCount();
		if (count == 0)
			throw new MessagingException("Multipart with no body parts not supported.");
		boolean multipartAlt = new ContentType(mimeMultipart.getContentType()).match("multipart/alternative");
		if (multipartAlt)
			return getTextFromBodyPart(mimeMultipart.getBodyPart(count - 1));
		String result = "";
		for (int i = 0; i < count; i++) {
			BodyPart bodyPart = mimeMultipart.getBodyPart(i);
			result += getTextFromBodyPart(bodyPart);
		}
		return result;
	}
	
	private String getTextFromBodyPart(BodyPart bodyPart) throws IOException, MessagingException {

		String result = "";
		if (bodyPart.isMimeType("text/plain")) {
			result = (String) bodyPart.getContent();
		} else if (bodyPart.isMimeType("text/html")) {
			String html = (String) bodyPart.getContent();
			result = org.jsoup.Jsoup.parse(html).text();
		} else if (bodyPart.getContent() instanceof MimeMultipart) {
			result = getTextFromMimeMultipart((MimeMultipart) bodyPart.getContent());
		}
		return result;
	}

	public Store authentication(ChannelImapConfig imapConfig) throws MessagingException {
		Store store = null;
		try {
			Properties props = System.getProperties();
			props.setProperty("mail.store.protocol", "imaps");
			Session session = Session.getDefaultInstance(props, null);
			store = session.getStore("imaps");
			store.connect(imapConfig.getHost(), imapConfig.getPort(), imapConfig.getUsername(), imapConfig.getPassword());
		} catch (NoSuchProviderException e) {
			e.printStackTrace();
			log.info("Authentication Failed!!Plese check the connection properties.");
		} catch (MessagingException e) {
			e.printStackTrace();
			log.info("Authentication Failed!!Plese check the connection properties.");
		}		
        return store;
	}
}

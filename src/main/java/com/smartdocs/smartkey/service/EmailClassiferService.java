package com.smartdocs.smartkey.service;

import java.io.IOException;
import java.time.ZonedDateTime;
import java.util.List;
import java.util.UUID;

import javax.mail.Address;
import javax.mail.BodyPart;
import javax.mail.Flags;
import javax.mail.Folder;
import javax.mail.Message;
import javax.mail.MessagingException;
import javax.mail.Multipart;
import javax.mail.Part;
import javax.mail.Store;
import javax.mail.internet.ContentType;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeBodyPart;
import javax.mail.internet.MimeMultipart;
import javax.mail.search.FlagTerm;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.smartdocs.document.service.UploadFilesToSmartStoreService;
import com.smartdocs.dto.ContentDTO;
import com.smartdocs.log.model.ChannelLog;
import com.smartdocs.model.AlertLog;
import com.smartdocs.model.Channels;
import com.smartdocs.model.OAuthClientConfig;
import com.smartdocs.model.helper.ChannelImapConfig;
import com.smartdocs.model.helper.DocumentHelper;
import com.smartdocs.repository.AlertLogRepository;
import com.smartdocs.repository.ChannelLogRepository;
import com.smartdocs.rest.service.ExceptionLogService;
import com.smartdocs.service.SendEmailService;
import com.smartdocs.smartkey.component.OauthEmailProcessor;
import com.sun.mail.imap.IMAPFolder;
import com.sun.mail.util.BASE64DecoderStream;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class EmailClassiferService {
	
	@Autowired
	private ChannelLogRepository channelLogRepository;
	
	@Autowired
	private ClassifierReadEmailService classifierReadEmailService;
	
	@Autowired
	private UploadFilesToSmartStoreService uploadFilesToSmartStoreService;
		
	@Autowired
	private AlertLogRepository alertLogRepository;
	
	@Autowired
	private ExceptionLogService exceptionLogService;
		
	@Autowired
	private OauthEmailProcessor oauthEmailProcessor;
	
	@Autowired
	private SendEmailService sendEmailService;

	public boolean readEmail(Channels channel, OAuthClientConfig oauthClient, int mode) throws IOException {
		String txId = UUID.randomUUID().toString().substring(0, 13);
		log.info(" {} OauthEmailProcessor : readEmail : {} ", txId, channel.getUsernameId());
		IMAPFolder folder = null;

		ChannelImapConfig imapConfig = channel.getChannelImapConfig();

		Store store = oauthEmailProcessor.oauthAuthentication(channel, imapConfig, oauthClient);
		try {
			folder = (IMAPFolder) store.getFolder("INBOX");
			if (!folder.isOpen())
				folder.open(Folder.READ_WRITE);
			Message[] messages = folder.search(new FlagTerm(new Flags(Flags.Flag.SEEN), false));
			int totalEmails = messages.length;
			int successfullyProcessed = 0;
			int totalMultipart = 0;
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
				ContentDTO contentDTO = readAndMarkEmailAsReads(msg);
				String body = contentDTO.getEmailBody();
				if (body != null) {
					emailBody = body.substring(0, Math.min(body.length(), 200));
					emailBody = emailBody.replaceAll("[^a-zA-Z0-9]", " ").replaceAll("\\s+", " ").trim();
				}
				String htmlBody = contentDTO.getHtmlBody();
				if (htmlBody != null) {
					htmlBody = htmlBody.replace("\n", "");
					htmlBody = htmlBody.replaceAll("<img[^>]*>", "");
				}
				if (!blockList.contains(from)) {
					log.info("\t Channgel No Attachment Config {}", channel.isNoAttachment());
					log.info("\t Channel Processor Type {}", channel.getProcessorType());
					DocumentHelper email = null;
					log.info("\t Channel Store Email File {}", channel.isStoreEmlFile());
					if (channel.isStoreEmlFile()) {
						email = uploadFilesToSmartStoreService.uploadEmlToSmartStore(channel.getLogicalSystem(), txId,
								msg, txId + ".eml");
						if (email != null) {
							email.setUploadedBy(channel.getUsernameId());
							email.setUploadedDate(ZonedDateTime.now());
							email.setDocumentType("eml");
						}
					}
					if (msg.getContent() instanceof Multipart) {
						log.info("\t Message #{}", (i + 1));
						log.info("\t From: {}", from);
						log.info("\t Subject: {}", subject);
						classifierReadEmailService.processMultipartAttachment(txId, msg, email, channel, emailBody, from,
								to, totalAttachments, totalMultipart, invoiceStatus, subject, htmlBody);
					} else if (msg.getContent() instanceof BASE64DecoderStream) {
						classifierReadEmailService.processBase64EmailAttachment(msg, channel, invoiceStatus, emailBody,
								from, subject, totalMultipart, txId, email,htmlBody);
					} else {
						log.error("email is reading but not seems correct email ERROR: EMAIL8784554");
						readAndMarkEmailAsReads(msg);
						sendNoAttachmentEmail(channel, from, subject, "0", msgId);
					}
				} else {
					log.warn("******* Mail comes from block emails *******");
					msg.setFlag(Flags.Flag.SEEN, true);
					alertLogRepository.save(new AlertLog(from, subject));
				}
				successfullyProcessed++;
			}
			String title1 = "Total EMails:" + totalEmails + ", successfully Processed:" + successfullyProcessed
					+ ", totalMultipart:" + totalMultipart;
			log.info(title1);
		} catch (MessagingException e) {
			log.error("MessagingException: {}", e.getMessage());
			e.printStackTrace();
			ChannelLog logger = new ChannelLog(channel.getUsernameId(), txId, "Authentication Failed",
					ChannelLog.RESULT_FAILED);
			channelLogRepository.save(logger);
			exceptionLogService.addLog("Channel:" + channel.getId(), e, "ProcessChannel");
		} catch (ClassCastException e) {
			log.error("ClassCastException: {}", e.getMessage());
			e.printStackTrace();
			ChannelLog logger = new ChannelLog(channel.getUsernameId(), txId, "Class cast exception",
					ChannelLog.RESULT_FAILED);
			channelLogRepository.save(logger);
			exceptionLogService.addLog("Channel:" + channel.getId(), e, "ProcessChannel");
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
		return true;
		
	}
	
	private ContentDTO readAndMarkEmailAsReads(Message msg) throws MessagingException, IOException {
		ContentDTO contentDTO = new ContentDTO();
		if (msg.getContent() != null) {
			Object content = msg.getContent();
			if (content instanceof String) {
				String body = (String) content;
				log.info("" + body);
			} else if (content instanceof Multipart) {
				MimeMultipart mimeMultipart = (MimeMultipart) msg.getContent();
				int numberOfParts = mimeMultipart.getCount();
				for (int partCount = 0; partCount < numberOfParts; partCount++) {
					MimeBodyPart part = (MimeBodyPart) mimeMultipart.getBodyPart(partCount);
					if (part.getFileName() != null) {
						log.info("fileName :: " + part.getFileName());
						log.info("disposition value :: " + part.getDisposition());

						if (!Part.INLINE.equalsIgnoreCase(part.getDisposition())) {
							contentDTO = getTextFromMimeMultiparts(mimeMultipart);
						}
					}
				}
			}

		}
		return contentDTO;
	}

	private ContentDTO getTextFromMimeMultiparts(MimeMultipart mimeMultipart) throws MessagingException, IOException {
		ContentDTO contentDTO = new ContentDTO();
		int count = mimeMultipart.getCount();
		if (count == 0)
			throw new MessagingException("Multipart with no body parts not supported.");
		boolean multipartAlt = new ContentType(mimeMultipart.getContentType()).match("multipart/alternative");
		if (multipartAlt)
			return getTextFromBodyParts(mimeMultipart.getBodyPart(count - 1), contentDTO);
		for (int i = 0; i < count; i++) {
			BodyPart bodyPart = mimeMultipart.getBodyPart(i);
			contentDTO = getTextFromBodyParts(bodyPart, contentDTO);
		}
		return contentDTO;
	}

	private ContentDTO getTextFromBodyParts(BodyPart bodyPart, ContentDTO contentDTO)
			throws MessagingException, IOException {
		String result = "";
		String htmlBody = "";
		if (bodyPart.isMimeType("text/plain")) {
			result = (String) bodyPart.getContent();
			contentDTO.setEmailBody(result);
		} else if (bodyPart.isMimeType("text/html")) {
			htmlBody = (String) bodyPart.getContent();
			result = org.jsoup.Jsoup.parse(htmlBody).text();
			contentDTO.setEmailBody(result);
			contentDTO.setHtmlBody(htmlBody);
		} else if (bodyPart.getContent() instanceof MimeMultipart) {
			contentDTO = getTextFromMimeMultiparts((MimeMultipart) bodyPart.getContent());
		}
		return contentDTO;
	}
	
	private void sendNoAttachmentEmail(Channels channel, String from, String subject, String bufferId, String msgId) {
		if (channel.getChannelNotificationConfig() != null && channel.getChannelNotificationConfig().isEnabled() && 
				channel.getChannelNotificationConfig().isNoAttachment()) {
			sendEmailService.sendNoAttachmentEmail(channel,channel.getChannelNotificationConfig().getNoAttachmentTemplate(), from, subject, bufferId, msgId);
		}
	}


}

package com.smartdocs.smartkey.component;

import java.io.IOException;
import java.time.ZonedDateTime;
import java.util.*;

import javax.mail.Address;
import javax.mail.AuthenticationFailedException;
import javax.mail.BodyPart;
import javax.mail.Flags;
import javax.mail.Folder;
import javax.mail.Message;
import javax.mail.MessagingException;
import javax.mail.Multipart;
import javax.mail.Part;
import javax.mail.Session;
import javax.mail.Store;
import javax.mail.internet.ContentType;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeBodyPart;
import javax.mail.internet.MimeMessage;
import javax.mail.internet.MimeMultipart;
import javax.mail.internet.MimeUtility;
import javax.mail.search.FlagTerm;

import org.apache.commons.io.FilenameUtils;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.smartdocs.document.service.UploadFilesToSmartStoreService;
import com.smartdocs.dto.ContentDTO;
import com.smartdocs.log.model.ChannelExecutionLog;
import com.smartdocs.log.model.ChannelLog;
import com.smartdocs.model.AlertLog;
import com.smartdocs.model.Channels;
import com.smartdocs.model.OAuthClientConfig;
import com.smartdocs.model.helper.ChannelImapConfig;
import com.smartdocs.model.helper.ChannelOauthConfig;
import com.smartdocs.model.helper.DocumentHelper;
import com.smartdocs.repository.AlertLogRepository;
import com.smartdocs.repository.ChannelExecutionLogRepository;
import com.smartdocs.repository.ChannelLogRepository;
import com.smartdocs.repository.ChannelRepository;
import com.smartdocs.rest.service.ExceptionLogService;
import com.smartdocs.rest.service.OauthUtils;
import com.smartdocs.service.SendEmailService;
import com.sun.mail.imap.IMAPFolder;
import com.sun.mail.util.BASE64DecoderStream;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class OauthEmailProcessor {

	@Autowired
	private ChannelLogRepository channelLogRepository;

	@Autowired
	private ChannelRepository channelRepository;
	
	@Autowired
	private MultipartReadEmailService multipartReadEmailService;
	
	@Autowired
	private UploadFilesToSmartStoreService uploadFilesToSmartStoreService;
	
	@Autowired
	private  ChannelExecutionLogRepository channelExLogRepository;
	
	@Autowired
	private SendEmailService sendEmailService;
	
	@Autowired
	private AlertLogRepository alertLogRepository;
	

	@Autowired
	private ExceptionLogService exceptionLogService;
	
	@Autowired
	private Base64ReadEmailService base64ReadEmailService;

	public boolean readEmail(Channels channel,OAuthClientConfig oauthClient,int executionMode) throws Exception {
		if(!channel.isCheckin()) {
			channel.setCheckinDate(ZonedDateTime.now());
			channel.setCheckin(true);
			channelRepository.save(channel);
			String txId=UUID.randomUUID().toString().substring(0, 13);
			log.info(" {} OauthEmailProcessor : readEmail : {} ",txId, channel.getUsernameId());
			IMAPFolder folder = null;
			
			ChannelExecutionLog exlog=new ChannelExecutionLog();
			exlog.setTxId(txId);
			exlog.setChanneld(channel.getId());
			exlog.setStartTime(ZonedDateTime.now());
			exlog.setExType(executionMode);
			channelExLogRepository.save(exlog);

			log.info("Channel Execution Log saved");

			ChannelImapConfig imapConfig=channel.getChannelImapConfig();

			log.info("Fetched ChannelImapConfig");

			Store store = oauthAuthentication(channel,imapConfig,oauthClient);
			try {
				log.info("Opening INBOX folder for channel: {}", channel.getUsernameId());
				folder = (IMAPFolder) store.getFolder("INBOX");
				if (!folder.isOpen())
					folder.open(Folder.READ_WRITE);
				log.info("INBOX folder opened in READ_WRITE mode.");
				Message[] messages = folder.search(new FlagTerm(new Flags(Flags.Flag.SEEN), false));
				int totalEmails = messages.length;
				log.info("Found {} unseen messages in INBOX.", totalEmails);
				int successfullyProcessed = 0;
				int totalMultipart = 0;
				exlog.setCount(messages.length);
				channelExLogRepository.save(exlog);
				for (int i = 0; i < messages.length; i++) {
					Message msg = messages[i];
					String[] messageId = msg.getHeader("Message-ID");
					String msgId = messageId != null && messageId.length > 0 ? messageId[0] : null;
					log.info("reading message {}",i);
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
					if(body != null) {
						emailBody = body.substring(0, Math.min(body.length(), 200));
						emailBody = emailBody.replaceAll("[^a-zA-Z0-9]", " ").replaceAll("\\s+", " ").trim();
					}
					String htmlBody = contentDTO.getHtmlBody();
					if(htmlBody != null) {
						htmlBody = htmlBody.replace("\n", "");
						htmlBody = htmlBody.replaceAll("<img[^>]*>", "");
					}
					ChannelLog logger = new ChannelLog(channel.getUsernameId(),txId, from, subject, messages.length + " Reading "+i+"/"+messages.length +" message ", "", ChannelLog.READ_MAIL, null);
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
							if ((channel.isNoAttachment() && Channels.PROCESSOR_TYPE_ERP.equalsIgnoreCase(channel.getProcessorType())) || (msg.getContent() instanceof Multipart)) {
								log.info("\t Message #{}", (i + 1));
								log.info("\t From: {}", from);
								log.info("\t Subject: {}", subject);

								multipartReadEmailService.processMultipartAttachment(txId, msg, email, channel, emailBody, from, to, totalAttachments, totalMultipart, invoiceStatus, subject, logger, exlog, htmlBody);
							} else if (msg.getContent() instanceof BASE64DecoderStream) {
								base64ReadEmailService.processBase64EmailAttachment(msg, channel, invoiceStatus, emailBody, from, subject, totalMultipart, txId, email, logger, exlog, htmlBody);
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
				ChannelLog logger = new ChannelLog(channel.getUsernameId(),txId,  "Class cast exception", ChannelLog.RESULT_FAILED);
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

	private ContentDTO readAndMarkEmailAsReads(Message msg) throws MessagingException, IOException {
		ContentDTO contentDTO = new ContentDTO();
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
	
	private ContentDTO getTextFromBodyParts(BodyPart bodyPart, ContentDTO contentDTO) throws MessagingException, IOException {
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

	public Store oauthAuthentication(Channels channel,ChannelImapConfig imapConfig,OAuthClientConfig oauthClient) {
		ChannelOauthConfig config = channel.getChannelOAuthConfig();
		log.info("Fetched ChannelOauthConfig");

		Store store = null;
		String accessToken = null;
		try {
			log.info("Starting OAuth authentication for channel: {}", channel.getId());

			if(getAccessToken(config, oauthClient)) {
				log.info("Access token refreshed for channel: {}", channel.getId());
				channel.setChannelOAuthConfig(config);
				channelRepository.save(channel);
			}
			else {
				log.info("Using existing access token for channel: {}", channel.getId());
			}
			accessToken=config.getAccessToken();
			log.info("Access token: {}", accessToken != null ? "[PROVIDED]" : "[NULL]");

			Properties properties = new Properties();
			properties.put("mail.imaps.ssl.enable", "true");
			properties.put("mail.imaps.auth.mechanisms", "XOAUTH2");
			properties.put("mail.imaps.auth.login.disable", "true");
			properties.put("mail.imaps.auth.plain.disable", "true");
			properties.put("mail.smtp.ssl.protocols", "TLSv1.2");
			properties.put("mail.imaps.partialfetch","false");
			properties.put("mail.imaps.fetchsize", "2048576");
			properties.put("mail.debug", channel.isDebug());

			log.info("Connecting to IMAP server: {}:{}", imapConfig.getHost(), imapConfig.getPort());

			Session session = Session.getInstance(properties);
			store = session.getStore("imaps");
			store.connect(imapConfig.getHost(), imapConfig.getPort(), channel.getUsernameId(), accessToken);
			log.info("Successfully connected to IMAP server for channel: {}", channel.getId());

		} catch (AuthenticationFailedException ax) {
			log.error("Exception while authenticating: {}", ax.getMessage());
			exceptionLogService.addLog("Channel ID :"+channel.getId(), ax, "ProcessChannel");
		} catch (Exception e) {
			log.error("Exception: {}", e.getMessage());
			exceptionLogService.addLog("Channel ID :"+channel.getId(), e, "ProcessChannel");
			e.printStackTrace();
		}

		return store;
	}
	
	private boolean  getAccessToken(ChannelOauthConfig config,OAuthClientConfig oauthClient) {
		log.info("Checking if access token needs refresh for client type: {}", oauthClient.getType());

		if (config.getExpiryIn() < System.currentTimeMillis()) {
			log.info("Access token expired or about to expire. Attempting to refresh...");
			JSONObject jsonObject =null;
			if(OAuthClientConfig.TYPE_GOOGLE.equalsIgnoreCase(oauthClient.getType())){
				log.info("Refreshing Google OAuth token...");
				jsonObject = OauthUtils.refreshGoogleToken(config.getRefreshToken(), config.getClientId(), oauthClient.getClientSecret());
			}
			else if(OAuthClientConfig.TYPE_MICROSOFT_IMAP.equalsIgnoreCase(oauthClient.getType()) || OAuthClientConfig.TYPE_MICROSOFT_GRAPH.equalsIgnoreCase(oauthClient.getType())) 
			{
				log.info("Refreshing Microsoft OAuth token...");
				jsonObject = OauthUtils.refreshMSToken(config.getRefreshToken(), config.getClientId(),
						config.getRedirectURI(), oauthClient.getClientSecret(), oauthClient.getTenantId());
			}
			else {
				log.info("Unsupported OAuth client type: {}", oauthClient.getType());
				return false;
			}
			if (jsonObject == null) {
				log.info("Token is null...");
			} else {
				Object accessTokenObj = jsonObject.get("access_token");
				log.info("Access token successfully refreshed.");
				if (accessTokenObj != null) {
					String accesstoken = (String) accessTokenObj;
					if (!OAuthClientConfig.TYPE_GOOGLE.equalsIgnoreCase(oauthClient.getType())) {
						String refreshtoken = (String) jsonObject.get("refresh_token");
						config.setRefreshToken(refreshtoken);
						log.info("Refresh token updated.");
					}
					Integer expiresIn = (Integer) jsonObject.get("expires_in");
					long expireTime = System.currentTimeMillis() + (expiresIn * 900);
					config.setExpiryIn(expireTime);
					config.setAccessToken(accesstoken);
					config.setLastUpdated(ZonedDateTime.now());

					log.info("Token details updated in config. Expiry: {}", expireTime);
					return true;
				}
			}
		}
		else {
			log.info("Access token is still valid. No refresh needed.");
		}
		return false;
	}

	private String readAndMarkEmailAsRead(Message msg) throws MessagingException, IOException {
		String messageContent = "";
		if (msg.getContent() != null) {
			Object content = msg.getContent();
			if (content instanceof Multipart) {
				MimeMultipart mimeMultipart = (MimeMultipart) content;
				int numberOfParts = mimeMultipart.getCount();
				for (int partCount = 0; partCount < numberOfParts; partCount++) {
					MimeBodyPart part = (MimeBodyPart) mimeMultipart.getBodyPart(partCount);
					if (part.getFileName() != null) {
						log.debug("fileName : {} ", part.getFileName());
						log.debug("disposition value : {} ", part.getDisposition());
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
		if (multipartAlt) {
			return getTextFromBodyPart(mimeMultipart.getBodyPart(count - 1));
		}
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

	public boolean testMailRead(Channels channel, OAuthClientConfig oauthClient) throws IOException {
		String txId = UUID.randomUUID().toString().substring(0, 13);
		log.info(" {} OauthEmailProcessor : testMailRead : {} ", txId, channel.getUsernameId());
		int totalAttachments = 0;
		Integer emailAttachmentCount = 0;

		Store store = oauthAuthentication(channel, channel.getChannelImapConfig(), oauthClient);
		if (store == null) {
			log.info("Failed to authenticate. Aborting.");
			return false;
		}
		IMAPFolder folder = null;

		try {
			folder = (IMAPFolder) store.getFolder("INBOX");
			if (!folder.isOpen())
				folder.open(Folder.READ_WRITE);
			int totalMessages = folder.getMessageCount();
			int start = Math.max(0, totalMessages - 950);
			System.out.println("Total Messages: " + totalMessages);
			System.out.println("Start: " + start);
			
			Message[] messages = folder.getMessages(start, totalMessages-900);
			int totalEmails = messages.length;
			int successfullyProcessed = 0;
			int totalMultipart = 0;
			List<String> blockList = channel.getBlockedEmails();
			log.info("blocked list {} ", blockList);
			log.info("totalMessages {} ", totalMessages);
			log.info("totalEmail {} ", totalEmails);
			for (Message msg : messages) {
				System.out.println(msg.getReceivedDate());
				Address[] fromAddress1 = msg.getFrom();
				if(fromAddress1 != null) {
					for (Address address : fromAddress1) {
						String from =  ((InternetAddress) address).getAddress();
						log.info("From Address : {}", from);
					}
				}
				System.out.println("Subject "+msg.getSubject());
				System.out.println("Flag:"+msg.getFlags());
				
			 
				
				if (!msg.isSet(Flags.Flag.SEEN)) {
					String[] messageId = msg.getHeader("Message-ID");
					String msgId = messageId != null && messageId.length > 0 ? messageId[0] : null;
					log.info("reading message {}", msgId);
					Address[] fromAddress = msg.getFrom();
					String from = fromAddress == null ? null : ((InternetAddress) fromAddress[0]).getAddress();
					Address[] toAddress = msg.getAllRecipients();
					String to = toAddress == null ? null : ((InternetAddress) toAddress[0]).getAddress();
					String subject = msg.getSubject();
					ChannelLog logger = new ChannelLog(channel.getUsernameId(), txId, from, subject,
							messages.length + " message ", "", ChannelLog.READ_MAIL, null);
					channelLogRepository.save(logger);
					successfullyProcessed++;
					log.info("From: {}", from);
					log.info("To: {}", to);
					log.info("Subject: " + msg.getSubject());
					log.info("Received Date: " + msg.getReceivedDate());
					try{
						System.out.println("Class:"+msg.getContent().getClass());
					}
					catch(Exception e) {
						e.printStackTrace();
						MimeMessage a= new MimeMessage((MimeMessage) msg);
						System.out.println("Content...:"+a.getContent());
					}
					MimeMultipart mimeMultipart = (MimeMultipart) msg.getContent();
					int numberOfParts = mimeMultipart.getCount();
					log.info("numberOfParts : {} " ,numberOfParts);

					for (int partCount = 0; partCount < numberOfParts; partCount++) {
						MimeBodyPart part = (MimeBodyPart) mimeMultipart.getBodyPart(partCount);
						log.info("MimeMultipart Index ::"+ partCount);
						log.info("MimeBodyPart ContentType ::"+ part.getContentType()+"<<");
						log.info("MimeBodyPart FileName ::"+ part.getFileName()+"<<");
						log.info("MimeBodyPart Disposition ::"+ part.getDisposition()+"<<");
						log.info("MimeBodyPart Content ::"+ part.getContent());
						if (part.getFileName() != null) {
							if (part.getDisposition() != null) {
								if (Part.ATTACHMENT.equalsIgnoreCase(part.getDisposition()) || Part.INLINE.equalsIgnoreCase(part.getDisposition())) {
									totalAttachments++;
									String flName = part.getFileName();
									String fileName = MimeUtility.decodeText(flName);
									String extension = FilenameUtils.getExtension(fileName);
									String actualExtension = extension.replaceAll("[^a-zA-Z]", "");
									log.info("FileName :: "+ fileName);
									log.info("File Type ::"+ actualExtension +"<<");
								}
								else {
									log.info("Disposition value is empty");
								}
							} else {
								log.info("Disposition value is empty");
								totalAttachments++;
							}
							emailAttachmentCount = totalAttachments;
						}
						else if(part.getContentType().toLowerCase().contains("multipart/mixed")) {
							emailAttachmentCount=emailAttachmentCount+getSecondLevelMimeBodyPartTotalAttachment(part);
						}
						else {
							log.info("No Attachment found");
						}
					
				}
				log.info("attachments {} " , emailAttachmentCount);
				
			}			
			}
			String title1 = "Total EMails:" + totalEmails + ", successfully Processed:" + successfullyProcessed
					+ ", totalMultipart:" + totalMultipart;
			log.info(title1);
		}catch (MessagingException e) {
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
		private int getSecondLevelMimeBodyPartTotalAttachment(MimeBodyPart part) {
			log.info("getSecondLevelMimeBodyPartTotalAttachment..");
			try {
				int totalAttachments = 0;
				MimeMultipart mimeMultipart1 = (MimeMultipart) part.getContent();
				List<MimeBodyPart> parts = new ArrayList<>();
				int numberOfParts1 = mimeMultipart1.getCount();
				log.info("numberOfParts1 :>"+ numberOfParts1);
				
				for (int partCount1 = 0; partCount1 < numberOfParts1; partCount1++) {
					MimeBodyPart part2 = (MimeBodyPart) mimeMultipart1.getBodyPart(partCount1);
					log.info("MimeMultipart Index :>"+ partCount1);
					log.info("MimeBodyPart ContentType :>"+part2.getContentType());
					log.info("MimeBodyPart FleName :>"+ part2.getFileName());
					log.info("MimeBodyPart Disposition :>"+ part2.getDisposition());
					log.info("MimeBodyPart Content :"+ part2.getContent());
					if (part2.getFileName() != null) {
						log.info("MimeBodyPart FileName :"+ part2.getFileName());
						if (part2.getDisposition() != null) {
							log.info("MimeBodyPart Disposition :"+ part2.getDisposition());
							if (Part.ATTACHMENT.equalsIgnoreCase(part2.getDisposition()) || Part.INLINE.equalsIgnoreCase(part2.getDisposition())) {
								log.info("Part.ATTACHMENT.equalsIgnoreCase(part.getDisposition())");
								totalAttachments++;
								parts.add(part2);
							}
							else {
								log.info("Disposition value is empty at inner level");
							}
						} else {
							log.info("Disposition value is empty at inner level");
							totalAttachments++;
						}
					}
					else {
						log.info("No Attachment found at inner level");
					}
				}
				 ;
				log.info("count of total attachments : {}; ", totalAttachments);
				return totalAttachments;
			} catch (Exception e) {
				e.printStackTrace();
			}
			return 0;
		}
}



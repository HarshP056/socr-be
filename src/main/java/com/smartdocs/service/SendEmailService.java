package com.smartdocs.service;

import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

import javax.mail.Address;
import javax.mail.Message;
import javax.mail.PasswordAuthentication;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;

import com.smartdocs.constant.EmailTemplatesConstants;
import com.smartdocs.dao.InvoiceBufferDao;
import com.smartdocs.model.*;
import com.smartdocs.repository.AdminEmailConfigRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import com.sun.mail.smtp.SMTPTransport;
import com.sun.mail.util.BASE64EncoderStream;
import com.smartdocs.dto.model.EmailDto;
import com.smartdocs.log.model.NotificationLog;
import com.smartdocs.mongo.AdminEmailConfig;
import com.smartdocs.repository.EmailTemplatesRepository;
import com.smartdocs.repository.NotificationLogRepository;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class SendEmailService {

	@Autowired
	private OauthEmailService oauthEmailService;
	
	@Autowired
	private EmailTemplatesRepository emailTemplatesRepository;
	
	@Autowired
	private NotificationLogRepository notificationLogRepository;
	
    @Autowired
    private AdminEmailConfigRepository adminEmailConfigRepository;
	
	@Autowired
	private InvoiceBufferDao invoiceBufferDao;

	public void sendSuccessNotification(String docId, String toRecipient, String subject, Channels channel,
			OAuthClientConfig oauthClient) {
		Map<String, String> data = new HashMap<>();
		data.put("docId", docId);
		data.put("name", "");
		EmailTemplates emailTemplates = new EmailTemplates();
		if (emailTemplates != null) {
			sendEmail(emailTemplates, subject, data, toRecipient, channel, oauthClient);
		}
	}

	private void sendEmail(EmailTemplates emailTemplates, String subject, Map<String, String> data, String toRecipient,
			Channels channel, OAuthClientConfig oauthClient) {
		log.info("sendEmailService -> sendEmail");
		String body = emailTemplates.getBody();
		if (body != null) {
			try {
				for (Map.Entry<String, String> entry : data.entrySet()) {
					if (entry.getValue() != null) {
						body = replaceAll(body, "{{" + entry.getKey() + "}}", entry.getValue());
						subject = replaceAll(subject, "{{" + entry.getKey() + "}}", entry.getValue());

					} else {
						body = replaceAll(body, "{{" + entry.getKey() + "}}", "");
						subject = replaceAll(subject, "{{" + entry.getKey() + "}}", "");
					}
				}
			} catch (Exception e) {
				log.error("Exception while formatting email body: {}", e.getMessage());
			}

			EmailDto emails = new EmailDto(subject, channel.getAuthType(), toRecipient,
					null, body, channel.getUsernameId());

			if (emails.getType().equals(Channels.AUTH_TYPE_BASIC)) {
//				boolean status = smtpEmailService.sendEmail(emails, body, channel.getChannelImapConfig());
//				emails.setEngine("SMTP");
//				if (status) {
//					emails.setStatus("SentUsingSMTP");
//					emails.setEmailSent(true);
//				} else {
//					emails.setStatus("FailedUsingSMTP");
//				}
			} else if (emails.getType().equals(Channels.AUTH_TYPE_OAUTH)) {
				if (channel.getChannelImapConfig() != null) {

					boolean status = oauthEmailService.sendMail(body, channel, channel.getChannelImapConfig(), emails,
							channel.getChannelOAuthConfig(), oauthClient);
					emails.setEngine("SMTP");
					if (status) {
						emails.setStatus("SentUsingSMTP");
						emails.setDateTime(ZonedDateTime.now());
						emails.setEmailSent(true);
					} else {
						emails.setStatus("FailedUsingSMTP");
						emails.setEmailSent(false);
					}

					log.error("Sending email using oauth failed as it is not configured properly");
				} else {
//				boolean status = oauthEmailService.sendMailUsingGraph(body, emails, channel.getChannelOAuthConfig(), oauthClient);
				}

			}
		}

	}

	private String replaceAll(String source, String key, String value) {
		value = value.replaceAll("\\r|\\n", "<br>");
		String[] split = source.split(Pattern.quote(key));
		StringBuilder builder = new StringBuilder();
		if (split.length > 0) {
			builder.append(split[0]);
			for (int i = 1; i < split.length; i++) {
				builder.append(value);
				builder.append(split[i]);
			}
		}
		while (source.endsWith(key)) {
			builder.append(value);
			source = source.substring(0, source.length() - key.length());
		}
		return builder.toString();
	}

	@Async
	public void sendNoAttachmentEmail(Channels channel, String id, String toReceipent, String subject, String bufferId, String msgId) {
		Map<String, String> data = new HashMap<>();
		EmailTemplates emailTemplates = emailTemplatesRepository.findOneByIdAndEnabled(id, true);
		if (emailTemplates != null) {
			sendEmail(emailTemplates, subject, channel, toReceipent, data, bufferId, msgId);
		}
	}
	
//	@Async
//	public void sendPOValidationEmail(Channels channel, String id, String toReceipent, String subject, String bufferId, String msgId) {
//		Map<String, String> data = new HashMap<>();
//		EmailTemplates emailTemplates = emailTemplatesRepository.findOneByIdAndEnabled(id, true);
//		if (emailTemplates != null) {
//			sendEmail(emailTemplates, subject, channel, toReceipent, data, bufferId, msgId);
//		}
//	}
	
	@Async
	public void sendNonSupportedFileEmail(Channels channel, String id, String toReceipent, String subject, String fileName, String bufferId,
			String msgId) {
		Map<String, String> data = new HashMap<>();
		data.put("file_name", fileName != null ? fileName : "");
		EmailTemplates emailTemplates = emailTemplatesRepository.findOneByIdAndEnabled(id, true);
		if (emailTemplates != null) {
			sendEmail(emailTemplates, subject, channel, toReceipent, data, bufferId, msgId);
		}
	}
	
	@Async
	public void sendFileSizeExceededEmail(Channels channel, String id, String toReceipent, String subject, String filename,long filesize, 
			String bufferId, String msgId) {
		Map<String, String> data = new HashMap<>();
		data.put("file_name", filename);
		data.put("file_size", Long.toString(filesize));
		EmailTemplates emailTemplates = emailTemplatesRepository.findOneByIdAndEnabled(id, true);
		if (emailTemplates != null) {
			sendEmail(emailTemplates, subject, channel, toReceipent, data, bufferId, msgId);
		} 
	}
	
	@Async
	public void sendSucessEmailToInitiator(Channels channel, String id, String toReceipent, String subject, String filename, Long requestId,
			String bufferId, String msgId) {
		Map<String, String> data = new HashMap<>();
		data.put("refId", Long.toString(requestId));
		data.put("file_name", filename);
		EmailTemplates emailTemplates = emailTemplatesRepository.findOneByIdAndEnabled(id, true);
		if (emailTemplates != null) {
			sendEmail(emailTemplates, subject, channel, toReceipent, data, bufferId, msgId);

		} 
	}

	private void sendEmail(EmailTemplates emailTemplates, String subject, Channels channel, String toReceipent,
			Map<String, String> data, String bufferId, String msgId) {
		NotificationLog notificationLog = new NotificationLog(false, toReceipent, channel.getUsernameId(), emailTemplates.getType(), channel.getId(), bufferId);
		boolean emailSent = false;
		if (channel.getAuthType().equalsIgnoreCase(Channels.AUTH_TYPE_OAUTH)) {

			if (OAuthClientConfig.TYPE_MICROSOFT_IMAP.equals(channel.getChannelOAuthConfig().getAuthType())) {
				emailSent = sendEmailUsingOauth(channel, toReceipent, subject, emailTemplates, data, msgId);
			}
			if (OAuthClientConfig.TYPE_GOOGLE.equals(channel.getChannelOAuthConfig().getAuthType())) {
				emailSent = sendEmailUsingOauth(channel, toReceipent, subject, emailTemplates, data, msgId);
			} else if (OAuthClientConfig.TYPE_MICROSOFT_GRAPH.equals(channel.getChannelOAuthConfig().getAuthType())) {
				
			}

		}
		if (channel.getAuthType().equalsIgnoreCase(Channels.AUTH_TYPE_BASIC)) {
			emailSent = sendingEmail(channel, toReceipent, subject, emailTemplates, data, msgId);
		}
		notificationLog.setEmailSend(emailSent);
		if (emailSent) {
			notificationLog.setStatus(NotificationLog.STATUS_SUCCESS);
		} else {
			notificationLog.setStatus(NotificationLog.STATUS_FAILED);
		}
		notificationLogRepository.save(notificationLog);
	}

	private boolean sendingEmail(Channels channel, String toRecipient, String subject, EmailTemplates emailTemplates,
			Map<String, String> data, String msgId) {
		boolean sent = false;
		Properties props = new Properties();
		props.put("mail.smtp.auth", true);
		props.put("mail.smtp.starttls.enable", "true");
		props.put("mail.smtp.host", channel.getChannelImapConfig().getSmtpHost());
		props.put("mail.smtp.port", Integer.valueOf(channel.getChannelImapConfig().getSmtpPort()));
		Session session = Session.getInstance(props, new javax.mail.Authenticator() {
			protected PasswordAuthentication getPasswordAuthentication() {
				return new PasswordAuthentication(channel.getChannelImapConfig().getUsername(), channel.getChannelImapConfig().getPassword());
			}
		});
		try {
			MimeMessage message = new MimeMessage(session);
			if (msgId != null) {
				message.setHeader("In-Reply-To", msgId);
				message.setHeader("References", msgId);
			}
			message.setFrom(new InternetAddress(channel.getChannelImapConfig().getUsername()));
			message.addRecipient(Message.RecipientType.TO, new InternetAddress(toRecipient));
			message.setReplyTo(message.getReplyTo());
			message.setSubject(subject);
			String body = emailTemplates.getBody();
			if (body != null) {
				body = mailBody(data, body);
			}
			message.setContent(body, "text/html");
			Address[] add = new InternetAddress[1];
			add[0] = new InternetAddress(toRecipient);
			Transport transport = session.getTransport("smtp");
			transport.connect(channel.getChannelImapConfig().getSmtpHost(), Integer.valueOf(channel.getChannelImapConfig().getSmtpPort()), channel.getChannelImapConfig().getUsername(), channel.getChannelImapConfig().getPassword());
			transport.send(message);
			log.error("Done");	
			sent = true;
		} catch (Exception e) {
			log.debug("Exception while sending email via oauth occured.");
		}
		return sent;

	}

	private boolean sendEmailUsingOauth(Channels channel, String toRecipients, String subject,
			EmailTemplates emailTemplates, Map<String, String> data, String originalMessageId) {
		boolean sent = false;
		Properties props = new Properties();
		props.put("mail.smtp.starttls.enable", "true");
		props.put("mail.smtp.starttls.required", "true");
		props.put("mail.smtp.sasl.enable", "true");
		props.put("mail.transport.protocol", "smtp");
		props.put("mail.smtp.port", Integer.valueOf(channel.getChannelImapConfig().getSmtpPort()));
		props.put("mail.smtp.sasl.mechanisms", "XOAUTH2");
		props.put("mail.smtp.sasl.mechanisms.oauth2.oauthToken", channel.getChannelOAuthConfig().getAccessToken());

		Session session = Session.getInstance(props);

		session.setDebug(true);

		try (SMTPTransport transport = new SMTPTransport(session, null)) {
			transport.connect(channel.getChannelImapConfig().getSmtpHost(), channel.getUsernameId(), null);

			transport.issueCommand(
					"AUTH XOAUTH2 " + new String(BASE64EncoderStream.encode(String.format("user=%s\1auth=Bearer %s\1\1",
							channel.getUsernameId(), channel.getChannelOAuthConfig().getAccessToken()).getBytes())),
					235);

			Message message = new MimeMessage(session);
			if (originalMessageId != null) {
				message.setHeader("In-Reply-To", originalMessageId);
				message.setHeader("References", originalMessageId);
			}
			message.setFrom(new InternetAddress(channel.getUsernameId()));
			message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(toRecipients));
			message.setSubject(subject);

			String body = emailTemplates.getBody();
			if (body != null) {
				body = mailBody(data, body);
			}
			message.setContent(body, "text/html");
			Address[] add = new InternetAddress[1];
			add[0] = new InternetAddress(toRecipients);
			transport.sendMessage(message, add);
			sent = true;
		} catch (Exception e) {
			log.debug("Exception while sending email via oauth occured.");
		}
		return sent;
	}

	private String mailBody(Map<String, String> data, String body) {
		try {
			for (Map.Entry<String, String> entry : data.entrySet()) {
				if (entry.getValue() != null) {
					body = replaceAll(body, "{{" + entry.getKey() + "}}", entry.getValue());

				} else {
					body = replaceAll(body, "{{" + entry.getKey() + "}}", "");
				}
			}
		} catch (Exception e) {
			log.error(e.getMessage());
		}
		return body;
	}

	public void sendLicenseExhaustedEmail(String type, LicenseConfig licenseConfig, AdminEmailConfig adminEmailConfig) {
		Map<String, Long> data = new HashMap<>();
		data.put("pages", licenseConfig.getRemainingPages());
		EmailTemplates emailTemplates = emailTemplatesRepository.findOneByTypeAndEnabled(type, true);
		if (emailTemplates != null ) {
			sendLicenseEmail(emailTemplates, data, licenseConfig, adminEmailConfig);
		} 
	}
	
	private void sendLicenseEmail(EmailTemplates emailTemplates, Map<String, Long> data, LicenseConfig licenseConfig, AdminEmailConfig adminEmailConfig) {
		NotificationLog notificationLog = new NotificationLog(false, emailTemplates.getType());
		boolean emailSent = false;
		emailSent = sendLicenseEmailUsingOauth(emailTemplates, data, licenseConfig, adminEmailConfig);
		notificationLog.setEmailSend(emailSent);
		if (emailSent) {
			notificationLog.setStatus(NotificationLog.STATUS_SUCCESS);
		} else {
			notificationLog.setStatus(NotificationLog.STATUS_FAILED);
		}
		notificationLogRepository.save(notificationLog);	
	}

	private boolean sendLicenseEmailUsingOauth(EmailTemplates emailTemplates, Map<String, Long> data, LicenseConfig licenseConfig, AdminEmailConfig adminEmailConfig) {
		boolean sent = false;
		Properties props = new Properties();
		props.put("mail.smtp.auth", true);
		props.put("mail.smtp.starttls.enable", "true");
		props.put("mail.smtp.host", "smtp.office365.com");
		props.put("mail.smtp.port", 587);
		Session session = Session.getInstance(props, new javax.mail.Authenticator() {
			protected PasswordAuthentication getPasswordAuthentication() {
				return new PasswordAuthentication(adminEmailConfig.getUsername(), adminEmailConfig.getPassword());
			}
		});
		try {
			MimeMessage message = new MimeMessage(session);
			message.setFrom(new InternetAddress(adminEmailConfig.getUsername()));
			for(String email: emailTemplates.getEmails()) {
				message.addRecipient(Message.RecipientType.TO, new InternetAddress(email));
			}
			message.setReplyTo(message.getReplyTo());
			message.setSubject(emailTemplates.getTitle());
			String body = emailTemplates.getBody();
			if (body != null) {
				body = alertLicenseMailBody(data, body);
			}
			message.setContent(body, "text/html");
			Transport transport = session.getTransport("smtp");
			transport.connect("smtp.office365.com", 587, adminEmailConfig.getUsername(), adminEmailConfig.getPassword());
			transport.send(message);
			log.error("Done");	
			sent = true;
		} catch (Exception e) {
			log.debug("Exception while sending email via oauth occured.");
		}
		return sent;
	}

	private boolean sendStuckInvoiceEmailUsingOauth(EmailTemplates emailTemplates, Map<String, String> data, AdminEmailConfig adminEmailConfig) {
		boolean sent = false;
		Properties props = new Properties();
		props.put("mail.smtp.auth", true);
		props.put("mail.smtp.starttls.enable", "true");
		props.put("mail.smtp.host", "smtp.office365.com");
		props.put("mail.smtp.port", 587);
		Session session = Session.getInstance(props, new javax.mail.Authenticator() {
			protected PasswordAuthentication getPasswordAuthentication() {
				return new PasswordAuthentication(adminEmailConfig.getUsername(), adminEmailConfig.getPassword());
			}
		});
		try {
			MimeMessage message = new MimeMessage(session);
			message.setFrom(new InternetAddress(adminEmailConfig.getUsername()));
			for(String email: emailTemplates.getEmails()) {
				message.addRecipient(Message.RecipientType.TO, new InternetAddress(email));
			}
			message.setReplyTo(message.getReplyTo());
			message.setSubject(emailTemplates.getTitle());
			String body = emailTemplates.getBody();
			if (body != null) {
				body = alertStuckInvoiceMailBody(data, body);
			}
			message.setContent(body, "text/html");
			Transport transport = session.getTransport("smtp");
			transport.connect("smtp.office365.com", 587, adminEmailConfig.getUsername(), adminEmailConfig.getPassword());
			transport.send(message);
			log.error("Done");
			sent = true;
		} catch (Exception e) {
			log.debug("Exception while sending email via oauth occured.");
		}
		return sent;
	}

	private String alertLicenseMailBody(Map<String, Long> data, String body) {
		try {
			for (Map.Entry<String, Long> entry : data.entrySet()) {
				if (entry.getValue() != null) {
					body = replaceAll(body, "{{" + entry.getKey() + "}}", String.valueOf(entry.getValue()));

				} else {
					body = replaceAll(body, "{{" + entry.getKey() + "}}", "");
				}
			}
		} catch (Exception e) {
			log.error(e.getMessage());
		}
		return body;
	}

	private String alertStuckInvoiceMailBody(Map<String, String> data, String body) {
		try {
			for (Map.Entry<String, String> entry : data.entrySet()) {
				if (entry.getValue() != null) {
					body = replaceAll(body, "{{" + entry.getKey() + "}}", String.valueOf(entry.getValue()));

				} else {
					body = replaceAll(body, "{{" + entry.getKey() + "}}", "");
				}
			}
		} catch (Exception e) {
			log.error(e.getMessage());
		}
		return body;
	}

	public void sendAlertLicenseEmail(EmailTemplates emailTemplates, LicenseConfig licenseConfig, AdminEmailConfig adminEmailConfig) {
		Map<String, Long> data = new HashMap<>();
		data.put("pages", licenseConfig.getRemainingPages());
		if (emailTemplates != null) {
			sendLicenseEmail(emailTemplates, data, licenseConfig, adminEmailConfig);
		} 		
	}

	@Async
	public void notifyToSupportTeamIfAnyInvoiceGotStuck(List<InvoiceBuffer> invoiceBuffers){
		EmailTemplates emailTemplates = emailTemplatesRepository.findOneByTypeAndEnabled(EmailTemplatesConstants.OCR_NOTIFICATION_TO_SUPPORT_ON_INV_STUCK, true);
		Optional<AdminEmailConfig> adminConfig = adminEmailConfigRepository.findById(AdminEmailConfig.ADMIN_EMAIL);
		if(adminConfig.isPresent() && emailTemplates!=null) {
			String tableContent = prepareLineItems(invoiceBuffers);
			if (tableContent != null) {
				Map<String, String> data = new HashMap<>();
				data.put("reportDate", ZonedDateTime.now().format(DateTimeFormatter.ofPattern("MM/dd/yyyy HH:mm:ss")));
				data.put("tableContent", tableContent);
				boolean emailSent = sendStuckInvoiceEmailUsingOauth(emailTemplates, data, adminConfig.get());
				if(emailSent) {
					List<String> invoiceBufferIds = invoiceBuffers.stream()
							.map(InvoiceBuffer::getId)
							.collect(Collectors.toList());
					invoiceBufferDao.updateInvoiceBuffer(invoiceBufferIds);
				}

			} else {
				log.error("No invoice buffers found to send email.");
			}


		}
	}

	private String prepareLineItems(List<InvoiceBuffer> invoiceBuffers){
		String lineItmsTable = "";
		String tablecss = "<style>"
				+ "table{border-collapse: collapse; padding: 4px; border: 1px solid;xwidth: 100%;}"
				+ "tr { padding: 4px; border: 1px solid; text-align: left; }"
				+ "td { padding: 4px; border: 1px solid;}"
				+ "th { padding: 4px; border: 1px solid; text-align: left;}"
				+ "</style>";
		if(invoiceBuffers!=null && !invoiceBuffers.isEmpty()) {
			StringBuilder lineItmHTMLBuilder = new StringBuilder();
			lineItmHTMLBuilder.append("<table>");
			lineItmHTMLBuilder.append("<tr><th>Receive Date & Time</th><th>Sender Email</th><th>Doc ID</th><th>No_Of_Attachments</th>"
					+ "<th>	Receiver Email</th>"
					+ "</tr>");
			for(InvoiceBuffer invBuffer : invoiceBuffers) {
				int attachmentCount = 0;
				if(invBuffer.getAttachments()!=null && !invBuffer.getAttachments().isEmpty()) {
					attachmentCount = invBuffer.getAttachments().size();
				}
				lineItmHTMLBuilder.append("<tr><td>" + invBuffer.getReceivedDate().format(DateTimeFormatter.ofPattern("MM/dd/yyyy HH:mm:ss")) + "</td><td>" +invBuffer.getFromEmail()  + "</td><td>" + invBuffer.getRequestId().toString() + "</td>"
						+ "<td>" + attachmentCount + "</td>"
						+ "<td>" +invBuffer.getChannelEmail()+"</td>"
						+ "</tr>");
			}
			lineItmHTMLBuilder.append("</table>");
			lineItmHTMLBuilder.append(tablecss);
			lineItmsTable = lineItmHTMLBuilder.toString();
			
			return lineItmsTable;
		}
		return null;
	}

	public void sendSmartStoreFailedAlert(LicenseConfig licenseConfig, EmailTemplates emailTemplates, AdminEmailConfig adminEmailConfig) {
		Map<String, Integer> data = new HashMap<>();
		if (emailTemplates != null) {
			sendSmartStoreFailedAlert(emailTemplates, data, licenseConfig, adminEmailConfig);
		}

	}
	
	private void sendSmartStoreFailedAlert(EmailTemplates emailTemplates, Map<String, Integer> data, LicenseConfig licenseConfig, AdminEmailConfig adminEmailConfig) {
		NotificationLog notificationLog = new NotificationLog(false, emailTemplates.getType());
		boolean emailSent = false;
		emailSent = sendSmartStoreUploadFailedAlert(emailTemplates, licenseConfig, data, adminEmailConfig);
		notificationLog.setEmailSend(emailSent);
		if (emailSent) {
			notificationLog.setStatus(NotificationLog.STATUS_SUCCESS);
		} else {
			notificationLog.setStatus(NotificationLog.STATUS_FAILED);
		}
		notificationLogRepository.save(notificationLog);	
		
	}
	
	private boolean sendSmartStoreUploadFailedAlert(EmailTemplates emailTemplates, LicenseConfig licenseConfig, Map<String, Integer> data,  AdminEmailConfig adminEmailConfig) {
		boolean sent = false;
		Properties props = new Properties();
		props.put("mail.smtp.auth", true);
		props.put("mail.smtp.starttls.enable", "true");
		props.put("mail.smtp.host", "smtp.office365.com");
		props.put("mail.smtp.port", 587);
		Session session = Session.getInstance(props, new javax.mail.Authenticator() {
			protected PasswordAuthentication getPasswordAuthentication() {
				return new PasswordAuthentication(adminEmailConfig.getUsername(), adminEmailConfig.getPassword());
			}
		});
		try {
			MimeMessage message = new MimeMessage(session);
			message.setFrom(new InternetAddress(adminEmailConfig.getUsername()));
			for(String email: emailTemplates.getEmails()) {
				message.addRecipient(Message.RecipientType.TO, new InternetAddress(email));
			}
			message.setReplyTo(message.getReplyTo());
			message.setSubject(emailTemplates.getTitle());
			String body = emailTemplates.getBody();
			if (body != null) {
				body = alertSmartstoreBody(body, data);
			}
			message.setContent(body, "text/html");
			Transport transport = session.getTransport("smtp");
			transport.connect("smtp.office365.com", 587, adminEmailConfig.getUsername(), adminEmailConfig.getPassword());
			transport.send(message);
			log.error("Done");	
			sent = true;
		} catch (Exception e) {
			log.debug("Exception while sending email via oauth occured.");
		}
		return sent;
	}

	private String alertSmartstoreBody(String body, Map<String, Integer> data) {
		try {
			for (Map.Entry<String, Integer> entry : data.entrySet()) {
				if (entry.getValue() != null) {
					body = replaceAll(body, "{{" + entry.getKey() + "}}", String.valueOf(entry.getValue()));

				} else {
					body = replaceAll(body, "{{" + entry.getKey() + "}}", "");
				}
			}
		} catch (Exception e) {
			log.error(e.getMessage());
		}
		return body;
	}
}

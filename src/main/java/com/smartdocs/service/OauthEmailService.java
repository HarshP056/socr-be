package com.smartdocs.service;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.time.ZonedDateTime;
import java.util.Properties;

import javax.mail.Message;
import javax.mail.Session;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;

import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.smartdocs.dto.model.EmailDto;
import com.smartdocs.model.Channels;
import com.smartdocs.model.OAuthClientConfig;
import com.smartdocs.model.helper.ChannelImapConfig;
import com.smartdocs.model.helper.ChannelOauthConfig;
import com.smartdocs.repository.ChannelRepository;
import com.smartdocs.rest.service.ExceptionLogService;
import com.smartdocs.rest.service.OauthUtils;
import com.sun.mail.smtp.SMTPTransport;
import com.sun.mail.util.BASE64EncoderStream;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class OauthEmailService {

	@Autowired
	private ExceptionLogService exceptionLogService;
	
	@Autowired
	private ChannelRepository channelRepository;

	public boolean sendMail(String body, Channels channel, ChannelImapConfig imapConfig, EmailDto email, ChannelOauthConfig oAuthConfig,
			OAuthClientConfig oAuthClientConfig) {
		log.info("SendingMailUsingOauth -> sendMail");
		boolean sent = false;
		try {

			Properties props = System.getProperties();
			props.put("mail.smtp.auth.xoauth2.disable", "false");
			props.put("mail.smtp.sasl.enable", "true");
			props.put("mail.imap.auth.mechanisms", "XOAUTH2");
			props.put("mail.smtp.auth.mechanisms", "XOAUTH2");
			props.put("mail.smtp.port", imapConfig.getSmtpPort());
			props.put("mail.smtp.starttls.enable", "true");
			props.put("mail.transport.protocol", "smtp");
			props.put("mail.smtp.ssl.trust", imapConfig.getHost());
			props.put("mail.smtp.ssl.protocols", imapConfig.getTlsV());
			Session session = Session.getDefaultInstance(props);
			session.setDebug(true);

			InternetAddress toAddress = new InternetAddress(email.getTo());
			InternetAddress ccAddress = null;
			if (email.getCc() != null) {
				ccAddress = new InternetAddress(email.getCc());
			}

			MimeMessage msg = new MimeMessage(session);

			msg.setFrom(new InternetAddress(email.getFromEmail(), "No Reply"));
			msg.setSubject(email.getSubject());

			msg.setContent(body, "text/html");
			msg.addRecipient(Message.RecipientType.TO, toAddress);

			if (ccAddress != null) {
				msg.addRecipient(Message.RecipientType.CC, ccAddress);
			}

			Exception ex1 = null;

			try (SMTPTransport transport = new SMTPTransport(session, null)) {
				transport.connect(imapConfig.getHost(), email.getFromEmail(), null);
				transport.issueCommand(
						"AUTH XOAUTH2 "
								+ OauthEmailService.tokenforsmtp(email.getFromEmail(), oAuthConfig.getAccessToken()),
						235);
				transport.sendMessage(msg, msg.getAllRecipients());
				sent = true;
			}

			catch (Exception ex) {
				ex1 = ex;
			}

			if (!sent && (ex1 != null)) {
				ex1.printStackTrace();
				StringWriter sw = new StringWriter();
				PrintWriter pw = new PrintWriter(sw);
				ex1.printStackTrace(pw);
				String errorLog = sw.toString();
				exceptionLogService.addLog("Exception during outh email sending: " + ex1.getMessage(), "/", null,
						"SEND_SMTPEMAIL", errorLog);

				updatingAccessTokenAndRefreshTokenIfExceptionOccurs(channel, oAuthConfig, oAuthClientConfig, ex1);

			}
		} catch (Exception ex) {
			log.error("Exception occured while sending Mail: {}", ex.getMessage());
			ex.printStackTrace();
			exceptionLogService.addLog("OauthEmailService", ex, "sendMail");
		}
		return sent;

	}

	private void updatingAccessTokenAndRefreshTokenIfExceptionOccurs(Channels channel, ChannelOauthConfig config,
			OAuthClientConfig oauthClient, Exception ex1) {
		try {
			if (ex1.getMessage() != null && ex1.getMessage().contains("535 5.7.3 Authentication unsuccessful")) {
				JSONObject jsonObject = null;
				if(OAuthClientConfig.TYPE_GOOGLE.equalsIgnoreCase(oauthClient.getType())){
					jsonObject = OauthUtils.refreshGoogleToken(config.getRefreshToken(), config.getClientId(), oauthClient.getClientSecret());
				}
				else if(OAuthClientConfig.TYPE_MICROSOFT_IMAP.equalsIgnoreCase(oauthClient.getType()) || OAuthClientConfig.TYPE_MICROSOFT_GRAPH.equalsIgnoreCase(oauthClient.getType())) 
				{
					jsonObject = OauthUtils.refreshMSToken(config.getRefreshToken(), config.getClientId(),
							config.getRedirectURI(), oauthClient.getClientSecret(), oauthClient.getTenantId());
				}
				 
				if (jsonObject != null) {
					Object accessTokenObj = jsonObject.get("access_token");
					if (accessTokenObj != null) {

						String accessToken = (String) accessTokenObj;
						String refreshToken = (String) jsonObject.get("refresh_token");
						Integer expiresIn = (Integer) jsonObject.get("expires_in");
						config.setAccessToken(accessToken);
						config.setRefreshToken(refreshToken);
						if (expiresIn != null)
							config.setExpiryIn(Integer.toUnsignedLong(expiresIn));
						config.setLastUpdated(ZonedDateTime.now());
						channel.setChannelOAuthConfig(config);
						channelRepository.save(channel);
					}
				}
			}

		} catch (Exception ex) {
			log.error("Exception: {}", ex.getMessage());
			ex.printStackTrace();
			exceptionLogService.addLog("OauthEmailService", ex, "updatingAccessTokenAndRefreshTokenIfExceptionOccurs");
		}
	}

	private static String tokenforsmtp(String userName, String accessToken) {
		log.info("SendingMailUsingOuth -> tokenforsmtp for user {}", userName);
		final String ctrlA = Character.toString((char) 1);
		final String coded = "user=" + userName + ctrlA + "auth=Bearer " + accessToken + ctrlA + ctrlA;
		return new String(BASE64EncoderStream.encode(coded.getBytes()));
	}
}

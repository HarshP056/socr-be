package com.smartdocs.smartkey.component;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.time.ZonedDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;

import org.apache.commons.collections4.map.HashedMap;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.microsoft.graph.logger.DefaultLogger;
import com.microsoft.graph.models.Attachment;
import com.microsoft.graph.models.Message;
import com.microsoft.graph.models.Recipient;
import com.microsoft.graph.requests.AttachmentCollectionResponse;
import com.microsoft.graph.requests.MessageCollectionResponse;
import com.microsoft.graph.serializer.DefaultSerializer;
import com.nimbusds.oauth2.sdk.http.HTTPResponse;
import com.smartdocs.document.service.UploadFilesToSmartStoreService;
import com.smartdocs.log.model.ChannelExecutionLog;
import com.smartdocs.log.model.ChannelLog;
import com.smartdocs.model.AlertLog;
import com.smartdocs.model.Channels;
import com.smartdocs.model.OAuthClientConfig;
import com.smartdocs.model.helper.ChannelOauthConfig;
import com.smartdocs.model.helper.DocumentHelper;
import com.smartdocs.repository.AlertLogRepository;
import com.smartdocs.repository.ChannelExecutionLogRepository;
import com.smartdocs.repository.ChannelLogRepository;
import com.smartdocs.repository.ChannelRepository;
import com.smartdocs.rest.service.ExceptionLogService;
import com.smartdocs.rest.service.OauthUtils;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class GraphEmailProcessor {
	
	@Autowired
	private ChannelLogRepository channelLogRepository;

	@Autowired
	private MultipartGraphReadEmailService multipartGraphReadEmailService;
	
	@Autowired
	private ChannelRepository channelRepository;
	
	@Autowired
	private ChannelExecutionLogRepository channelExecutionLogRepository;
	
	@Autowired
	private AlertLogRepository alertLogRepository;
	
	@Autowired
	private UploadFilesToSmartStoreService uploadFilesToSmartStoreService;
	
	@Autowired
	private ExceptionLogService exceptionLogService;

	public boolean readEmail(Channels channel,OAuthClientConfig oauthClient,int executionMode) throws Exception {
		log.info("GraphEmailProcessor : readEmail : {} ", channel.getUsernameId());
		String txId=UUID.randomUUID().toString().substring(0, 13);
		
		ChannelExecutionLog exlog=new ChannelExecutionLog();
		exlog.setTxId(txId);
		exlog.setChanneld(channel.getId());
		exlog.setStartTime(ZonedDateTime.now());
		exlog.setExType(executionMode);
		channelExecutionLogRepository.save(exlog);
		
		Map<Object, Object> oauthAuthentication = oauthAuthentication(channel,oauthClient);
		
		Object messageResponse = oauthAuthentication.get("responseObject");
		String accessToken = oauthAuthentication.get("accessToken").toString();
		Object httpConn = oauthAuthentication.get("httpConn");
		
		HttpURLConnection conn = (HttpURLConnection) httpConn;
		
		MessageCollectionResponse messageCollectionResponse = (MessageCollectionResponse) messageResponse;
		List<Message> values = messageCollectionResponse.values();
		exlog.setCount(values.size());
		channelExecutionLogRepository.save(exlog);
		for (Message message : values) {
			try {
				String title1 = "";
				int successfullyProcessed = 0;
				int totalMultipart = 0;
				boolean isJunk = false;
				String getPrimaryDoc = "";
				log.info("reading message {}");
				String from = message.from.emailAddress.address;
				
				List<Recipient> recipients = message.toRecipients;
			    Recipient firstRecipient = recipients.get(0);
			    String to = firstRecipient.emailAddress.address;
			    
				String subject = message.subject;
				
				List<String> blockList = channel.getBlockedEmails();
				
				List<Attachment> attachmnets = getAttachmnets(message.id, accessToken);
				int totalAttachments = attachmnets.size();
				
				String emailBody = "";
				String invoiceStatus = "";
				
				ChannelLog logger = new ChannelLog(channel.getUsernameId(),txId, from, subject, values.size() + " Reading message ", "", ChannelLog.READ_MAIL, null);
				channelLogRepository.save(logger);
				
				log.info("Total Attachments: {} ", totalAttachments);
				if(!blockList.contains(from)) {
					
					log.info("\t From: " + from);
					log.info("\t Subject: " + subject);
					
					DocumentHelper email =null;
					byte[] mimeByte = null;
					if(channel.isStoreEmlFile()) {
						Map<String, Object> getMap = getPrimaryDocumentFile(attachmnets, totalAttachments);
						
						if (getMap != null && !getMap.isEmpty()) {
							isJunk = (boolean) getMap.get("isJunk");
							getPrimaryDoc = getMap.get("primaryDocName") != null ? getMap.get("primaryDocName").toString()
									: null;
						}
						
						mimeByte = uploadFilesToSmartStoreService.getOutlookMessage(accessToken,
								message.id);
						email = uploadFilesToSmartStoreService.uploadHtmlFileBytesToSmartStore(channel.getLogicalSystem(),txId, txId + ".html", mimeByte);
						if(email != null) {
							email.setUploadedBy(channel.getUsernameId());
							email.setUploadedDate(ZonedDateTime.now());	
							email.setDocumentType("eml");
						}
						logger.setEmlFileUpload(ZonedDateTime.now());
					}
					channelLogRepository.save(logger);	
					multipartGraphReadEmailService.processMultipartAttachmentGraph(txId,accessToken, message, attachmnets, channel,
							invoiceStatus, emailBody, from, getPrimaryDoc, isJunk, subject, email);
				}
				else {
					log.warn("******* Mail comes from block emails *******");
					alertLogRepository.save(new AlertLog(from, subject));
				}
				logger.setStatus(ChannelLog.RESULT_SUCCESS);
				logger.setCompletionDate(ZonedDateTime.now());
				channelLogRepository.save(logger);		
			
				successfullyProcessed++;
				title1 = "Total EMails:" + values.size() + ", successfully Processed:" + successfullyProcessed
						+ ", totalMultipart:" + totalMultipart;
				log.info(title1);
				exlog.setStatus("success");
			} catch (ClassCastException e) {
				log.error("ClassCastException: {}", e.getMessage());
				e.printStackTrace();
				ChannelLog logger = new ChannelLog(channel.getUsernameId(),txId, "No Message in inbox", ChannelLog.RESULT_FAILED);
				channelLogRepository.save(logger);
				exceptionLogService.addLog("Channel:"+channel.getId(), e, "ProcessChannel");
			} finally {
				if (conn != null) {
					conn.disconnect();
				}
			}
			exlog.setCompletionTime(ZonedDateTime.now());
			channelExecutionLogRepository.save(exlog);
		}
		return true;
	}

	private Map<String, Object> getPrimaryDocumentFile(List<Attachment> attachmnets, int totalAttachments) {
		Map<String, Object> mapVal = new HashedMap<>();
		try {
			if (totalAttachments > 0) {
				log.info("Total Attachments {}", totalAttachments);
				for (Attachment attachment : attachmnets) {
					String fileName = attachment.name;
					if (fileName != null) {
						if (fileName.toLowerCase().contains("support")) {
							mapVal.put("isJunk", true);
							mapVal.put("primaryDocName", null);
						} else {
							mapVal.put("isJunk", false);
							mapVal.put("primaryDocName", fileName);
							return mapVal;
						}
					}
				}
			}
		} catch (Exception e) {
			log.error("Exception came while retreiving primary document: {} ", e.getMessage());
		}
		return mapVal;
	}

	private List<Attachment> getAttachmnets(String mailId, String accessToken) {
		AttachmentCollectionResponse responseObject = null;
		HttpURLConnection conn = null;
		List<Attachment> values = null;
		List<Attachment> attachments = null;
		try {
			URL url = new URL("https://graph.microsoft.com/v1.0/me/messages/" + mailId + "/attachments");
			conn = (HttpURLConnection) url.openConnection();
			conn.setRequestMethod("GET");
			conn.setRequestProperty("Authorization", "Bearer " + accessToken);
			conn.setRequestProperty("Accept", "application/json");
			conn.setRequestProperty("Request", "application/json");
			
			int httpResponseCode = conn.getResponseCode();
			
			if (httpResponseCode == HTTPResponse.SC_OK) {
				StringBuilder response;
				try (BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream()))) {
					String inputLine;
					response = new StringBuilder();
					while ((inputLine = in.readLine()) != null) {
						response.append(inputLine);
					}
				}
				String responseString = response.toString();
				ObjectMapper objectMapper = new ObjectMapper()
						.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
				objectMapper.findAndRegisterModules();

				DefaultSerializer serializer = new DefaultSerializer(new DefaultLogger());
				responseObject = serializer.deserializeObject(responseString, AttachmentCollectionResponse.class);
				values = responseObject.values();
				attachments = values.stream().filter(attchment -> Boolean.FALSE.equals(attchment.isInline))
						.collect(Collectors.toList());

			}
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			if (conn != null) {
				conn.disconnect();
			}
		}
		return attachments;

	}

	public Map<Object, Object> oauthAuthentication(Channels channel,OAuthClientConfig oauthClient) {
		ChannelOauthConfig config = channel.getChannelOAuthConfig();
		
		HashMap<Object, Object> map = new HashMap<>();
		
		String accessToken = "";
		try {
			if (getAccessToken(config, oauthClient)) {
				channel.setChannelOAuthConfig(config);
				channelRepository.save(channel);
			}
			
			accessToken = config.getAccessToken();	
			
			Map<Object, Object> result = graphAPIRequest(accessToken);
			map.putAll(result);
			
		} catch (Exception e) {
			log.error("Exception: {}", e.getMessage());
			e.printStackTrace();
		}
		return map;		
	}
	
	private Map<Object, Object> graphAPIRequest(String accessToken) {
		HashMap<Object, Object> map = new HashMap<>();
		try {
			URL url = new URL("https://graph.microsoft.com/v1.0/me/mailFolders/Inbox/messages?$filter=isRead%20ne%20true&$count=true");
			HttpURLConnection conn = (HttpURLConnection) url.openConnection();
			conn.setRequestMethod("GET");
			conn.setRequestProperty("Authorization", "Bearer " + accessToken);
			conn.setRequestProperty("Prefer", "IdType='ImmutableId'");
			conn.setRequestProperty("Accept", "application/json");
			conn.setRequestProperty("Request", "application/json");
			int httpResponseCode = conn.getResponseCode();
			if (httpResponseCode == HTTPResponse.SC_OK) {
				StringBuilder response;
				try (BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream()))) {
					String inputLine;
					response = new StringBuilder();
					while ((inputLine = in.readLine()) != null) {
						response.append(inputLine);
					}
				}
				String responseString = response.toString();
				ObjectMapper objectMapper = new ObjectMapper()
						.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
				objectMapper.findAndRegisterModules();

				DefaultSerializer serializer = new DefaultSerializer(new DefaultLogger());
				MessageCollectionResponse responseObject = serializer.deserializeObject(responseString, MessageCollectionResponse.class);
				map.put("responseObject", responseObject);
				map.put("accessToken", accessToken);
				map.put("httpConn", conn);
			}
		} catch (Exception e) {
			log.info(e.getMessage());
			e.printStackTrace();
		}
	    return map;
	}

	private boolean getAccessToken(ChannelOauthConfig config, OAuthClientConfig oauthClient) {
		if (config.getExpiryIn()< System.currentTimeMillis()) {
			JSONObject jsonObject = OauthUtils.refreshMSToken(config.getRefreshToken(), config.getClientId(),config.getRedirectURI(), oauthClient.getClientSecret(), oauthClient.getTenantId());
			if (jsonObject == null) {
				log.info("Token is null...");
			} else {
				Object accessTokenObj = jsonObject.get("access_token");
				if (accessTokenObj != null) {
					String accesstoken = (String) accessTokenObj;
					String refreshtoken = (String) jsonObject.get("refresh_token");
					Integer expiresIn = (Integer) jsonObject.get("expires_in");
					long expireTime = System.currentTimeMillis() + (expiresIn * 900);
					config.setAccessToken(accesstoken);
					config.setRefreshToken(refreshtoken);
					config.setExpiryIn(expireTime);
					config.setLastUpdated(ZonedDateTime.now());
					return true;
				}
			}
		}
		return false;
	}
	
}

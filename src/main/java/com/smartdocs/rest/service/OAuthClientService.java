package com.smartdocs.rest.service;

import java.io.IOException;
import java.time.ZonedDateTime;
import java.util.Arrays;
import java.util.Base64;

import org.apache.commons.lang3.StringUtils;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.smartdocs.constant.OAuthConstants;
import com.smartdocs.dto.model.OauthState;
import com.smartdocs.log.model.ApplicationLog;
import com.smartdocs.model.Channels;
import com.smartdocs.model.OAuthClientConfig;
import com.smartdocs.model.helper.ChannelImapConfig;
import com.smartdocs.model.helper.ChannelOauthConfig;
import com.smartdocs.repository.ApplicationLogRepository;
import com.smartdocs.repository.ChannelRepository;
import com.smartdocs.repository.OAuthClientConfigRepository;
import com.smartdocs.service.util.GeneralUtil;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class OAuthClientService {

	@Autowired
	private OAuthClientConfigRepository oauthClientConfigRepository;  
	
	@Autowired
	private ChannelRepository channelRepository;  
	
	@Value("${ms.imap.host}")
	private String msImapHost;
	
	@Value("${ms.imap.port}")
	private int msImapPort;
	
	@Value("${ms.imap.tslv}")
	private String msImapTlsv;
	
	
	@Value("${google.imap.port}")
	private int googleImapPort;
	
	@Value("${google.imap.host}")
	private String googleImapHost;
	
	@Value("${google.imap.storeprotocol}")
	private String googleImapStoreProtocol;
	
	@Value("${google.imap.secure}")
	private String googleImapSecure;
	
	@Value("${google.smtp.host}")
	private String googleSMTPHost;
	
	@Value("${google.smtp.port}")
	private String googleSMTPPort;
	
	@Autowired
	private ApplicationLogRepository applicationLogRepository;
	
	public OAuthClientConfig findOneByClientId(String clientId) {
		return oauthClientConfigRepository.findOneByClientId(clientId);
	}
	
	public String signInURL(String clientId,String userEmail) {
		String oauthSignInURL=null;
		OAuthClientConfig oauthClientConfig =oauthClientConfigRepository.findOneByClientId(clientId);
		if(StringUtils.isEmpty(userEmail)) {
			userEmail="---";
		}
		String json="{'clientId':'"+clientId+"','userEmail':'"+userEmail+"'}";
		String state=GeneralUtil.base64Encode(json);
		Base64.getEncoder().encodeToString("".getBytes());
		if(oauthClientConfig!=null) {
			ApplicationLog applicationLog = new ApplicationLog("", ApplicationLog.TYPE_AUTH, userEmail, 
					userEmail + " signing", "OAuthClientService:signInURL()", "/auth2/signin", 
					"Handling redirection after OAuth2 authentication.");
			if(OAuthClientConfig.TYPE_MICROSOFT_GRAPH.equalsIgnoreCase(oauthClientConfig.getType())) {
				String authorizeURL = OAuthConstants.SMTP_OAUTH_AUTHORIZATION_URL.replace("{tenantId}", oauthClientConfig.getTenantId());
				oauthSignInURL = new StringBuilder(authorizeURL).append("?"+OAuthConstants.CLIENT_ID+"=")
						.append(oauthClientConfig.getClientId())
						.append("&").append(OAuthConstants.PROMPT).append("=login")
						.append("&").append(OAuthConstants.REDIRECT_URI).append("=").append(oauthClientConfig.getRedirectURI())
						.append("&").append(OAuthConstants.SCOPE).append("=").append(oauthClientConfig.getScope())
						.append("&").append(OAuthConstants.STATE).append("=").append(state)
						.append("&").append(OAuthConstants.RESPONSE_TYPE).append("=").append(OAuthConstants.CODE)
						.toString();
				applicationLog.setType(applicationLog.getType()+": "+OAuthClientConfig.TYPE_MICROSOFT_GRAPH);
			}
			else if(OAuthClientConfig.TYPE_MICROSOFT_IMAP.equalsIgnoreCase(oauthClientConfig.getType())) {
				String authorizeURL=OAuthConstants.SMTP_OAUTH_AUTHORIZATION_URL.replace("{tenantId}", oauthClientConfig.getTenantId());
				oauthSignInURL = new StringBuilder(authorizeURL).append("?"+OAuthConstants.CLIENT_ID+"=")
						.append(oauthClientConfig.getClientId())
						.append("&").append(OAuthConstants.PROMPT).append("=login")
						.append("&").append(OAuthConstants.REDIRECT_URI).append("=").append(oauthClientConfig.getRedirectURI())
						.append("&").append(OAuthConstants.SCOPE).append("=").append(oauthClientConfig.getScope())
						.append("&").append(OAuthConstants.STATE).append("=").append(state)
						.append("&").append(OAuthConstants.RESPONSE_TYPE).append("=").append(OAuthConstants.CODE)
						.toString();
				applicationLog.setType(applicationLog.getType()+": "+OAuthClientConfig.TYPE_MICROSOFT_IMAP);
			}
			else if(OAuthClientConfig.TYPE_GOOGLE.equalsIgnoreCase(oauthClientConfig.getType())) {
				String authorizeURL = OAuthConstants.GOOGLE_AUTHORIZATION_URL;
				oauthSignInURL = new StringBuilder(authorizeURL).append("?")
						.append(OAuthConstants.CLIENT_ID).append("=").append(oauthClientConfig.getClientId()).append("&")
						.append(OAuthConstants.REDIRECT_URI).append("=").append(oauthClientConfig.getRedirectURI()).append("&")
						.append(OAuthConstants.SCOPE).append("=").append(oauthClientConfig.getScope()).append("&")
						.append(OAuthConstants.RESPONSE_TYPE).append("=").append(OAuthConstants.CODE).append("&")
						.append(OAuthConstants.STATE).append("=").append(state).append("&")
						.append(OAuthConstants.ACCESS_TYPE).append("=offline").append("&")
						.append(OAuthConstants.PROMPT).append("=consent").toString();
				applicationLog.setType(applicationLog.getType()+": "+OAuthClientConfig.TYPE_GOOGLE);
			}
			applicationLogRepository.save(applicationLog);
		}
		return oauthSignInURL;
	}
	
	public String validateResponse(String code,String state) throws IOException {
		
		OauthState oatuhState=decodeState(state);
		log.info("Client Id {}",oatuhState.getCleitnId());
		OAuthClientConfig oauthClientConfig =oauthClientConfigRepository.findOneByClientId(oatuhState.getCleitnId());
		if(oauthClientConfig!=null) {
			log.info("Type {}",oauthClientConfig.getType());
			
			if(OAuthClientConfig.TYPE_MICROSOFT_GRAPH.equalsIgnoreCase(oauthClientConfig.getType())  
		|| OAuthClientConfig.TYPE_MICROSOFT_IMAP.equalsIgnoreCase(oauthClientConfig.getType())			
		) {
				JSONObject jsonObject = OauthUtils.getGraphAccessToken(code, 
						oauthClientConfig.getRedirectURI(), oauthClientConfig.getClientId(), oauthClientConfig.getClientSecret(),
						oauthClientConfig.getTenantId());
				ChannelOauthConfig oauthConfig=null;
				ChannelImapConfig imapConfig = null;
				if (jsonObject != null) {
					Object accessTokenObj = jsonObject.get("access_token");
					if (accessTokenObj != null) {

						String accessToken = (String) accessTokenObj;
						String refreshToken = (String) jsonObject.get("refresh_token");
						Integer expiresIn = (Integer) jsonObject.get("expires_in");
						long expireTime = System.currentTimeMillis() + (expiresIn * 400);
						
						oauthConfig=new ChannelOauthConfig();
						oauthConfig.setClientId(oatuhState.getCleitnId());
						oauthConfig.setAccessToken(accessToken);
						oauthConfig.setRefreshToken(refreshToken);
						oauthConfig.setExpiryIn(expireTime);
						oauthConfig.setRedirectURI(oauthClientConfig.getRedirectURI());
						oauthConfig.setLastUpdated(ZonedDateTime.now());
						oauthConfig.setAuthType(oauthClientConfig.getType());
						oauthConfig.setUsername(oatuhState.getUserEmail());
						
						if (OAuthClientConfig.TYPE_MICROSOFT_IMAP.equalsIgnoreCase(oauthClientConfig.getType())) {
							imapConfig = new ChannelImapConfig();
							imapConfig.setHost(msImapHost);
							imapConfig.setPort(msImapPort);
							imapConfig.setTlsV(msImapTlsv);
						} 
					} else {
						log.warn("Access Token not found");
					}

				}
				if(oauthConfig!=null) {
					Channels channel = channelRepository.findOneByUsernameId(oatuhState.getUserEmail());
					if (channel==null) {
						channel=new Channels();
						channel.setMode(Channels.MODE_MANUAL);
						channel.setProcessorType(Channels.PROCESSOR_TYPE_MANUAL);
						channel.setMaxFileSize(Channels.DEFAULT_MAX_FILE_SIZE);
						channel.setChannels(Channels.DEFAULT_EMAIL_CHANNEL);
						channel.setTagName(Channels.TAG_EMAIL);
					}
					channel.setType(Channels.CHANNEL_TYPE_EMAIL);
					channel.setAuthType(Channels.AUTH_TYPE_OAUTH);
					channel.setEnabled(false);
					channel.setChannelOAuthConfig(oauthConfig);
					channel.setChannelImapConfig(imapConfig);
					channel.setSupportedFileTypes(Arrays.asList(Channels.CHANNEL_DEFAULT_FILE_TYPE));
					channel.setUsernameId(oatuhState.getUserEmail());
					channelRepository.save(channel);
				}
				
			}
			else if(OAuthClientConfig.TYPE_GOOGLE.equalsIgnoreCase(oauthClientConfig.getType())) {
				JSONObject jsonObject = OauthUtils.getGoogleIMAPAccessToken(code, oauthClientConfig.getRedirectURI(), oauthClientConfig.getClientId(), oauthClientConfig.getClientSecret());
				
				ChannelOauthConfig oauthConfig=null;
				ChannelImapConfig imapConfig = null;
				if (jsonObject == null) {
					log.warn("Token is null...");
				
				} else {
					Object accessTokenObj = jsonObject.get("access_token");
					if (accessTokenObj != null) {

						String accessToken = (String) accessTokenObj;
						String email = OauthUtils.getGoogleEmail(accessToken);
						oatuhState.setUserEmail(email);
						log.info(email);
						String refreshToken = (String) jsonObject.get("refresh_token");
						Integer expiresIn = (Integer) jsonObject.get("expires_in");
						long expireTime = System.currentTimeMillis() + (expiresIn * 1000)-5000;
						
						
						oauthConfig=new ChannelOauthConfig();
						oauthConfig.setClientId(oatuhState.getCleitnId());
						oauthConfig.setAccessToken(accessToken);
						oauthConfig.setRefreshToken(refreshToken);
						oauthConfig.setExpiryIn(expireTime);
						oauthConfig.setRedirectURI(oauthClientConfig.getRedirectURI());
						oauthConfig.setLastUpdated(ZonedDateTime.now());
						oauthConfig.setAuthType(oauthClientConfig.getType());
						oauthConfig.setUsername(email);
						
						imapConfig = new ChannelImapConfig();
						imapConfig.setHost(googleImapHost);
						imapConfig.setPort(googleImapPort);
						
					
						imapConfig.setSmtpHost(googleSMTPHost);
						imapConfig.setSmtpPort(googleSMTPPort);
						
					} else {
						log.warn("Access Token not found");
					}

				}
				
				if(oauthConfig!=null) {
					Channels channel = channelRepository.findOneByUsernameId(oatuhState.getUserEmail());
					if (channel==null) {
						channel=new Channels();
						channel.setMode(Channels.MODE_MANUAL);
						channel.setProcessorType(Channels.PROCESSOR_TYPE_MANUAL);
						channel.setMaxFileSize(Channels.DEFAULT_MAX_FILE_SIZE);
						channel.setChannels(Channels.DEFAULT_EMAIL_CHANNEL);
						
					}
					channel.setType(Channels.CHANNEL_TYPE_EMAIL);
					channel.setAuthType(Channels.AUTH_TYPE_OAUTH);
					channel.setEnabled(false);
					channel.setChannelOAuthConfig(oauthConfig);
					channel.setChannelImapConfig(imapConfig);
					channel.getSupportedFileTypes().add(Channels.CHANNEL_DEFAULT_FILE_TYPE);
					channel.setUsernameId(oatuhState.getUserEmail());
					
					
					channelRepository.save(channel);
				}
			}
		}
		else {
			log.error("Invalid Client Id");
		}
		return null;
	}
	
	public OauthState decodeState(String state) {
		
		String decodedState=GeneralUtil.base64Decode(state);
		JSONObject stateObject = new JSONObject(decodedState);
		String clientId = (String) stateObject.get("clientId");
		String userEmail = (String) stateObject.get("userEmail");
		return new OauthState(clientId,userEmail);
	}
	
}

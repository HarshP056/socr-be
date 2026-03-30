package com.smartdocs.smartkey.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.smartdocs.model.Channels;
import com.smartdocs.model.OAuthClientConfig;
import com.smartdocs.repository.OAuthClientConfigRepository;
import com.smartdocs.rest.service.ExceptionLogService;
import com.smartdocs.smartkey.component.BasicEmailProcessor;
import com.smartdocs.smartkey.component.GraphEmailProcessor;
import com.smartdocs.smartkey.component.OauthEmailProcessor;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class EmailChannelProcessor {
	
	@Autowired
	private OauthEmailProcessor oauthEmailProcessor;
	
	@Autowired
	private GraphEmailProcessor graphEmailProcessor;
	
	@Autowired
	private BasicEmailProcessor basicEmailProcessor;
	
	@Autowired
	private ExceptionLogService exceptionLogService;
	
	@Autowired
	private OAuthClientConfigRepository authClientConfigRepository;
	
	@Autowired
	private EmailClassiferService emailClassiferService;

	public void process(Channels channel, int mode) {
		log.info("EmailChannelProcessor : process {} {}", channel.getUsernameId(),channel.getType());
	
		try {
			if(Channels.AUTH_TYPE_BASIC.equalsIgnoreCase(channel.getAuthType())) 
			{
				basicEmailProcessor.readEmail(channel, mode);
			}
			else if(Channels.AUTH_TYPE_OAUTH.equalsIgnoreCase(channel.getAuthType())) 
			{
				OAuthClientConfig oauthClient=authClientConfigRepository.findOneByClientId(channel.getChannelOAuthConfig().getClientId());
				if (OAuthClientConfig.TYPE_MICROSOFT_IMAP.equals(channel.getChannelOAuthConfig().getAuthType())) {
					oauthEmailProcessor.readEmail(channel,oauthClient,mode);
				}
				else if (OAuthClientConfig.TYPE_GOOGLE.equals(channel.getChannelOAuthConfig().getAuthType())) {
					if(channel.getChannelType().equalsIgnoreCase(Channels.CHANNEL_BASIC)) {
						oauthEmailProcessor.readEmail(channel,oauthClient,mode);
					}
					else {
						emailClassiferService.readEmail(channel, oauthClient, mode);
					}
				}
				else if (OAuthClientConfig.TYPE_MICROSOFT_GRAPH.equals(channel.getChannelOAuthConfig().getAuthType())) {
					graphEmailProcessor.readEmail(channel,oauthClient,mode);
				}
			}
						
		} catch (Exception ex) {
			ex.printStackTrace();
			exceptionLogService.addLog("Channel:"+channel.getId(), ex, "ProcessChannel");

		}
				
		
	}

	public void testMailRead(Channels channel) {
		log.info("EmailChannelProcessor : testMailRead {} {}", channel.getUsernameId(),channel.getType());
		
		try {
			 if(Channels.AUTH_TYPE_OAUTH.equalsIgnoreCase(channel.getAuthType())) {
				OAuthClientConfig oauthClient=authClientConfigRepository.findOneByClientId(channel.getChannelOAuthConfig().getClientId());
				if (OAuthClientConfig.TYPE_MICROSOFT_IMAP.equals(channel.getChannelOAuthConfig().getAuthType())) {
					oauthEmailProcessor.testMailRead(channel,oauthClient);
				}
			}
						
		} catch (Exception ex) {
			ex.printStackTrace();
			exceptionLogService.addLog("Channel:"+channel.getId(), ex, "testMailRead");

		}
		
	}
}

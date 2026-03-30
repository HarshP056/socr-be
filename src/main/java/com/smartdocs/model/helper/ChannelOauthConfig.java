package com.smartdocs.model.helper;

import java.time.ZonedDateTime;

import com.smartdocs.dto.model.ChannelOauthConfigDto;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class ChannelOauthConfig {
	
	private String clientId;	
	private String accessToken;	
	private String refreshToken;
	private Long expiryIn;
	private ZonedDateTime lastUpdated;
	private String authType;
	private String redirectURI;
	private String username;
	
	
	public ChannelOauthConfig(ChannelOauthConfigDto dto) {
		this.clientId = dto.getClientId();
		this.accessToken = dto.getAccessToken();
		this.refreshToken = dto.getRefreshToken();
		this.expiryIn = dto.getExpiryIn();
		this.authType = dto.getAuthType();
		this.redirectURI = dto.getRedirectURI();
		this.username = dto.getUsername();
	}


	public ChannelOauthConfig(String clientId, Long expiryIn, ZonedDateTime lastUpdated, String authType,
			String redirectURI, String username) {
		super();
		this.clientId = clientId;
		this.expiryIn = expiryIn;
		this.lastUpdated = lastUpdated;
		this.authType = authType;
		this.redirectURI = redirectURI;
		this.username = username;
	}
	
	
	
	
	
}

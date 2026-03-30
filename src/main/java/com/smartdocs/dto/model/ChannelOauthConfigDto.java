package com.smartdocs.dto.model;

import java.time.ZonedDateTime;

import lombok.Data;

@Data
public class ChannelOauthConfigDto {

	private String clientId;
	private String accessToken;
	private String refreshToken;
	private Long expiryIn;
	private ZonedDateTime lastUpdated;
	private String authType;
	private String redirectURI;
	private String username;

}

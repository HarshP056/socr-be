package com.smartdocs.dto.model;

import java.time.ZonedDateTime;

import lombok.Data;

@Data
public class OAuthClientConfigDto {
	
	private String name;
	private String clientId;
	private String clientSecret;
	private String tenantId;
	private String redirectURI;
	private String scope;
	private String type;
	private String oauthType;
	private ZonedDateTime createdDate;

}

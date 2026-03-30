package com.smartdocs.dto.model;

import java.time.ZonedDateTime;

import lombok.Data;

@Data
public class SSOClientConfigDto {

	private String name;
	private String clientId;
	private String clientSecret;
	private String tenantId;
	private String redirectURI;
	private String scope;
	private String type;
	private ZonedDateTime createdDate;
	private String frontEndUrl;
	private String userInfoEndPoint;
}

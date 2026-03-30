package com.smartdocs.model;

import java.time.ZonedDateTime;

import org.springframework.data.mongodb.core.mapping.Document;

import com.smartdocs.dto.model.SSOClientConfigDto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;


@Data
@Getter
@Setter
@NoArgsConstructor
@Document(collection = "ssoClientConfig")
@AllArgsConstructor
public class SSOClientConfig {
	
	public static final String TYPE_GOOGLE="google";
	public static final String TYPE_MICROSOFT="microsoft";

	@Id
	private String id;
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
	
	public SSOClientConfig(SSOClientConfigDto dto) {
		this.name = dto.getName();
		this.clientId = dto.getClientId();
		this.clientSecret = dto.getClientSecret();
		this.tenantId = dto.getTenantId();
		this.redirectURI = dto.getRedirectURI();
		this.scope = dto.getScope();
		this.type = dto.getType();
		this.createdDate = ZonedDateTime.now();
		this.frontEndUrl = dto.getFrontEndUrl();
		this.userInfoEndPoint = dto.getUserInfoEndPoint();
	}
}

package com.smartdocs.model;

import java.time.ZonedDateTime;

import org.springframework.data.mongodb.core.mapping.Document;

import com.smartdocs.dto.model.OAuthClientConfigDto;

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
@AllArgsConstructor
@Document(collection = "oauthClientConfig")
public class OAuthClientConfig {

	public static final String TYPE_GOOGLE="google";
	public static final String TYPE_MICROSOFT_GRAPH="ms-graph";
	public static final String TYPE_MICROSOFT_IMAP="ms-imap";
	
	@Id
	private String id;
	private String name;
	private String clientId;
	private String clientSecret;
	private String tenantId;
	private String redirectURI;
	private String scope;
	private String type;
	private String oauthType;
	private ZonedDateTime createdDate;
	
	
	public OAuthClientConfig(OAuthClientConfigDto dto) {
		
		this.name = dto.getName();
		this.clientId = dto.getClientId();
		this.clientSecret = dto.getClientSecret();
		this.tenantId = dto.getTenantId();
		this.redirectURI = dto.getRedirectURI();
		this.scope = dto.getScope();
		this.type = dto.getType();
		this.oauthType=dto.getOauthType();
		this.createdDate = ZonedDateTime.now();
	}
	
	
	
}

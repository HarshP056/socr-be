package com.smartdocs.model;

import java.time.ZonedDateTime;
import org.springframework.data.mongodb.core.mapping.Document;

import com.smartdocs.dto.model.ApplicationDto;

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
@Document
@AllArgsConstructor
public class Application {

	@Id
	private String id;
	private String appName;
	private String appId;
	private String appSecret;
	private boolean ipWhiteListEnabled;
	private String ipWhiteList;
	private String scope;
	private String logicalSystem;
	private String encodingMethod;
	private ZonedDateTime expiryDate;
	
	
	public Application(ApplicationDto applicationDto) {
		this.appName=applicationDto.getAppName();
		this.ipWhiteListEnabled=applicationDto.isIpWhiteListEnabled();
		this.ipWhiteList=applicationDto.getIpWhiteList();
		this.scope=applicationDto.getScope();
		this.logicalSystem=applicationDto.getLogicalSystem();
		this.encodingMethod=applicationDto.getEncodingMethod();
		this.expiryDate = applicationDto.getExpiryDate();
	}
}

package com.smartdocs.dto.model;

import java.time.ZonedDateTime;

import lombok.Data;

@Data
public class ApplicationDto {
	
	private String appName;
	private boolean ipWhiteListEnabled;
	private String ipWhiteList;
	private String scope;
	private String logicalSystem;
	private String encodingMethod;
	private ZonedDateTime expiryDate;

}

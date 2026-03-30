package com.smartdocs.dto.model;

import lombok.Data;

@Data
public class LogicalSystemDto {

	private String systemId;
	private String systemType;
	private String description;
	private String environment;
	private String host;
	private String username;
	private String password;
	private String docIdLogicType; 

}

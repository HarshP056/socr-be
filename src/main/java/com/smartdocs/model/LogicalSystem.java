package com.smartdocs.model;

import org.springframework.data.mongodb.core.mapping.Document;

import com.smartdocs.dto.model.LogicalSystemDto;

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
@Document
public class LogicalSystem {
	
	@Id
	private String systemId;
	private String systemType;
	private String description;
	private String environment;
	private String host;
	private String username;
	private String password;
	private String docIdLogicType; 
	
	public LogicalSystem(LogicalSystemDto dto) {
		this.systemId = dto.getSystemId();
		this.systemType = dto.getSystemType();
		this.description = dto.getDescription();
		this.environment = dto.getEnvironment();
		this.host = dto.getHost();
		this.username = dto.getUsername();
		this.password = dto.getPassword();
		this.docIdLogicType = dto.getDocIdLogicType();
	}	
}
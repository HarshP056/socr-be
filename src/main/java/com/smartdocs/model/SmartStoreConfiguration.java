package com.smartdocs.model;

import org.springframework.data.mongodb.core.mapping.Document;

import com.smartdocs.dto.model.SmartStoreConfigurationDto;
import com.smartdocs.socr.model.helper.SystemSettings;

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
public class SmartStoreConfiguration extends SystemSettings{
	
	@Id
	private String id;
	private String serverURL;
	private String system;
	private String pVersion;
	private String contRep;
	private String compId;
	private String authId;
	private String expiration;
	
	private String secKey;

	public SmartStoreConfiguration(SmartStoreConfigurationDto dto) {
		this.serverURL = dto.getServerURL();
		this.system = dto.getSystem();
		this.pVersion = dto.getPVersion();
		this.contRep = dto.getContRep();
		this.compId = dto.getCompId();
		this.authId = dto.getAuthId();
		this.expiration = dto.getExpiration();
		this.secKey = dto.getSecKey();
	}
	
	
	
}

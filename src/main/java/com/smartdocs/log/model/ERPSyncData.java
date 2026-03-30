package com.smartdocs.log.model;

import java.time.ZonedDateTime;

import org.springframework.data.mongodb.core.mapping.Document;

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
public class ERPSyncData {
	
	public static final String PORTAL_TO_ERP="PortalToERP";
	public static final String ERP_TO_PORTAL="ERPToPortal";
	
	public static final String INVALID_XML_FORMAT_ERROR="INVALID_XML_FORMAT_ERROR";
	public static final String OK="OK";
	
	@Id
	private String id;
	
	private String data;
	private String uuid;
	private String errorLog;
	private ZonedDateTime lastUpdated;
	private String logicalSystem;
	
	public ERPSyncData(String logicalSystem,String data,String uuid,String errorlog) {
		this.data=data;
		this.uuid=uuid;
		this.logicalSystem=logicalSystem;
		this.errorLog=errorlog;
		this.lastUpdated=ZonedDateTime.now();
	}
}

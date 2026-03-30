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
@Document(collection = "erpSyncStatus")
public class ERPSyncStatus {
	
	public static final String SYNC="SYNC";
	public static final String ACK="ACK";
	public static final String INVOICE = "INVOICE";
	public static final String VENDOR = "VENDOR";
	public static final String PO = "PO";
	public static final String DOC_ID_GEN = "DOC-ID-GEN";
	public static final String SCANNER_DOC_ID_GEN = "SCANNER-DOC-ID-GEN";

	public static final String ACK_EMAIL="ACK_EMAIL";
	
	public static final String STATUS_THICKCLIENT = "ThickClient";
	public static final String INVOICE_POSTED = "INVOICE_POSTED";


	@Id
	private String id;
	private String logicalSystem;
	private String type;
	private String subType;
	private String uuid;
	private String status;
	private String activity;
	private String response;
	private Long createdatetime;
	private String error;
	private ZonedDateTime lastUpdated;
	
}

package com.smartdocs.model;

import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.data.mongodb.core.mapping.Document;

import com.smartdocs.model.helper.ChannelFieldConfig;
import com.smartdocs.model.helper.ChannelFtpConfig;
import com.smartdocs.model.helper.ChannelImapConfig;
import com.smartdocs.model.helper.ChannelNotificationConfig;
import com.smartdocs.model.helper.ChannelOauthConfig;
import com.smartdocs.model.helper.ChannelRestAPIConfig;
import com.smartdocs.model.helper.DocIdConfigField;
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
public class Channels {

	
	public static final String CHANNEL_TYPE_EMAIL="email";
	public static final String CHANNEL_TYPE_THICK_CLIENT="thickClient";
	public static final String CHANNEL_TYPE_FTP="ftp";
	public static final String CHANNEL_TYPE_REST_BASED = "rest-based";
	public static final String CHANNEL_TYPE_LOCAL_FILE = "local-file";
	public static final String CHANNEL_TYPE_NETWORK_FILE = "network-file";


	public static final String AUTH_TYPE_BASIC="basic";
	public static final String AUTH_TYPE_OAUTH="oauth";
	
	
	public static final String PROCESSOR_TYPE_OCR="ocr";
	public static final String PROCESSOR_TYPE_MANUAL="manual";
	public static final String PROCESSOR_TYPE_ERP="erp";
	public static final String PROCESSOR_TYPE_THICK_CLIENT = "thickClient";

	
	public static final String CHANNEL_DEFAULT_FILE_TYPE="pdf";
	public static final String DEFAULT_EMAIL_CHANNEL="EMAIL";
	public static final String NETWORK_CHANNEL="NETWORK";
	public static final String LOCAL_CHANNEL="LOCAL";
	public static final String FTP_CHANNEL="FTP";
	public static final String REST_BASED_CHANNEL="REST";
	public static final String SCANNER_CHANNEL = "SCANNER";
	public static final String AUTOPILOT_BOT = "AUTOPILOT BOT";


	
	public static final String MODE_AUTO="auto";
	public static final String MODE_MANUAL="manual";

	public static final int DEFAULT_MAX_FILE_SIZE=20;
	
	public static final String OUTPUT_FILE_SYSTEM = "File System";
	public static final String OUTPUT_NETWORK_FILE_SYSTEM = "Network File System";
	public static final String OUTPUT_SFTP_FILE_SYSTEM = "SFTP File System";
	public static final String OUTPUT_SONE = "Sone";
	public static final String OUTPUT_SAP = "SAP";
	
	public static final String TAG_EMAIL="Email";
	public static final String TAG_SCANNER="Scanner";
	public static final String TAG_SFTP="SFTP";
	public static final String TAG_LOCAL_FILE = "Local FS";
	public static final String TAG_NETWORK_FILE = "Network FS";
	public static final String TAG_REST = "REST";
	
	public static final String CHANNEL_BASIC = "Basic";
	public static final String CHANNEL_EMAIL_CLASSIFICATION = "Email Classification";


	@Id
	private String id;
	private String title;
	private String type;
	private String channels;
	private String usernameId;
	private boolean enabled;
	private String ocrProject;
	private boolean npoLines;
	private String poInvoiceType;
	private String npoInvoiceType;
	private String authType;
	private int maxFileSize;
	private String logicalSystem;
	private String processorType;
	private String mode;
	private boolean debug;
	private String metadataFilePath;
	private String originalFilePath;
	private String ocrinFilePath;
	private long pageSplitCount;
	private String defaultType;
	
	private String docRangeType;
    
	private boolean storeEmlFile; 
	private String stage;
	
	private boolean isCheckin;
	private ZonedDateTime checkinDate;
	
	private List<String> supportedFileTypes=new ArrayList<>();
	
	private List<String> blockedEmails=new ArrayList<>();
	
	private ChannelImapConfig channelImapConfig;
	
	private ChannelOauthConfig channelOAuthConfig;
	
	private ChannelFtpConfig channelFtpConfig;
	
	private ChannelNotificationConfig channelNotificationConfig;
	
	private List<ChannelFieldConfig> fieldsConfig;
	private List<DocIdConfigField> docIdFieldConfig;

	private boolean noAttachment;
	
	private String s1SyncPath;
	private String sapSystem;
	private boolean singleAttachment;
	private boolean firstAttachment;
	private ChannelRestAPIConfig channelRestAPIConfig;
	private String metaDataMapping;
	private String outputType;
	private boolean metadata;
	private boolean noMetadata;
	private String tagName;
	private String exportType;
	private String channelType;
	private String timeZone;
	private List<String> toAddresses = new ArrayList<>();
}

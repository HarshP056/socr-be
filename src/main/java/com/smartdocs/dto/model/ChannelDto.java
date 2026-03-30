package com.smartdocs.dto.model;

import java.util.ArrayList;
import java.util.List;

import com.smartdocs.model.helper.ChannelFieldConfig;
import com.smartdocs.model.helper.ChannelFtpConfig;
import com.smartdocs.model.helper.ChannelImapConfig;
import com.smartdocs.model.helper.ChannelNotificationConfig;
import com.smartdocs.model.helper.ChannelOauthConfig;
import com.smartdocs.model.helper.ChannelRestAPIConfig;
import com.smartdocs.model.helper.DocIdConfigField;

import lombok.Data;

@Data
public class ChannelDto {
	
	private String usernameId;
	private String type;
	private String channels;

	private boolean enabled;	
	private String mode;
	private String ocrProject;
	private int maxFileSize;
	private List<String> supportedFileTypes;	
	private List<String> blockedEmails;
	private String poInvoiceType;
	private String npoInvoiceType;	
	private String processorType;
	private String dataObject;	
	private String authType;	
	private ChannelImapConfig channelImapConfig;
	private ChannelOauthConfig channelOAuthConfig;
	private ChannelFtpConfig channelFtpConfig;
	private List<ChannelFieldConfig> fieldsConfig;   
	private String metadataFilePath;
	private String originalFilePath;
	private String ocrinFilePath;
	private long pageSplitCount;
	private String defaultType;
	private String logicalSystem;
	private ChannelNotificationConfig channelNotificationConfig;
	private String docRangeType;
	private boolean storeEmlFile;
	private boolean noAttachment;
	private String s1SyncPath;
	private boolean singleAttachment;
	private boolean firstAttachment;
	private ChannelRestAPIConfig channelRestAPIConfig;
	private String metaDataMapping;
	private String sapSystem;
	private List<DocIdConfigField> docIdFieldConfig;
	private String outputType;
	private boolean metadata;
	private boolean noMetadata;
	private String tagName;
	private String exportType;
	private String channelType;
	private String timeZone;
	private List<String> toAddresses = new ArrayList<>();

}

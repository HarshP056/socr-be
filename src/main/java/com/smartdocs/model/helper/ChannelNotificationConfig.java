package com.smartdocs.model.helper;

import lombok.Data;

@Data
public class ChannelNotificationConfig {

	private boolean enabled;
	private boolean issuccess;
	private String successTemplate;
	private boolean isNoAttachment;
	private String noAttachmentTemplate;
	private boolean isfileSizeExceeded;
	private String fileSizeExceededTemplate;
	private boolean isNonSupportedAttachment;
	private String nonSupportedAttachmentTemplate;
}

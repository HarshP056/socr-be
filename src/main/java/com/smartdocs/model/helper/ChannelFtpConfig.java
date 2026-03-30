package com.smartdocs.model.helper;

import lombok.Data;

@Data
public class ChannelFtpConfig {

	private String username;
	private String password;
	private String host;
	private int port;
	private String invoiceInputFolder;
	private String invoiceSupportingDocFolder;
	private String invoiceMetadataFolder;
	private String invoiceOutputFolder;
	private String invoiceSupportingDocOutputFolder;
	private String invoiceMetadataOutputFolder;
	private String dataFolder;
}

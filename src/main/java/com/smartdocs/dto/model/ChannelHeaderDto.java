package com.smartdocs.dto.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class ChannelHeaderDto {
	
	private String title;
	private String type;
	private String channels;
	private String usernameId;
	private boolean enabled;
	private String ocrProfileId;
	private String ocrFieldMapping;
	private boolean npoLines;
	private String poInvoiceType;
	private String npoInvoiceType;
	private String dataObject;
	private String authType;
	private int maxFileSize;

}

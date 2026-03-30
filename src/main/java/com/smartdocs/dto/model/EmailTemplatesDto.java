package com.smartdocs.dto.model;

import java.util.List;

import lombok.Data;

@Data
public class EmailTemplatesDto {
	
	private String title;
	private String type;
	private String body;
	private boolean enabled;	
	private Long licensePages;
	private List<String> emails;
}

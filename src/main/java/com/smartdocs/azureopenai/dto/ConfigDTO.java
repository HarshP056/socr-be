package com.smartdocs.azureopenai.dto;

import lombok.Data;

@Data
public class ConfigDTO {

	private String name; 
	private String apiKey; 
	private String endpoint; 
	private String apiVersion; 
}
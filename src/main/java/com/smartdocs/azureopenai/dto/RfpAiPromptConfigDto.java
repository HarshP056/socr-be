package com.smartdocs.azureopenai.dto;

import java.util.List;

import lombok.Data;

@Data
public class RfpAiPromptConfigDto {

	private String name;
	List<String> metaPrompt;
	List<String> contextDetails;
	List<String> responseFormatDetails;
	List<String> userPrompt;
	private double temperature;
	private int maxTokens;
	private String responseFormat;
	private String role;
}

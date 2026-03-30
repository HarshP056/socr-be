package com.smartdocs.socr.dto;

import java.util.List;

import lombok.Data;

@Data
public class LlmRuleRequestDto {
	private String id;
	private String projectId;
	private String vendorId;
	private List<String> userPrompts;
	private String ruleName;
	private String vendorName;
	private boolean lineEnabled;

}
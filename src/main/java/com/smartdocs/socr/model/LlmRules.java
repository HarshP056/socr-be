package com.smartdocs.socr.model;

import java.util.List;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Document(collection = "llmRules")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class LlmRules {


	@Id
	private String id;
	private String projectId;
	private String vendorId;
	private List<String> userPrompt;
	private String ruleName;
	private String ruleType;
	private boolean isVendorSpecific;
	private String vendorName;
	private boolean lineEnabled;

}
package com.smartdocs.azureopenai.model;

import java.util.List;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import com.smartdocs.azureopenai.dto.RfpAiPromptConfigDto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@Document
@AllArgsConstructor
@NoArgsConstructor
public class RfpAiPromptConfig {
	
	@Id
	private String id;
	private String name;
	List<String> metaPrompt;
	List<String> contextDetails;
	List<String> responseFormatDetails;
	List<String> userPrompt;
	private double temperature;
	private int maxTokens;
	private String responseFormat;
	private String role;
	
	public RfpAiPromptConfig(RfpAiPromptConfigDto configDto) {
		this.name = configDto.getName();
		this.metaPrompt = configDto.getMetaPrompt();
		this.contextDetails = configDto.getContextDetails();
		this.responseFormatDetails = configDto.getResponseFormatDetails();
		this.userPrompt = configDto.getUserPrompt();
		this.temperature = configDto.getTemperature();
		this.maxTokens = configDto.getMaxTokens();
		this.responseFormat = configDto.getResponseFormat();
		this.role = configDto.getRole();
	}

}

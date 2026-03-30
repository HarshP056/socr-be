package com.smartdocs.azureopenai.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import com.smartdocs.azureopenai.dto.ConfigDTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Document
@AllArgsConstructor
@NoArgsConstructor
public class AzureConfig {
	
	@Id
    private String id;
    private String name;        // Deployment name (e.g., gpt-4o-mini)
    private String apiKey;      // API Key for authentication
    private String endpoint;    // Base URL for the OpenAI service
    private String apiVersion;  // API version (e.g., 2024-08-01-preview)
    
    public AzureConfig(ConfigDTO configDTO) {
  		this.name = configDTO.getName();
  		this.apiKey = configDTO.getApiKey();
  		this.endpoint = configDTO.getEndpoint();
  		this.apiVersion = configDTO.getApiVersion();
  	}
}
package com.smartdocs.azureopenai.dto;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
public class CompletionRequestDTO {
	
	private List<Message> messages;
	private double temperature;
	private ResponseFormat response_format;

	@Data
	@AllArgsConstructor
	@NoArgsConstructor
	public static class Message {
		private String role;
		private String content;
	}

	@Data
	@AllArgsConstructor
	@NoArgsConstructor
	public static class ResponseFormat {
		private String type; // e.g., "json_object"
	}
}

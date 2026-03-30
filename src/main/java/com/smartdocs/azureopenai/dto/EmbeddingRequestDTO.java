package com.smartdocs.azureopenai.dto;

import java.util.List;

import lombok.Data;

@Data
public class EmbeddingRequestDTO {
	private List<String> input;
}
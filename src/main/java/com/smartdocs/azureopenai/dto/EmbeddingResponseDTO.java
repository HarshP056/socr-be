package com.smartdocs.azureopenai.dto;

import java.util.List;

import lombok.Data;

@Data
public class EmbeddingResponseDTO {
	
    private String object;
    private List<EmbeddingData> data;
    private String model;
    private Usage usage;

    @Data
    public static class EmbeddingData {
        private String object;
        private int index;
        private List<Double> embedding;
    }

    @Data
    public static class Usage {
        private int prompt_tokens;
        private int total_tokens;
    }
}
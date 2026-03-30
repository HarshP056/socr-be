package com.smartdocs.azureopenai.service;

import java.util.Arrays;

import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.smartdocs.azureopenai.dto.CompletionRequestDTO;
import com.smartdocs.azureopenai.dto.CompletionResponseDTO;
import com.smartdocs.azureopenai.dto.EmbeddingRequestDTO;
import com.smartdocs.azureopenai.dto.EmbeddingResponseDTO;
import com.smartdocs.azureopenai.model.AzureConfig;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AzureOpenAiService {

	private final AzureConfigService configService;

	private final RestTemplate restTemplate;

	public CompletionResponseDTO generateCompletion(String configName, CompletionRequestDTO completionRequestDTO)
			throws Exception {
		AzureConfig config = configService.getConfigByName(configName)
				.orElseThrow(() -> new Exception("Config not found with name: " + configName));

		String url = String.format("%s/openai/deployments/%s/chat/completions?api-version=%s", config.getEndpoint(),
				config.getName(), config.getApiVersion());

		HttpHeaders headers = new HttpHeaders();
		headers.setContentType(MediaType.APPLICATION_JSON);
		headers.set("api-key", config.getApiKey());

		HttpEntity<CompletionRequestDTO> requestEntity = new HttpEntity<>(completionRequestDTO, headers);

		ResponseEntity<CompletionResponseDTO> response = restTemplate.exchange(url, HttpMethod.POST, requestEntity,
				CompletionResponseDTO.class);

		if (response.getStatusCode() == HttpStatus.OK) {
			return response.getBody();
		} else {
			throw new RuntimeException("Failed to generate completion: " + response.getStatusCode());
		}
	}

	public EmbeddingResponseDTO generateEmbedding(String configName, String input) throws Exception {
		AzureConfig config = configService.getConfigByName(configName)
				.orElseThrow(() -> new Exception("Config not found with name: " + configName));

		String url = String.format("%s/openai/deployments/%s/embeddings?api-version=%s", config.getEndpoint(),
				config.getName(), config.getApiVersion());

		EmbeddingRequestDTO requestDTO = new EmbeddingRequestDTO();
		requestDTO.setInput(Arrays.asList(input));

		HttpHeaders headers = new HttpHeaders();
		headers.setContentType(MediaType.APPLICATION_JSON);
		headers.set("api-key", config.getApiKey());

		HttpEntity<EmbeddingRequestDTO> requestEntity = new HttpEntity<>(requestDTO, headers);

		ResponseEntity<EmbeddingResponseDTO> response = restTemplate.exchange(url, HttpMethod.POST, requestEntity,
				EmbeddingResponseDTO.class);

		if (response.getStatusCode() == HttpStatus.OK) {
			return response.getBody();
		} else {
			throw new RuntimeException("Failed to generate embedding: " + response.getStatusCode());
		}
	}
}

package com.smartdocs.azureopenai.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.smartdocs.azureopenai.dto.EmbeddingInputDTO;
import com.smartdocs.azureopenai.dto.EmbeddingResponseDTO;
import com.smartdocs.azureopenai.service.AzureOpenAiService;

import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/openai")
@CrossOrigin(origins = "*", maxAge = 3600)
@RequiredArgsConstructor
public class AzureOpenAiController {

	private final AzureOpenAiService openAIsService;

	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN') or hasRole('COMPANY_USER')")
	@PostMapping("/embeddings")
	public ResponseEntity<EmbeddingResponseDTO> generateEmbedding(@RequestParam String configName,
			@RequestBody EmbeddingInputDTO inputDTO) throws Exception {
		EmbeddingResponseDTO response = openAIsService.generateEmbedding(configName, inputDTO.getInput());
		return ResponseEntity.ok(response);
	}

}

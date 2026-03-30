package com.smartdocs.azureopenai.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.smartdocs.azureopenai.dto.RfpAiPromptConfigDto;
import com.smartdocs.azureopenai.model.RfpAiPromptConfig;
import com.smartdocs.azureopenai.repository.RfpAiPromptConfigRepository;
import com.smartdocs.dto.response.JsonResponse;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class RfpAiPromptConfigService {

	private final RfpAiPromptConfigRepository configRepository;

	public JsonResponse createConfig(RfpAiPromptConfigDto configDto) {
		if (configDto != null) {
			RfpAiPromptConfig config = new RfpAiPromptConfig(configDto);
			config.setId(configDto.getName());
			configRepository.save(config);return new JsonResponse(JsonResponse.RESULT_SUCCESS, "RFP AI Prompt Config created successfully",
					JsonResponse.STATUS_200);
		}
		return new JsonResponse(JsonResponse.RESULT_FAILED, "The provided data is null.", JsonResponse.STATUS_400);
	}

	public JsonResponse updateConfig(String id, RfpAiPromptConfigDto configDto) throws Exception {
		if(configDto != null) {
			RfpAiPromptConfig existingConfig = configRepository.findById(id).orElseThrow(() -> new Exception("Config not found with id: " + id));
			existingConfig.setName(configDto.getName());
			existingConfig.setMetaPrompt(configDto.getMetaPrompt());
			existingConfig.setContextDetails(configDto.getContextDetails());
			existingConfig.setResponseFormatDetails(configDto.getResponseFormatDetails());
			existingConfig.setUserPrompt(configDto.getUserPrompt());
			existingConfig.setTemperature(configDto.getTemperature());
			existingConfig.setMaxTokens(configDto.getMaxTokens());
			configRepository.save(existingConfig);
			return new JsonResponse(JsonResponse.RESULT_SUCCESS, "RFP AI Prompt Config updated successfully",
					JsonResponse.STATUS_200);
		}
		return new JsonResponse(JsonResponse.RESULT_FAILED, "The provided data is null.", JsonResponse.STATUS_400);
	}
	
	public JsonResponse getConfigById(String id) {
		Optional<RfpAiPromptConfig> existRfpAIConfig = configRepository.findById(id);
		if (existRfpAIConfig.isPresent()) {
			return new JsonResponse(existRfpAIConfig.get(), JsonResponse.RESULT_SUCCESS, "RFP AI Prompt Config found.",
					JsonResponse.STATUS_200);
		}
		return new JsonResponse(JsonResponse.RESULT_FAILED, "Azure Config not found.",
				JsonResponse.STATUS_400);
	}

	public List<RfpAiPromptConfig> getAllConfigs() {
		return configRepository.findAll();
	}


	public JsonResponse deleteConfig(String id){
		if(id != null) {
			configRepository.deleteById(id);
			return new JsonResponse(JsonResponse.RESULT_SUCCESS, "RFP AI Prompt Config deleted successfully",
					JsonResponse.STATUS_200);
		}
		return new JsonResponse(JsonResponse.RESULT_FAILED, "Azure Config not found.",
				JsonResponse.STATUS_400);
	
	}

}

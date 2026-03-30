package com.smartdocs.azureopenai.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.smartdocs.azureopenai.dto.ConfigDTO;
import com.smartdocs.azureopenai.model.AzureConfig;
import com.smartdocs.azureopenai.repository.AzureConfigRepository;
import com.smartdocs.dto.response.JsonResponse;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AzureConfigService {

	private final AzureConfigRepository configRepository;
	
	public JsonResponse createConfig(ConfigDTO configDTO) {
		if (configDTO != null) {
			AzureConfig azureConfig = new AzureConfig(configDTO);
			configRepository.save(azureConfig);
			return new JsonResponse(JsonResponse.RESULT_SUCCESS, "Azure Config created successfully",
					JsonResponse.STATUS_200);
		}
		return new JsonResponse(JsonResponse.RESULT_FAILED, "The provided data is null.", JsonResponse.STATUS_400);
	}
	
	public JsonResponse updateConfig(String id, ConfigDTO configDTO) throws Exception {
		if(configDTO != null) {
			AzureConfig config = configRepository.findById(id)
					.orElseThrow(() -> new Exception("Config not found for this id :: " + id));
			config.setName(configDTO.getName());
			config.setApiKey(configDTO.getApiKey());
			config.setEndpoint(configDTO.getEndpoint());
			config.setApiVersion(configDTO.getApiVersion());
			configRepository.save(config);
			return new JsonResponse(JsonResponse.RESULT_SUCCESS, "Azure Config updated successfully",
					JsonResponse.STATUS_200);
		}
		return new JsonResponse(JsonResponse.RESULT_FAILED, "The provided data is null.", JsonResponse.STATUS_400);
	}

	public JsonResponse getConfigById(String id) {
		Optional<AzureConfig> existAzureConfig = configRepository.findById(id);
		if (existAzureConfig.isPresent()) {
			return new JsonResponse(existAzureConfig.get(), JsonResponse.RESULT_SUCCESS, "Azure Config found.",
					JsonResponse.STATUS_200);
		}
		return new JsonResponse(JsonResponse.RESULT_FAILED, "Azure Config not found.",
				JsonResponse.STATUS_400);
	}

	public List<AzureConfig> getAllConfigs() {
		return configRepository.findAll();
	}

	public Optional<AzureConfig> getConfigByName(String name) {
		return configRepository.findByName(name);
	}

	public JsonResponse deleteConfig(String id) throws Exception {
		if(id != null) {
			configRepository.deleteById(id);
			return new JsonResponse(JsonResponse.RESULT_SUCCESS, "Azure AI Config deleted successfully",
					JsonResponse.STATUS_200);
		}
		return new JsonResponse(JsonResponse.RESULT_FAILED, "Azure Config not found.",
				JsonResponse.STATUS_400);
	}
}

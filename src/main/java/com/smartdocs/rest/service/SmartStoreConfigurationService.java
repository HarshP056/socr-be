package com.smartdocs.rest.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.smartdocs.dto.model.SmartStoreConfigurationDto;
import com.smartdocs.dto.response.JsonResponse;
import com.smartdocs.model.SmartStoreConfiguration;
import com.smartdocs.repository.SmartStoreConfigurationRepository;

@Service
public class SmartStoreConfigurationService {

	@Autowired
	private SmartStoreConfigurationRepository spConfigurationRepository;

	/**
	 * This method retrieves an {@link SmartStoreConfigurations} and encapsulates it
	 * within a {@link JsonResponse} object data variable
	 * 
	 * @return {@link JsonResponse}
	 */
	public JsonResponse getById(String systemId) {
		Optional<SmartStoreConfiguration> existSmartStoreConfig = spConfigurationRepository.findById(systemId);
		if (existSmartStoreConfig.isPresent()) {
			return new JsonResponse(existSmartStoreConfig.get(), JsonResponse.RESULT_SUCCESS, "Activity Found.",
					JsonResponse.STATUS_200);
		}
		return new JsonResponse(JsonResponse.RESULT_FAILED,
				String.format("The requested resource with ID %s was not found in the SmartStoreConfiguration.", 1000l),
				JsonResponse.STATUS_404);

	}

	/**
	 * First checks if an {@link SmartStoreConfiguration} is present and then updates it with the provided
	 * information.
	 * 
	 * @param dto as {@link SmartStoreConfigurationDto} carries {@link SmartStoreConfiguration} data to be processed for updating
	 * @return {@link JsonResponse}
	 * 
	 * @implNote This method always returns immediately, whether or not the update
	 *           activity.
	 */
	public JsonResponse updateSmartStoreConfig(String id, SmartStoreConfigurationDto dto) {
		if (dto != null) {
			SmartStoreConfiguration smartStoreConfiguration = new SmartStoreConfiguration(dto);
			smartStoreConfiguration.setId(id);
			spConfigurationRepository.save(smartStoreConfiguration);
			return new JsonResponse(JsonResponse.RESULT_SUCCESS, "SmartStoreConfiguration updated successfully",
					JsonResponse.STATUS_200);
		}
		return new JsonResponse(JsonResponse.RESULT_FAILED, "The provided data is null.", JsonResponse.STATUS_404);
	}

	public JsonResponse createSmartStoreConfig(String systemId, SmartStoreConfigurationDto dto) {
		if (dto != null) {
			SmartStoreConfiguration smartStoreConfiguration = new SmartStoreConfiguration(dto);
			smartStoreConfiguration.setId(systemId);
			spConfigurationRepository.save(smartStoreConfiguration);
			return new JsonResponse(JsonResponse.RESULT_SUCCESS, "SmartStoreConfiguration created successfully",
					JsonResponse.STATUS_200);
		}
		return new JsonResponse(JsonResponse.RESULT_FAILED, "The provided data is null.", JsonResponse.STATUS_404);
	}

	public JsonResponse deleteSmartStoreConfig(String systemId) {
		spConfigurationRepository.deleteById(systemId);
		return new JsonResponse(JsonResponse.RESULT_SUCCESS, "SmartStoreConfiguration deleted successfully",
				JsonResponse.STATUS_200);
	}

}

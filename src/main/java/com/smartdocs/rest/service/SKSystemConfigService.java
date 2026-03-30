package com.smartdocs.rest.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.smartdocs.dto.model.SKSystemConfigDto;
import com.smartdocs.dto.response.JsonResponse;
import com.smartdocs.model.SKSystemConfig;
import com.smartdocs.repository.SKSystemConfigRepository;

@Service
public class SKSystemConfigService {

	@Autowired
	private SKSystemConfigRepository skSystemConfigRepository;
	
	public JsonResponse createSKSystemConfig(SKSystemConfigDto skSystemConfigDto, String id) {	
		Optional<SKSystemConfig> skOptional = skSystemConfigRepository.findById(id);
		SKSystemConfig skSystemConfig = new SKSystemConfig(skSystemConfigDto);
		if (skOptional.isPresent()) {
			skSystemConfig.setId(id);
			skSystemConfigRepository.save(skSystemConfig);
			return new JsonResponse(skSystemConfig, JsonResponse.RESULT_SUCCESS, "SmartKey System config Successfully Updated",
					JsonResponse.STATUS_200);
		} else {
			skSystemConfig.setId(id);
			skSystemConfigRepository.save(skSystemConfig);
			return new JsonResponse(skSystemConfigDto, JsonResponse.RESULT_SUCCESS, "SmartKey System config Successfully Created",
					JsonResponse.STATUS_200);
		}
		
	}

	public List<SKSystemConfig> findAllSKSystemConfig() {
		return skSystemConfigRepository.findAll();
	}

	public SKSystemConfig findSKSystemConfigById(String id) {
		Optional<SKSystemConfig> skSystemConfig = skSystemConfigRepository.findById(id);
		return skSystemConfig.isPresent() ? skSystemConfig.get() : null;
	}

	public JsonResponse removeSKSystemConfig(String id) {
		skSystemConfigRepository.deleteById(id);
		return new JsonResponse(JsonResponse.RESULT_SUCCESS, "SmartKey System Config deleted successfully", JsonResponse.STATUS_200);
	}

}

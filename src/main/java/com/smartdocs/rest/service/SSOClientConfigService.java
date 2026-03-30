package com.smartdocs.rest.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.smartdocs.dto.model.SSOClientConfigDto;
import com.smartdocs.dto.response.JsonResponse;
import com.smartdocs.model.SSOClientConfig;
import com.smartdocs.repository.SSOClientConfigRepository;

@Service
public class SSOClientConfigService {
	
	@Autowired
	private SSOClientConfigRepository ssoClientConfigRepository;
	
	public JsonResponse createSSOClientConfig(SSOClientConfigDto ssoClientConfigDto) {
		if(ssoClientConfigDto != null) {
			SSOClientConfig ssoClientConfig = new SSOClientConfig(ssoClientConfigDto);
			ssoClientConfigRepository.save(ssoClientConfig);
			return new JsonResponse(JsonResponse.RESULT_SUCCESS, "SSO Client Config Successfully created", JsonResponse.STATUS_200);
		}
		return new JsonResponse(JsonResponse.RESULT_FAILED, "Data is null", JsonResponse.STATUS_400);
	}

	public List<SSOClientConfig> getAllSSOClientConfig() {
		return ssoClientConfigRepository.findAll();
	}

	public SSOClientConfig getSSOClientConfigById(String id) {
		Optional<SSOClientConfig> ssoClientConfig = ssoClientConfigRepository.findById(id);
		return ssoClientConfig.isPresent() ? ssoClientConfig.get() : null;
	}

	public JsonResponse removeSSOClientConfig(String id) {
		ssoClientConfigRepository.deleteById(id);
		return new JsonResponse(JsonResponse.RESULT_SUCCESS, "SSO Client Config deleted successfully", JsonResponse.STATUS_200);
	}

	public JsonResponse updateSSOClientConfig(String id, SSOClientConfigDto ssoClientConfigDto) {
		if(ssoClientConfigRepository.existsById(id) && ssoClientConfigDto != null) {
			SSOClientConfig ssoClientConfig = new SSOClientConfig(ssoClientConfigDto);
			ssoClientConfig.setId(id);
			ssoClientConfigRepository.save(ssoClientConfig);
			return new JsonResponse(JsonResponse.RESULT_SUCCESS, "SSO Client Config Successfully updated", JsonResponse.STATUS_200);
		}
		return new JsonResponse(JsonResponse.RESULT_FAILED, "Requested resosurce with %id not present", JsonResponse.STATUS_400);

	}

}

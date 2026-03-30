package com.smartdocs.rest.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.smartdocs.dto.model.LicenseConfigDto;
import com.smartdocs.dto.response.JsonResponse;
import com.smartdocs.model.LicenseConfig;
import com.smartdocs.repository.LicenseConfigRepository;

@Service
public class LicenseService {
		
	@Autowired
	private LicenseConfigRepository licenseConfigRepository;
	
	public JsonResponse createLicenseConfig(LicenseConfigDto dto) {
		if (dto != null) {
			LicenseConfig licenseConfig = new LicenseConfig(dto);
			licenseConfig.setId(LicenseConfig.LICENSE_ID);
			licenseConfig.setRemainingPages(dto.getTotalPages()-dto.getPagesConsumed());
			licenseConfigRepository.save(licenseConfig);
			return new JsonResponse(JsonResponse.RESULT_SUCCESS, "License Config created successfully",
					JsonResponse.STATUS_200);
		}
		return new JsonResponse(JsonResponse.RESULT_FAILED, "The provided data is null.", JsonResponse.STATUS_404);
	}

	public JsonResponse updateLicenseConfig(String id, LicenseConfigDto dto) {
		if (dto != null) {
			LicenseConfig licenseConfig = new LicenseConfig(dto);
			licenseConfig.setId(id);
			licenseConfig.setRemainingPages(dto.getTotalPages()-dto.getPagesConsumed());
			licenseConfigRepository.save(licenseConfig);
			return new JsonResponse(JsonResponse.RESULT_SUCCESS, "License Config updated successfully",
					JsonResponse.STATUS_200);
		}
		return new JsonResponse(JsonResponse.RESULT_FAILED, "The provided data is null.", JsonResponse.STATUS_404);
	}

	public JsonResponse getLicenseConfigById(String id) {
		Optional<LicenseConfig> existLicense = licenseConfigRepository.findById(id);
		if (existLicense.isPresent()) {
			return new JsonResponse(existLicense.get(), JsonResponse.RESULT_SUCCESS, "License Config found.",
					JsonResponse.STATUS_200);
		}
		return new JsonResponse(JsonResponse.RESULT_SUCCESS, "License Config not found.",
				JsonResponse.STATUS_200);
	}

	public JsonResponse deleteLicenseConfig(String id) {
		licenseConfigRepository.deleteById(id);
		return new JsonResponse(JsonResponse.RESULT_SUCCESS, "License Config deleted successfully",
				JsonResponse.STATUS_200);
	}

}

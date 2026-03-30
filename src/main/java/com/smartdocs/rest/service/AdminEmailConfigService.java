package com.smartdocs.rest.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.smartdocs.dto.AdminEmailConfigDto;
import com.smartdocs.dto.response.JsonResponse;
import com.smartdocs.mongo.AdminEmailConfig;
import com.smartdocs.repository.AdminEmailConfigRepository;

@Service
public class AdminEmailConfigService {
		
	@Autowired
	private AdminEmailConfigRepository adminEmailConfigRepository;
	
	public JsonResponse createAdminEmailConfig(AdminEmailConfigDto dto) {
		if (dto != null) {
			AdminEmailConfig adminEmailConfig = new AdminEmailConfig(dto);
			adminEmailConfig.setId(AdminEmailConfig.ADMIN_EMAIL);
			adminEmailConfigRepository.save(adminEmailConfig);
			return new JsonResponse(JsonResponse.RESULT_SUCCESS, "Admin Email Config created successfully",
					JsonResponse.STATUS_200);
		}
		return new JsonResponse(JsonResponse.RESULT_FAILED, "The provided data is null.", JsonResponse.STATUS_404);
	}

	public JsonResponse updateAdminEmailConfig(String id, AdminEmailConfigDto dto) {
		if (dto != null) {
			AdminEmailConfig adminEmailConfig = new AdminEmailConfig(dto);
			adminEmailConfig.setId(id);
			adminEmailConfigRepository.save(adminEmailConfig);
			return new JsonResponse(JsonResponse.RESULT_SUCCESS, "Admin Email Config updated successfully",
					JsonResponse.STATUS_200);
		}
		return new JsonResponse(JsonResponse.RESULT_FAILED, "The provided data is null.", JsonResponse.STATUS_404);
	}

	public JsonResponse getAdminEmailConfigById(String id) {
		Optional<AdminEmailConfig> adminOptional = adminEmailConfigRepository.findById(id);
		if (adminOptional.isPresent()) {
			return new JsonResponse(adminOptional.get(), JsonResponse.RESULT_SUCCESS, "Admin Email Config found.",
					JsonResponse.STATUS_200);
		}
		return new JsonResponse(JsonResponse.RESULT_SUCCESS, "Admin Email Config not found.",
				JsonResponse.STATUS_200);
	}

	public JsonResponse deleteAdminEmailConfig(String id) {
		adminEmailConfigRepository.deleteById(id);
		return new JsonResponse(JsonResponse.RESULT_SUCCESS, "Admin Email Config deleted successfully",
				JsonResponse.STATUS_200);
	}

}

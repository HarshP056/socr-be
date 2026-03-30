package com.smartdocs.socr.controllers;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.smartdocs.dto.response.JsonResponse;
import com.smartdocs.socr.model.helper.SystemSettings;
import com.smartdocs.socr.services.SystemSettingService;

import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;

@Tag(name = "system-settings")
@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("system-settings")
@RequiredArgsConstructor
public class SystemSettingController {

	private final SystemSettingService systemSettingService;

	@PutMapping("/{systemDefaultId}")
	public JsonResponse putMethodName(@PathVariable String systemDefaultId, @RequestBody Object entity) {
		try {
			systemSettingService.update(systemDefaultId, entity);
			return new JsonResponse(JsonResponse.RESULT_SUCCESS, "System setting updated successfully",
					JsonResponse.STATUS_200);
		} catch (JsonProcessingException e) {
			return new JsonResponse(JsonResponse.RESULT_FAILED, "Excetion while updating System setting.",
					JsonResponse.STATUS_500);
		}

	}
	
	@GetMapping("/{systemDefaultId}")
	public SystemSettings getMethodName(@PathVariable String systemDefaultId) {
		return systemSettingService.get(systemDefaultId);
	}

}

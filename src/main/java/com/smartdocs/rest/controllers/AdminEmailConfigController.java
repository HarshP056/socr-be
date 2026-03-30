package com.smartdocs.rest.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.smartdocs.dto.AdminEmailConfigDto;
import com.smartdocs.dto.response.JsonResponse;
import com.smartdocs.rest.service.AdminEmailConfigService;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Tag(name = "admin-email-config")
@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping(value = "/admin/emailConfig", produces = "application/json")
public class AdminEmailConfigController {
		
	@Autowired
	private AdminEmailConfigService adminEmailConfigService;
	
	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN')")
	@PostMapping(value = "/create")
	public JsonResponse createAdminEmailConfig(@RequestBody AdminEmailConfigDto dto) {
		log.info("Create AdminEmailConfig for corresponding Id:{}");
		return adminEmailConfigService.createAdminEmailConfig(dto);
	}
	
	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN')")
	@PutMapping(value = "/{id}")
	public JsonResponse updateAdminEmailConfig(@PathVariable("id") String id,@RequestBody AdminEmailConfigDto dto) {
		log.info("Update AdminEmailConfig for corresponding Id:{}", id);
		return adminEmailConfigService.updateAdminEmailConfig(id, dto);
	}
	
	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN')")
	@GetMapping(value = "/{id}",  produces = MediaType.APPLICATION_JSON_VALUE)
	public JsonResponse getAdminEmailConfigById(@PathVariable("id") String id) {
		log.info("Get AdminEmailConfig");
		return adminEmailConfigService.getAdminEmailConfigById(id);
	}
	
	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN')")
	@DeleteMapping(value = "/delete/{id}")
	public JsonResponse deleteAdminEmailConfig(@PathVariable("id") String id) {
		log.info("Delete AdminEmailConfig for corresponding Id:{}", id);
		return adminEmailConfigService.deleteAdminEmailConfig(id);
	}
}

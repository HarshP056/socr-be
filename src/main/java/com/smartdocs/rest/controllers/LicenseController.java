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

import com.smartdocs.dto.model.LicenseConfigDto;
import com.smartdocs.dto.response.JsonResponse;
import com.smartdocs.rest.service.LicenseService;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Tag(name = "license-config")
@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping(value = "/licenseConfig", produces = "application/json")
public class LicenseController {
		
	@Autowired
	private LicenseService licenseService;
	
	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN')")
	@PostMapping(value = "/create")
	public JsonResponse createLicenseConfig(@RequestBody LicenseConfigDto dto) {
		log.info("Create SmartStoreConfiguration for corresponding Id:{}");
		return licenseService.createLicenseConfig(dto);
	}
	
	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN')")
	@PutMapping(value = "/{id}")
	public JsonResponse updateLicenseConfig(@PathVariable("id") String id,@RequestBody LicenseConfigDto dto) {
		log.info("Update LicenseConfig for corresponding Id:{}", id);
		return licenseService.updateLicenseConfig(id, dto);
	}
	
	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN')")
	@GetMapping(value = "/{id}",  produces = MediaType.APPLICATION_JSON_VALUE)
	public JsonResponse getLicenseConfigById(@PathVariable("id") String id) {
		log.info("Get LicenseConfig");
		return licenseService.getLicenseConfigById(id);
	}
	
	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN')")
	@DeleteMapping(value = "/delete/{id}")
	public JsonResponse deleteLicenseConfig(@PathVariable("id") String id) {
		log.info("Delete SmartStoreConfiguration for corresponding Id:{}", id);
		return licenseService.deleteLicenseConfig(id);
	}
}

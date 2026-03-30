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

import com.smartdocs.dto.model.SmartStoreConfigurationDto;
import com.smartdocs.dto.response.JsonResponse;
import com.smartdocs.rest.service.SmartStoreConfigurationService;

import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Tag(name = "smart-store-configuration")
@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping(value = "/smart-store-configuration", produces = "application/json")
public class SmartStoreConfigurationController {
	
	
	@Autowired
	private SmartStoreConfigurationService smartStoreConfigurationService;
	
	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN') or hasRole('COMPANY_USER')")
	@GetMapping(value = "/{systemId}",  produces = MediaType.APPLICATION_JSON_VALUE)
	public JsonResponse get(@PathVariable("systemId") String systemId) {
		log.info("Get SmartStoreConfiguration");
		return smartStoreConfigurationService.getById(systemId);
	}
	
	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN')")
	@PutMapping(value = "/{systemId}")
	public JsonResponse update(@PathVariable("systemId") String systemId,@RequestBody SmartStoreConfigurationDto dto) {
		log.info("Update SmartStoreConfiguration for corresponding Id:{}", systemId);
		return smartStoreConfigurationService.updateSmartStoreConfig(systemId, dto);
	}
	
	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN')")
	@PostMapping(value = "/create/{systemId}")
	public JsonResponse createSmartStoreConfig(@PathVariable("systemId") String systemId,@RequestBody SmartStoreConfigurationDto dto) {
		log.info("Create SmartStoreConfiguration for corresponding Id:{}", systemId);
		return smartStoreConfigurationService.createSmartStoreConfig(systemId, dto);
	}
	
	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN')")
	@DeleteMapping(value = "/delete/{systemId}")
	public JsonResponse deleteSmartStoreConfig(@PathVariable("systemId") String systemId) {
		log.info("Delete SmartStoreConfiguration for corresponding Id:{}", systemId);
		return smartStoreConfigurationService.deleteSmartStoreConfig(systemId);
	}

}

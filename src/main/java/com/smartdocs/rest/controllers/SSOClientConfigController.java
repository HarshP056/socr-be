package com.smartdocs.rest.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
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

import com.smartdocs.dto.model.SSOClientConfigDto;
import com.smartdocs.dto.response.JsonResponse;
import com.smartdocs.model.SSOClientConfig;
import com.smartdocs.rest.service.SSOClientConfigService;

import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@Tag(name = "sso-client-config")
@CrossOrigin(origins = "*")
@RequestMapping("/ssoClientConfig")
public class SSOClientConfigController {

	@Autowired
	private SSOClientConfigService ssoClientConfigService;
	
	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN')")
	@PostMapping(value = "/save")
	public JsonResponse createSSOClientConfig(@RequestBody SSOClientConfigDto ssoClientConfigDto) {
		return ssoClientConfigService.createSSOClientConfig(ssoClientConfigDto);
	}
	
	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN') or hasRole('COMPANY_USER')")
	@GetMapping(value = "/findAll")
	public List<SSOClientConfig> getAllSSOClientConfig(){
		return ssoClientConfigService.getAllSSOClientConfig();
	}
	
	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN') or hasRole('COMPANY_USER')")
	@GetMapping(value = "/{id}")
	public SSOClientConfig getSSOClientConfigById(@PathVariable(value = "id") String id) {
		return ssoClientConfigService.getSSOClientConfigById(id);
	}
	
	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN')")
	@DeleteMapping(value = "/{id}")
	public JsonResponse removeSSOClientConfig(@PathVariable(value = "id") String id) {
		return ssoClientConfigService.removeSSOClientConfig(id);
	}
	
	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN')")
	@PutMapping(value = "/{id}")
	public JsonResponse updateSSOClientConfig(@PathVariable(value = "id") String id,@RequestBody SSOClientConfigDto ssoClientConfigDto) {
		return ssoClientConfigService.updateSSOClientConfig(id, ssoClientConfigDto);
	}
	
}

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

import com.smartdocs.dto.model.OAuthClientConfigDetailDto;
import com.smartdocs.dto.model.OAuthClientConfigDto;
import com.smartdocs.dto.response.JsonResponse;
import com.smartdocs.rest.service.OAuthClientConfigService;

import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Tag(name = "oauth-client-config")
@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping(value = "/oauth-client-config", produces = "application/json")
public class OAuthClientConfigController {

	@Autowired
	private OAuthClientConfigService othAuthClientConfigService;

	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN')")
	@PostMapping
	public JsonResponse create(@RequestBody OAuthClientConfigDto dto) {
		log.info("OAuthClientConfig is created");
		return othAuthClientConfigService.createOAuthClientConfig(dto);
	}

	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN') or hasRole('COMPANY_USER')")
	@GetMapping("/getAll")
	public JsonResponse getAll() {
		log.info("Get All OAuthClientConfig");
		return othAuthClientConfigService.getAllOAuthClientConfig();
	}

	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN')")
	@PutMapping("/{id}")
	public JsonResponse update(@PathVariable String id, @RequestBody OAuthClientConfigDto dto) {
		log.info("update OAuthClientConfig for corresponding id:{}", id);
		return othAuthClientConfigService.updateOAuthClientConfig(id, dto);
	}

	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN')")
	@DeleteMapping("/{id}")
	public JsonResponse delete(@PathVariable String id) {
		log.info("delete OAuthClientConfig for corresponding id:{}", id);
		return othAuthClientConfigService.deleteOAuthClientConfig(id);
	}

	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN') or hasRole('COMPANY_USER')")
	@GetMapping("/{id}")
	public JsonResponse getById(@PathVariable String id) {
		log.info("Get OAuthClientConfig for corresponding Id:{}", id);
		return othAuthClientConfigService.getById(id);
	}

	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN') or hasRole('COMPANY_USER')")
	@GetMapping("/getdetail")
	public List<OAuthClientConfigDetailDto> getById() {
		return othAuthClientConfigService.get();
	}

}

package com.smartdocs.rest.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.smartdocs.dto.model.SKSystemConfigDto;
import com.smartdocs.dto.response.JsonResponse;
import com.smartdocs.model.SKSystemConfig;
import com.smartdocs.rest.service.SKSystemConfigService;

import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(name = "sk-system-config")
@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/sk/systemConfig")
public class SKSystemConfigController {

	@Autowired
	private SKSystemConfigService skSystemConfigService;
	
	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN')")
	@PutMapping(value = "/save/{id}")
	public JsonResponse createSKSystemConfig(@RequestBody SKSystemConfigDto skSystemConfigDto,@PathVariable("id") String id) {
		return skSystemConfigService.createSKSystemConfig(skSystemConfigDto, id);
	}

	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN') or hasRole('COMPANY_USER')")
	@GetMapping(value = "/findAll")
	public List<SKSystemConfig> findAllSKSystemConfig(){
		return skSystemConfigService.findAllSKSystemConfig();
	}
	
	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN') or hasRole('COMPANY_USER')")
	@GetMapping(value = "/{id}")
	public SKSystemConfig findSKSystemConfigById(@PathVariable(value = "id") String id) {
		return skSystemConfigService.findSKSystemConfigById(id);
	}
	
	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN')")
	@DeleteMapping(value = "/{id}")
	public JsonResponse removeSKSystemConfig(@PathVariable(value = "id") String id) {
		return skSystemConfigService.removeSKSystemConfig(id);
	}
	
}

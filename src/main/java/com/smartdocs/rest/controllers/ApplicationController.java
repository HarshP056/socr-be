package com.smartdocs.rest.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.smartdocs.dto.model.ApplicationDto;
import com.smartdocs.dto.response.JsonResponse;
import com.smartdocs.model.Application;
import com.smartdocs.rest.service.ApplicationService;

import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Tag(name = "application")
@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping(value = "/application", produces = "application/json")
public class ApplicationController {

	@Autowired
	private ApplicationService applicationService;
	
	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN')")
	@PostMapping
	public JsonResponse create(@RequestBody ApplicationDto dto) {
		log.info("Application is created");
		return applicationService.createApplication(dto);
	}
	
	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN')")
	@PutMapping("/{id}")
	public JsonResponse update(@PathVariable String id,@RequestBody ApplicationDto dto) {
		log.info("Application is updated");
		return applicationService.updateApplication(dto,id);
	}

	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN') or hasRole('COMPANY_USER')")
	@GetMapping("/page")
	public Page<Application> getAll(@RequestParam(name = "order") String orderBy,
			@RequestParam(name = "page") int pageIndex, @RequestParam(name = "limit") int pageSize) {
		log.info("gets all Applications");
		return applicationService.getAllApplicationCredentialPages(orderBy, pageIndex - 1, pageSize);
	}

	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN') or hasRole('COMPANY_USER')")
	@GetMapping("/{id}")
	public JsonResponse get(@PathVariable String id) {
		log.info("get Application for corresponding Id:{}", id);
		return applicationService.getApplicationCredentialByID(id);
	}

	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN')")
	@DeleteMapping("/{id}")
	public JsonResponse delete(@PathVariable String id) {
		log.info("delete activity for corresponding id:{}", id);
		return applicationService.deleteApplicationCredential(id);
	}

}

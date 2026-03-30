package com.smartdocs.rest.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.smartdocs.log.model.ApplicationLog;
import com.smartdocs.rest.service.ApplicationLogService;

import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(name = "application-log")
@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping(value = "/application-log", produces = "application/json")
public class ApplicationLogController {

	@Autowired
	private ApplicationLogService applicationLogService;

	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN') or hasRole('COMPANY_USER')")
	@GetMapping("/page")
	public Page<ApplicationLog> findAll(@RequestParam String orderBy, 
			@RequestParam int page, @RequestParam int size) {
		return applicationLogService.findAll(orderBy, page - 1, size);
	}
	
}

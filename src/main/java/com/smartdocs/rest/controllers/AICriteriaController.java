package com.smartdocs.rest.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.smartdocs.dto.model.AICriteriaDto;
import com.smartdocs.dto.response.JsonResponse;
import com.smartdocs.rest.service.AICriteriaService;

import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(name = "ai-crteria")
@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/aiCriteria")
public class AICriteriaController {

	@Autowired
	private AICriteriaService aiCriteriaService;


	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN') or hasRole('COMPANY_USER')")
	@GetMapping("/{id}")
	public JsonResponse getAICriteria(@PathVariable("id") String id) {
		return aiCriteriaService.getAICriteria(id);

	}
	

	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN')")
	@PutMapping("/{id}")
	public JsonResponse saveOrUpdateAICriteria(@RequestBody AICriteriaDto aiCriteriaDto,@PathVariable("id") String id) {
		return aiCriteriaService.saveOrUpdateAICriteria(aiCriteriaDto, id);
	}

}

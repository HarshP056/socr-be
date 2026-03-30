package com.smartdocs.rest.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.smartdocs.dto.WorkflowConditionsDto;
import com.smartdocs.dto.response.JsonResponse;
import com.smartdocs.model.WorkflowConditions;
import com.smartdocs.rest.service.WfConditionsService;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Tag(name = "wf-conditions")
@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping(value = "/wfConditions", produces = "application/json")
public class WfConditionsController {
		
	@Autowired
	private WfConditionsService workflowConfigService;
	
	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN')")
	@PostMapping(value = "/create")
	public JsonResponse createWFConditions(@RequestBody WorkflowConditionsDto dto) {
		log.info("Create WF Conditons for corresponding Id:{}");
		return workflowConfigService.createWFConditions(dto);
	}
	
	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN')")
	@PutMapping(value = "/{id}")
	public JsonResponse updateWFConditions(@PathVariable("id") String id,@RequestBody WorkflowConditionsDto dto) {
		log.info("Update WF Conditons for corresponding Id:{}", id);
		return workflowConfigService.updateWFConditions(id, dto);
	}
	
	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN') or hasRole('COMPANY_USER')")
	@GetMapping(value = "/{id}",  produces = MediaType.APPLICATION_JSON_VALUE)
	public JsonResponse getWFConditionsById(@PathVariable("id") String id) {
		log.info("Get WF Conditons");
		return workflowConfigService.getWFConditionsById(id);
	}
	
	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN') or hasRole('COMPANY_USER')")
	@GetMapping(value = "/findAll")
	public List<WorkflowConditions> getAllWFConditions(){
		return workflowConfigService.getAllWFConditions();
	}
	
	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN') or hasRole('COMPANY_USER')")
	@GetMapping(value = "/page")
	public Page<WorkflowConditions> getWFConditionsPages(@RequestParam(value = "name", required = false) String name,
			@RequestParam("page") int page,
			@RequestParam("limit") int size,
			@RequestParam("order") String orderBy){
		return workflowConfigService.getWFConditionsPages(name, orderBy,page-1,size);
	}
	
	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN')")
	@DeleteMapping(value = "/delete/{id}")
	public JsonResponse deleteWFConditions(@PathVariable("id") String id) {
		log.info("Delete WF Conditons for corresponding Id:{}", id);
		return workflowConfigService.deleteWFConditions(id);
	}
}

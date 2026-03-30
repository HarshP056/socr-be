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

import com.smartdocs.dto.model.WorkflowConfigDto;
import com.smartdocs.dto.response.JsonResponse;
import com.smartdocs.model.WorkflowConfig;
import com.smartdocs.rest.service.WorkflowConfigService;

import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Tag(name = "workflow")
@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping(value = "/wf", produces = "application/json")
public class WorkflowConfigController {
		
	@Autowired
	private WorkflowConfigService workflowConfigService;
	
	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN')")
	@PostMapping(value = "/create")
	public JsonResponse createWFConfig(@RequestBody WorkflowConfigDto dto) {
		log.info("Create WF for corresponding Id:{}");
		return workflowConfigService.createWFConfig(dto);
	}
	
	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN')")
	@PutMapping(value = "/{id}")
	public JsonResponse updateWFConfig(@PathVariable("id") String id,@RequestBody WorkflowConfigDto dto) {
		log.info("Update WF for corresponding Id:{}", id);
		return workflowConfigService.updateWFConfig(id, dto);
	}
	
	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN') or hasRole('COMPANY_USER')")
	@GetMapping(value = "/{id}",  produces = MediaType.APPLICATION_JSON_VALUE)
	public JsonResponse getWFConfigById(@PathVariable("id") String id) {
		log.info("Get WF");
		return workflowConfigService.getWFConfigById(id);
	}
	
	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN') or hasRole('COMPANY_USER')")
	@GetMapping(value = "/findAll")
	public List<WorkflowConfig> getAllWF(){
		return workflowConfigService.getAllWF();
	}
	
	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN') or hasRole('COMPANY_USER')")
	@GetMapping(value = "/page/{classifierId}")
	public Page<WorkflowConfig> getWFPages(@PathVariable("classifierId") String classifierId,
			@RequestParam(value = "name", required = false) String name,
			@RequestParam("page") int page,
			@RequestParam("limit") int size,
			@RequestParam("order") String orderBy){
		return workflowConfigService.getWFPages(classifierId, name, orderBy,page-1,size);
	}
	
	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN')")
	@DeleteMapping(value = "/delete/{id}")
	public JsonResponse deleteWFConfig(@PathVariable("id") String id) {
		log.info("Delete WF for corresponding Id:{}", id);
		return workflowConfigService.deleteWFConfig(id);
	}
}

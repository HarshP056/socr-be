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

import com.smartdocs.dto.model.EmailClassificationsDto;
import com.smartdocs.dto.response.JsonResponse;
import com.smartdocs.model.EmailClassifications;
import com.smartdocs.rest.service.EmailClassificationConfigService;

import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Tag(name = "email-classification")
@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping(value = "/email/classification", produces = "application/json")
public class EmailClassificationConfigController {
		
	@Autowired
	private EmailClassificationConfigService emailClassificationConfigService;
	
	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN')")
	@PostMapping(value = "/create")
	public JsonResponse createEmailClassificationConfig(@RequestBody EmailClassificationsDto dto) {
		log.info("Create EmailClassificationConfig for corresponding Id:{}");
		return emailClassificationConfigService.createEmailClassificationConfig(dto);
	}
	
	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN')")
	@PutMapping(value = "/{id}")
	public JsonResponse updateEmailClassificationConfig(@PathVariable("id") String id,@RequestBody EmailClassificationsDto dto) {
		log.info("Update EmailClassificationConfig for corresponding Id:{}", id);
		return emailClassificationConfigService.updateEmailClassificationConfig(id, dto);
	}
	
	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN') or hasRole('COMPANY_USER')")
	@GetMapping(value = "/{id}",  produces = MediaType.APPLICATION_JSON_VALUE)
	public JsonResponse getEmailClassificationConfigById(@PathVariable("id") String id) {
		log.info("Get EmailClassificationConfig");
		return emailClassificationConfigService.getEmailClassificationConfigById(id);
	}
	
	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN') or hasRole('COMPANY_USER')")
	@GetMapping(value = "/findAll")
	public List<EmailClassifications> getAllEmailClassfications(){
		return emailClassificationConfigService.getAllEmailClassfications();
	}
	
	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN') or hasRole('COMPANY_USER')")
	@GetMapping(value = "/page")
	public Page<EmailClassifications> getEmailClassificationPages(@RequestParam(value = "query", required = false) String query,
			@RequestParam("page") int page,
			@RequestParam("limit") int size,
			@RequestParam("order") String orderBy){
		return emailClassificationConfigService.getEmailClassificationPages(query, orderBy,page-1,size);
	}
	
	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN')")
	@DeleteMapping(value = "/delete/{id}")
	public JsonResponse deleteEmailClassificationConfig(@PathVariable("id") String id) {
		log.info("Delete EmailClassificationConfig for corresponding Id:{}", id);
		return emailClassificationConfigService.deleteEmailClassificationConfig(id);
	}
}

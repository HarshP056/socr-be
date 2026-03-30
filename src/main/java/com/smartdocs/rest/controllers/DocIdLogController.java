package com.smartdocs.rest.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.smartdocs.dto.response.JsonResponse;
import com.smartdocs.log.model.DocIdLog;
import com.smartdocs.rest.service.DocIdLogService;

import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@Tag(name = "doc-id-log")
@CrossOrigin(origins = "*")
@RequestMapping(value = "/docIdLog")
public class DocIdLogController {

	@Autowired
	private DocIdLogService docIdLogService;
	
	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN') or hasRole('COMPANY_USER')")
	@GetMapping("/page")
	public Page<DocIdLog> findAll(@RequestParam(name = "docId", required = false) String docId,
			@RequestParam(name = "region", required = false) String region,
			@RequestParam(name = "status", required = false) String status,
			@RequestParam String orderBy, 
			@RequestParam int page, @RequestParam int size) {
		return docIdLogService.findAll(docId, region, status, orderBy, page - 1, size);
	}
	
	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN')")
	@DeleteMapping("/deleteAll")
	public JsonResponse deleteAll() {
		return docIdLogService.deleteAll();
	}
	
}

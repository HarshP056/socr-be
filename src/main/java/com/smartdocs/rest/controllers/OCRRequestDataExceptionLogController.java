package com.smartdocs.rest.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.smartdocs.socr.model.OCRRequestDataExceptionLog;
import com.smartdocs.socr.services.OCRRequestDataExceptionLogService;

import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;

@Tag(name = "ocrRequestDataExceptionLog")
@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping(value = "/ocrRequestDataExceptionLog")
@RequiredArgsConstructor
public class OCRRequestDataExceptionLogController {
	
	@Autowired
	private OCRRequestDataExceptionLogService ocrRequestDataExceptionLogService;
	
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN') or hasRole('COMPANY_USER')")
	@GetMapping(value = "/{requestId}")
	public OCRRequestDataExceptionLog getByRequestId(@PathVariable("requestId") String requestId) {
		return ocrRequestDataExceptionLogService.getByRequestId(requestId);
	}

}

package com.smartdocs.socr.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.smartdocs.dto.response.JsonResponse;
import com.smartdocs.socr.dto.OCRRequestJobDetailsDto;
import com.smartdocs.socr.model.OCRReqExecutionLog;
import com.smartdocs.socr.model.OCRRequestJobDetails;
import com.smartdocs.socr.services.OCRReqJobDetailsService;

import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(name = "Cron Job Controller")
@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/cronJob")
public class OCRReqJobDetailsController {

	@Autowired
	private OCRReqJobDetailsService ocrReqJobDetailsService;

	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN') or hasRole('COMPANY_USER')")
	@GetMapping(value = "/page")
	public Page<OCRRequestJobDetails> getPage(@RequestParam(name = "order") String orderBy,
			@RequestParam(name = "page") int page, @RequestParam(name = "limit") int size) {
		return ocrReqJobDetailsService.getPage(orderBy, page - 1, size);
	}

	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN') or hasRole('COMPANY_USER')")
	@GetMapping(value = "/executeLog/page")
	public Page<OCRReqExecutionLog> getJobExecutionLogs(@RequestParam(name = "txId", required = false) String txId,
			@RequestParam(name = "projectId", required = false) String projectId,
			@RequestParam(name = "requestId", required = false) String requestId,
			@RequestParam(name = "jobId", required = false) String jobId, @RequestParam(name = "order") String orderBy,
			@RequestParam(name = "page") int page, @RequestParam(name = "limit") int size) {
		return ocrReqJobDetailsService.getJobExecutionLogs(orderBy, page - 1, size, requestId, txId, projectId, jobId);

	}
	
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN') or hasRole('COMPANY_USER')")
	@GetMapping("/runJob/{id}")
	public JsonResponse runJob(@PathVariable("id") String id) {
		return ocrReqJobDetailsService.runJob(id);
	}

	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN')")
	@PutMapping("/{id}")
	public JsonResponse getJobDetails(@PathVariable("id") String id,
			@RequestBody OCRRequestJobDetailsDto ocrRequestJobDetailsDto) {
		return ocrReqJobDetailsService.updateOCRRequestJobDetails(id, ocrRequestJobDetailsDto);
	}

}
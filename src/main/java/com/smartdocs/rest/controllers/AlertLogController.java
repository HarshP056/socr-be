package com.smartdocs.rest.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.smartdocs.dto.response.JsonResponse;
import com.smartdocs.model.AlertLog;
import com.smartdocs.repository.AlertLogRepository;
import com.smartdocs.rest.service.AlertLogService;
import com.smartdocs.service.util.GeneralUtil;

import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(name = "alert-log")
@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/alertLog")
public class AlertLogController {
	
	@Autowired
	private AlertLogService alertLogService;
	
	@Autowired
	private AlertLogRepository alertLogRepository;
	
	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN') or hasRole('COMPANY_USER')")
	@GetMapping(value = "/getAll")
	public Page<AlertLog> getAllAlertLog(@RequestParam(value = "page") int page,
			@RequestParam(value = "limit") int size,
			@RequestParam(value = "order") String orderBy){
		Pageable pageable = GeneralUtil.getSortPageRequest(orderBy, page-1, size);
		return alertLogRepository.findAll(pageable);
	}
	
	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN') or hasRole('COMPANY_USER')")
	@PostMapping("/{id}")
    public JsonResponse markAlertLogAsRead(@PathVariable(name = "id") String id) {
        
        return alertLogService.markAlertLogAsRead(id);
    }
	
	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN') or hasRole('COMPANY_USER')")
	@GetMapping("/count")
    public long countUnreadAlertLogs() {
        return alertLogService.countUnreadAlertLogs();
    }
}

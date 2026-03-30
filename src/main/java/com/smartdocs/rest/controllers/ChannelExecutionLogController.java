package com.smartdocs.rest.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.smartdocs.log.model.ChannelExecutionLog;
import com.smartdocs.rest.service.ChannelExecutionLogService;

import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@Tag(name = "channel-execution-log")
@CrossOrigin(origins = "*")
@RequestMapping("/channelExecutionLog")
public class ChannelExecutionLogController {

	@Autowired
	private ChannelExecutionLogService channelExecutionLogService;
	
	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN') or hasRole('COMPANY_USER')")
	@GetMapping(value = "/getAll/{channelId}")
	public Page<ChannelExecutionLog> getAllChannelExecutionLog(@PathVariable(value = "channelId") String channelId,
			@RequestParam(name = "status", required = false) String status,
			@RequestParam(name = "fromDate", required = false) String fromDate,
			@RequestParam(name = "toDate", required = false) String toDate,
			@RequestParam(value = "page") int page,
			@RequestParam(value = "limit") int size,
			@RequestParam(value = "order") String orderBy,
			@RequestHeader(value = "tz", required = false) String clientTz){
		return channelExecutionLogService.getAllChannelExecutionLog(channelId, page-1, size, orderBy, status, fromDate, toDate, clientTz);
	}
		
}

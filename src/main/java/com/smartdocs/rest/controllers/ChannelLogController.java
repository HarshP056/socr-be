package com.smartdocs.rest.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.smartdocs.log.model.ChannelLog;
import com.smartdocs.rest.service.ChannelLogService;

import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@Tag(name = "channel-log")
@CrossOrigin(origins = "*")
@RequestMapping("/channelLog")
public class ChannelLogController {

	@Autowired
	private ChannelLogService channelLogService;
	
	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN') or hasRole('COMPANY_USER')")
	@GetMapping(value = "/getAllChannelLog/{channelExLogId}")
	public List<ChannelLog> getAllChannelLog(@PathVariable(value = "channelExLogId") String channelExLogId){
		return channelLogService.getAllChannelLog(channelExLogId);
	}
}

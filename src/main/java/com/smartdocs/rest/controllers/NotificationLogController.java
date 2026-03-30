package com.smartdocs.rest.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.smartdocs.log.model.NotificationLog;
import com.smartdocs.rest.service.NotificationLogService;

import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@Tag(name = "notification-log")
@CrossOrigin(origins = "*")
@RequestMapping("/notificationLog")
public class NotificationLogController {

	@Autowired
	private NotificationLogService notificationLogService;
	
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN') or hasRole('COMPANY_USER')")
	@GetMapping("/findAll")
	public Page<NotificationLog> getAllNotificationLog(@RequestParam(value = "query", required = false) String query,
			@RequestParam(value = "page") int page,
			@RequestParam(value = "limit") int size,
			@RequestParam(value = "order") String orderBy){
		return notificationLogService.getAllNotificationLog(query, page-1, size, orderBy);		
	}
}

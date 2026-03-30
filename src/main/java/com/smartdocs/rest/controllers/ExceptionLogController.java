package com.smartdocs.rest.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.smartdocs.dto.response.JsonResponse;
import com.smartdocs.log.model.ExceptionLog;
import com.smartdocs.log.model.ExceptionLogDetail;
import com.smartdocs.rest.service.ExceptionLogService;

import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Tag(name = "exception-log")
@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping(value = "/exception-log",produces = "application/json")
public class ExceptionLogController {

	@Autowired
	private ExceptionLogService exceptionLogService;

	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN') or hasRole('COMPANY_USER')")
	@GetMapping(value = "/exceptionLog", params = { "page", "limit", "order" })
	public Page<ExceptionLog> getExceptionLog(@RequestParam(value = "title", required = false) String title,
			@RequestParam(value = "txId", required = false) String txId,
			@RequestParam(value = "uri", required = false) String uri,
			@RequestParam(value = "status", required = false) String status,
			@RequestParam(value = "errorCode", required = false) String errorCode,
			@RequestParam(name = "startDate", required = false) String startDate,
			@RequestParam(name = "endDate", required = false) String endDate,
			@RequestParam("order") String orderBy,
			@RequestParam("page") int page, @RequestParam("limit") int size,
			@RequestHeader(value = "tz", required = false) String clientTz) {
		return exceptionLogService.getExceptionLogLogs(title, txId, uri, errorCode,status, startDate, endDate, orderBy,
				page - 1, size, clientTz);
	}

	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN') or hasRole('COMPANY_USER')")
	@GetMapping(value = "/exceptionLog/{txId}")
	public @ResponseBody ExceptionLogDetail getException(@PathVariable("txId") String txId, HttpServletRequest request,
			HttpServletResponse response) {
		return exceptionLogService.getExceptionLogDetail(txId);
	}

	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN')")
	@DeleteMapping("/deleteAll")
	public JsonResponse deleteAll() {
		return exceptionLogService.deleteAllRecords();
	}

	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN')" )
	@PutMapping("/resolver/{txId}")
	public JsonResponse resolvedError(@PathVariable String txId,
			@RequestParam(required = false) String comment,
			@RequestParam(required = true) String status) {
		return exceptionLogService.resolveException( comment, txId, status);
	}

}

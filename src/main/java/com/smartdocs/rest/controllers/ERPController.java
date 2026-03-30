package com.smartdocs.rest.controllers;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

import org.apache.commons.io.IOUtils;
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

import com.smartdocs.dto.response.JsonResponse;
import com.smartdocs.log.model.ERPSyncData;
import com.smartdocs.log.model.ERPSyncStatus;
import com.smartdocs.rest.service.ERPConfigService;
import com.smartdocs.rest.service.ExceptionLogService;

import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Tag(name = "erp-sync")
@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping(value = "/erp", produces = "application/json")
public class ERPController {
	
	@Autowired
	private ERPConfigService erpConfigService;
	
	@Autowired
	private ExceptionLogService exceptionLogService;
	
	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN') or hasRole('COMPANY_USER')")
	@GetMapping("/ERPSyncStatus/page")
	public Page<ERPSyncStatus> getPage(@RequestParam(name = "logicalSystem", required = false) String logicaSystem,
			@RequestParam(name = "uuid", required = false) String uuid,
			@RequestParam(name = "type", required = false) String type,
			@RequestParam(name = "subType", required = false) String subType,
			@RequestParam(name = "fromDate", required = false) String fromDate,
			@RequestParam(name = "toDate", required = false) String toDate,
			@RequestParam(name = "order") String orderBy, @RequestParam(name = "page") int pageIndex,
			@RequestParam(name = "limit") int pageSize,
			@RequestHeader(value = "tz", required = false) String clientTz){
		log.info("gets all ERPSyncStatus");
		return erpConfigService.getPage(logicaSystem, uuid, type, pageIndex-1, pageSize, orderBy, fromDate, toDate, clientTz, subType);
	}
	
	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN') or hasRole('COMPANY_USER')")
	@GetMapping("/ERPSyncData/{uuid}")
	public JsonResponse getPage(@PathVariable String uuid){
		return erpConfigService.getERPSyncData(uuid);
	}
	
	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN') or hasRole('COMPANY_USER')")
	@GetMapping(value = "/getERPxml/{uuid}")
	public void getERPxml(@PathVariable("uuid") String uuid,
			HttpServletRequest request, HttpServletResponse response) {
		String xml = "<InvalidUUID></InvalidUUID>";
		String filename = "unknown";
		if (uuid != null) {

			uuid = uuid.replaceAll("[\n|\r|\t]", "_");

			ERPSyncData erpSyncData = erpConfigService.getERPSyncDataDownload(uuid);
			if (erpSyncData != null) {
				filename = uuid;
				xml = erpSyncData.getData();
				xml = xml.replaceAll("[^\\x20-\\x7e]", "");
				xml = xml.replace("%20", " ");
			}
		}
		response.setContentType("application/xml");
		response.setHeader("Content-Disposition", "attachment; filename=\"" + filename + ".xml\"");
		try(InputStream is = new ByteArrayInputStream(xml.getBytes(StandardCharsets.UTF_8))) {
			IOUtils.copy(is, response.getOutputStream());
			
			response.flushBuffer();
		}
		catch (Exception e) {
			e.printStackTrace();
			exceptionLogService.addLog("ERPController", e, "getERPxml");
		}
	}	
	
	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN') or hasRole('COMPANY_USER')")
	@GetMapping("/erpSyncXMLLike")
	public Page<ERPSyncData> getSAPLogs(@RequestParam(name = "logicalSystem", required = true) String logicalSystem,
			@RequestParam(value = "query", required = true) String query,
			@RequestParam(name = "fromDate", required = false) String fromDate,
			@RequestParam(name = "toDate", required = false) String toDate,
			@RequestParam(name = "order") String orderBy, 
			@RequestParam(name = "page") int pageIndex,
			@RequestParam(name = "limit") int pageSize,
			@RequestHeader(value = "tz", required = false) String clientTz) {
		return erpConfigService.getSAPLogs(logicalSystem, query, fromDate, toDate, orderBy, pageIndex-1, pageSize, clientTz);
	}
	
}
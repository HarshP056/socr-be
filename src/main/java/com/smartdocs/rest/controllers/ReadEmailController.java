package com.smartdocs.rest.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestParam;

import com.smartdocs.dto.CustomDTO;
import com.smartdocs.dto.response.JsonResponse;
import com.smartdocs.erp.service.TokenProviderService;
import com.smartdocs.log.model.ChannelExecutionLog;
import com.smartdocs.smartkey.service.ChannelProcessor;
import com.smartdocs.smartkey.service.SchedularService;

import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.multipart.MultipartFile;

@RestController
@Tag(name = "read-email")
@CrossOrigin(origins = "*")
@RequestMapping("/readEmail")
public class ReadEmailController {

	@Autowired
	private ChannelProcessor channelProcessor;
	
	@Autowired
	private TokenProviderService tokenProviderService;
	
	@Autowired
	private SchedularService schedularService;
		
	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN') or hasRole('COMPANY_USER')")
	@GetMapping(value = "/{channelId}")
	public JsonResponse sendBufferEmail(@PathVariable(value = "channelId") String channelId) {
		channelProcessor.process(channelId,ChannelExecutionLog.EX_TYPE_MANUAL);
		return new JsonResponse(JsonResponse.RESULT_SUCCESS, JsonResponse.STATUS_200);
	}
	
	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN') or hasRole('COMPANY_USER')")
	@GetMapping(value = "/processAll")
	public JsonResponse readEmail() {
		channelProcessor.process();
		return new JsonResponse(JsonResponse.RESULT_SUCCESS, JsonResponse.STATUS_200);
	}
	
	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN') or hasRole('COMPANY_USER')")
	@GetMapping(value = "/update/initInvoice")
	public JsonResponse updateInitInvoices() {
		channelProcessor.updateInitInvoices();
		return new JsonResponse(JsonResponse.RESULT_SUCCESS, JsonResponse.STATUS_200);
	}
	
	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN') or hasRole('COMPANY_USER')")
	@GetMapping(value = "/update/initInvoice/{id}")
	public JsonResponse updateInvoices(@PathVariable(value = "id") Long id) {
		channelProcessor.updateInvoicesLineLevel(id);
		return new JsonResponse(JsonResponse.RESULT_SUCCESS, JsonResponse.STATUS_200);
	}
	
	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN') or hasRole('COMPANY_USER')")
	@GetMapping(value = "/update/newInvoice")
	public JsonResponse updateNewInvoices() {
		channelProcessor.updateNewInvoices();
		return new JsonResponse(JsonResponse.RESULT_SUCCESS, JsonResponse.STATUS_200);
	}
	
	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN') or hasRole('COMPANY_USER')")
	@GetMapping(value = "/update/ocrInvoice")
	public JsonResponse updateOCRInvoices() {
		channelProcessor.updateOCRInvoices();
		return new JsonResponse(JsonResponse.RESULT_SUCCESS, JsonResponse.STATUS_200);
	}
	
	@GetMapping(value = "/test/{channelId}")
	public JsonResponse testMailRead(@PathVariable(value = "channelId") String channelId) {
		channelProcessor.testMailRead(channelId);
		return new JsonResponse(JsonResponse.RESULT_SUCCESS, JsonResponse.STATUS_200);
	}
	
	@PostMapping(value = "/upload",consumes = {MediaType.MULTIPART_FORM_DATA_VALUE})
	public JsonResponse submitScannedDocument(HttpServletRequest request, HttpServletResponse response,
			@ModelAttribute CustomDTO data) {
		boolean tokenflag = tokenProviderService.scannerTokenValidation(request);
		if (tokenflag) {
			channelProcessor.submitScannedDocument(data, tokenProviderService.getChannel(), ChannelExecutionLog.EX_TYPE_MANUAL);
			return new JsonResponse(JsonResponse.RESULT_SUCCESS, JsonResponse.STATUS_200);
		}
		return null;	
	}
	
	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN') or hasRole('COMPANY_USER')")
	@GetMapping(value = "/s1Ack")
	public JsonResponse getS1Ack() {
		channelProcessor.getS1Ack();
		return new JsonResponse(JsonResponse.RESULT_SUCCESS, JsonResponse.STATUS_200);
	}
	
	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN') or hasRole('COMPANY_USER')")
	@GetMapping(value = "/updateOCRCompletedInvoices")
	public JsonResponse updateOCRCompletedInvoices() {
		schedularService.updateOCRCompletedInvoices();
		return new JsonResponse(JsonResponse.RESULT_SUCCESS, JsonResponse.STATUS_200);
	}
	
	@GetMapping(value = "/trainInvoices")
	public JsonResponse trainInvoices() {
		schedularService.trainInvoices();
		return new JsonResponse(JsonResponse.RESULT_SUCCESS, JsonResponse.STATUS_200);
	}

	@PostMapping(value = "/submitDocument",consumes = {MediaType.MULTIPART_FORM_DATA_VALUE})
	public JsonResponse submitDocument(HttpServletRequest request, HttpServletResponse response,
									   @RequestParam("invoice") MultipartFile invoice,
									   @RequestParam("metaFile") MultipartFile metaFile) {
		return channelProcessor.submitDocument(invoice, metaFile, ChannelExecutionLog.EX_TYPE_MANUAL);
	}
}

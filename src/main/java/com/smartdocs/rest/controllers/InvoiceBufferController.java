package com.smartdocs.rest.controllers;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.smartdocs.dto.InvoiceCount;
import com.smartdocs.dto.StlNavigationDTO;
import com.smartdocs.dto.model.InvoiceBufferDto;
import com.smartdocs.dto.response.JsonResponse;
import com.smartdocs.model.Channels;
import com.smartdocs.model.InvoiceBuffer;
import com.smartdocs.rest.service.InvoiceBufferService;
import com.smartdocs.security.service.UserPrincipal;
import com.smartdocs.smartkey.service.ProcessDocumentService;

import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@Tag(name = "invoice-buffer")
@CrossOrigin(origins = "*")
@RequestMapping("/invoiceBuffer")
public class InvoiceBufferController {

	@Autowired
	private InvoiceBufferService invoiceBufferService;

	@Autowired
	private ProcessDocumentService processDocumentService;
	
	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN') or hasRole('COMPANY_USER')")
	@PutMapping(value = "/save")
	public JsonResponse saveInvoiceBuffer(@RequestBody InvoiceBufferDto invoiceBufferDto) {
		return invoiceBufferService.saveInvoiceBuffer(invoiceBufferDto);
	}

	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN') or hasRole('COMPANY_USER')")
	@GetMapping(value = "/findById/{id}")
	public Optional<InvoiceBuffer> getById(@PathVariable String id) {
		return invoiceBufferService.findById(id);
	}

	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN') or hasRole('COMPANY_USER')")
	@GetMapping(value = "/findAll")
	public List<InvoiceBuffer> getAllInvoiceBuffers() {
		return invoiceBufferService.findAllInvoiceBuffers();
	}

	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN') or hasRole('COMPANY_USER')")
	@GetMapping(value = "/page")
	public Page<InvoiceBuffer> getAll(@RequestParam(name = "fromEmail", required = false) String from,
			@RequestParam(name = "toEmail", required = false) String to,
			@RequestParam(name = "subject", required = false) String subject,
			@RequestParam(name = "batchId", required = false) String batchId,
			@RequestParam(name = "docId", required = false) String docId,
			@RequestParam(name = "status", required = false) String status,
			@RequestParam(name = "fromDate", required = false) String fromDate,
			@RequestParam(name = "toDate", required = false) String toDate,
			@RequestParam(name = "channel", required = false) String channel,
			@RequestParam(name = "tagName", required = false) String tagName,
			@RequestParam(name = "isScanned", required = false) Boolean isScanned,
			@RequestParam(name = "order") String orderBy, @RequestParam(name = "page") int page,
			@RequestParam(name = "limit") int size, @RequestHeader(value = "tz", required = false) String clientTz) {
		return invoiceBufferService.getAll(from, to, subject, batchId, docId, status, fromDate, toDate, orderBy,
				page - 1, size, clientTz, channel, isScanned, tagName,null);
	}

	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN') or hasRole('COMPANY_USER')")
	@DeleteMapping(value = "/delete/{id}")
	public JsonResponse deleteById(@PathVariable String id) {
		return invoiceBufferService.removeInvoiceBuffer(id);
	}

	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN') or hasRole('COMPANY_USER')")
	@GetMapping("/xml-field-mapping/{id}")
	public void setDataXMLTOFields(@PathVariable String id) {
		processDocumentService.mappingXMLTagsTOInvoiceFields(id);
	}
	
	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN') or hasRole('COMPANY_USER')")
	@PutMapping("/erpSync/{id}")
	public JsonResponse updateErpSyncFlag(@PathVariable String id, @RequestParam boolean sync){
		return invoiceBufferService.updateErpSyncFlag(id, sync);
	}
	
	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER, example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN') or hasRole('COMPANY_USER')")
	@GetMapping(value = "/stl/count")
	public StlNavigationDTO nav(@RequestParam(name = "channel") String channel,
			@RequestParam(name = "channelId", required = false) String channelId,
			@RequestParam(name = "status", required = false) String status,
			@RequestParam(name = "isScanned", required = false) Boolean isScanned,
			@RequestParam(name = "tagName", required = false) String tagName) {

		StlNavigationDTO nav = new StlNavigationDTO();
		if (StringUtils.isNotBlank(channel) && (channel.equalsIgnoreCase(Channels.DEFAULT_EMAIL_CHANNEL) 
				|| channel.equalsIgnoreCase(Channels.NETWORK_CHANNEL) 
				|| channel.equalsIgnoreCase(Channels.LOCAL_CHANNEL)
				|| channel.equalsIgnoreCase(Channels.REST_BASED_CHANNEL) 
				|| channel.equalsIgnoreCase(Channels.FTP_CHANNEL)
				|| channel.equalsIgnoreCase(Channels.SCANNER_CHANNEL) )) {
			nav.setNewCount(invoiceBufferService.findAllCountSTL(
					new ArrayList<>(Arrays.asList(InvoiceBuffer.STATUS_NEW)), channel, isScanned, tagName,null));
			nav.setInitCount(invoiceBufferService
					.findAllCountSTL(new ArrayList<>(Arrays.asList(InvoiceBuffer.STATUS_INIT)), channel, isScanned, tagName,null));
			nav.setOcrCount(invoiceBufferService
					.findAllCountSTL(new ArrayList<>(Arrays.asList(InvoiceBuffer.STATUS_OCR)), channel, isScanned, tagName,null));
			nav.setOcrCompletedCount(invoiceBufferService
					.findAllCountSTL(new ArrayList<>(Arrays.asList(InvoiceBuffer.STATUS_OCR_COMPLETED)), channel, isScanned, tagName,null));
			nav.setJunkCount(invoiceBufferService
					.findAllCountSTL(new ArrayList<>(Arrays.asList(InvoiceBuffer.STATUS_JUNK)), channel, isScanned, tagName,null));
			nav.setProcessedCount(invoiceBufferService
					.findAllCountSTL(new ArrayList<>(Arrays.asList(InvoiceBuffer.STATUS_PROCESSED)), channel, isScanned, tagName,null));
			
			nav.setLevel2(new ArrayList<>());
			invoiceBufferService.addLevel2Details(nav, channel, isScanned, tagName);
			
			return nav;
		} 

		return null;
	}
	
	
	
	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN') or hasRole('COMPANY_USER')")
	@GetMapping("/stageCount")
	public Map<String, InvoiceCount> stageCount(@Parameter(hidden = true) Authentication authentication,@RequestParam(name = "dateRange") String dateRange,
			@RequestParam(name = "dateFrom", required = false) String dateFrom,
			@RequestParam(name = "dateTo", required = false) String dateTo,
			@RequestHeader(value = "tz", required = false) String clientTz) {
		UserPrincipal loggedInUser = (UserPrincipal) authentication.getPrincipal();
		return invoiceBufferService.getInvoiceCount(loggedInUser,dateRange,dateFrom,dateTo,clientTz);
	}
	
	
	
	
}

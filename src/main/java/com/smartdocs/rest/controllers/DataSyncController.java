package com.smartdocs.rest.controllers;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.apache.commons.codec.binary.Base64;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.smartdocs.dto.StlNavigationDTO;
import com.smartdocs.dto.response.JsonResponse;
import com.smartdocs.erp.service.TokenProviderService;
import com.smartdocs.model.Application;
import com.smartdocs.model.Channels;
import com.smartdocs.model.InvoiceBuffer;
import com.smartdocs.repository.ApplicationRepository;
import com.smartdocs.rest.service.DataSyncService;
import com.smartdocs.rest.service.InvoiceBufferService;
import com.smartdocs.socr.services.FormRecognizerService;
import com.smartdocs.socr.services.SOCRService;

import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Tag(name = "data-sync")
@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/data/sync")
public class DataSyncController {
	
	@Autowired
	private DataSyncService dataSyncService;
	
	@Autowired
	private TokenProviderService tokenProviderService;
	
	@Autowired
	private ApplicationRepository applicationRepository;
	
	@Autowired
	private InvoiceBufferService invoiceBufferService;
	
	@Autowired
	private SOCRService socrService;
	
	@Autowired
	private FormRecognizerService formRecognizerService;
	
	@GetMapping("/getAllChannels")
	public List<Channels> getAllChannels(HttpServletRequest request) {
		boolean tokenflag = tokenProviderService.tokenValidations(request);
		if (tokenflag) {
			return dataSyncService.getAllChannels();		
		}
		return null;
	}
	
	@GetMapping(value = "/invoiceBuffer/page")
	public Page<InvoiceBuffer> getAll(HttpServletRequest request, @RequestParam(name = "fromEmail", required = false) String from,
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
		boolean tokenflag = tokenProviderService.tokenValidations(request);
		if (tokenflag) {
			return invoiceBufferService.getAll(from, to, subject, batchId, docId, status, fromDate, toDate, orderBy,
					page - 1, size, clientTz, channel, isScanned, tagName,false);
		}	
		return null;
	}
	
	@GetMapping(value = "/stl/count")
	public StlNavigationDTO nav(HttpServletRequest request, @RequestParam(name = "channel") String channel,
			@RequestParam(name = "channelId", required = false) String channelId,
			@RequestParam(name = "status", required = false) String status,
			@RequestParam(name = "isScanned", required = false) Boolean isScanned,
			@RequestParam(name = "tagName", required = false) String tagName) {
		boolean tokenflag = tokenProviderService.tokenValidations(request);
		if(tokenflag) {
			StlNavigationDTO nav = new StlNavigationDTO();
			if (StringUtils.isNotBlank(channel) && (channel.equalsIgnoreCase(Channels.DEFAULT_EMAIL_CHANNEL) 
					|| channel.equalsIgnoreCase(Channels.NETWORK_CHANNEL) 
					|| channel.equalsIgnoreCase(Channels.LOCAL_CHANNEL)
					|| channel.equalsIgnoreCase(Channels.REST_BASED_CHANNEL) 
					|| channel.equalsIgnoreCase(Channels.FTP_CHANNEL)
					|| channel.equalsIgnoreCase(Channels.SCANNER_CHANNEL)
					|| channel.equalsIgnoreCase(Channels.AUTOPILOT_BOT))) {
				nav.setNewCount(invoiceBufferService.findAllCountSTL(
						new ArrayList<>(Arrays.asList(InvoiceBuffer.STATUS_NEW)), channel, isScanned, tagName,false));
				nav.setInitCount(invoiceBufferService
						.findAllCountSTL(new ArrayList<>(Arrays.asList(InvoiceBuffer.STATUS_INIT)), channel, isScanned, tagName,false));
				nav.setOcrCount(invoiceBufferService
						.findAllCountSTL(new ArrayList<>(Arrays.asList(InvoiceBuffer.STATUS_OCR)), channel, isScanned, tagName,false));
				nav.setOcrCompletedCount(invoiceBufferService
						.findAllCountSTL(new ArrayList<>(Arrays.asList(InvoiceBuffer.STATUS_OCR_COMPLETED)), channel, isScanned, tagName,false));
				nav.setJunkCount(invoiceBufferService
						.findAllCountSTL(new ArrayList<>(Arrays.asList(InvoiceBuffer.STATUS_JUNK)), channel, isScanned, tagName,false));
				nav.setProcessedCount(invoiceBufferService
						.findAllCountSTL(new ArrayList<>(Arrays.asList(InvoiceBuffer.STATUS_PROCESSED)), channel, isScanned, tagName,false));

				nav.setLevel2(new ArrayList<>());
				invoiceBufferService.addLevel2Details(nav, channel, isScanned, tagName);
				
				return nav;
			} 

			return null;
		}
		return null;
	}
	
	@GetMapping("/getToken")
	public ResponseEntity<Object> getSuppliers(HttpServletRequest request, HttpServletResponse response)
			throws IOException {
		String jwtToken = "";
		String errormsg = "";
		String authzHeader = request.getHeader("Authorization");
		if (authzHeader != null) {
			String appIdAndAppSecret = new String(Base64.decodeBase64(authzHeader.substring(6).getBytes()));
			int appIdIndex = appIdAndAppSecret.indexOf(":");
			String appId = appIdAndAppSecret.substring(0, appIdIndex);
			String appSecret = appIdAndAppSecret.substring(appIdIndex + 1);
			if (appId != null && appSecret != null) {
				Application application = applicationRepository.findOneByAppIdAndAppSecret(appId, appSecret);
				if (application != null) {
					jwtToken = tokenProviderService.createToken(appId);
					response.addHeader("Authorization", "Bearer " + jwtToken);
				} else {
					errormsg = "Invalid appid";
				}
			} else {
				errormsg = "Invalid appid and Secret.";
			}
		}
		if (jwtToken != null) {
			return ResponseEntity.ok(jwtToken);
		} else {
			response.sendError(HttpServletResponse.SC_UNAUTHORIZED, errormsg);
			return ResponseEntity.ok(errormsg);
		}
	}
	
	
	@GetMapping("/socrProcess")
	public JsonResponse socrProcess(HttpServletRequest request) {
		boolean tokenflag = tokenProviderService.tokenValidations(request);
		if (tokenflag) {
			return socrService.socrProcess();
		}
		return null;

	}
	
	@GetMapping(value = "/ocrXml/{requestId}")
	public String getOCRXml(@PathVariable("requestId") String requestId, HttpServletRequest request, HttpServletResponse response) {
		boolean tokenflag = tokenProviderService.tokenValidations(request);
		if (tokenflag) {
			return formRecognizerService.getSyncData(requestId, response);
		}
		return null;
	}


}

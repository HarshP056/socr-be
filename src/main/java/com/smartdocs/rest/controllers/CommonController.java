
package com.smartdocs.rest.controllers;

import java.time.ZonedDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.smartdocs.document.service.DocumentUploadService;
import com.smartdocs.dto.ChannelEmailCountDto;
import com.smartdocs.dto.DashboardDto;
import com.smartdocs.dto.response.JsonResponse;
import com.smartdocs.model.Channels;
import com.smartdocs.model.SmartStoreConfiguration;
import com.smartdocs.mongo.Site24By7;
import com.smartdocs.repository.Site24By7repo;
import com.smartdocs.repository.SmartStoreConfigurationRepository;
import com.smartdocs.rest.service.ChannelConfigService;
import com.smartdocs.rest.service.InvoiceBufferService;
import com.smartdocs.socr.model.OcrProject;

import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Tag(name = "common")
@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/common")
public class CommonController {
	
	@Autowired
	private DocumentUploadService documentService;
	
	@Autowired
	private ChannelConfigService channelConfigService;
	
	@Autowired
	private SmartStoreConfigurationRepository ssConfigurationRepository;
	
	@Autowired
	private InvoiceBufferService invoiceBufferService;
	
	@Autowired
	private Site24By7repo site24By7repo;
	
	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN') or hasRole('COMPANY_USER')")
	@GetMapping(value = "/buildDownloadDocURL/{systemId}/{docId}",  produces = MediaType.APPLICATION_JSON_VALUE)
	public JsonResponse buildDownloadDocURL(@PathVariable("systemId") String systemId,@PathVariable("docId") String docId, HttpServletRequest request) {
		String url = "";
		Optional<SmartStoreConfiguration> configuration = ssConfigurationRepository.findById(systemId);
		if (configuration.isPresent()) {
			log.info("Smartstore configuration is present");
			url = documentService.buildURL(configuration.get(), docId, "get",null);
			return new JsonResponse(url, JsonResponse.RESULT_SUCCESS, JsonResponse.STATUS_200);
		}
		log.info("Smartstore configuration does not present");
		return new JsonResponse( JsonResponse.RESULT_FAILED, JsonResponse.STATUS_404);
	}
	
	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN') or hasRole('COMPANY_USER')")
	@GetMapping("/channel/types")
	public List<String> getChannel(){
		log.info("get All channel type");
		return channelConfigService.getChannel();
	}
	
	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN') or hasRole('COMPANY_USER')")
	@GetMapping("/channel/authtype")
	public List<String> getAuthType(){
		log.info("get All auth type");
		return channelConfigService.getAuthType();
	}
	
	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN') or hasRole('COMPANY_USER')")
	@GetMapping("/channel/processortypes")
	public List<String> getProcessorType(){
		log.info("get All processor type");
		return channelConfigService.getProcessorType();
	}
	
	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN') or hasRole('COMPANY_USER')")
	@GetMapping("/channel/supported-filetypes")
	public List<String> supportedFiletypes(){
		log.info("get All supported-filetypes");
		return channelConfigService.getSupportedFileTypes();
	}

	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN') or hasRole('COMPANY_USER')")
	@GetMapping("/channel/modetypes")
	public List<String> channelModeTypes(){
		log.info("get All modetypes");
		return channelConfigService.getChannelModes();
	}
	
	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN') or hasRole('COMPANY_USER')")
	@GetMapping("/auth2type")
	public List<String> getAuth2Type(){
		log.info("get All auth type");
		return channelConfigService.getAuth2Types();
	}
	
	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN') or hasRole('COMPANY_USER')")
	@GetMapping("/ocrConfig/engineTypes")
	public List<String> getEngineTypes(){
		log.info("get All engine type");
		return  Arrays.asList(OcrProject.ENGINE_TYPE_FCI, OcrProject.ENGINE_TYPE_SOCR);	
	}
	
	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN') or hasRole('COMPANY_USER')")
	@PutMapping(value = "/status/change/{id}")
	public JsonResponse invoiceBufferStatusUpdate(HttpServletRequest request,
			@PathVariable("id") String id, @RequestParam(required = true) String status) {
		log.info("------------ Status Update ---------------");
		return invoiceBufferService.statusUpdate(id, status);
	}
	
	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN') or hasRole('COMPANY_USER')")
	@PutMapping(value = "/status/change")
	public JsonResponse invoiceBufferStatusUpdateBulk(HttpServletRequest request,
			@RequestBody List<String> ids, @RequestParam(required = true) String status) {
		log.info("------------ Status Update in Bulk---------------");
		return invoiceBufferService.invoiceBufferStatusUpdateBulk(ids, status);
	}
	
	@GetMapping("/getAllChannels")
	public List<Channels> getAllChannels() throws JsonProcessingException {
		return channelConfigService.getAllChannel();		
	}
	
	
	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN') or hasRole('COMPANY_USER')")
	@GetMapping("/dashboardcount")
	public DashboardDto getCount(@RequestParam(name = "channelEmail", required = false) String channelEmail,
			@RequestParam(name = "ocrProfileId", required = false) String ocrProfileId){
		return invoiceBufferService.dashBoardCount(channelEmail,ocrProfileId)	;
	}
	
	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Bearer access_token")
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN') or hasRole('COMPANY_USER')")
	@GetMapping("/count")
	public ChannelEmailCountDto getEmailCount(@Parameter(hidden = true) Authentication authentication,
			@RequestParam(name = "channelEmail", required = false) String channelEmail,
			@RequestParam(name = "ocrProfileId", required = false) String ocrProfileId){
		return invoiceBufferService.count(channelEmail,ocrProfileId);
	}
	
	@GetMapping("/alertforSite24")
	public ResponseEntity<String> alertForSite24By7() {
		Optional<Site24By7> data = site24By7repo.findById(Site24By7.READ_EMAIL_CRON);
		if (data.isPresent()) {
			ZonedDateTime nextExecutedDate = data.get().getNextExecutedDate();
			if (nextExecutedDate != null && ZonedDateTime.now().isAfter(nextExecutedDate)) {
				return new ResponseEntity<>("Failure", HttpStatus.BAD_REQUEST);
			}
		}
		return new ResponseEntity<>("Success", HttpStatus.OK);
	}
}

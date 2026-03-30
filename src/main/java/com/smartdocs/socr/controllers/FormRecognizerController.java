package com.smartdocs.socr.controllers;

import java.io.StringWriter;
import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

import org.apache.commons.io.FilenameUtils;
import org.springframework.data.domain.Page;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.smartdocs.dto.response.JsonResponse;
import com.smartdocs.security.service.UserPrincipal;
import com.smartdocs.socr.dto.OcrRequestDataDetail;
import com.smartdocs.socr.model.MDIResponse;
import com.smartdocs.socr.model.OcrProject;
import com.smartdocs.socr.model.Rules;
import com.smartdocs.socr.model.SOCRRequestData;
import com.smartdocs.socr.model.SOCRResponse;
import com.smartdocs.socr.repository.MDIResponseRepository;
import com.smartdocs.socr.repository.OcrProjectRepository;
import com.smartdocs.socr.repository.RulesRepository;
import com.smartdocs.socr.repository.SOCRResponseRepository;
import com.smartdocs.socr.repository.SocrRequestDataRepository;
import com.smartdocs.socr.services.FormRecognizerService;
import com.smartdocs.socr.services.MDIImageService;
import com.smartdocs.socr.services.RuleEngineService;
import com.smartdocs.socr.services.SOCRService;
import com.smartdocs.socr.services.SOCRStudioService;
import com.smartdocs.socr.services.XMLDownloadService;
import com.smartdocs.socr.xml.SOCRDocumentReceive;

import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.Marshaller;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Tag(name = "form-recognizer")
@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping(value = "/formRecognizer")
@RequiredArgsConstructor
public class FormRecognizerController {
	
	private final FormRecognizerService formRecognizerService;
	private final MDIImageService mdiImageService;
	private final SocrRequestDataRepository socrRequestDataRepository;
	private final XMLDownloadService xmlDownloadService;
	private final SOCRService socrService;
	private final SOCRStudioService socrStudioService;
	private final OcrProjectRepository ocrProjectRepository;
	private final MDIResponseRepository mdiResponseRepository;
	private final RulesRepository rulesRepository;
	private final SOCRResponseRepository socrResponseRepository;
	private final RuleEngineService ruleEngineService;

	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN') or hasRole('COMPANY_USER')")
	@GetMapping(value = "/stages/count")
	public Map<String, Integer> getStagesCount(@RequestParam(name = "projectId", required = false) String projectId) {
		return formRecognizerService.getStageCount(projectId);
	}
	
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN') or hasRole('COMPANY_USER')")
	@GetMapping(value = "/page")
	public Page<SOCRRequestData> getAll(@RequestParam(name = "fileName", required = false) String fileName,
			@RequestParam(name = "docId", required = false) String docId,
			@RequestParam(name = "requestId", required = false) String requestId,
			@RequestParam(name = "projectId", required = false) String projectId,
			@RequestParam(name = "order") String orderBy, 
			@RequestParam(name = "page") int page,
			@RequestParam(name = "limit") int size,
			@RequestParam(name = "fromDate", required = false) String fromDate,
			@RequestParam(name = "toDate", required = false) String toDate,
			@RequestHeader(value = "tz", required = false) String clientTz,
			@RequestParam(name = "stage", required = false) String stage) {
		return formRecognizerService.getAll(fileName,docId,orderBy, page - 1, size, clientTz,stage,projectId, fromDate, toDate, requestId);
	}
	
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN')")
	@PostMapping(value = "/uploadFile/{projectId}")
	public JsonResponse analyzeInvoice(@Parameter(hidden = true) Authentication authentication,@RequestPart("file") MultipartFile file,@PathVariable("projectId") String projectId) {
		UserPrincipal logedInUser = (UserPrincipal) authentication.getPrincipal();
		return formRecognizerService.uploadFile(file, projectId,logedInUser);
	}
	
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN') or hasRole('COMPANY_USER')")
	@GetMapping(value = "/{txDocId}")
	public JsonResponse getByRequestId(@PathVariable("txDocId") String txDocId) {
		return formRecognizerService.getByRequestId(txDocId);
	}
	
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN') or hasRole('COMPANY_USER')")
	@GetMapping(value = "/getMDIResponse/{id}")
	public JsonResponse getMDIResponse(@PathVariable("id") String id) {
		return formRecognizerService.getMDIResponse(id);
	}
	
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN') or hasRole('COMPANY_USER')")
	@GetMapping(value = "/showImage/{docId}/{pageNo}")
	public ResponseEntity<Object> showImage(@PathVariable("docId") String docId,@PathVariable("pageNo") int pageNo) {
		return mdiImageService.showImage(docId,pageNo);
	}
	
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN') or hasRole('COMPANY_USER')")
	@GetMapping(value = "/getSOCRResponse/{id}")
	public JsonResponse getSOCRResponse(@PathVariable("id") String id) {
		return formRecognizerService.getSOCRResponse(id);
	}
	
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN') or hasRole('COMPANY_USER')")
	@GetMapping(value = "/downloadXML/{txDocId}", produces = MediaType.APPLICATION_XML_VALUE)
	public void getFormDocument(@PathVariable("txDocId") String txDocId, HttpServletResponse response) {
		SOCRRequestData socrRequestData = socrRequestDataRepository.findByTaxId(txDocId);
		if (socrRequestData != null) {
			try {
				SOCRDocumentReceive respx = xmlDownloadService.getDocumentData(socrRequestData);
				JAXBContext jaxbContext = JAXBContext.newInstance(SOCRDocumentReceive.class);
				Marshaller jaxbMarshaller = jaxbContext.createMarshaller();
				jaxbMarshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);
				StringWriter sw = new StringWriter();
				jaxbMarshaller.marshal(respx, sw);
				String xmlResponse = sw.toString();
				
				String fileNameWithOutExt = FilenameUtils.removeExtension(socrRequestData.getFileName());
				String contentDisposition = String.format("attachment; filename=\"%s.xml\"", fileNameWithOutExt);
				response.setHeader("Content-Disposition", contentDisposition);
				response.setContentType(MediaType.APPLICATION_XML_VALUE);

				response.getOutputStream().write(xmlResponse.getBytes());
				response.getOutputStream().flush();
				response.getOutputStream().close();
			} catch (Exception e) {
				log.error("Error occurred during XML download: {}", e.getMessage());
				response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
			}
		}
	}
	
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN') or hasRole('COMPANY_USER')")
	@GetMapping("/sendNext/{requestId}")
	public JsonResponse sendNext(@PathVariable("requestId") String requestId) {
	     return socrService.proceedToNextStage(requestId);
	}
	
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN') or hasRole('COMPANY_USER')")
	@GetMapping(value = "/getJsonFile/{docId}")
	public String getJsonFile(@PathVariable("docId") String docId) {
		return mdiImageService.getJsonFile(docId);
	}
	
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN') or hasRole('COMPANY_USER')")
	@GetMapping(value = "/get/{txDocId}")
	public JsonResponse getOCRRestData(@PathVariable("txDocId") String txDocId) {
		return formRecognizerService.getOCRRequestData(txDocId);
	}
	
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN') or hasRole('COMPANY_USER')")
	@GetMapping(value = "/get/detail/{txDocId}")
	public OcrRequestDataDetail getDetail(@PathVariable("txDocId") String txDocId) {
		return formRecognizerService.getDetail(txDocId,false);
	}
	
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN')")
	@PostMapping(value = "/studioUploadFile/{projectId}")
	public JsonResponse createNewDocForStudio(@Parameter(hidden = true) Authentication authentication,@RequestPart("file") MultipartFile file, @PathVariable("projectId") String projectId) {
		UserPrincipal logedInUser = (UserPrincipal) authentication.getPrincipal();
		return socrStudioService.addDocument(file, projectId, logedInUser);
	}
	
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN') or hasRole('COMPANY_USER')")
	@GetMapping(value = "/executeMDI/{projectId}/{txDocId}")
	public JsonResponse executeMDIForStudio(@Parameter(hidden = true) Authentication authentication,@PathVariable("projectId") String projectId,@PathVariable("txDocId") String txDocId) {
		UserPrincipal logedInUser = (UserPrincipal) authentication.getPrincipal();
		return socrStudioService.executeMDI(projectId, txDocId, logedInUser);
	}
	
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN') or hasRole('COMPANY_USER')")
	@PostMapping("/verification/process/{requestId}")
	public JsonResponse verificationProcess(@PathVariable("requestId") String requestId, @RequestBody SOCRResponse socrResponse) {
	    return socrService.executeVerification(requestId, socrResponse);
	}
	
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN') or hasRole('COMPANY_USER')")
	@PostMapping(value = "/fields/{requestId}")
	public JsonResponse updateHeaderAndLineFields(@PathVariable("requestId") String requestId, @RequestBody SOCRResponse socrResponse) {
		return formRecognizerService.updateHeaderAndLineFields(requestId, socrResponse);
	}

	@GetMapping("/fraudDetection/{requestId}")
	public void fraudDetection(@PathVariable("requestId") String requestId) throws JsonMappingException, JsonProcessingException{
		formRecognizerService.fraudDetection(requestId, null);
	}
		
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN') or hasRole('COMPANY_USER')")
	@GetMapping(value ="/backToPreviousStage/{requestId}")
	public JsonResponse backToPreviousStage(@PathVariable("requestId") String requestId) {
		return socrService.backToPreviousStage(requestId);
	}
	
//	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN') or hasRole('COMPANY_USER')")
	@GetMapping(value = "/getSyncData/{requestId}", produces = MediaType.APPLICATION_XML_VALUE)
	public String getSyncData(@PathVariable("requestId") String requestId, HttpServletResponse response) {
		return formRecognizerService.getSyncData(requestId,response);
	}
	
	@GetMapping("/multiFieldIdentify/{requestId}")
	public Map<String, Set<String>> getMultiFieldIdentified(@PathVariable("requestId") String requestId) {
		return formRecognizerService.getMultiFieldIdentified(requestId);
	}
	
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN') or hasRole('COMPANY_USER')")
	@GetMapping("/testCustomField/{projectId}/{requestId}")
	public SOCRResponse test(@PathVariable("projectId") String projectId,@PathVariable("requestId") String requestId) {

		Optional<OcrProject> ocrProject = ocrProjectRepository.findById(projectId);
		if (ocrProject.isPresent()) {
			SOCRResponse response = new SOCRResponse();
			response.setRequestId(requestId);
			response.setAnalysisDate(ZonedDateTime.now());
			response.setHeaderFields(new ArrayList<>());
			response.setCustomFields(new ArrayList<>());
			Optional<MDIResponse> mdiResOptional = mdiResponseRepository.findById(requestId);
			if (mdiResOptional.isPresent()) {

//				return socrService.processCustomFields(response, mdiResOptional.get().getKeyValuePairs(),
//						ocrProject.get());
			}

		}
		return null;

	}
	
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN') or hasRole('COMPANY_USER')")
	@GetMapping("/executeRulesInVerification/{requestId}")
	public JsonResponse executeRulesInVerification(@PathVariable("requestId")   String requestId) {
		return socrService.reProcessSOCRResponse(requestId);
		
	}
	
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN') or hasRole('COMPANY_USER')")
	@GetMapping("/checkRule/{requstId}/{ruleId}")
	public String checkRule(@PathVariable("requstId") String requstId,@PathVariable("ruleId") String ruleId) {
		String result = "";
		Optional<Rules> rule = rulesRepository.findById(ruleId);
		if(rule.isPresent()) {
			Optional<SOCRResponse> socrResponse = socrResponseRepository.findByRequestId(requstId);
			if(socrResponse.isPresent()) {
				result = ruleEngineService.executeCommonScriptRule(socrResponse.get(), rule.get());
			}
		}
		
		return result;
		
	}
	
}

package com.smartdocs.socr.services;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.StringWriter;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.*;
import java.util.function.Function;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

import com.smartdocs.dto.openai.*;
import com.smartdocs.repository.InvoiceBufferRepository;
import com.smartdocs.rest.service.LLMLoggingService;
import com.smartdocs.s1.dao.GoodRecieptDao;
import com.smartdocs.s1.helper.GRItemTable;
import com.smartdocs.s1.helper.GRItm;
import com.smartdocs.s1.model.*;
import com.smartdocs.s1.model.PurchaseOrder;
import com.smartdocs.s1.repository.*;
import com.smartdocs.socr.model.*;
import com.smartdocs.socr.model.helper.LLMLogs;
import org.apache.commons.lang3.StringUtils;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPageTree;
import org.bson.Document;
import org.bson.conversions.Bson;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.alibaba.fastjson.JSONObject;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.mongodb.client.AggregateIterable;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.smartdocs.azureopenai.dto.CompletionRequestDTO;
import com.smartdocs.azureopenai.dto.CompletionRequestDTO.Message;
import com.smartdocs.azureopenai.dto.CompletionRequestDTO.ResponseFormat;
import com.smartdocs.azureopenai.dto.CompletionResponseDTO;
import com.smartdocs.azureopenai.model.RfpAiPromptConfig;
import com.smartdocs.azureopenai.repository.RfpAiPromptConfigRepository;
import com.smartdocs.azureopenai.service.AzureOpenAiService;
import com.smartdocs.constant.SOCRConstants;
import com.smartdocs.dao.SequenceDao;
import com.smartdocs.document.service.DocumentUploadService;
import com.smartdocs.document.service.UploadFilesToSmartStoreService;
import com.smartdocs.dto.response.JsonResponse;
import com.smartdocs.model.AICriteria;
import com.smartdocs.model.SmartStoreConfiguration;
import com.smartdocs.model.helper.DocumentHelper;
import com.smartdocs.repository.AICriteriaRepository;
import com.smartdocs.repository.SmartStoreConfigurationRepository;
import com.smartdocs.security.service.UserPrincipal;
import com.smartdocs.service.util.GeneralUtil;
import com.smartdocs.socr.dao.SocrRequestDataDao;
import com.smartdocs.socr.dto.DocumentDto;
import com.smartdocs.socr.dto.Fields;
import com.smartdocs.socr.dto.KeyValuePair;
import com.smartdocs.socr.dto.OcrRequestDataDetail;
import com.smartdocs.socr.model.helper.POitmHelper;
import com.smartdocs.socr.model.helper.SOCRResponseField;
import com.smartdocs.socr.model.helper.SOCRResponseLineItem;
import com.smartdocs.socr.repository.MDIResponseRepository;
import com.smartdocs.socr.repository.MdiResponsePreviewRepository;
import com.smartdocs.socr.repository.OCRReqExecutionLogRepository;
import com.smartdocs.socr.repository.OcrProjectRepository;
import com.smartdocs.socr.repository.SOCRResponseRepository;
import com.smartdocs.socr.repository.SocrRequestDataRepository;
import com.smartdocs.socr.xml.SOCRDocumentReceive;

import jakarta.servlet.http.HttpServletResponse;
import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.Marshaller;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class FormRecognizerService {

	@Value("${socrTempFilePath}")
	private String socrTempFilePath;

	@Value("${openai.model.completion}")
	private String modelName;

	@Value("${openai.secret.apikey}")
	private String openAiApiKey;

	@Value("${openai.completion.url}")
	private String openAiUrl;

	@Value("${openaidb}")
	private String openaidb;

	private final MongoClient mongoClient;
	private final S1CostCenterRepository costCenterRepository;
	private final SocrRequestDataRepository socrRequestDataRepository;
	private final SocrRequestDataDao socrRequestDataDao;
	private final OcrProjectRepository ocrProjectRepository;
	private final SequenceDao sequenceDao;
	private final UploadFilesToSmartStoreService uploadFilesToSmartStoreService;
	private final MDIResponseRepository mdiResponseRepository;
	private final SOCRResponseRepository socrResponseRepository;
	private final OCRReqExecutionLogRepository ocrReqExecutionLogRepository;
	private final S1PurchaseOrderRepository purchaseOrderRepository;
	private final OpenAIService openAIService;
	private final AICriteriaRepository aiCriteriaRepository;
	private final XMLDownloadService xmlDownloadService;
	private final MdiResponsePreviewRepository mdiResponsePreviewRepository;
	private final AzureOpenAiService azureOpenAiService;
	private final RfpAiPromptConfigRepository rfpAiPromptConfigRepository;
	private final S1GlAccountRepository s1GLAccountRepository;

	private final S1InvoiceRepository s1InvoiceRepository;
	private final S1InvoiceBufferRepository s1InvoiceBufferRepository;
	private final InvoiceBufferRepository invoiceBufferRepository;
	private final SmartStoreConfigurationRepository smartStoreConfigurationRepository;
	private final DocumentUploadService documentUploadService;
	private final LlmRulesService llmRulesService;
	private final GoodReceiptRepository goodReceiptRepository;
	private final LLMLoggingService llmLoggingService;
	private final GoodRecieptDao goodReceiptDao;
	
	public List<String> getStages() {
		return Arrays.asList(SOCRConstants.OCR_STAGE_NEW, SOCRConstants.OCR_STAGE_PAGE_SEPERATION,
				SOCRConstants.OCR_STAGE_DATA_RECONIZATION, SOCRConstants.OCR_STAGE_RULE_ENGINE,
				SOCRConstants.OCR_STAGE_DATA_DERIVE, SOCRConstants.OCR_STAGE_MANUAL_VERIFICATION,
				SOCRConstants.OCR_STAGE_PROCESSED, SOCRConstants.OCR_STAGE_EXCEPTION);
	}

	public Map<String, Integer> getStageCount(String projectId) {
		Map<String, Integer> queryParam = new HashMap<>();
		for (String stage : getStages()) {
			if (projectId != null) {
				queryParam.put(stage, socrRequestDataRepository.countByStageAndProjectId(stage, projectId));
			} else {
				queryParam.put(stage, socrRequestDataRepository.countByStage(stage));
			}
		}
		return queryParam;
	}

	public Page<SOCRRequestData> getAll(String fileName, String docId, String orderBy, int page, int size,
			String clientTz, String stage, String projectId, String fromDate, String toDate, String requestId) {
		Map<String, Object> queryParam = new HashMap<>();
		if (!StringUtils.isBlank(docId)) {
			Long docID = Long.parseLong(docId);
			queryParam.put("docId", docID);
		}
		if (!StringUtils.isBlank(requestId)) {
			queryParam.put("requestId", requestId);
		}
		if (!StringUtils.isBlank(fileName)) {
			queryParam.put("fileName", fileName);
		}
		if (!StringUtils.isBlank(stage)) {
			queryParam.put("stage", stage);
		}
		if (!StringUtils.isBlank(projectId)) {
			queryParam.put("projectId", projectId);
		}
		Pageable pageable = GeneralUtil.getSortPageRequest(orderBy, page, size);
		return socrRequestDataDao.findAllSOCRRequestData(queryParam, pageable,
				GeneralUtil.getFromDate(fromDate, clientTz), GeneralUtil.getToDate(toDate, clientTz));
	}

	public JsonResponse uploadFile(MultipartFile multiPartFile, String projectId, UserPrincipal loggedInUser) {
		JsonResponse resp = new JsonResponse(JsonResponse.RESULT_SUCCESS, "Document Successfully Uploaded.",
				JsonResponse.STATUS_200);
		log.info("Inside analyzeInvoice method");
		String url= "";
		List<DocumentHelper> attachments = new ArrayList<>();
		Optional<OcrProject> ocrProject = ocrProjectRepository.findById(projectId);
		if (ocrProject.isPresent()) {

			String txId = UUID.randomUUID().toString();

			String requestId = sequenceDao.getNextSequenceIdString(SOCRConstants.SEQUENCE_DOC_REQUEST);
			
			Optional<SmartStoreConfiguration> configuration = smartStoreConfigurationRepository.findById(ocrProject.get().getLogicalSystem());

//			String dirPath = createDir(txId);
//			File file = new File(dirPath, multiPartFile.getOriginalFilename());
//			File originalFile = new File(dirPath, "OriginalFile_" + multiPartFile.getOriginalFilename());
//			try (FileOutputStream fos = new FileOutputStream(file);
//					FileOutputStream originalFos = new FileOutputStream(originalFile)) {
//				fos.write(multiPartFile.getBytes());
//				originalFos.write(multiPartFile.getBytes());
			try {
				int pageSize = ocrProject.get().getPageSize();
//				try (PDDocument document = PDDocument.load(file);) {
//
//					String outputPath = socrTempFilePath + File.separator + txId + File.separator + file.getName();
					DocumentHelper attachment = uploadFilesToSmartStoreService
							.uploadFile(ocrProject.get().getLogicalSystem(), multiPartFile);
					if (attachment == null) {
						resp.setResult("Attachment not uploaded.");
						resp.setStatus(JsonResponse.STATUS_400);
						resp.setResult(JsonResponse.RESULT_FAILED);
						return resp;
					}
					url = documentUploadService.buildURL(configuration.get(), attachment.getDocumentid(), "get",null);
					byte[] downloadUrl = downloadUrl(url);
					try(PDDocument document = PDDocument.load(downloadUrl)){
						SOCRRequestData socrRequestData = new SOCRRequestData(ocrProject.get().getProjectId(), requestId,
							txId, multiPartFile.getOriginalFilename(), loggedInUser.getEmail());
					if (pageSize == 0) {
						socrRequestData.setTotalPageNo(document.getNumberOfPages());
					} else {
						socrRequestData.setTotalPageNo(pageSize);
					}
					socrRequestData.setLogicalSystem(ocrProject.get().getLogicalSystem());
					socrRequestData.setStage(SOCRConstants.OCR_STAGE_NEW);
					socrRequestData.setProjectName(ocrProject.get().getProjectNameOrGuid());
					socrRequestData.setProjectId(ocrProject.get().getId());
					socrRequestData.setAttachment(attachment);
					socrRequestDataRepository.save(socrRequestData);
				}
			} catch (Exception e) {
				e.printStackTrace();
			}
			resp.setResult(requestId);
			return resp;
		} else {
			return new JsonResponse(JsonResponse.RESULT_FAILED, "Invalid ProjectId.", JsonResponse.STATUS_404);
		}
	}
	
	private byte[] downloadUrl(String url) throws IOException {
		ByteArrayOutputStream outputStream = null;
		URL toDownload = new URL(url);
		try (InputStream stream = toDownload.openStream()) {

			outputStream = new ByteArrayOutputStream();
 
			byte[] chunk = new byte[4096];
			int bytesRead;
 
			while ((bytesRead = stream.read(chunk)) > 0) {
				outputStream.write(chunk, 0, bytesRead);
			}
 
		} catch (IOException e) {
			e.printStackTrace();
			return new byte[0];
		}finally {
			outputStream.close();
		}
 
		return outputStream.toByteArray();
	}

	private String createDir(String txId) {
		File dir = new File(socrTempFilePath);
		if (!dir.isDirectory() && !dir.mkdir()) {
			throw new IllegalStateException("Failed to create directory: " + socrTempFilePath);
		}
		File file = new File(dir, txId);
		if (!file.isDirectory() && !file.mkdir()) {
			throw new IllegalStateException("Failed to create directory: " + file.getAbsolutePath());
		}
		return file.getAbsolutePath();
	}

	public int splitePage(int splitPageNo, String outputPath, PDDocument pDocument) {
		int pageCount = 0;
		try (PDDocument splitedPdfDoc = new PDDocument();) {
			PDPageTree pdPage = pDocument.getDocumentCatalog().getPages();
			pageCount = pdPage.getCount();
			for (int i = 0; i < splitPageNo; i++) {
				log.info("Page number" + ": " + i);
				splitedPdfDoc.addPage(pdPage.get(i));
			}
			splitedPdfDoc.save(outputPath);

		} catch (Exception e) {
			log.error("Error occurred during spliting pdf: {}", e.getMessage());
		}
		return pageCount;
	}

	public JsonResponse getByRequestId(String id) {
		Optional<SOCRRequestData> ocrRequestdata = socrRequestDataRepository.findByRequestId(id);
		if (ocrRequestdata.isPresent()) {
			return new JsonResponse(ocrRequestdata.get(), JsonResponse.RESULT_SUCCESS, "Data found successfully.",
					JsonResponse.STATUS_200);
		} else {
			return new JsonResponse(JsonResponse.RESULT_FAILED, "Data not found.", JsonResponse.STATUS_404);
		}
	}

	public JsonResponse getMDIResponse(String id) {
		return mdiResponseRepository.findById(id)
				.map(response -> new JsonResponse(response, JsonResponse.RESULT_SUCCESS, "Data found successfully.",
						JsonResponse.STATUS_200))
				.or(() -> mdiResponsePreviewRepository.findById(id)
						.map(preview -> new JsonResponse(preview, JsonResponse.RESULT_SUCCESS,
								"Data found successfully.", JsonResponse.STATUS_200)))
				.orElse(new JsonResponse(JsonResponse.RESULT_FAILED, "Data not found.", JsonResponse.STATUS_404));
	}

	public JsonResponse getSOCRResponse(String id) {
		Optional<SOCRResponse> socrResponse = socrResponseRepository.findById(id);
		if (socrResponse.isPresent()) {
			return new JsonResponse(socrResponse.get(), JsonResponse.RESULT_SUCCESS, "Data found successfully.",
					JsonResponse.STATUS_200);
		}
		return new JsonResponse(JsonResponse.RESULT_FAILED, "Data not found.", JsonResponse.STATUS_404);
	}

	public JsonResponse getOCRRequestData(String id) {
		SOCRRequestData ocrRequestdata = socrRequestDataRepository.findByTaxId(id);
		if (ocrRequestdata != null) {
			return new JsonResponse(ocrRequestdata, JsonResponse.RESULT_SUCCESS, "Data found successfully.",
					JsonResponse.STATUS_200);
		} else {
			return new JsonResponse(JsonResponse.RESULT_FAILED, "Data not found.", JsonResponse.STATUS_404);
		}
	}

	public OcrRequestDataDetail getDetail(String id, boolean mdi) {
		Optional<SOCRRequestData> socrRequestdata = socrRequestDataRepository.findByRequestId(id);
		if (socrRequestdata.isPresent()) {
			OcrRequestDataDetail response = new OcrRequestDataDetail(socrRequestdata.get());

			if (!socrRequestdata.get().getStage().equals(SOCRConstants.OCR_STAGE_PAGE_SEPERATION)
					&& !socrRequestdata.get().getStage().equals(SOCRConstants.OCR_STAGE_NEW)) {
				if (mdi) {
					Optional<MDIResponse> mdiResponse = mdiResponseRepository.findById(id);
					if (mdiResponse.isPresent()) {
						response.setMdiResponse(mdiResponse.get());
					}
				}
				Optional<SOCRResponse> socrResponse = socrResponseRepository.findById(id);
				if (socrResponse.isPresent()) {
					response.setSocrResponse(socrResponse.get());
				}
				List<OCRReqExecutionLog> ocrReqExecutionLog = ocrReqExecutionLogRepository.findByRequestId(id);
				if (ocrReqExecutionLog != null) {
					response.setLogs(ocrReqExecutionLog);
				}
			}
			return response;
		}
		return null;
	}

	public JsonResponse updateHeaderAndLineFields(String requestId, SOCRResponse socrResponse) {
		Optional<SOCRResponse> socrResponses = socrResponseRepository.findById(requestId);
		if (socrResponses.isPresent()) {
			SOCRResponse socrRes = socrResponses.get();
			socrRes.setHeaderFields(socrResponse.getHeaderFields());
			socrRes.setLineFields(socrResponse.getLineFields());
			socrRes.setCustomFields(socrResponse.getCustomFields());
			socrResponseRepository.save(socrRes);
			return new JsonResponse(socrResponses.get(), JsonResponse.RESULT_SUCCESS, JsonResponse.STATUS_200);

		}
		return new JsonResponse(JsonResponse.RESULT_FAILED, JsonResponse.STATUS_400);
	}

	public void lineItemMatchTest(String requestId, SOCRResponse socrResponse, List<String> purchaseOrderList, OcrProject ocrProject) {
		log.info("requestId: " + requestId);
		MatchedItems lineItemMatchTestResponse = null;
		MDIResponse mdiResponse = null;
		MdiResponsePreview mdiResponsePreview = null;
		Optional<SOCRRequestData> requestOpt = socrRequestDataRepository.findByRequestId(requestId);
		Optional<MDIResponse> mdiOpt = mdiResponseRepository.findById(requestId);
		Optional<MdiResponsePreview> mdiPreviewOpt = mdiResponsePreviewRepository.findById(requestId);
		String projectId = requestOpt.get().getProjectId();
		if (socrResponse != null && requestOpt.isPresent() && (mdiOpt.isPresent() || mdiPreviewOpt.isPresent())) {
			if (mdiOpt.isPresent()) {
				mdiResponse = mdiOpt.get();
			}
			if (mdiPreviewOpt.isPresent()) {
				mdiResponsePreview = mdiPreviewOpt.get();
			}
			List<SOCRResponseLineItem> lineFields = socrResponse.getLineFields();

			String content = "";
			if (mdiResponse != null) {
				content = mdiResponse.getContent();
			} else if (mdiResponsePreview != null) {
				content = mdiResponsePreview.getContent();
			}
			try {

				lineItemMatchTestResponse = openAIService.getLineItemMatchTestResponse(content, purchaseOrderList,
						projectId,requestId,ocrProject);
				if (lineItemMatchTestResponse != null) {
					updateLineFields(lineFields, lineItemMatchTestResponse, purchaseOrderList);
				}
				socrResponse.setLineFields(lineFields);
				socrResponseRepository.save(socrResponse);

			} catch (Exception e) {
				e.printStackTrace();
			}

		}
	}

	private void updateLineFields(List<SOCRResponseLineItem> lineFields, MatchedItems lineItemMatchTestResponse,
			List<String> purchaseOrderList) {
		List<LineItems> lineItemMatched = lineItemMatchTestResponse.getLineItems();

		for (String poNoTemp : purchaseOrderList) {
			Optional<PurchaseOrder> purchaseOrder = purchaseOrderRepository.findByPurchaseOrderNumber(poNoTemp);
			if (purchaseOrder.isPresent()) {
				List<POitmHelper> poitms = purchaseOrder.get().getPoitms();
				for (int a = 0; a < lineFields.size() && a < lineItemMatched.size(); a++) {
					updateFieldValues(lineFields.get(a), lineItemMatched.get(a).getPoItem(), poitms);
					SOCRResponseLineItem lineItem = lineFields.get(a);
					String lineNo = lineItemMatched.get(a).getPoItem();
					String identifiedPoNo = lineItemMatched.get(a).getPoNo();
					for (SOCRResponseField field : lineItem.getFields()) {
						if ("Position".equals(field.getName())) {
							field.setValue(lineNo);
							poitms.forEach(poitm -> {
								if (String.valueOf(poitm.getPO_LNE()).equals(lineNo)
										&& poNoTemp.equalsIgnoreCase(identifiedPoNo)) {
									lineItem.setPoItem(poitm);
									lineItem.setIdentifiedPoNo(identifiedPoNo);
								}
							});
						}
						if ("PONumber".equals(field.getName())) {
							field.setValue(identifiedPoNo);
						}
					}

				}
			}

		}

	}

	private boolean matchesPattern(String value, String description) {
		String regexPattern = description.replaceAll("\\s+", "\\\\s*");
		Pattern pattern = Pattern.compile(regexPattern);
		Matcher matcher = pattern.matcher(value);
		return matcher.find();
	}

	private void updateFieldValues(SOCRResponseLineItem lineItem, String lineNo, List<POitmHelper> poitms) {
		poitms.forEach(poitm -> {
			if (String.valueOf(poitm.getPO_LNE()).equals(lineNo)) {
				lineItem.setPoItem(poitm);
			}
		});

		lineItem.setLineNo(lineNo);
		lineItem.setMatched(true);
	}

	public void fraudDetection(String requestId, Optional<SOCRResponse> socrResponseOpt) {
		try {
			log.info("requestId: " + requestId);
			String vendorId = "";
			String content = "";
			SOCRResponse socrResponse = null;
			if (socrResponseOpt.isPresent()) {
				socrResponse = socrResponseOpt.get();
				List<SOCRResponseField> headerFields = socrResponse.getHeaderFields();
				for (SOCRResponseField field : headerFields) {
					if ("VendorId".equalsIgnoreCase(field.getName())) {
						vendorId = field.getValue();
						break;
					}
				}
			}
			Pageable pageable = PageRequest.of(0, 5, Sort.by(Sort.Direction.DESC, "analysisDate"));

			Page<SOCRResponse> page = socrResponseRepository.findByHeaderFieldsNameAndValue("VendorId", vendorId,
					pageable);

			List<SOCRResponse> last4Invoices = page.getContent().stream()
					.filter(response -> !response.getRequestId().equals(requestId)).collect(Collectors.toList());

			for (SOCRResponse response : last4Invoices) {
				Optional<SOCRRequestData> socOptional = socrRequestDataRepository
						.findByRequestId(response.getRequestId());
				DocumentHelper attachment = socOptional.get().getAttachment();
				log.info("attachment {}", attachment);
			}
			List<AICriteria> aiCriterias = aiCriteriaRepository.findAll();
			List<String> criteriaList = null;
			List<String> promptList = null;
			for (AICriteria criteria : aiCriterias) {
				criteriaList = criteria.getCriteria();
				promptList = criteria.getPrompt();
				break;
			}
			Optional<MDIResponse> mdiOpt = mdiResponseRepository.findById(requestId);
			Optional<MdiResponsePreview> mdiPreviewOpt = mdiResponsePreviewRepository.findById(requestId);
			if (!mdiOpt.isPresent() || !mdiPreviewOpt.isPresent()) {
				return;
			}
			MDIResponse mdiResponse = mdiOpt.get();
			MdiResponsePreview mdiResponsePreview = mdiPreviewOpt.get();
			String invoiceContent = "";
			if (mdiResponse != null) {
				invoiceContent = mdiResponse.getContent();
			} else if (mdiResponsePreview != null) {
				invoiceContent = mdiResponsePreview.getContent();
			}

			CompletionRequestDTO completionRequestDTO = new CompletionRequestDTO();
			completionRequestDTO.setResponse_format(new ResponseFormat("json_object"));
			completionRequestDTO.setTemperature(0.1);
			List<Message> messages = new ArrayList<>();
			for (String s : promptList) {
				if (s.contains("{{evidence_invoices}}")) {
					s = s.replace("{{evidence_invoices}}", last4Invoices.toString());
				} else if (s.contains("{{evidence_criterias}}")) {
					s = s.replace("{{evidence_criterias}}", criteriaList.toString());
				} else if (s.contains("{{input_invoice}}")) {
					s = s.replace("{{input_invoice}}", invoiceContent);
				}
				System.out.println(s);
				messages.add(new Message("system", s));
			}

			completionRequestDTO.setMessages(messages);
			CompletionResponseDTO completionResponseDTO = azureOpenAiService.generateCompletion("gpt-4o-mini",
					completionRequestDTO);

			content = completionResponseDTO.getChoices().get(0).getMessage().getContent();
			socrResponse.setFraudDetection(content);
			socrResponseRepository.save(socrResponse);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public String nonPoVendorIdDetection(String topVendors, String invoiceContent, boolean isCostCenter, Optional<OcrProject> ocrProject, String requestId)
			throws Exception {
		CompletionRequestDTO completionRequestDTO = new CompletionRequestDTO();
		Optional<RfpAiPromptConfig> rfpAiPromptConfigOpt = null;

		if (isCostCenter)
			rfpAiPromptConfigOpt = rfpAiPromptConfigRepository.findByName("COST_CENTER");
		else
			rfpAiPromptConfigOpt = rfpAiPromptConfigRepository.findByName("VENDOR_DETERMINATION");

		if (rfpAiPromptConfigOpt.isEmpty())
			throw new Exception("Prompt Not configured");

		RfpAiPromptConfig rfpAiPromptConfig = rfpAiPromptConfigOpt.get();
		completionRequestDTO.setResponse_format(new ResponseFormat(rfpAiPromptConfig.getResponseFormat()));
		completionRequestDTO.setTemperature(rfpAiPromptConfig.getTemperature());
		List<Message> messages = new ArrayList<>();
		for (String s : rfpAiPromptConfig.getMetaPrompt()) {
			messages.add(new Message("system", s));
		}
		for (String s : rfpAiPromptConfig.getContextDetails()) {
			messages.add(new Message("system", s));
		}
		for (String s : rfpAiPromptConfig.getResponseFormatDetails()) {
			messages.add(new Message("system", s));
		}
		for (String s : rfpAiPromptConfig.getUserPrompt()) {
			messages.add(new Message("system", s));
		}

		if (isCostCenter) {
			messages.add(new Message("system",
					"here is the content of the invoice kindly go through it thoroughly: " + invoiceContent));
			messages.add(new Message("system", "Now here are the top 10 locations : " + topVendors));
		}

		messages.add(new Message("system",
				"here is the content of the invoice kindly go through it thoroughly: " + invoiceContent));
		messages.add(new Message("system", "Now here are the top 10 similar vendors : " + topVendors));

		completionRequestDTO.setMessages(messages);

		CompletionResponseDTO completionResponseDTO = azureOpenAiService.generateCompletion("gpt-4o-mini",
				completionRequestDTO);
		ObjectMapper objectMapper = new ObjectMapper();
		String content2 = completionResponseDTO.getChoices().get(0).getMessage().getContent();

		System.out.println(content2);
		if(ocrProject.isPresent() && ocrProject.get().isShowLlmLogs()){
			ObjectMapper mapper = new ObjectMapper();
			String request = mapper.writeValueAsString(completionRequestDTO);
			String response = mapper.writeValueAsString(completionResponseDTO);
			LLMLogs llmLogs = new LLMLogs(isCostCenter ? "COST_CENTER" : "VENDOR_DETERMINATION", request, response);
			llmLoggingService.saveLogs(requestId,llmLogs);
		}

		JsonNode jsonNode = objectMapper.readTree(content2);
		if (isCostCenter) {
			String costCenter = jsonNode.get("CostCenter").asText();
			return costCenter.equals("null") ? "" : costCenter;
		}
		String vendorId = jsonNode.get("VendorId").asText();
		return vendorId.equals("null") ? "" : vendorId;
	}

	public String detemineVendor(MDIResponse mdiResponse,Optional<OcrProject> ocrProject) throws Exception {
		MongoDatabase database = mongoClient.getDatabase(openaidb);
		MongoCollection<Document> collection = database.getCollection("VectorDocuments");
		int numCandidates = 100;
		int limit = 10;
		Document filter = null;
		String gst = "";
		String vendorAddress = "";
		String vendorName = "";
		filter = new Document("$and",
				Arrays.asList(new Document("siteId", new Document("$in", Collections.singletonList("vendor")))));
		String invoiceContent = mdiResponse.getContent();
		List<DocumentDto> documents2 = mdiResponse.getDocuments();
		for (DocumentDto dto : documents2) {
			Fields fields = dto.getFields();
			vendorAddress = fields.getVendorAddress().getContent();
			if (fields.getVendorAddressRecipient() != null && fields.getVendorAddressRecipient().getContent() != null) {
				vendorName = fields.getVendorAddressRecipient().getContent();
			} else if (fields.getVendorName() != null && fields.getVendorName().getContent() != null) {
				vendorName = fields.getVendorName().getContent();
			}
		}
		List<KeyValuePair> keyValuePairs = mdiResponse.getKeyValuePairs();
		for (KeyValuePair key : keyValuePairs) {
			if (key.getKey().getContent().equals("GST.No.")) {
				gst = key.getValue().getContent();
				break;
			}
		}
		if(!vendorName.isEmpty() && vendorAddress != null) {
			String query = "VendorName :" + vendorName + ", VendorAddress : " + vendorAddress + "Vendor GST no. : " + gst;
			List<Double> queryEmbeddings = azureOpenAiService.generateEmbedding("text-embedding-3-small", query).getData()
					.get(0).getEmbedding();
			Bson vectorSearchStage = new Document("$vectorSearch",
					new Document().append("index", "vector_index").append("path", "embeddings").append("filter", filter)
							.append("queryVector", queryEmbeddings).append("numCandidates", numCandidates)
							.append("limit", limit));
			List<Bson> aggregationPipeline = Collections.singletonList(vectorSearchStage);
			AggregateIterable<Document> result = collection.aggregate(aggregationPipeline);
			List<VectorDocuments> documents = new ArrayList<>();
			for (var doc : result) {
				JSONObject jsonObject = JSONObject.parseObject(doc.toJson());

				VectorDocuments vectorDocuments = new VectorDocuments();
				vectorDocuments.setDocumentId(jsonObject.getString("documentId"));
				vectorDocuments.setDocumentContent(jsonObject.getString("documentContent"));
				vectorDocuments.setPage(jsonObject.getInteger("page"));

				String oId = jsonObject.getString("_id");

				vectorDocuments.setId(oId);
				documents.add(vectorDocuments);
			}
			log.info(documents.toString());
			return nonPoVendorIdDetection(documents.toString(), invoiceContent, false, ocrProject, mdiResponse.getRequestId());
		}
		return "";

	}

	public String detemineVendor(MdiResponsePreview mdiResponse, Optional<OcrProject> ocrProject) throws Exception {
		MongoDatabase database = mongoClient.getDatabase(openaidb);
		MongoCollection<Document> collection = database.getCollection("VectorDocuments");
		int numCandidates = 100;
		int limit = 10;
		Document filter = null;
		String gst = "";
		String vendorAddress = "";
		String vendorName = "";
		filter = new Document("$and",
				Arrays.asList(new Document("siteId", new Document("$in", Collections.singletonList("vendor")))));
		String invoiceContent = mdiResponse.getContent();
		List<com.smartdocs.socr.preview.dto.DocumentDto> documents2 = mdiResponse.getDocuments();
		for (com.smartdocs.socr.preview.dto.DocumentDto dto : documents2) {
			com.smartdocs.socr.preview.dto.Fields fields = dto.getFields();
			vendorAddress = fields.getVendorAddress().getContent();
			if (fields.getVendorAddressRecipient() != null && fields.getVendorAddressRecipient().getContent() != null) {
				vendorName = fields.getVendorAddressRecipient().getContent();
			} else if (fields.getVendorName() != null && fields.getVendorName().getContent() != null) {
				vendorName = fields.getVendorName().getContent();
			}
		}
		List<com.smartdocs.socr.preview.dto.KeyValuePair> keyValuePairs = mdiResponse.getKeyValuePairs();
		for (com.smartdocs.socr.preview.dto.KeyValuePair key : keyValuePairs) {
			if (key.getKey().getContent().equals("GST.No.")) {
				gst = key.getValue().getContent();
				break;
			}
		}
		if(!vendorName.isEmpty() && vendorAddress != null){
			String query = "VendorName :" + vendorName + ", VendorAddress : " + vendorAddress + "Vendor GST no. : " + gst;
			List<Double> queryEmbeddings = azureOpenAiService.generateEmbedding("text-embedding-3-small", query).getData()
					.get(0).getEmbedding();
			Bson vectorSearchStage = new Document("$vectorSearch",
					new Document().append("index", "vector_index").append("path", "embeddings").append("filter", filter)
							.append("queryVector", queryEmbeddings).append("numCandidates", numCandidates)
							.append("limit", limit));
			List<Bson> aggregationPipeline = Collections.singletonList(vectorSearchStage);
			AggregateIterable<Document> result = collection.aggregate(aggregationPipeline);
			List<VectorDocuments> documents = new ArrayList<>();
			for (var doc : result) {
				JSONObject jsonObject = JSONObject.parseObject(doc.toJson());

				VectorDocuments vectorDocuments = new VectorDocuments();
				vectorDocuments.setDocumentId(jsonObject.getString("documentId"));
				vectorDocuments.setDocumentContent(jsonObject.getString("documentContent"));
				vectorDocuments.setPage(jsonObject.getInteger("page"));

				String oId = jsonObject.getString("_id");

				vectorDocuments.setId(oId);
				documents.add(vectorDocuments);
			}
			log.info(documents.toString());
			return nonPoVendorIdDetection(documents.toString(), invoiceContent, false, ocrProject, mdiResponse.getRequestId());
		}
		return "";
	}

	public String getSyncData(String requestId, HttpServletResponse response) {
		Optional<SOCRRequestData> socrRequestData = socrRequestDataRepository.findByRequestId(requestId);
		if (socrRequestData.isPresent()) {
			try {
				SOCRDocumentReceive respx = xmlDownloadService.getSyncData(socrRequestData.get());
				JAXBContext jaxbContext = JAXBContext.newInstance(SOCRDocumentReceive.class);
				Marshaller jaxbMarshaller = jaxbContext.createMarshaller();
				jaxbMarshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);
				StringWriter sw = new StringWriter();
				jaxbMarshaller.marshal(respx, sw);
				return sw.toString();
			} catch (Exception e) {
				log.error("Error occurred", e.getMessage());
				response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
			}
		}
		return null;

	}

	public Map<String, Set<String>> getMultiFieldIdentified(String requestId) {

		log.info("requestId: " + requestId);
		String po = null;
		String grn = null;
		String invoiceContent = "";
		MDIResponse mdiResponse = null;
		MdiResponsePreview mdiResponsePreview = null;
		Map<String, Set<String>> finalResponse = new HashMap<>();
		Optional<SOCRResponse> socrResponseOpt = socrResponseRepository.findById(requestId);
		Optional<SOCRRequestData> requestOpt = socrRequestDataRepository.findByRequestId(requestId);
		Optional<MDIResponse> mdiOpt = mdiResponseRepository.findById(requestId);
		Optional<MdiResponsePreview> mdiPreviewOpt = mdiResponsePreviewRepository.findById(requestId);
		if (socrResponseOpt.isPresent() && requestOpt.isPresent()
				&& (mdiOpt.isPresent() || mdiPreviewOpt.isPresent())) {
			SOCRResponse socrResponse = socrResponseOpt.get();
			String projectId = requestOpt.get().getProjectId();
			OcrProject ocrProject = ocrProjectRepository.findById(projectId).get();
			List<String> poStartList = ocrProject.getPoStartsWith();
			List<String> grnStartList = ocrProject.getGrnStartsWith();
			if (mdiOpt.isPresent()) {
				mdiResponse = mdiOpt.get();
			}
			if (mdiPreviewOpt.isPresent()) {
				mdiResponsePreview = mdiPreviewOpt.get();
			}

			List<SOCRResponseField> headerFields = socrResponse.getHeaderFields();
			if (mdiResponse != null) {
				invoiceContent = mdiResponse.getContent();
			} else if (mdiResponsePreview != null) {
				invoiceContent = mdiResponsePreview.getContent();
			}
			for (SOCRResponseField field : headerFields) {
				if ("PurchaseOrder".equalsIgnoreCase(field.getName()))
					po = field.getValue();
				if ("GRN".equalsIgnoreCase(field.getName()))
					grn = field.getValue();
				if (po != null && grn != null)
					break;
			}
			if (po != null) {
				String pattern = generateGeneralRegex(po);
				Pattern regexPattern = Pattern.compile(pattern);
				Matcher matcher = regexPattern.matcher(invoiceContent);
				log.info("Generated Regex: " + pattern);
				Set<String> responsePos = new HashSet<>();
				responsePos.add(po);
				if (poStartList != null) {
					for (String poStart : poStartList) {
						matcher.reset();
						while (matcher.find()) {
							String match = matcher.group();
							if (match.startsWith(poStart)) {
								responsePos.add(match);
							}
						}
					}
				}
				finalResponse.put("po", responsePos);
			}

			if (grn != null) {
				String pattern = generateGeneralRegex(grn);
				Pattern regexPattern = Pattern.compile(pattern);
				Matcher matcher = regexPattern.matcher(invoiceContent);
				log.info("Generated Regex: " + pattern);
				Set<String> responseGrns = new HashSet<>();
				if (grnStartList != null) {
					for (String grnStart : grnStartList) {
						matcher.reset();
						while (matcher.find()) {
							String match = matcher.group();
							if (match.startsWith(grnStart)) {
								responseGrns.add(match);
							}
						}
					}
				}
				finalResponse.put("po", responseGrns);
			}

		}
		return finalResponse;
	}

	public String generateGeneralRegex(String inputString) {
		StringBuilder regexBuilder = new StringBuilder();

		for (char ch : inputString.toCharArray()) {
			if (Character.isDigit(ch)) {

				regexBuilder.append("\\d");
			} else if (Character.isLetter(ch)) {

				regexBuilder.append("\\w");
			} else {

				regexBuilder.append(Pattern.quote(String.valueOf(ch)));
			}
		}

		return regexBuilder.toString();
	}

	public void matchLineItemGLAccounts(String requestId, Optional<SOCRResponse> socrOptional) {
		if (socrOptional.isPresent()) {
			SOCRResponse socrResponse = socrOptional.get();
			List<SOCRResponseLineItem> lineFields = socrResponse.getLineFields();
			try {
				Map<String, List<String>> testResponse = openAIService
						.matchGlAccounts(s1GLAccountRepository.findByAiEnableAndLogicalSystem(true, "A11"), lineFields);
				List<String> glCodes = testResponse.get("finalResponse");
				updateLineFieldsForGlAccount(glCodes, lineFields);
				System.out.println(lineFields);
				socrResponse.setLineFields(lineFields);
				socrResponseRepository.save(socrResponse);
			} catch (Exception e) {
				e.printStackTrace();
			}
		}

	}

	private void updateLineFieldsForGlAccount(List<String> glCodes, List<SOCRResponseLineItem> lineFields) {
		int glCodeIndex = 0;
		for (SOCRResponseLineItem lineItem : lineFields) {
			for (SOCRResponseField field : lineItem.getFields()) {
				if ("GLCode".equals(field.getName())) {
					if (glCodeIndex < glCodes.size()) {
						field.setValue(glCodes.get(glCodeIndex));
						lineItem.setGlCode(glCodes.get(glCodeIndex));
						glCodeIndex++;
					} else {
						field.setValue("");
					}
				}
			}
		}
	}

	public String determineCostCenter(Optional<MDIResponse> mdiResponse, Optional<OcrProject> ocrProject) throws Exception {

		MongoDatabase database = mongoClient.getDatabase(openaidb);
		MongoCollection<Document> collection = database.getCollection("VectorDocuments");
		int numCandidates = 100;
		int limit = 10;
		Document filter = null;

		String vendorAddress = "";

		filter = new Document("$and",
				Arrays.asList(new Document("siteId", new Document("$in", Collections.singletonList("CostCenter")))));
		String invoiceContent = mdiResponse.get().getContent();
		List<DocumentDto> documents2 = mdiResponse.get().getDocuments();
		for (DocumentDto dto : documents2) {
			Fields fields = dto.getFields();
			vendorAddress = fields.getBillingAddress().getContent();

		}

		String query = " Billing Address : " + vendorAddress;
		List<Double> queryEmbeddings = azureOpenAiService.generateEmbedding("text-embedding-3-small", query).getData()
				.get(0).getEmbedding();
		Bson vectorSearchStage = new Document("$vectorSearch",
				new Document().append("index", "vector_index").append("path", "embeddings").append("filter", filter)
						.append("queryVector", queryEmbeddings).append("numCandidates", numCandidates)
						.append("limit", limit));
		List<Bson> aggregationPipeline = Collections.singletonList(vectorSearchStage);
		AggregateIterable<Document> result = collection.aggregate(aggregationPipeline);
		List<VectorDocuments> documents = new ArrayList<>();
		for (var doc : result) {
			JSONObject jsonObject = JSONObject.parseObject(doc.toJson());

			VectorDocuments vectorDocuments = new VectorDocuments();

			vectorDocuments.setDocumentContent(jsonObject.getString("documentContent"));

			documents.add(vectorDocuments);
		}
		System.out.println(documents.toString());
		return nonPoVendorIdDetection(documents.toString(), invoiceContent, true, ocrProject, mdiResponse.get().getRequestId());

	}

	public void GlCostIdentification(String requestId, Optional<SOCRResponse> socrResponseOpt, Optional<OcrProject> ocrProject) {
		try {
			log.info("requestId: " + requestId);
			String vendorId = "";
			String content = "";
			SOCRResponse socrResponse = null;
			if (socrResponseOpt.isPresent()) {
				socrResponse = socrResponseOpt.get();
				List<SOCRResponseField> headerFields = socrResponse.getHeaderFields();
				for (SOCRResponseField field : headerFields) {
					if ("VendorId".equalsIgnoreCase(field.getName())) {
						vendorId = field.getValue();
						break;
					}
				}
			}
			List<Invoice> lastPostedData = s1InvoiceRepository.findTop10BySupplierIdOrderBySAPSynchDateDesc(vendorId);

			if (lastPostedData == null || lastPostedData.isEmpty()) {
				return;
			}

			Pageable pageable = PageRequest.of(0, 10, Sort.by(Sort.Direction.DESC, "analysisDate"));

			List<InvoiceBuffer> last10InvoiceData = s1InvoiceBufferRepository
					.findTop10ByVendorIdAndStatusOrderByCreatedDateDesc(vendorId);

			Optional<MDIResponse> mdiOpt = mdiResponseRepository.findById(requestId);
			Optional<MdiResponsePreview> mdiPreviewOpt = mdiResponsePreviewRepository.findById(requestId);
			MDIResponse mdiResponse = null;
			MdiResponsePreview mdiResponsePreview = null;
			if (mdiOpt.isPresent()) {
				mdiResponse = mdiOpt.get();
			} else if (mdiPreviewOpt.isPresent()) {
				mdiResponsePreview = mdiPreviewOpt.get();
			}

			String invoiceContent = "";
			if (mdiResponse != null) {
				invoiceContent = mdiResponse.getContent();
			} else if (mdiResponsePreview != null) {
				invoiceContent = mdiResponsePreview.getContent();
			}

			CompletionRequestDTO completionRequestDTO = new CompletionRequestDTO();
			Optional<RfpAiPromptConfig> rfpAiPromptConfigOpt = rfpAiPromptConfigRepository
					.findByName("GL_COSTCENTER_AUTOCODING");
			if (rfpAiPromptConfigOpt.isEmpty()) {
				throw new Exception("No prompt configured for GL_COSTCENTER_AUTOCODING");
			}
			RfpAiPromptConfig rfpAiPromptConfig = rfpAiPromptConfigOpt.get();
			List<Message> messages = new ArrayList<>();
			completionRequestDTO.setResponse_format(new ResponseFormat(rfpAiPromptConfig.getResponseFormat()));
			completionRequestDTO.setTemperature(rfpAiPromptConfig.getTemperature());
			List<String> metaPrompt = rfpAiPromptConfig.getMetaPrompt();
			for (String s : metaPrompt) {
				messages.add(new Message("system", s));
			}
			StringBuilder sb = new StringBuilder();

			Map<String, Invoice> hm = new HashMap<>();
			for (Invoice in : lastPostedData) {
				hm.put(Long.toString(in.getSspInvoiceReferenceNo()), in);
			}
			for (InvoiceBuffer ib : last10InvoiceData) {
				if (hm.containsKey(ib.getSspInvoiceReferenceNo())) {
					sb.append("input: "+ makeLineItemStringForAI(ib.getInvoiceitems()) +"\n");
					sb.append("output: " + makeLineItemStringForAI(hm.get(ib.getSspInvoiceReferenceNo()).getInvoiceitems()));
				}
			}

			sb.append("input: + " + invoiceContent);
			sb.append("Answer: You need to give answer for this input only");

			List<String> contextDetails = rfpAiPromptConfig.getContextDetails();
			List<GLAccount> glAccounts = s1GLAccountRepository.findAll();
			StringBuilder sb2 = new StringBuilder();
			for(GLAccount gl : glAccounts) {
				sb2.append("accountNo : " +gl.getAccountNo()+"\ndescription : " +gl.getDescription());			
			}
			messages.add(new Message("system", contextDetails.get(0) + sb2.toString()));
			List<CostCenter> costCenters = costCenterRepository.findAll();
			StringBuilder costCenter = new StringBuilder();
			for (CostCenter cs : costCenters) {
				costCenter.append("cost center code" + cs.getCenterCode() + "\n costCenter company code:  "
						+ cs.getCompanyCode() + "\n costcenter description: " + cs.getDescription());
			}
			messages.add(new Message("system", contextDetails.get(1) + costCenter.toString()));

			messages.add(new Message("system", sb.toString()));
			for (String s : rfpAiPromptConfig.getResponseFormatDetails()) {
				messages.add(new Message("system", s));
			}
			completionRequestDTO.setMessages(messages);
			CompletionResponseDTO completionReponse = azureOpenAiService.generateCompletion("gpt-4o-mini",
					completionRequestDTO);
			String gptResponse = completionReponse.getChoices().get(0).getMessage().getContent();
			System.out.println(gptResponse);
			if(ocrProject.isPresent() && ocrProject.get().isShowLlmLogs()){
				ObjectMapper mapper = new ObjectMapper();
				String request = mapper.writeValueAsString(completionRequestDTO);
				String response = mapper.writeValueAsString(completionReponse);
				LLMLogs llmLogs = new LLMLogs("GL_COSTCENTER_AUTOCODING", request, response);
				llmLoggingService.saveLogs(requestId,llmLogs);
			}
			ObjectMapper objectMapper = new ObjectMapper();
			LineItemsWrapper lineItemsWrapper = objectMapper.readValue(gptResponse, LineItemsWrapper.class);
			System.out.println(lineItemsWrapper.toString());

			updateLineFieldsForGlAccountAndCostCenter(lineItemsWrapper.getLineItems(), socrResponse.getLineFields());

			socrResponse.setLineFields(socrResponse.getLineFields());
			socrResponseRepository.save(socrResponse);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return;
	}

	private void updateLineFieldsForGlAccountAndCostCenter(List<LineItem> glCodeLineItems,
			List<SOCRResponseLineItem> lineFields) {
		for (SOCRResponseLineItem lineItem : lineFields) {
			for (LineItem glLineItem : glCodeLineItems) {
				SOCRResponseField descriptionField = findFieldByName(lineItem, "Description");
			    String glDescription = glLineItem.getDescription();
				
				if (descriptionField != null) {
					String regex = glDescription.replaceAll("\\s*-\\s*", "\\\\s*-?\\\\s*"); 
				    Pattern pattern = Pattern.compile(regex, Pattern.DOTALL);
				    Matcher matcher = pattern.matcher(descriptionField.getValue());
				    if(matcher != null) {
						updateFieldByName(lineItem, "GLCode", glLineItem.getGlAccount());
						updateFieldByName(lineItem, "CostCenter", glLineItem.getCostCenter());
	
						lineItem.setGlCode(glLineItem.getGlAccount());
						lineItem.setCostCenter(glLineItem.getCostCenter());
						break;
				    }
				}
			}
		}
	}

	private SOCRResponseField findFieldByName(SOCRResponseLineItem lineItem, String fieldName) {
		for (SOCRResponseField field : lineItem.getFields()) {
			if (fieldName.equals(field.getName())) {
				return field;
			}
		}
		return null;
	}

	private void updateFieldByName(SOCRResponseLineItem lineItem, String fieldName, String value) {
		SOCRResponseField field = findFieldByName(lineItem, fieldName);
		if (field != null) {
			field.setValue(value);
		}
	}

	public String makeLineItemStringForAI(List<com.smartdocs.model.helper.LineItems> lineItems) {
	    StringBuilder response = new StringBuilder();
	    for (com.smartdocs.model.helper.LineItems li : lineItems) {
	        response.append(String.format(
	                "poLineNumber: %s\nunitPrice: %.2f\nmaterialDescription: %s\nglAccountCode: %s\ncostCenter: %s\n",
	                li.getPoLineNumber(),
	                li.getUnitPrice(),
	                li.getMaterialDescription(),
	                li.getGlAccountCode(),
	                li.getCostCenter()
	        ));
	    }
	    return response.toString();
	}

	public void grMatchLineItems(String requestId, SOCRResponse socrResponse, String poNumber, OcrProject ocrProject) {
		MatchedGRItems result = null;

		List<GRItemTable> goodReceipts = getGoodReceipts(poNumber, socrResponse);
		if (goodReceipts.isEmpty()) {
			log.warn("No Good Receipts found for PO: " + poNumber);
			return;
		}

		Optional<RfpAiPromptConfig> rfpAiPromptConfigOptional = rfpAiPromptConfigRepository.findByName("LINE_ITEM_MATCH_GR");
		if (rfpAiPromptConfigOptional.isEmpty()) {
			log.warn("LINE_ITEM_MATCH_GR -->> PROMPT NOT CONFIGURED.");
			return;
		}

		RfpAiPromptConfig rfpAiPromptConfig = rfpAiPromptConfigOptional.get();
		CompletionRequestDTO completionRequestDTO = new CompletionRequestDTO();
		completionRequestDTO.setTemperature(rfpAiPromptConfig.getTemperature());
		completionRequestDTO.setResponse_format(new ResponseFormat("json_object"));

		List<Message> messages = new ArrayList<>();

		for (String meta : rfpAiPromptConfig.getMetaPrompt()) {
			messages.add(new Message("system", meta));
		}

		StringBuilder invoiceSection = new StringBuilder();
		invoiceSection.append(rfpAiPromptConfig.getContextDetails().get(0)).append("\n");

		List<SOCRResponseLineItem> lineFields = socrResponse.getLineFields().stream()
				.filter(SOCRResponseLineItem::isMatched)
				.collect(Collectors.toList());

		for (SOCRResponseLineItem line : lineFields) {
			invoiceSection.append(line.toString()).append("\n");
		}
		messages.add(new Message("system", invoiceSection.toString().trim()));

		StringBuilder grSection = new StringBuilder();
		grSection.append(rfpAiPromptConfig.getContextDetails().get(1)).append("\n");

		for (GRItemTable gr : goodReceipts) {
			grSection.append(gr.toString()).append("\n");
		}
		messages.add(new Message("system", grSection.toString().trim()));

		StringBuilder ruleSection = new StringBuilder();
		for (String rule : rfpAiPromptConfig.getResponseFormatDetails()) {
			ruleSection.append(rule).append("\n");
		}
		messages.add(new Message("system", ruleSection.toString().trim()));

		if (!rfpAiPromptConfig.getUserPrompt().isEmpty()) {
			StringBuilder userPrompt = new StringBuilder();
			for (String s : rfpAiPromptConfig.getUserPrompt()) {
				userPrompt.append(s).append("\n");
			}
			messages.add(new Message("user", userPrompt.toString().trim()));
		}
		completionRequestDTO.setMessages(messages);

		try {
			CompletionResponseDTO completionReponse = azureOpenAiService.generateCompletion("gpt-4o-mini",
					completionRequestDTO);
			String gptResponse = completionReponse.getChoices().get(0).getMessage().getContent();
			ObjectMapper objectMapper = new ObjectMapper();
			result = objectMapper.readValue(gptResponse, MatchedGRItems.class);
			if (result != null) {
				updateLineFields(lineFields, result);
			}
			if(ocrProject.isShowLlmLogs()){
				ObjectMapper mapper = new ObjectMapper();
				String request = mapper.writeValueAsString(completionRequestDTO);
				String response = objectMapper.writeValueAsString(completionReponse);
				LLMLogs llmLogs = new LLMLogs("LINE_ITEM_MATCH_GR", request, response);
				llmLoggingService.saveLogs(requestId,llmLogs);
			}
			socrResponse.setLineFields(lineFields);
			socrResponseRepository.save(socrResponse);
		}
		catch (Exception e){
			e.printStackTrace();
		}

	}

	public List<GRItemTable> getGoodReceipts(String poNumber, SOCRResponse socrResponse) {

		Set<Integer> poLineNumbers = socrResponse.getLineFields().stream()
				.filter(lineItem -> lineItem.getPoItem() != null && lineItem.getPoItem().getPO_LNE() != null)
				.map(lineItem -> lineItem.getPoItem().getPO_LNE())
				.collect(Collectors.toSet());


		Map<String, GRItemTable> grMap = goodReceiptDao.getInvoiceLineItemView(poNumber).stream()
				.filter(gr -> gr != null && gr.getItems() != null)
				.collect(Collectors.toMap(
						gr -> gr.getGrNo() + "_" + gr.getItems().getGR_ITEM_NO(),
						gr -> gr
				));
		System.out.println("grMap: " + grMap);
		List<Invoice> invoices = s1InvoiceRepository.findByPoNumberAndStatusNotIn(
						poNumber,
						List.of("Posted","CANCELED","DRAFT")
				).stream()
				.toList();
		System.out.println("invoices: " + invoices);

		for (Invoice invoice : invoices) {
			for (com.smartdocs.model.helper.LineItems item : invoice.getInvoiceitems()) {
				if (item.isGrMatched() && item.getGrnNo() != null && item.getGrsesLineNo() != null) {
					String key = item.getGrnNo() + "_" + item.getGrsesLineNo();
					GRItemTable grItem = grMap.get(key);
					if (grItem != null) {
						GRItm grLine = grItem.getItems();
						double remainingQty = grLine.getQTY() - item.getQuantity();
						grLine.setQTY(remainingQty);
					}
				}
			}
		}

		return grMap.values().stream()
				.filter(gr -> {
					GRItm item = gr.getItems();
					boolean poItemMatches = false;
					try {
						if (item.getPO_ITEM() != null) {
							int poItem = Integer.parseInt(item.getPO_ITEM());
							poItemMatches = poLineNumbers.contains(poItem);
						}
					} catch (NumberFormatException e) {
                        log.warn("Invalid PO_ITEM format in GRItemTable: {}", item.getPO_ITEM(), e);
					}
					return poItemMatches && item.getQTY() > 0 && (item.getQTY() - item.getCONSUMED_QTY()) > 0;
				})
				.collect(Collectors.toList());
	}

	private void updateLineFields(List<SOCRResponseLineItem> lineFields, MatchedGRItems result) {

		List<GRData> lineItemMatched = result.getMatches();
		if (lineItemMatched == null || lineItemMatched.isEmpty()) {
			return;
		}

		Map<String, SOCRResponseLineItem> lineItemMap = lineFields.stream()
				.collect(Collectors.toMap(SOCRResponseLineItem::getLineNo, Function.identity()));

		List<SOCRResponseLineItem> expandedLineItems = new ArrayList<>();

		for (GRData match : lineItemMatched) {
			String invLineId = match.getInvLineId();
			SOCRResponseLineItem originalLine = lineItemMap.get(invLineId);

			if (originalLine == null) {
				continue;
			}

			// Handle unmatched case
			if ("Unmatched".equalsIgnoreCase(match.getMatchType())) {
				originalLine.setGrData(Collections.emptyList());
				expandedLineItems.add(originalLine);
				continue;
			}

			// Handle matched case
			List<MatchedGR> matchedGRs = match.getMatchedGRs();
			if (matchedGRs == null || matchedGRs.isEmpty()) {
				originalLine.setGrData(Collections.emptyList());
				expandedLineItems.add(originalLine);
				continue;
			}

			for (int i = 0; i < matchedGRs.size(); i++) {
				MatchedGR gr = matchedGRs.get(i);

				SOCRResponseLineItem newLine = cloneLineItem(originalLine);

				newLine.setGrData(Collections.singletonList(gr));

				for (SOCRResponseField field : newLine.getFields()) {
					switch (field.getName()) {
						case "Quantity" -> field.setValue(String.valueOf(gr.getQty()));
						case "GR Line" -> field.setValue(gr.getGrItemNo());
						case "GR No" -> field.setValue(gr.getGrNo());
					}
				}

				expandedLineItems.add(newLine);
			}
		}
		lineFields.clear();
		lineFields.addAll(expandedLineItems);
	}


	private SOCRResponseLineItem cloneLineItem(SOCRResponseLineItem original) {
		try {
			ObjectMapper mapper = new ObjectMapper();
			String json = mapper.writeValueAsString(original);
			return mapper.readValue(json, SOCRResponseLineItem.class);
		} catch (Exception e) {
			throw new RuntimeException("Failed to clone line item", e);
		}
	}


	public void applyVendorSpecificRules(SOCRResponse socrResponse, OcrProject ocrProject) throws Exception {
		MDIResponse mdiResponse = mdiResponseRepository.findById(socrResponse.getRequestId()).orElse(null);
		MdiResponsePreview mdiResponsePreview = mdiResponsePreviewRepository.findById(socrResponse.getRequestId()).orElse(null);

        String vendorId="";
		for (SOCRResponseField field : socrResponse.getHeaderFields()) {
			if(("VendorId").equalsIgnoreCase(field.getName())) {
				vendorId = field.getValue();
				break;
			}
		}
		List<LlmRules> llmRules = new ArrayList<>();
		if(vendorId != null && !vendorId.isEmpty()) {
			llmRules = llmRulesService.getRuleByProjectAndVendor(ocrProject.getProjectId(), vendorId);
		}
		if(llmRules == null || llmRules.isEmpty()){
			llmRules = llmRulesService.getRuleByProjectAndVendor(ocrProject.getProjectId(), "*");
		}
		if (llmRules == null || llmRules.isEmpty()) return;

		Optional<RfpAiPromptConfig> rfpAiPromptConfigOpt = rfpAiPromptConfigRepository
				.findByName("LLM_RECOGNITION_RULES");
		if (rfpAiPromptConfigOpt.isEmpty()) return;
		RfpAiPromptConfig rfpAiPromptConfig = rfpAiPromptConfigOpt.get();

		for (LlmRules rule : llmRules) {
			if (rule.getUserPrompt() == null || rule.getUserPrompt().isEmpty()) continue;

			List<Message> messages = new ArrayList<>();

			CompletionRequestDTO completionRequestDTO = new CompletionRequestDTO();

			completionRequestDTO.setResponse_format(new ResponseFormat(rfpAiPromptConfig.getResponseFormat()));
			completionRequestDTO.setTemperature(rfpAiPromptConfig.getTemperature());
			List<String> metaPrompt = rfpAiPromptConfig.getMetaPrompt();
			for (String s : metaPrompt) {
				messages.add(new Message("system", s));
			}
			for (String s : rfpAiPromptConfig.getContextDetails()) {
				messages.add(new Message("system", s));
			}
			for (String s : rfpAiPromptConfig.getResponseFormatDetails()) {
				messages.add(new Message("system", s));
			}
			if (mdiResponse != null) {
				messages.add(new Message("system", "here is invoice content: " + mdiResponse.getContent()));
			}
			if (mdiResponsePreview != null) {
				messages.add(new Message("system", "here is invoice content: " + mdiResponsePreview.getContent()));
			}
			messages.add(new Message("system", "here are all the header fields: " + getAllHeaderFields(socrResponse.getHeaderFields())));

			if (rule.isLineEnabled()) {
				messages.add(new Message("system", "here are all the line fields: " + getAllLineFields(socrResponse.getLineFields())));
			}
			StringBuilder sb = new StringBuilder();
			for (String s : rule.getUserPrompt()) {
				sb.append(s).append("\n");
			}
			messages.add(new Message("user", "these are the rules you need to follow: \n" + sb.toString()));
			completionRequestDTO.setMessages(messages);
			CompletionResponseDTO completionReponse = azureOpenAiService.generateCompletion("gpt-4o-mini",
					completionRequestDTO);
			String gptResponse = completionReponse.getChoices().get(0).getMessage().getContent();
			System.out.println(gptResponse);
			mapHeaderFieldsTOSocrResponse(gptResponse, socrResponse);
		}
	}

	private void mapHeaderFieldsTOSocrResponse(String gptResponse, SOCRResponse socrResponse) {
		ObjectMapper objectMapper = new ObjectMapper();

		try {
			JsonNode root = objectMapper.readTree(gptResponse);
			JsonNode headerArray = root.path("headers");
			JsonNode lineArray = root.path("lines");
			List<SOCRResponseField> headerFields = socrResponse.getHeaderFields();
			List<SOCRResponseLineItem> lineFields = new ArrayList<>();

			for (JsonNode node : headerArray) {
				String name =  node.path("name").asText();
				String value = node.path("value").asText();
				if ("null".equalsIgnoreCase(value)) {
					value = null;
				}
				for (SOCRResponseField field : headerFields) {
					if (field.getName().equals(name)) {
						field.setValue(value);
						break;
					}
				}
			}

            if (lineArray.isArray() && !lineArray.isEmpty()) {
                for (JsonNode lineNode : lineArray) {
                    SOCRResponseLineItem lineItem = new SOCRResponseLineItem();
                    List<SOCRResponseField> fields = new ArrayList<>();

                    lineNode.forEach(fieldNode -> {
                        String name = fieldNode.path("name").asText();
                        String value = fieldNode.path("value").asText();
                        if ("null".equalsIgnoreCase(value)) value = null;

                        SOCRResponseField field = new SOCRResponseField();
                        field.setName(name);
                        field.setValue(value);
                        fields.add(field);
                    });

                    lineItem.setFields(fields);
                    lineFields.add(lineItem);
                }
                socrResponse.setLineFields(lineFields);
            }

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public String getAllHeaderFields(List<SOCRResponseField> headerFields) {
		StringBuilder sb= new StringBuilder();
		for(SOCRResponseField field : headerFields) {
			sb.append("{\n");
			sb.append("name:"+ field.getName());
			sb.append(", value: " + field.getValue()+"}");
		}
		return sb.toString();
	}

	public String getAllLineFields(List<SOCRResponseLineItem> lineFields) {
		StringBuilder sb = new StringBuilder();
		for (SOCRResponseLineItem lineItem : lineFields) {
			sb.append("{\n");
			for (SOCRResponseField field : lineItem.getFields()) {
				sb.append("name: " + field.getName());
				sb.append(", value: " + field.getValue() + "\n");
			}
			sb.append("}\n");
		}
		return sb.toString();
	}

}

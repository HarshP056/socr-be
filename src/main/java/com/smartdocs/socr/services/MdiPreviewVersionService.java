package com.smartdocs.socr.services;

import java.io.*;
import java.net.MalformedURLException;
import java.net.URL;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.time.LocalDate;
import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

import org.apache.commons.lang3.StringUtils;
import org.apache.http.HttpEntity;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.entity.ContentType;
import org.apache.http.entity.mime.MultipartEntityBuilder;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.util.EntityUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.azure.ai.documentintelligence.DocumentIntelligenceClient;
import com.azure.ai.documentintelligence.DocumentIntelligenceClientBuilder;
import com.azure.ai.documentintelligence.models.AnalyzeDocumentRequest;
import com.azure.ai.documentintelligence.models.AnalyzeResult;
import com.azure.ai.documentintelligence.models.AnalyzeResultOperation;
import com.azure.ai.documentintelligence.models.BoundingRegion;
import com.azure.ai.documentintelligence.models.Document;
import com.azure.ai.documentintelligence.models.DocumentAnalysisFeature;
import com.azure.ai.documentintelligence.models.DocumentBarcode;
import com.azure.ai.documentintelligence.models.DocumentField;
import com.azure.ai.documentintelligence.models.DocumentFieldType;
import com.azure.ai.documentintelligence.models.DocumentKeyValueElement;
import com.azure.ai.documentintelligence.models.DocumentKeyValuePair;
import com.azure.ai.documentintelligence.models.DocumentPage;
import com.azure.ai.documentintelligence.models.DocumentSpan;
import com.azure.ai.documentintelligence.models.DocumentTable;
import com.azure.ai.documentintelligence.models.DocumentTableCell;
import com.azure.core.credential.AzureKeyCredential;
import com.azure.core.util.polling.SyncPoller;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.smartdocs.constant.EmailTemplatesConstants;
import com.smartdocs.constant.SOCRConstants;
import com.smartdocs.document.service.DocumentUploadService;
import com.smartdocs.document.service.UploadFilesToSmartStoreService;
import com.smartdocs.dto.model.OcrOptionValue;
import com.smartdocs.model.EmailTemplates;
import com.smartdocs.model.InvoiceBuffer;
import com.smartdocs.model.LicenseConfig;
import com.smartdocs.model.SKSystemConfig;
import com.smartdocs.model.SmartStoreConfiguration;
import com.smartdocs.mongo.AdminEmailConfig;
import com.smartdocs.repository.AdminEmailConfigRepository;
import com.smartdocs.repository.EmailTemplatesRepository;
import com.smartdocs.repository.InvoiceBufferRepository;
import com.smartdocs.repository.LicenseConfigRepository;
import com.smartdocs.repository.SKSystemConfigRepository;
import com.smartdocs.repository.SmartStoreConfigurationRepository;
import com.smartdocs.rest.service.ExceptionLogService;
import com.smartdocs.service.SendEmailService;
import com.smartdocs.service.util.GeneralUtil;
import com.smartdocs.socr.dto.Barcodes;
import com.smartdocs.socr.dto.Data;
import com.smartdocs.socr.dto.QRAndBarCodeDto;
import com.smartdocs.socr.model.CompanyGSTNumbers;
import com.smartdocs.socr.model.MdiResponsePreview;
import com.smartdocs.socr.model.OCRReqExecutionLog;
import com.smartdocs.socr.model.OcrProject;
import com.smartdocs.socr.model.SOCRRequestData;
import com.smartdocs.socr.model.SOCRResponse;
import com.smartdocs.socr.model.helper.OCRProjectFieldMapping;
import com.smartdocs.socr.model.helper.SOCRResponseField;
import com.smartdocs.socr.model.helper.SOCRResponseLineItem;
import com.smartdocs.socr.preview.dto.Amount;
import com.smartdocs.socr.preview.dto.AmountDue;
import com.smartdocs.socr.preview.dto.BillingAddress;
import com.smartdocs.socr.preview.dto.BillingAddressRecipient;
import com.smartdocs.socr.preview.dto.BoundingRegionBox;
import com.smartdocs.socr.preview.dto.CGST;
import com.smartdocs.socr.preview.dto.Cell;
import com.smartdocs.socr.preview.dto.CompanyGSTValidateDTO;
import com.smartdocs.socr.preview.dto.CurrencyCode;
import com.smartdocs.socr.preview.dto.CustomerAddress;
import com.smartdocs.socr.preview.dto.CustomerAddressRecipient;
import com.smartdocs.socr.preview.dto.CustomerId;
import com.smartdocs.socr.preview.dto.CustomerName;
import com.smartdocs.socr.preview.dto.CustomerTaxId;
import com.smartdocs.socr.preview.dto.Date;
import com.smartdocs.socr.preview.dto.Description;
import com.smartdocs.socr.preview.dto.DocumentDto;
import com.smartdocs.socr.preview.dto.DueDate;
import com.smartdocs.socr.preview.dto.Fields;
import com.smartdocs.socr.preview.dto.GSTDto;
import com.smartdocs.socr.preview.dto.IGST;
import com.smartdocs.socr.preview.dto.InvoiceDate;
import com.smartdocs.socr.preview.dto.InvoiceId;
import com.smartdocs.socr.preview.dto.InvoiceTotal;
import com.smartdocs.socr.preview.dto.Items;
import com.smartdocs.socr.preview.dto.Key;
import com.smartdocs.socr.preview.dto.KeyValuePair;
import com.smartdocs.socr.preview.dto.PageDto;
import com.smartdocs.socr.preview.dto.PaymentTerm;
import com.smartdocs.socr.preview.dto.PreviousUnpaidBalance;
import com.smartdocs.socr.preview.dto.ProductCode;
import com.smartdocs.socr.preview.dto.PurchaseOrder;
import com.smartdocs.socr.preview.dto.Quantity;
import com.smartdocs.socr.preview.dto.Rate;
import com.smartdocs.socr.preview.dto.RemittanceAddress;
import com.smartdocs.socr.preview.dto.RemittanceAddressRecipient;
import com.smartdocs.socr.preview.dto.SGST;
import com.smartdocs.socr.preview.dto.ServiceAddress;
import com.smartdocs.socr.preview.dto.ServiceEndDate;
import com.smartdocs.socr.preview.dto.ServiceStartDate;
import com.smartdocs.socr.preview.dto.ShippingAddress;
import com.smartdocs.socr.preview.dto.ShippingAddressRecipient;
import com.smartdocs.socr.preview.dto.Span;
import com.smartdocs.socr.preview.dto.SubTotal;
import com.smartdocs.socr.preview.dto.Table;
import com.smartdocs.socr.preview.dto.Tax;
import com.smartdocs.socr.preview.dto.TaxDetails;
import com.smartdocs.socr.preview.dto.TaxRate;
import com.smartdocs.socr.preview.dto.TotalDiscount;
import com.smartdocs.socr.preview.dto.TotalTax;
import com.smartdocs.socr.preview.dto.Unit;
import com.smartdocs.socr.preview.dto.UnitPrice;
import com.smartdocs.socr.preview.dto.ValueAddress;
import com.smartdocs.socr.preview.dto.ValueArray;
import com.smartdocs.socr.preview.dto.ValueArrayTax;
import com.smartdocs.socr.preview.dto.ValueCurrency;
import com.smartdocs.socr.preview.dto.ValueDto;
import com.smartdocs.socr.preview.dto.ValueObject;
import com.smartdocs.socr.preview.dto.ValueObjectTax;
import com.smartdocs.socr.preview.dto.VendorAddress;
import com.smartdocs.socr.preview.dto.VendorAddressRecipient;
import com.smartdocs.socr.preview.dto.VendorName;
import com.smartdocs.socr.preview.dto.VendorTaxId;
import com.smartdocs.socr.repository.CompanyGstRepository;
import com.smartdocs.socr.repository.MdiResponsePreviewRepository;
import com.smartdocs.socr.repository.OCRReqExecutionLogRepository;
import com.smartdocs.socr.repository.SOCRResponseRepository;
import com.smartdocs.socr.repository.SocrRequestDataRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class MdiPreviewVersionService {

	@Value("${socrTempFilePath}")
	private String socrTempFilePath;

	@Value("${socr.signature.enable}")
	private boolean isSignatureEnabled;

	@Value("${po.number.enable}")
	private boolean poNumberEnable;

	@Value("${po.linematch.enable}")
	private boolean poLineMatchEnable;

	@Value("${fraud.detection.enable}")
	private boolean fraudDetectionEnable;

	@Value("${fileBytes}")
	private boolean fileBytes;

	private final SocrRequestDataRepository socrRequestDataRepository;
	private final ExceptionLogService exceptionLogService;
	private final OCRReqExecutionLogRepository ocrReqExecutionLogRepository;
	private final MdiResponsePreviewRepository mdiResponseRepository;
	private final SOCRResponseRepository socrResponseRepository;
	private final GSTIdentifyService gstIdentifyService;
	private final FormRecognizerService formRecognizerService;
	private final InvoiceBufferRepository invoiceBufferRepository;
	private final OCRRequestDataExceptionLogService ocrRequestDataExceptionLogService;
	private final LicenseConfigRepository licenseConfigRepository;
	private final SendEmailService sendEmailService;
	private final EmailTemplatesRepository emailTemplatesRepository;
	private final JSEngineService jsEngineService;
	private final CompanyGstRepository companyGstRepository;
	private final AdminEmailConfigRepository adminEmailConfigRepository;
	private final SKSystemConfigRepository skSystemConfigRepository;
	private final DocumentUploadService documentUploadService;
	private final SmartStoreConfigurationRepository smartStoreConfigurationRepository;
	private final UploadFilesToSmartStoreService uploadFilesToSmartStoreService;
	
	private static final String ORDER_NO_REGEX = "(?i)(\\bOrder\\s*No\\b|\\bOrder\\s*Number\\b|\\bOrderNum\\b|\\bOrderNumber\\b)";
	private static final Pattern ORDER_NO_PATTERN = Pattern.compile(ORDER_NO_REGEX);


	public void reconizingProcessing(SOCRRequestData socrRequestData, OcrProject ocrProject){
		Optional<LicenseConfig> licenseOpt = licenseConfigRepository.findById(LicenseConfig.LICENSE_ID);
		Optional<AdminEmailConfig> adminOpt = adminEmailConfigRepository.findById(AdminEmailConfig.ADMIN_EMAIL);
		String url = "";
		int pages = 0;
		if (licenseOpt.isPresent() && adminOpt.isPresent()) {

			LicenseConfig licenseConfig = licenseOpt.get();
			AdminEmailConfig adminEmailConfig = adminOpt.get();

			triggerAlertLicenseMail(licenseConfig, adminEmailConfig);

			if (licenseConfig.getTotalPages() > 0
					&& licenseConfig.getRemainingPages() >= socrRequestData.getTotalPageNo()) {
				socrRequestData.setStage(SOCRConstants.OCR_STAGE_DATA_RECONIZATION);
				socrRequestData.setState(SOCRConstants.OCR_STATE_EXECUTING);
				socrRequestData.setModifiedDate(ZonedDateTime.now());
				socrRequestDataRepository.save(socrRequestData);
				OCRReqExecutionLog ocrReqJobExecutionDetails = new OCRReqExecutionLog(socrRequestData.getRequestId(),
						socrRequestData.getProjectId(), SOCRConstants.OCR_STAGE_DATA_RECONIZATION,
						SOCRConstants.Job_2_MOVE_TO_RECOGNIZING, ZonedDateTime.now(), ZonedDateTime.now());

				pages = socrRequestData.getTotalPageNo();

				String pageRange = 1 + "-" + pages;

				Optional<SmartStoreConfiguration> configuration = smartStoreConfigurationRepository.findById(socrRequestData.getLogicalSystem());

				if(configuration.isPresent()) {
					url = documentUploadService.buildURL(configuration.get(), socrRequestData.getAttachment().getDocumentid(), "get",null);
				}
				
				if (socrRequestData != null) {
					try {
						log.info("Document Recognitionin started.");
						DocumentIntelligenceClient client = new DocumentIntelligenceClientBuilder()
								.credential(new AzureKeyCredential(licenseConfig.getLicenseKey())).endpoint(licenseConfig.getUrl())
								.buildClient();

						byte[] bytesArray = getBytes(url);
						SyncPoller<AnalyzeResultOperation, AnalyzeResult> analyzeLayoutResultPoller;
						if(fileBytes){
							analyzeLayoutResultPoller = client
								.beginAnalyzeDocument(SOCRConstants.OCR_MDI_INOICE_MODEL_TYPE, pageRange, null, null,
									Arrays.asList(DocumentAnalysisFeature.KEY_VALUE_PAIRS, DocumentAnalysisFeature.BARCODES), null, null, null,
									new AnalyzeDocumentRequest().setBase64Source(bytesArray));
						}
						else{
							analyzeLayoutResultPoller = client
									.beginAnalyzeDocument(SOCRConstants.OCR_MDI_INOICE_MODEL_TYPE, pageRange, null, null,
											Arrays.asList(DocumentAnalysisFeature.KEY_VALUE_PAIRS, DocumentAnalysisFeature.BARCODES), null, null, null,
											new AnalyzeDocumentRequest()
													.setUrlSource(url));
						}

						AnalyzeResult finalResult = analyzeLayoutResultPoller.getFinalResult();

						List<Document> documents = finalResult.getDocuments();
						List<DocumentDto> documentList = new ArrayList<>();
						MdiResponsePreview mdiResponse = new MdiResponsePreview();
						mdiResponse.setId(socrRequestData.getRequestId());
						mdiResponse.setRequestId(socrRequestData.getRequestId());
						List<DocumentKeyValuePair> keyValuePairs = finalResult.getKeyValuePairs();
						List<DocumentPage> pages1 = finalResult.getPages();
						List<KeyValuePair> keyValuePairList = new ArrayList<>();
						if (keyValuePairList != null) {

							for (DocumentKeyValuePair keyValuePair : keyValuePairs) {
								KeyValuePair keyValuePairDto = getKeyValuePair(keyValuePair);
								keyValuePairDto.setConfidence(keyValuePair.getConfidence());
								keyValuePairList.add(keyValuePairDto);
							}
							mdiResponse.setKeyValuePairs(keyValuePairList);
						}
						Fields fields = null;

						for (Document document : documents) {
							DocumentDto documentDto = new DocumentDto();
							documentDto.setDocType(document.getDocType());
							documentDto.setConfidence(document.getConfidence());
							documentDto.setSpans(getSpans(document.getSpans()));
							fields = getFields(document);
							documentDto.setFields(fields);
							documentList.add(documentDto);
						}
						List<Data> barcodeDataList = new ArrayList<>();
						for(DocumentPage page : pages1) {
							List<DocumentBarcode> barcodes = page.getBarcodes();
							if(barcodes != null) {
								for (DocumentBarcode barcode : barcodes) {
						            Data data = new Data();
						            data.setData(barcode.getValue());
						            data.setPage(page.getPageNumber());
						            barcodeDataList.add(data); 
								}
							}
						}
						Barcodes b = new Barcodes();
						b.setData(barcodeDataList);
						b.setFound(!barcodeDataList.isEmpty());;
						mdiResponse.setBarcodes(b);
						mdiResponse.setFileName(socrRequestData.getAttachment().getFilename());
						mdiResponse.setModelId(finalResult.getModelId());
						mdiResponse.setTables(getTable(finalResult.getTables()));
						mdiResponse.setPages(getPages(finalResult.getPages()));
						mdiResponse.setDocuments(documentList);
						mdiResponse.setContent(finalResult.getContent());
						mdiResponse.setProjectId(ocrProject.getId());
						mdiResponse.setApiVersion(finalResult.getApiVersion());
						mdiResponseRepository.save(mdiResponse);
						SOCRResponse socrresponse = getResponse(finalResult, socrRequestData.getRequestId(), ocrProject,
								mdiResponse, url);
						socrResponseRepository.save(socrresponse);
						socrRequestData.setTotalPageNo(pages);
						socrRequestData.setState(SOCRConstants.OCR_STATE_EX_COMPLETED);
//						List<String> identifiedPo= multiplePoDetection(socrRequestData.getRequestId(), socrresponse);
//						if(poLineMatchEnable) {
//							formRecognizerService.lineItemMatchTest(socrRequestData.getRequestId(), socrresponse,identifiedPo, ocrProject);
//						}
//						if(ocrProject.isGrMatch() && identifiedPo.size()>0){
//
//							formRecognizerService.grMatchLineItems(socrRequestData.getRequestId(),socrresponse,identifiedPo.get(0), ocrProject);
//						}

						log.info("Analyzed document saved successfully.");
						ocrReqJobExecutionDetails.setEndDate(ZonedDateTime.now());
						ocrReqJobExecutionDetails.setStatus("SUCCESS");
						socrRequestDataRepository.save(socrRequestData);
					} catch (Exception e) {
						e.printStackTrace();

						StringWriter sw = new StringWriter();
						PrintWriter pw = new PrintWriter(sw);
						e.printStackTrace(pw);
						String errorLog = sw.toString();
						exceptionLogService.addLog(e.getMessage(), "reconizing Processing", null,
								"Reconizing Processing Exception", errorLog);

						socrRequestData.setStage(SOCRConstants.OCR_STAGE_EXCEPTION);
						socrRequestData.setState(SOCRConstants.OCR_STATE_EX_COMPLETED);
						socrRequestData.setModifiedDate(ZonedDateTime.now());
						socrRequestDataRepository.save(socrRequestData);
						ocrReqJobExecutionDetails.setEndDate(ZonedDateTime.now());
						ocrReqJobExecutionDetails.setStatus("FAILED");
						ocrReqJobExecutionDetails.setStage(SOCRConstants.OCR_STAGE_EXCEPTION);
						ocrRequestDataExceptionLogService.addLog(e, socrRequestData.getTaxId(),
								socrRequestData.getRequestId(), SOCRConstants.OCR_STAGE_EXCEPTION, null);
						log.error("Exception in Analyzing document.");

					}
					ocrReqExecutionLogRepository.save(ocrReqJobExecutionDetails);
					updateLicenseConfig(licenseConfig, socrRequestData);
				}
			} else {
				if (!licenseConfig.isLicensePageExhausted()) {
					sendLicenseExhaustedEmail(licenseConfig, adminEmailConfig);
					licenseConfig.setLicensePageExhausted(true);
					licenseConfigRepository.save(licenseConfig);
				}
			}
		}

	}

	private byte[] getBytes(String url) throws IOException {
		URL toDownload = new URL(url);
		try (InputStream stream = toDownload.openStream();
			 ByteArrayOutputStream outputStream =  new ByteArrayOutputStream()) {
			byte[] chunk = new byte[4096];
			int bytesRead;

			while ((bytesRead = stream.read(chunk)) > 0) {
				outputStream.write(chunk, 0, bytesRead);
			}
			return outputStream.toByteArray();
		} catch (IOException e) {
			e.printStackTrace();
			return new byte[0];
		}
	}

//	private QRAndBarCodeDto scanBarCode(String fileUrl) {
//		File tempFile = null;
//		try (CloseableHttpClient httpClient = HttpClients.createDefault()) {
//			HttpPost uploadFile = new HttpPost(qrBarCodeUrl);
//			URL url = new URL(fileUrl);
//			tempFile = File.createTempFile("uploadedFile", ".pdf");
//			try (InputStream inputStream = url.openStream();
//					FileOutputStream fileOutputStream = new FileOutputStream(tempFile)) {
//				byte[] buffer = new byte[1024];
//				int bytesRead;
//				while ((bytesRead = inputStream.read(buffer)) != -1) {
//					fileOutputStream.write(buffer, 0, bytesRead);
//				}
//			}
//			MultipartEntityBuilder builder = MultipartEntityBuilder.create();
//			builder.addBinaryBody("file", tempFile, ContentType.DEFAULT_BINARY, tempFile.getName());
//
//			HttpEntity multipart = builder.build();
//			uploadFile.setEntity(multipart);
//
//			try (CloseableHttpResponse response = httpClient.execute(uploadFile)) {
//				HttpEntity entity = response.getEntity();
//				String responseBody = EntityUtils.toString(entity);
//				if (responseBody != null && response.getStatusLine().getStatusCode() == 200) {
//
//					ObjectMapper objectMapper = new ObjectMapper();
//					objectMapper.disable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES);
//					return objectMapper.readValue(responseBody, QRAndBarCodeDto.class);
//				}
//
//			}
//		} catch (IOException e) {
//			e.printStackTrace();
//		}
//		finally {
//			if (tempFile != null && tempFile.exists()) {
//				tempFile.delete();
//			}
//		}
//		return null;
//
//	}
	
	public List<String> multiplePoDetection(String requestId, SOCRResponse socrResponse) {
        Map<String, Set<String>> multiFieldIdentified = formRecognizerService.getMultiFieldIdentified(requestId);
        log.info("{}",multiFieldIdentified); 
        List<SOCRResponseField> headerFields = socrResponse.getHeaderFields();
        List<String> poList= new ArrayList<>();
        for(SOCRResponseField field : headerFields) {
        	if ("PurchaseOrder".equalsIgnoreCase(field.getName())) {
        	    List<String> value = multiFieldIdentified.values()
        	            .stream()
        	            .flatMap(Set::stream)
        	            .filter(v -> v.length() == 10)
        	            .collect(Collectors.toList());
        	    field.setValueList(value);
        	    poList = value;
        	}
        }  
        return poList;
	}

	private void updateLicenseConfig(LicenseConfig licenseConfig, SOCRRequestData socrRequestData) {
		Long remainingPages = licenseConfig.getRemainingPages() - socrRequestData.getTotalPageNo();
		Long pageConsumed = licenseConfig.getPagesConsumed() + socrRequestData.getTotalPageNo();
		licenseConfig.setPagesConsumed(pageConsumed);
		licenseConfig.setRemainingPages(remainingPages);
		if ((licenseConfig.getRemainingPages() == 0 || licenseConfig.getRemainingPages() > 0)
				&& licenseConfig.isLicensePageExhausted()) {
			licenseConfig.setLicensePageExhausted(true);
		} else {
			licenseConfig.setLicensePageExhausted(false);
		}
		licenseConfigRepository.save(licenseConfig);

	}

	private void triggerAlertLicenseMail(LicenseConfig licenseConfig, AdminEmailConfig adminEmailConfig) {
		EmailTemplates emailTemplates = emailTemplatesRepository
				.findOneByTypeAndEnabled(EmailTemplatesConstants.ALERT_LICENSE_EMAIL, true);

		if (emailTemplates != null && !licenseConfig.isAlertTriggered()
				&& licenseConfig.getRemainingPages() < emailTemplates.getLicensePages()) {
			sendAlertLicenseEmail(licenseConfig, emailTemplates, adminEmailConfig);
			licenseConfig.setAlertTriggered(true);
			licenseConfigRepository.save(licenseConfig);
		}

	}

	private void sendAlertLicenseEmail(LicenseConfig licenseConfig, EmailTemplates emailTemplates, AdminEmailConfig adminEmailConfig) {
		sendEmailService.sendAlertLicenseEmail(emailTemplates, licenseConfig, adminEmailConfig);

	}

	public void sendLicenseExhaustedEmail(LicenseConfig licenseConfig, AdminEmailConfig adminEmailConfig) {
		sendEmailService.sendLicenseExhaustedEmail(EmailTemplatesConstants.LICENSE_EXHAUSTED, licenseConfig, adminEmailConfig);
	}

	public SOCRResponse getResponse(AnalyzeResult analyzeResult, String requestId, OcrProject ocrProject,
			MdiResponsePreview mdiResponse, String url) {
		Optional<SKSystemConfig> systemConfigOpt = skSystemConfigRepository.findById(SKSystemConfig.SYSTEM_CONFIG);
		SOCRResponse response = new SOCRResponse();
		response.setRequestId(requestId);
		response.setAnalysisDate(ZonedDateTime.now());
		response.setHeaderFields(new ArrayList<>());
		response.setCustomFields(new ArrayList<>());

		Map<String, DocumentField> fields = getFieldsFromDocuments(analyzeResult);
		InvoiceBuffer invoiceBuffer = invoiceBufferRepository.findByAbbyBatchId(requestId);
		if (fields != null) {
			List<OCRProjectFieldMapping> headerMappings = ocrProject.getHeaderMappings();
			List<String> foundPanNumbers = gstIdentifyService.findPanNumber(mdiResponse.getContent());
			QRAndBarCodeDto scanBarCode = scanBarAndQrCode(systemConfigOpt, url, mdiResponse);
			processHeaderFields(response, fields, headerMappings, foundPanNumbers, mdiResponse, invoiceBuffer,
					scanBarCode, ocrProject);
			processLineFields(response, fields, ocrProject, mdiResponse);
			processCustomFields(response, mdiResponse, ocrProject);
		}

		return response;
	}

	private QRAndBarCodeDto scanBarAndQrCode(Optional<SKSystemConfig> systemConfigOpt, String url, MdiResponsePreview mdiResponse) {
//		if(systemConfigOpt.isPresent()) {
//			SKSystemConfig skSystemConfig = systemConfigOpt.get();
//			if(!skSystemConfig.isMdiBarcodeRecognitionEnable() && (skSystemConfig.isBarcodeEnable() || skSystemConfig.isQrCodeEnable())) {
//				return scanBarCode(url);
//			}
//			else {
//				if(skSystemConfig.isBarcodeEnable()) {
//					QRAndBarCodeDto dto = new QRAndBarCodeDto();
//					dto.setBarcodes(mdiResponse.getBarcodes());
//					return dto;
//				}
//			}
//		}
		return null;
		
	}

	public SOCRResponse processCustomFields(SOCRResponse response, MdiResponsePreview mdiResponse, OcrProject ocrProject) {
		List<OCRProjectFieldMapping> customMappings = ocrProject.getCustomMappings();
		for (OCRProjectFieldMapping mapping : customMappings) {
			SOCRResponseField responseField = new SOCRResponseField(mapping);
			if (mapping.getFieldType() != null) {
				if (mapping.getFieldType().equalsIgnoreCase(SOCRConstants.CUSTOM_FIELD_TYPE_POSSIBLE_VALUE)) {
					responseField.setValue(processPossibleValueField(mdiResponse.getKeyValuePairs(), mapping));

				} else if (mapping.getFieldType().equalsIgnoreCase(SOCRConstants.CUSTOM_FIELD_TYPE_SCRIPT)) {
					responseField.setValue(jsEngineService.scriptCustomField(mdiResponse, mapping));

				} else if (mapping.getFieldType().equalsIgnoreCase(SOCRConstants.CUSTOM_FIELD_TYPE_REGX)) {
					responseField.setValue(processRegxValueField(mdiResponse.getKeyValuePairs(), mapping));

				}

				response.getCustomFields().add(responseField);

			}
		}
		return response;
	}

	public String processCustomFieldsForLineItem(List<Cell> list, OcrProject ocrProject) {
		if (list == null || ocrProject == null) {
			return "";
		}

		List<OCRProjectFieldMapping> customMappings = ocrProject.getCustomMappings();

		for (OCRProjectFieldMapping mapping : customMappings) {
			if (isHSNField(mapping)) {
				switch (mapping.getFieldType()) {
				case SOCRConstants.CUSTOM_FIELD_TYPE_POSSIBLE_VALUE:
					return processPossibleValueFieldForLine(list, mapping);
				case SOCRConstants.CUSTOM_FIELD_TYPE_SCRIPT:
					// Implement custom script processing if required
					break;
				case SOCRConstants.CUSTOM_FIELD_TYPE_REGX:
					return processRegxValueFieldForLine(list, mapping);
				default:
					break;
				}
			}
		}
		return "";
	}

	private boolean isHSNField(OCRProjectFieldMapping mapping) {
		return mapping != null && "HSN".equalsIgnoreCase(mapping.getDataField()) && mapping.getFieldType() != null;
	}

	private String processPossibleValueFieldForLine(List<Cell> cells, OCRProjectFieldMapping mapping) {
		String[] possibleFieldNames = getPossibleFieldNames(mapping.getPossibleValues());

		for (Cell cell : cells) {
			if (isFieldNameMatch(possibleFieldNames, cell.getContent())) {
				return cell.getContent(); // Return the first matching content
			}
		}
		return "";
	}

	private String processRegxValueFieldForLine(List<Cell> cells, OCRProjectFieldMapping mapping) {
		Pattern fieldPattern = Pattern.compile(mapping.getRegularExpression());

		for (Cell cell : cells) {
			Matcher fieldMatcher = fieldPattern.matcher(cell.getContent());
			if (fieldMatcher.find()) {
				return fieldMatcher.group(); // Return the first regex match
			}
		}
		return "";
	}

	private String processRegxValueField(List<KeyValuePair> keyValuePairs, OCRProjectFieldMapping mapping) {
		Pattern fieldPattern = Pattern.compile(mapping.getRegularExpression());
		String result = "";
		for (KeyValuePair keyValuePair : keyValuePairs) {
			String keyContent = keyValuePair.getKey().getContent();

			Matcher fieldMatcher = fieldPattern.matcher(keyContent);
			if (fieldMatcher.find()) {
				result = keyValuePair.getValue().getContent();
			}
		}
		return result;
	}

	private String processPossibleValueField(List<KeyValuePair> list, OCRProjectFieldMapping mapping) {
		String[] possibleFieldNames = getPossibleFieldNames(mapping.getPossibleValues());
		String result = "";
		for (KeyValuePair keyValue : list) {
			String key = keyValue.getKey().getContent();
			if (isFieldNameMatch(possibleFieldNames, key)) {
				result = keyValue.getValue().getContent();
			}
		}

		return result;
	}

	private String[] getPossibleFieldNames(String customFieldRuleValue) {
		return customFieldRuleValue.split(",");
	}

	private boolean isFieldNameMatch(String[] fieldNames, String key) {
		return Arrays.stream(fieldNames).anyMatch(fieldName -> key.toLowerCase().contains(fieldName.toLowerCase()));
	}

	private Map<String, DocumentField> getFieldsFromDocuments(AnalyzeResult mdiResponse) {
		Map<String, DocumentField> combinedFields = new HashMap<>();
		for (Document document : mdiResponse.getDocuments()) {
			combinedFields.putAll(document.getFields());
		}
		return combinedFields.isEmpty() ? Collections.emptyMap() : combinedFields;
	}

	private void processHeaderFields(SOCRResponse response, Map<String, DocumentField> fields,
			List<OCRProjectFieldMapping> headerMappings, List<String> foundPanNumbers, MdiResponsePreview mdiResponse,
			InvoiceBuffer invoiceBuffer, QRAndBarCodeDto scanBarCode, OcrProject ocrProject) {
		String decimalValue = "";
		Fields fieldsDto = mdiResponse.getDocuments().get(0).getFields();
		String companyGST = fieldsDto.getCustomerTaxId().getContent();
		String vendorGST = fieldsDto.getVendorTaxId().getContent();
		CompanyGSTValidateDTO gstNumber = validateCompanyGST(companyGST, vendorGST);
		for (OCRProjectFieldMapping mapping : headerMappings) {
			if (mapping.isEnable()) {
				SOCRResponseField responseField = new SOCRResponseField(mapping);

				switch (mapping.getDataField()) {
				case "CompanyGST":
					responseField.setValue(gstNumber.getCompanyGST());
					responseField.setConfidence(fieldsDto.getCustomerTaxId().getConfidence());
					break;
				case "VendorGST":
					responseField.setValue(gstNumber.getVendorGST());
					responseField.setConfidence(fieldsDto.getVendorTaxId().getConfidence());
					break;

				case "PanNumber":
					processPANField(responseField, foundPanNumbers, fieldsDto.getVendorTaxId());
					break;
				case "Currency":
					if(fieldsDto.getInvoiceTotal().getValueCurrency() != null
							&& fieldsDto.getInvoiceTotal().getValueCurrency().getCurrencyCode() != null) {
						String currencyCode = fieldsDto.getInvoiceTotal().getValueCurrency().getCurrencyCode();
						List<OcrOptionValue> optionValues = mapping.getOptionValue();
						boolean symbolExists = optionValues.stream()
								.anyMatch(option -> currencyCode.equals(option.getValue()));
						if (symbolExists) {
							responseField.setValue(currencyCode);
						}
						else {
							responseField.setValue("");
						}
					}			
					else if (fieldsDto.getInvoiceTotal().getValueCurrency() != null
							&& fieldsDto.getInvoiceTotal().getValueCurrency().getSymbol() != null) {
						String symbol = fieldsDto.getInvoiceTotal().getValueCurrency().getSymbol();
						List<OcrOptionValue> optionValues = mapping.getOptionValue();
						boolean symbolExists = optionValues.stream()
								.anyMatch(option -> symbol.equals(option.getValue()));
						if (symbolExists) {
							responseField.setValue(symbol);
						}
						else {
							responseField.setValue("");
						}
					} else {
						responseField.setValue("");
					}
					responseField.setConfidence(fieldsDto.getInvoiceTotal().getConfidence());
					break;
				case "InvoiceTotal":

					if (fieldsDto.getInvoiceTotal().getValueCurrency() != null) {
						try {
							if (OCRProjectFieldMapping.NUMBER.equals(mapping.getType())) {
								DecimalFormat decimalFormat = decimalFormat(mapping);
								decimalValue = decimalFormat.format(
										Double.valueOf(fieldsDto.getInvoiceTotal().getValueCurrency().getAmount()));
								log.info("decimalFormat {}", decimalValue);
								responseField.setValue(decimalValue);

							} else {
								responseField.setValue(
										String.valueOf(fieldsDto.getInvoiceTotal().getValueCurrency().getAmount()));
							}
							responseField.setConfidence(fieldsDto.getInvoiceTotal().getConfidence());;
						} catch (Exception e) {
							responseField.setValue("");
						}
					}
					break;
				case "InvoiceDate":
					if (fieldsDto.getInvoiceDate().getContent() != null) {
						try {
							if (OCRProjectFieldMapping.DATE.equals(mapping.getType())) {
								String newDate = "";
								String date = GeneralUtil.formatDateToString(fieldsDto.getInvoiceDate().getContent(),
										mapping.getDateFormat());
								if (date.contains("-")) {
									newDate = date.replace("-", mapping.getDateSeparator());
									responseField.setValue(newDate);
								} else if (date.contains("/")) {
									newDate = date.replace("/", mapping.getDateSeparator());
									responseField.setValue(newDate);
								} else {
									responseField.setValue(date);
								}
							} else {
								responseField.setValue(String.valueOf(fieldsDto.getInvoiceDate().getContent()));
							}
							responseField.setConfidence(fieldsDto.getInvoiceDate().getConfidence());
						} catch (Exception e) {
							responseField.setValue("");
						}
					}
					break;
				case "DueDate":
					if (fieldsDto.getInvoiceDate().getContent() != null) {
						try {
							if (OCRProjectFieldMapping.DATE.equals(mapping.getType())) {
								String newDate = "";
								String date = GeneralUtil.formatDateToString(fieldsDto.getInvoiceDate().getContent(),
										mapping.getDateFormat());
								if (date.contains("-")) {
									newDate = date.replace("-", mapping.getDateSeparator());
									responseField.setValue(newDate);
								} else if (date.contains("/")) {
									newDate = date.replace("/", mapping.getDateSeparator());
									responseField.setValue(newDate);
								} else {
									responseField.setValue(date);
								}
							} else {
								responseField.setValue(String.valueOf(fieldsDto.getInvoiceDate().getContent()));
							}
							responseField.setConfidence(fieldsDto.getInvoiceDate().getConfidence());
						} catch (Exception e) {
							responseField.setValue("");
						}
					}
					break;
				case "PurchaseOrder":

					if (invoiceBuffer != null && invoiceBuffer.getPoNumber() != null
							&& !invoiceBuffer.getPoNumber().equals("")) {
						responseField.setValue(invoiceBuffer.getPoNumber());
					}

					else {
						if (fieldsDto.getPurchaseOrder().getContent() == null) {
							responseField.setValue(getPurchaseOrder(mdiResponse));
						} else {
							responseField.setValue(fieldsDto.getPurchaseOrder().getContent());
						}
					}
					responseField.setConfidence(fieldsDto.getPurchaseOrder().getConfidence());
					break;
				case "SubTotal":
					if (fieldsDto.getSubTotal().getValueCurrency() != null) {
						try {
							if (OCRProjectFieldMapping.NUMBER.equals(mapping.getType())) {
								DecimalFormat decimalFormat = decimalFormat(mapping);
								decimalValue = decimalFormat
										.format(Double.valueOf(fieldsDto.getSubTotal().getValueCurrency().getAmount()));
								responseField.setValue(decimalValue);
							} else {
								responseField.setValue(
										String.valueOf(fieldsDto.getSubTotal().getValueCurrency().getAmount()));
							}
							responseField.setConfidence(fieldsDto.getSubTotal().getConfidence());
						} catch (Exception e) {
							responseField.setValue("");
						}
					}
					break;
				case "TotalTax":
					if (fieldsDto.getTotalTax().getValueCurrency() != null) {
						try {
							if (OCRProjectFieldMapping.NUMBER.equals(mapping.getType())) {
								DecimalFormat decimalFormat = decimalFormat(mapping);
								decimalValue = decimalFormat
										.format(Double.valueOf(fieldsDto.getTotalTax().getValueCurrency().getAmount()));
								if (Double.valueOf(fieldsDto.getTotalTax().getValueCurrency().getAmount()) == 0) {
				                    decimalValue = "0.00"; 
				                }
				                
								responseField.setValue(decimalValue);
							} else {
								responseField.setValue(
										String.valueOf(fieldsDto.getTotalTax().getValueCurrency().getAmount()));
							}
							responseField.setConfidence(fieldsDto.getTotalTax().getConfidence());
						} catch (Exception e) {
							responseField.setValue("");
						}
					}
					break;
				case "SGST":
					getSGSTField(fieldsDto.getSgst(), mapping, responseField);
					break;
				case "CGST":
					getCGSTField(fieldsDto.getCgst(), mapping, responseField);
					break;
				case "IGST":
					getIGSTField(fieldsDto.getIgst(), mapping, responseField);
					break;

				case "Freight":
					getFreight(mdiResponse, mapping, responseField);
					break;
				case "Barcode":
					if (scanBarCode != null && scanBarCode.getBarcodes() != null
							&& scanBarCode.getBarcodes().getData() != null) {
						List<com.smartdocs.socr.dto.Data> barcodeDataList = scanBarCode.getBarcodes().getData();
						List<String> grnNoList = getBarcodeData(barcodeDataList, mdiResponse);
						if (!grnNoList.isEmpty()) {
							responseField.setValueList(grnNoList);
							responseField.setValue(grnNoList.get(0));
						}
					} else {
						log.info("Barcode or its data is null.");
					}
					break;

				case "QRCode":
					if (scanBarCode != null && scanBarCode.getQrCode() != null
							&& scanBarCode.getQrCode().getData() != null) {
						List<com.smartdocs.socr.dto.Data> qrCodeDataList = scanBarCode.getQrCode().getData();
						if (!qrCodeDataList.isEmpty()) {
							responseField.setValue(qrCodeDataList.get(0).getData());
						} else {
							log.info("QRCode data list is empty.");
						}
					} else {
						log.info("QRCode or its data is null.");
					}
					break;
				case "VendorName":
					if (fieldsDto.getVendorAddressRecipient().getContent() != null) {
						responseField.setValue(fieldsDto.getVendorAddressRecipient().getContent());
						responseField.setConfidence(fieldsDto.getVendorAddressRecipient().getConfidence());
					} 
					else if(fieldsDto.getVendorName().getContent() != null){
						responseField.setValue(fieldsDto.getVendorName().getContent());	
						responseField.setConfidence(fieldsDto.getVendorName().getConfidence());
					}
					break;
				case "VendorAddress":
					if(fieldsDto.getVendorAddress().getContent() != null){
						responseField.setValue(fieldsDto.getVendorAddress().getContent());
						responseField.setConfidence(fieldsDto.getVendorAddress().getConfidence());
					} else if(fieldsDto.getRemittanceAddress().getContent() != null){
						responseField.setValue(fieldsDto.getRemittanceAddress().getContent());
						responseField.setConfidence(fieldsDto.getRemittanceAddress().getConfidence());
					}
					break;
				default:
					DocumentField field = fields.get(mapping.getDataField());
					if (field != null) {
						try {
							if (OCRProjectFieldMapping.NUMBER.equals(mapping.getType())) {
								DecimalFormat decimalFormat = decimalFormat(mapping);
								decimalValue = decimalFormat.format(Double.valueOf(field.getContent()));
								responseField.setValue(decimalValue);
							}

							else if (OCRProjectFieldMapping.DATE.equals(mapping.getType())) {
								String newDate = "";
								String date = GeneralUtil.formatDateToString(field.getContent(),
										mapping.getDateFormat());
								if (date.contains("-")) {
									newDate = date.replace("-", mapping.getDateSeparator());
									responseField.setValue(newDate);
								} else if (date.contains("/")) {
									newDate = date.replace("/", mapping.getDateSeparator());
									responseField.setValue(newDate);
								}
								responseField.setValue(date);
							}

							else {
								responseField.setValue(field.getContent());
								// responseField.setBoundingRegions(field.getBoundingRegions());
							}
							responseField.setConfidence(field.getConfidence());
						} catch (Exception e) {
							responseField.setValue("");
						}
					}
					break;
				}
				response.getHeaderFields().add(responseField);

			}
		}
	}

	private CompanyGSTValidateDTO validateCompanyGST(String companyGST, String vendorGST) {
		List<CompanyGSTNumbers> companyGSTNumbers = companyGstRepository.findAll();
		CompanyGSTValidateDTO dto = new CompanyGSTValidateDTO();
		for (CompanyGSTNumbers masterGst : companyGSTNumbers) {
			if(vendorGST != null && vendorGST.equals(masterGst.getGstNo())) {
				if(companyGST != null && companyGST.equals(masterGst.getGstNo())) {
					dto.setVendorGST("");
					dto.setCompanyGST(companyGST);
				}else {
					dto.setCompanyGST(vendorGST);
					dto.setVendorGST(companyGST);
				}
				
			}else {
				dto.setVendorGST(vendorGST);		
				dto.setCompanyGST(companyGST);
			}
		}
		return dto;
	}
	
	private List<String> getBarcodeData(List<com.smartdocs.socr.dto.Data> barcodeDataList, MdiResponsePreview mdiResponse) {

		List<String> arrayList = new ArrayList<>();
		if (barcodeDataList.isEmpty()) {
			mdiResponse.getKeyValuePairs().forEach(keyValue -> {
				boolean isGrnNo = false;
				String gstRegex = "(?i)\\b\\w*(grn no)\\w*\\b";
				Pattern gstPattern = Pattern.compile(gstRegex);
				Key key = keyValue.getKey();
				ValueDto value = keyValue.getValue();

				Matcher matcher = gstPattern.matcher(key.getContent());
				while (matcher.find()) {
					isGrnNo = true;
				}
				if (isGrnNo) {
					arrayList.add(value.getContent());
				}

			});

		} else {

			barcodeDataList.forEach(data -> {
				String barcode = data.getData();
				if (barcode.length() == 10) {
					arrayList.add(barcode);
				}
			});
		}

		return arrayList;
	}

	private void getFreight(MdiResponsePreview mdiResponse, OCRProjectFieldMapping mapping, SOCRResponseField responseField) {
		String value = "";
		double confidence = 0.0;
		List<KeyValuePair> keyValuePairs = mdiResponse.getKeyValuePairs();
		Pattern freightPattern = Pattern.compile("freight", Pattern.CASE_INSENSITIVE);

		for (KeyValuePair keyValue : keyValuePairs) {
			String keyContent = keyValue.getKey().getContent();
			confidence = keyValue.getConfidence();
			Matcher matcher = freightPattern.matcher(keyContent);

			if (matcher.find()) {
				value = keyValue.getValue().getContent();
				break;
			}
		}
		if (value != null) {
			value = value.replaceAll("[^0-9.]", "").trim();

			try {
				if (OCRProjectFieldMapping.NUMBER.equals(mapping.getType())) {
					DecimalFormat decimalFormat = decimalFormat(mapping);
					value = decimalFormat.format(Double.valueOf(value));
				}
				responseField.setValue(value);
				responseField.setConfidence(confidence);
			} catch (Exception e) {
				responseField.setValue("");
			}
		}

	}

	private void getIGSTField(IGST igst, OCRProjectFieldMapping mapping, SOCRResponseField responseField) {
		if (igst != null && (igst.getAmount() != null && igst.getAmount().getValueCurrency() != null)) {
			try {
				String value = String.valueOf(igst.getAmount().getValueCurrency().getAmount());
				if (OCRProjectFieldMapping.NUMBER.equals(mapping.getType())) {
					DecimalFormat decimalFormat = decimalFormat(mapping);
					value = decimalFormat.format(Double.valueOf(value));
				}
				responseField.setValue(value);
				responseField.setConfidence(igst.getAmount().getConfidence());
			} catch (Exception e) {
				responseField.setValue("");
			}

		}

	}

	private void getCGSTField(CGST cgst, OCRProjectFieldMapping mapping, SOCRResponseField responseField) {
		if (cgst != null && (cgst.getAmount() != null && cgst.getAmount().getValueCurrency() != null)) {
			try {
				String value = String.valueOf(cgst.getAmount().getValueCurrency().getAmount());
				if (OCRProjectFieldMapping.NUMBER.equals(mapping.getType())) {
					DecimalFormat decimalFormat = decimalFormat(mapping);
					value = decimalFormat.format(Double.valueOf(value));
				}
				responseField.setValue(value);
				responseField.setConfidence(cgst.getAmount().getConfidence());
			} catch (Exception e) {
				responseField.setValue("");
			}

		}

	}

	private void getSGSTField(SGST sgst, OCRProjectFieldMapping mapping, SOCRResponseField responseField) {
		if (sgst != null && (sgst.getAmount() != null && sgst.getAmount().getValueCurrency() != null)) {
			try {
				String value = String.valueOf(sgst.getAmount().getValueCurrency().getAmount());
				if (OCRProjectFieldMapping.NUMBER.equals(mapping.getType())) {
					DecimalFormat decimalFormat = decimalFormat(mapping);
					value = decimalFormat.format(Double.valueOf(value));
				}
				responseField.setValue(value);
				responseField.setConfidence(sgst.getAmount().getConfidence());
			} catch (Exception e) {
				responseField.setValue("");
			}

		}
	}

	private DecimalFormat decimalFormat(OCRProjectFieldMapping mapping) {
		DecimalFormatSymbols symbols = new DecimalFormatSymbols();
		symbols.setGroupingSeparator(StringUtils.isNotEmpty(mapping.getTs()) ? mapping.getTs().toCharArray()[0] : ',');
		symbols.setDecimalSeparator(StringUtils.isNotEmpty(mapping.getDs()) ? mapping.getDs().toCharArray()[0] : '.');
		StringBuilder pattern = new StringBuilder();

		int intDigits = mapping.getMaxIntNo();

		for (int i = 0; i < intDigits; i++) {
			if (i > 0 && (intDigits - i) % 3 == 0) {
				pattern.append(",");
			}
			pattern.append("#");
		}

		pattern.append(".");

		for (int i = 0; i < mapping.getMaxDecimalNo(); i++) {
			pattern.append("0");
		}
		return new DecimalFormat(pattern.toString(), symbols);
	}

	private String getPurchaseOrder(MdiResponsePreview mdiResponse) {
		if (mdiResponse == null || mdiResponse.getKeyValuePairs() == null) {
			return "";
		}
		for (KeyValuePair keyValuePair : mdiResponse.getKeyValuePairs()) {
			if (keyValuePair != null && keyValuePair.getKey() != null
					&& isOrderNoField(keyValuePair.getKey().getContent()) && (keyValuePair.getValue() != null)) {
				return keyValuePair.getValue().getContent();
			}
		}
		return "";
	}

	private boolean isOrderNoField(String inputText) {
		Matcher matcher = ORDER_NO_PATTERN.matcher(inputText);
		return matcher.find();
	}

	private void processPANField(SOCRResponseField headerFields, List<String> foundPANs, VendorTaxId vendorTaxId) {
		for (String pan : foundPANs) {
			if (vendorTaxId.getContent() == null) {
				log.info("VendorPAN is null");

			} else {
				List<String> extractPan = gstIdentifyService.findPanNumber(vendorTaxId.getContent());
				if (!extractPan.isEmpty() && (pan.equals(extractPan.get(0)))) {
					log.info("VendorPAN : " + pan);
					updateResponseFields(headerFields, "PanNumber", pan, vendorTaxId.getConfidence());

				}
			}
		}
	}

	private void updateResponseFields(SOCRResponseField field, String fieldName, String gstValue, double confidence) {
		if (fieldName.equals(field.getName())) {
			field.setValue(gstValue);
			field.setConfidence(confidence);
		}
	}

	private void processLineFields(SOCRResponse response, Map<String, DocumentField> fields, OcrProject ocrProject,
			MdiResponsePreview mdiResponse) {
		DocumentField itemsField = fields.get("Items");
		if (itemsField != null) {
			List<DocumentField> valueArray = itemsField.getValueArray();
			response.setLineFields(new ArrayList<>());

			List<OCRProjectFieldMapping> lineMappings = ocrProject.getLineMappings();
			Set<String> existingDescriptions = new HashSet<>();

			for (DocumentField lineItem : valueArray) {
				Map<String, DocumentField> lineMap = lineItem.getValueObject();
				if (lineMap != null) {
					List<SOCRResponseField> lineItemFields = new ArrayList<>();
					for (OCRProjectFieldMapping lineMapping : lineMappings) {
						if (lineMapping.isEnable()) {

							SOCRResponseField lineResponseField = new SOCRResponseField(lineMapping);
							DocumentField field = lineMap.get(lineMapping.getDataField());
							lineResponseField.setSkeyField(lineMapping.getSkeyField());
							if (field != null) {

								String value = null;
								if (lineMapping.getDataField().equals("ProductCode")
										&& (field.getValueString() != null)) {

									List<Table> tables = mdiResponse.getTables();
									for (Table table : tables) {

										String result = processCustomFieldsForLineItem(table.getCells(), ocrProject);
										if (result != null && !result.isEmpty()) {
											value = field.getContent();
											lineResponseField.setValue(value);
										}
									}

								} else {
									if ("Amount".equals(lineMapping.getDataField())) {
										if (field.getValueCurrency() != null) {
											try {
												if (OCRProjectFieldMapping.NUMBER.equals(lineMapping.getType())) {
													try {
														DecimalFormat decimalFormat = decimalFormat(lineMapping);
														value = decimalFormat.format(
																Double.valueOf(field.getValueCurrency().getAmount()));
													} catch (Exception e) {
														value = "";
													}
												} else {
													value = String.valueOf(field.getValueCurrency().getAmount());
												}
											} catch (Exception e) {
												value = "";
											}
										}
									} else if ("UnitPrice".equals(lineMapping.getDataField())) {
										if (field.getValueCurrency() != null) {
											try {
												if (OCRProjectFieldMapping.NUMBER.equals(lineMapping.getType())) {
													try {
														DecimalFormat decimalFormat = decimalFormat(lineMapping);
														value = decimalFormat.format(
																Double.valueOf(field.getValueCurrency().getAmount()));
													} catch (Exception e) {
														value = "";
													}
												} else {
													value = String.valueOf(field.getValueCurrency().getAmount());
												}
											} catch (Exception e) {
												value = "";
											}
										}
									}

									else {
										try {
											if (OCRProjectFieldMapping.NUMBER.equals(lineMapping.getType())) {
												DecimalFormat decimalFormat = decimalFormat(lineMapping);
												value = decimalFormat.format(Double.valueOf(field.getContent()));
											} else if (OCRProjectFieldMapping.DATE.equals(lineMapping.getType())) {
												String newDate = "";
												String date = GeneralUtil.formatDateToString(field.getContent(),
														lineMapping.getDateFormat());
												if (date.contains("-")) {
													newDate = date.replace("-", lineMapping.getDateSeparator());
													value = newDate;
												} else if (date.contains("/")) {
													newDate = date.replace("/", lineMapping.getDateSeparator());
													value = newDate;
												} else {
													value = date;
												}
											} else {
												value = field.getContent();
											}
										} catch (Exception e) {
											value = "";
										}
									}
									lineResponseField.setValue(value);
									lineResponseField.setConfidence(field.getConfidence());
								}
								// lineResponseField.setBoundingRegions(field.getBoundingRegions());
							}

							lineItemFields.add(lineResponseField);

						}
					}

					String description = getFieldValueByName(lineItemFields, "Description");
					if (description != null) {
						String normalizedDescription = description.replace("\n", " ").trim();
						boolean isDescriptionExisting = existingDescriptions.stream()
								.map(existingDesc -> existingDesc.replace("\n", " ").trim())
								.anyMatch(normalizedDescription::equals);
						if (!isDescriptionExisting) {
							existingDescriptions.add(normalizedDescription);
						}
					}
					if(!ocrProject.getLineMappings().isEmpty()) {
						response.getLineFields().add(new SOCRResponseLineItem(lineItemFields));
					}
				}
			}
		}
	}

	private String getFieldValueByName(List<SOCRResponseField> lineItemFields, String fieldName) {
		for (SOCRResponseField field : lineItemFields) {
			if (field.getName().equalsIgnoreCase(fieldName)) {
				return field.getValue();
			}
		}
		return null;
	}

	private List<Table> getTable(List<DocumentTable> tables) {
		List<Table> tableList = new ArrayList<>();
		if (tables != null) {
			for (DocumentTable table : tables) {
				Table tableDto = new Table();
				tableDto.setRowCount(table.getRowCount());
				tableDto.setColumnCount(table.getColumnCount());
				tableDto.setCells(getCells(table.getCells()));
				tableList.add(tableDto);
			}
		}
		return tableList;

	}

	
	private List<Cell> getCells(List<DocumentTableCell> cells) {
		List<Cell> cellList = new ArrayList<>();
		cells.forEach(cell -> {
			Cell cellDto = new Cell();
			cellDto.setRowIndex(cell.getRowIndex());
			cellDto.setColumnIndex(cell.getColumnIndex());
			cellDto.setContent(cell.getContent());
			cellDto.setBoundingRegions(getBoundingRegions(cell.getBoundingRegions())); 
			cellList.add(cellDto);
		});
		return cellList;

	}
	
	

	private List<BoundingRegionBox> getBoundingRegions(List<BoundingRegion> boundingRegions) {
		List<BoundingRegionBox> boundingRegionList = new ArrayList<>();
		boundingRegions.forEach(boundingRegion -> {
			BoundingRegionBox boundingRegionBox = new BoundingRegionBox();
			boundingRegionBox.setPageNumber(boundingRegion.getPageNumber());
			boundingRegionBox.setPolygon(boundingRegion.getPolygon());
			boundingRegionList.add(boundingRegionBox);
		});
		
		return boundingRegionList;
	}

	private List<PageDto> getPages(List<DocumentPage> pages) {

		List<PageDto> pageList = new ArrayList<>();
		for (int i = 0; i < pages.size(); i++) {
			DocumentPage documentPage = pages.get(i);
			PageDto page = new PageDto();
			page.setAngle(documentPage.getAngle());
			page.setHeight(documentPage.getHeight());
			page.setWidth(documentPage.getWidth());
			page.setPageNumber(documentPage.getPageNumber());
//			page.setSpans(getSpans(documentPage.getSpans()));
//			page.setWords(getWords(documentPage.getWords()));
//			page.setLines(getLines(documentPage.getLines()));
			pageList.add(page);
		}
		return pageList;

	}

	/*
	 * private List<Word> getWords(List<DocumentWord> words) {
	 * 
	 * List<Word> wordList = new ArrayList<>(); words.forEach(word ->{ Word wordDto
	 * = new Word(); wordDto.setContent(word.getContent());
	 * wordDto.setConfidence(word.getConfidence());
	 * wordDto.setPolygon(word.getPolygon());
	 * wordDto.setSpan(getSpan(word.getSpan())); wordList.add(wordDto); }); return
	 * wordList; }
	 */

	/*
	 * private Span getSpan(DocumentSpan span) { Span spanDto = new Span();
	 * spanDto.setLength(spanDto.getLength()); spanDto.setOffset(span.getOffset());
	 * return spanDto;
	 * 
	 * }
	 */

	/*
	 * private List<Line> getLines(List<DocumentLine> lines) { List<Line> lineList =
	 * new ArrayList<>(); lines.forEach(line ->{ Line lineDto = new Line();
	 * lineDto.setContent(line.getContent()); lineDto.setPolygon(line.getPolygon());
	 * lineDto.setSpans(getSpans(line.getSpans())); lineList.add(lineDto); });
	 * return lineList;
	 * 
	 * }
	 */

	private Fields getFields(Document document) {

		Fields fields = new Fields();

		Map<String, DocumentField> invoiceFields = document.getFields();
		DocumentField vendorNameField = invoiceFields.get("VendorName");
		VendorName vendorName = getVendorName(vendorNameField);
		fields.setVendorName(vendorName);
		DocumentField billingAddress = invoiceFields.get("BillingAddress");
		BillingAddress billingAddres = getBillingAddress(billingAddress);
		fields.setBillingAddress(billingAddres);
		DocumentField billingAddressRecipient = invoiceFields.get("BillingAddressRecipient");
		BillingAddressRecipient billingAddressRecipient2 = getBillingAddressRecipient(billingAddressRecipient);
		fields.setBillingAddressRecipient(billingAddressRecipient2);
		DocumentField customerName = invoiceFields.get("CustomerName");
		CustomerName customerName2 = getCustomerName(customerName);
		fields.setCustomerName(customerName2);
		DocumentField invoiceDate = invoiceFields.get("InvoiceDate");
		InvoiceDate invoiceDate2 = getInvoiceDate(invoiceDate);
		fields.setInvoiceDate(invoiceDate2);
		DocumentField invoiceId = invoiceFields.get("InvoiceId");
		InvoiceId invoiceId2 = getInvoiceId(invoiceId);
		fields.setInvoiceId(invoiceId2);
		DocumentField invoiceTotal = invoiceFields.get("InvoiceTotal");
		InvoiceTotal invoiceTotal2 = getInvoiceTotal(invoiceTotal);
		fields.setInvoiceTotal(invoiceTotal2);
		DocumentField paymentTerm = invoiceFields.get("PaymentTerm");
		PaymentTerm paymentTerm2 = getPaymentTerm(paymentTerm);
		fields.setPaymentTerm(paymentTerm2);
		DocumentField shippingAddress = invoiceFields.get("ShippingAddress");
		ShippingAddress shippingAddress2 = getShippingAddress(shippingAddress);
		fields.setShippingAddress(shippingAddress2);
		DocumentField shippingAddressRecipient = invoiceFields.get("ShippingAddressRecipient");
		ShippingAddressRecipient shippingAddressRecipient2 = getShippingAddressRecipient(shippingAddressRecipient);
		fields.setShippingAddressRecipient(shippingAddressRecipient2);
		DocumentField subTotal = invoiceFields.get("SubTotal");
		SubTotal subTotal2 = getSubTotal(subTotal);
		fields.setSubTotal(subTotal2);
		DocumentField totalTax = invoiceFields.get("TotalTax");
		TotalTax totalTax2 = getTotalTax(totalTax);
		fields.setTotalTax(totalTax2);
		DocumentField purchaseOrder = invoiceFields.get("PurchaseOrder");
		PurchaseOrder purchaseOrder2 = getPurchaseOrder(purchaseOrder);
		fields.setPurchaseOrder(purchaseOrder2);
		DocumentField vendorAddress = invoiceFields.get("VendorAddress");
		VendorAddress vendorAddress2 = getVendorAddress(vendorAddress);
		fields.setVendorAddress(vendorAddress2);
		DocumentField vendorAddressRecipient = invoiceFields.get("VendorAddressRecipient");
		VendorAddressRecipient vendorAddressRecipient2 = getVendorAddressRecipient(vendorAddressRecipient);
		fields.setVendorAddressRecipient(vendorAddressRecipient2);
		DocumentField vendorTaxId = invoiceFields.get("VendorTaxId");
		VendorTaxId vendorTaxId2 = getVendorTaxId(vendorTaxId);
		fields.setVendorTaxId(vendorTaxId2);
		DocumentField customerTaxId = invoiceFields.get("CustomerTaxId");
		CustomerTaxId customerTaxId2 = getCustomerTaxId(customerTaxId);
		fields.setCustomerTaxId(customerTaxId2);
		DocumentField customerId = invoiceFields.get("CustomerId");
		CustomerId customerId2 = getCustomerId(customerId);
		fields.setCustomerId(customerId2);
		DocumentField amountDue = invoiceFields.get("AmountDue");
		AmountDue amountDue2 = getAmountDue(amountDue);
		fields.setAmountDue(amountDue2);
		DocumentField totalDiscount = invoiceFields.get("TotalDiscount");
		TotalDiscount totalDiscount2 = getTotalDiscount(totalDiscount);
		fields.setTotalDiscount(totalDiscount2);
		DocumentField previousUnpaidBalance = invoiceFields.get("PreviousUnpaidBalance");
		PreviousUnpaidBalance previousUnpaidBalance2 = getPreviousUnpaidBalance(previousUnpaidBalance);
		fields.setPreviousUnpaidBalance(previousUnpaidBalance2);

		DocumentField dueDate = invoiceFields.get("DueDate");
		DueDate dueDate2 = getDueDate(dueDate);
		fields.setDueDate(dueDate2);

		DocumentField customerAddress = invoiceFields.get("CustomerAddress");
		CustomerAddress customerAddress2 = getCustomerAddress(customerAddress);
		fields.setCustomerAddress(customerAddress2);

		DocumentField customerAddressRecipient = invoiceFields.get("CustomerAddressRecipient");
		CustomerAddressRecipient customerAddressRecipient2 = getCustomerAddressRecipient(customerAddressRecipient);
		fields.setCustomerAddressRecipient(customerAddressRecipient2);

		DocumentField remittanceAddress = invoiceFields.get("RemittanceAddress");
		RemittanceAddress remittanceAddress2 = getRemittanceAddress(remittanceAddress);
		fields.setRemittanceAddress(remittanceAddress2);

		DocumentField remittanceAddressRecipient = invoiceFields.get("RemittanceAddressRecipient");
		RemittanceAddressRecipient remittanceAddressRecipient2 = getRemittanceAddressRecipient(
				remittanceAddressRecipient);
		fields.setRemittanceAddressRecipient(remittanceAddressRecipient2);

		DocumentField serviceAddress = invoiceFields.get("ServiceAddress");
		ServiceAddress serviceAddress2 = getServiceAddress(serviceAddress);
		fields.setServiceAddress(serviceAddress2);

		DocumentField serviceStartDate = invoiceFields.get("ServiceStartDate");
		ServiceStartDate serviceStartDate2 = getServiceStartDate(serviceStartDate);
		fields.setServiceStartDate(serviceStartDate2);

		DocumentField serviceEndDate = invoiceFields.get("ServiceEndDate");
		ServiceEndDate serviceEndDate2 = getServiceEndDate(serviceEndDate);
		fields.setServiceEndDate(serviceEndDate2);

		DocumentField currencyCode = invoiceFields.get("CurrencyCode");
		CurrencyCode currencyCode2 = getCurrencyCode(currencyCode);
		fields.setCurrencyCode(currencyCode2);

		DocumentField items = invoiceFields.get("Items");

		Items items2 = getItems(items);
		fields.setItems(items2);
		DocumentField taxDetails = invoiceFields.get("TaxDetails");
		TaxDetails taxDetails2 = getTaxDetails(taxDetails);
		fields.setTaxDetails(taxDetails2);

		GSTDto gstData = getGSTData(taxDetails2);
		fields.setSgst(gstData.getSgst());
		fields.setCgst(gstData.getCgst());
		fields.setIgst(gstData.getIgst());
		return fields;
	}

	private TaxDetails getTaxDetails(DocumentField taxDetails) {
		TaxDetails taxDetailsDto = new TaxDetails();
		if (taxDetails != null) {
			List<DocumentField> valueArray = taxDetails.getValueArray();
			List<ValueArrayTax> valueArrayTaxList = new ArrayList<>();
			for (DocumentField taxDetail : valueArray) {
				ValueArrayTax valueArrayTax = new ValueArrayTax();
				ValueObjectTax valueObjectTax = new ValueObjectTax();
				Map<String, DocumentField> taxDetailMap = taxDetail.getValueObject();
				if (taxDetailMap != null) {
					for (Map.Entry<String, DocumentField> entry : taxDetailMap.entrySet()) {

						String key = entry.getKey();
						DocumentField val = entry.getValue();
						if (key.equals("Rate")) {
							Rate rate = getRate(val);
							valueObjectTax.setRate(rate);
						}
						if (key.equals("Amount")) {
							Amount amount = getAmount(val);
							valueObjectTax.setAmount(amount);
						}
					}
				}

				valueArrayTax.setContent(taxDetail.getContent());
				valueArrayTax.setSpans(getSpans(taxDetail.getSpans()));
				valueArrayTax.setValueObject(valueObjectTax);
				valueArrayTaxList.add(valueArrayTax);
			}
			taxDetailsDto.setValueArrayTax(valueArrayTaxList);
		}
		return taxDetailsDto;
	}

	private GSTDto getGSTData(TaxDetails taxDetails) {
		List<ValueArrayTax> valueArrayTaxList = taxDetails.getValueArrayTax();
		GSTDto gstDto = new GSTDto();

		if (valueArrayTaxList == null || valueArrayTaxList.isEmpty()) {
			log.info("Not enough elements to compare.");
			return gstDto;
		}

		String gstRegex = "(?i)\\b\\w*(cgst|sgst|igst|utgst)\\w*\\b";
		Pattern gstPattern = Pattern.compile(gstRegex);

		for (ValueArrayTax valueArrayTax : valueArrayTaxList) {
			String content = valueArrayTax.getContent();
			if (content != null) {
				Matcher matcher = gstPattern.matcher(content);

				while (matcher.find()) {
					String matchedGst = matcher.group();

					if (matchedGst.equalsIgnoreCase("sgst") || matchedGst.equalsIgnoreCase("utgst")) {
						SGST sgst = new SGST();
						sgst.setRate(valueArrayTax.getValueObject().getRate());
						sgst.setAmount(valueArrayTax.getValueObject().getAmount());
						gstDto.setSgst(sgst);
					} else if (matchedGst.equalsIgnoreCase("cgst")) {
						CGST cgst = new CGST();
						cgst.setRate(valueArrayTax.getValueObject().getRate());
						cgst.setAmount(valueArrayTax.getValueObject().getAmount());
						gstDto.setCgst(cgst);
					} else if (matchedGst.equalsIgnoreCase("igst")) {
						IGST igst = new IGST();
						igst.setRate(valueArrayTax.getValueObject().getRate());
						igst.setAmount(valueArrayTax.getValueObject().getAmount());
						gstDto.setIgst(igst);
					}
				}
			}
		}

		return gstDto;
	}

	private Rate getRate(DocumentField rate) {
		Rate rateDto = new Rate();
		if (rate != null) {
			rateDto.setContent(rate.getContent());
			List<BoundingRegion> boundingRegions = rate.getBoundingRegions();
			for (BoundingRegion boundingRegion : boundingRegions) {
				BoundingRegionBox boundingRegion2 = new BoundingRegionBox();
				boundingRegion2.setPageNumber(boundingRegion.getPageNumber());
				boundingRegion2.setPolygon(boundingRegion.getPolygon());
				rateDto.setBoundingRegions(List.of(boundingRegion2));
			}
			rateDto.setSpans(getSpans(rate.getSpans()));
			rateDto.setConfidence(rate.getConfidence());
		}
		return rateDto;

	}

	private BillingAddressRecipient getBillingAddressRecipient(DocumentField billingAddressRecipien) {
		BillingAddressRecipient billingAddressRecipient = new BillingAddressRecipient();
		if (billingAddressRecipien != null) {
			billingAddressRecipient.setContent(billingAddressRecipien.getContent());
			List<BoundingRegion> boundingRegions = billingAddressRecipien.getBoundingRegions();
			for (BoundingRegion boundingRegion : boundingRegions) {
				BoundingRegionBox boundingRegion2 = new BoundingRegionBox();
				boundingRegion2.setPageNumber(boundingRegion.getPageNumber());
				boundingRegion2.setPolygon(boundingRegion.getPolygon());
				billingAddressRecipient.setBoundingRegions(List.of(boundingRegion2));
			}
			billingAddressRecipient.setSpans(getSpans(billingAddressRecipien.getSpans()));
			billingAddressRecipient.setConfidence(billingAddressRecipien.getConfidence());
		}
		return billingAddressRecipient;

	}

	private VendorAddress getVendorAddress(DocumentField vendorAddress) {
		VendorAddress vendorAddressO = new VendorAddress();
		if (vendorAddress != null) {
			vendorAddressO.setContent(vendorAddress.getContent());
			ValueAddress valueAddress = new ValueAddress();
			valueAddress.setCity(vendorAddress.getValueAddress().getCity());
			valueAddress.setHouse(vendorAddress.getValueAddress().getHouse());
			valueAddress.setHouseNumber(vendorAddress.getValueAddress().getHouseNumber());
			valueAddress.setPostalCode(vendorAddress.getValueAddress().getPostalCode());
			valueAddress.setStreetAddress(vendorAddress.getValueAddress().getStreetAddress());
			valueAddress.setState(vendorAddress.getValueAddress().getState());
			vendorAddressO.setValueAddress(valueAddress);
			List<BoundingRegion> boundingRegions = vendorAddress.getBoundingRegions();
			for (BoundingRegion boundingRegion : boundingRegions) {
				BoundingRegionBox boundingRegion2 = new BoundingRegionBox();
				boundingRegion2.setPageNumber(boundingRegion.getPageNumber());
				boundingRegion2.setPolygon(boundingRegion.getPolygon());
				vendorAddressO.setBoundingRegions(List.of(boundingRegion2));
			}
			vendorAddressO.setSpans(getSpans(vendorAddress.getSpans()));
			vendorAddressO.setConfidence(vendorAddress.getConfidence());
		}
		return vendorAddressO;

	}

	private PurchaseOrder getPurchaseOrder(DocumentField purchaseOrder) {
		PurchaseOrder purchaseOrderO = new PurchaseOrder();
		if (purchaseOrder != null) {
			purchaseOrderO.setContent(purchaseOrder.getContent());
			purchaseOrderO.setValueString(purchaseOrder.getValueString());
			List<BoundingRegion> boundingRegions = purchaseOrder.getBoundingRegions();
			for (BoundingRegion boundingRegion : boundingRegions) {
				BoundingRegionBox boundingRegion2 = new BoundingRegionBox();
				boundingRegion2.setPageNumber(boundingRegion.getPageNumber());
				boundingRegion2.setPolygon(boundingRegion.getPolygon());
				purchaseOrderO.setBoundingRegions(List.of(boundingRegion2));
			}
			purchaseOrderO.setSpans(getSpans(purchaseOrder.getSpans()));
			purchaseOrderO.setConfidence(purchaseOrder.getConfidence());
		}
		return purchaseOrderO;
	}

	private SubTotal getSubTotal(DocumentField subTotal) {
		SubTotal subTotalO = new SubTotal();
		if (subTotal != null) {
			subTotalO.setContent(subTotal.getContent());
			List<BoundingRegion> boundingRegions = subTotal.getBoundingRegions();
			for (BoundingRegion boundingRegion : boundingRegions) {
				BoundingRegionBox boundingRegion2 = new BoundingRegionBox();
				boundingRegion2.setPageNumber(boundingRegion.getPageNumber());
				boundingRegion2.setPolygon(boundingRegion.getPolygon());
				subTotalO.setBoundingRegions(List.of(boundingRegion2));
			}
			ValueCurrency valueCurrency = new ValueCurrency();
			if (subTotal.getValueCurrency() == null) {
				log.info("Currency value is null");
			} else {
				valueCurrency.setAmount(subTotal.getValueCurrency().getAmount());
				valueCurrency.setCurrencyCode(subTotal.getValueCurrency().getCurrencyCode());
				valueCurrency.setSymbol(subTotal.getValueCurrency().getCurrencySymbol());
			}
			subTotalO.setValueCurrency(valueCurrency);
			subTotalO.setSpans(getSpans(subTotal.getSpans()));
			subTotalO.setConfidence(subTotal.getConfidence());
		}
		return subTotalO;

	}

	private InvoiceId getInvoiceId(DocumentField invoiceId) {
		InvoiceId invoiceIdO = new InvoiceId();
		if (invoiceId != null && (DocumentFieldType.STRING == invoiceId.getType())) {
			invoiceIdO.setContent(invoiceId.getContent());
			List<BoundingRegion> boundingRegions = invoiceId.getBoundingRegions();
			for (BoundingRegion boundingRegion : boundingRegions) {
				BoundingRegionBox boundingRegion2 = new BoundingRegionBox();
				boundingRegion2.setPageNumber(boundingRegion.getPageNumber());
				boundingRegion2.setPolygon(boundingRegion.getPolygon());
				invoiceIdO.setBoundingRegions(List.of(boundingRegion2));
			}
			invoiceIdO.setSpans(getSpans(invoiceId.getSpans()));
			invoiceIdO.setConfidence(invoiceId.getConfidence());
		}
		return invoiceIdO;

	}

	private ShippingAddressRecipient getShippingAddressRecipient(DocumentField shippingAddressRecipient) {
		ShippingAddressRecipient shippingAddressRecipientO = new ShippingAddressRecipient();
		if (shippingAddressRecipient != null && (DocumentFieldType.STRING == shippingAddressRecipient.getType())) {
			shippingAddressRecipientO.setContent(shippingAddressRecipient.getContent());
			List<BoundingRegion> boundingRegions = shippingAddressRecipient.getBoundingRegions();
			for (BoundingRegion boundingRegion : boundingRegions) {
				BoundingRegionBox boundingRegion2 = new BoundingRegionBox();
				boundingRegion2.setPageNumber(boundingRegion.getPageNumber());
				boundingRegion2.setPolygon(boundingRegion.getPolygon());
				shippingAddressRecipientO.setBoundingRegions(List.of(boundingRegion2));
			}
			shippingAddressRecipientO.setSpans(getSpans(shippingAddressRecipient.getSpans()));
			shippingAddressRecipientO.setConfidence(shippingAddressRecipient.getConfidence());
			;
		}
		return shippingAddressRecipientO;
	}

	private PaymentTerm getPaymentTerm(DocumentField paymentTerm) {
		PaymentTerm paymentTermO = new PaymentTerm();
		if (paymentTerm != null) {
			paymentTermO.setContent(paymentTerm.getContent());
			List<BoundingRegion> boundingRegions = paymentTerm.getBoundingRegions();
			for (BoundingRegion boundingRegion : boundingRegions) {
				BoundingRegionBox boundingRegion2 = new BoundingRegionBox();
				boundingRegion2.setPageNumber(boundingRegion.getPageNumber());
				boundingRegion2.setPolygon(boundingRegion.getPolygon());
				paymentTermO.setBoundingRegions(List.of(boundingRegion2));
			}
			paymentTermO.setSpans(getSpans(paymentTerm.getSpans()));
			paymentTermO.setConfidence(paymentTerm.getConfidence());
		}
		return paymentTermO;

	}

	private ShippingAddress getShippingAddress(DocumentField shippingAddress) {

		ShippingAddress shippingAddressO = new ShippingAddress();
		if (shippingAddress != null && (DocumentFieldType.STRING == shippingAddress.getType())) {
			shippingAddressO.setContent(shippingAddress.getContent());
			List<BoundingRegion> boundingRegions = shippingAddress.getBoundingRegions();
			for (BoundingRegion boundingRegion : boundingRegions) {
				BoundingRegionBox boundingRegion2 = new BoundingRegionBox();
				boundingRegion2.setPageNumber(boundingRegion.getPageNumber());
				boundingRegion2.setPolygon(boundingRegion.getPolygon());
				shippingAddressO.setBoundingRegions(List.of(boundingRegion2));
			}
			shippingAddressO.setSpans(getSpans(shippingAddress.getSpans()));
			shippingAddressO.setConfidence(shippingAddress.getConfidence());
			;
		}
		return shippingAddressO;
	}

	private InvoiceTotal getInvoiceTotal(DocumentField invoiceTotal) {
		InvoiceTotal invoiceTotalO = new InvoiceTotal();
		if (invoiceTotal != null) {
			invoiceTotalO.setContent(invoiceTotal.getContent());
			List<BoundingRegion> boundingRegions = invoiceTotal.getBoundingRegions();
			for (BoundingRegion boundingRegion : boundingRegions) {
				BoundingRegionBox boundingRegion2 = new BoundingRegionBox();
				boundingRegion2.setPageNumber(boundingRegion.getPageNumber());
				boundingRegion2.setPolygon(boundingRegion.getPolygon());
				invoiceTotalO.setBoundingRegions(List.of(boundingRegion2));
			}
			ValueCurrency valueCurrency = new ValueCurrency();
			if (invoiceTotal.getValueCurrency() == null) {
				log.info("Currency value is null");
			} else {
				valueCurrency.setAmount(invoiceTotal.getValueCurrency().getAmount());
				valueCurrency.setCurrencyCode(invoiceTotal.getValueCurrency().getCurrencyCode());
				valueCurrency.setSymbol(invoiceTotal.getValueCurrency().getCurrencySymbol());
			}
			invoiceTotalO.setValueCurrency(valueCurrency);
			invoiceTotalO.setSpans(getSpans(invoiceTotal.getSpans()));
			invoiceTotalO.setConfidence(invoiceTotal.getConfidence());
		}
		return invoiceTotalO;

	}

	private PreviousUnpaidBalance getPreviousUnpaidBalance(DocumentField invoiceTotal) {
		PreviousUnpaidBalance previousUnpaidBalanceDto = new PreviousUnpaidBalance();
		if (invoiceTotal != null) {
			previousUnpaidBalanceDto.setContent(invoiceTotal.getContent());
			List<BoundingRegion> boundingRegions = invoiceTotal.getBoundingRegions();
			for (BoundingRegion boundingRegion : boundingRegions) {
				BoundingRegionBox boundingRegion2 = new BoundingRegionBox();
				boundingRegion2.setPageNumber(boundingRegion.getPageNumber());
				boundingRegion2.setPolygon(boundingRegion.getPolygon());
				previousUnpaidBalanceDto.setBoundingRegions(List.of(boundingRegion2));
			}
			ValueCurrency valueCurrency = new ValueCurrency();
			if (invoiceTotal.getValueCurrency() == null) {
				log.info("Currency value is null");
			} else {
				valueCurrency.setAmount(invoiceTotal.getValueCurrency().getAmount());
				valueCurrency.setCurrencyCode(invoiceTotal.getValueCurrency().getCurrencyCode());
				valueCurrency.setSymbol(invoiceTotal.getValueCurrency().getCurrencySymbol());
			}
			previousUnpaidBalanceDto.setValueCurrency(valueCurrency);
			previousUnpaidBalanceDto.setSpans(getSpans(invoiceTotal.getSpans()));
			previousUnpaidBalanceDto.setConfidence(invoiceTotal.getConfidence());
		}
		return previousUnpaidBalanceDto;

	}

	private TotalDiscount getTotalDiscount(DocumentField totalDiscount) {
		TotalDiscount totalDiscountDto = new TotalDiscount();
		if (totalDiscount != null) {
			totalDiscountDto.setContent(totalDiscount.getContent());
			List<BoundingRegion> boundingRegions = totalDiscount.getBoundingRegions();
			for (BoundingRegion boundingRegion : boundingRegions) {
				BoundingRegionBox boundingRegion2 = new BoundingRegionBox();
				boundingRegion2.setPageNumber(boundingRegion.getPageNumber());
				boundingRegion2.setPolygon(boundingRegion.getPolygon());
				totalDiscountDto.setBoundingRegions(List.of(boundingRegion2));
			}
			ValueCurrency valueCurrency = new ValueCurrency();
			if (totalDiscount.getValueCurrency() == null) {
				log.info("Currency value is null");
			} else {
				valueCurrency.setAmount(totalDiscount.getValueCurrency().getAmount());
				valueCurrency.setCurrencyCode(totalDiscount.getValueCurrency().getCurrencyCode());
				valueCurrency.setSymbol(totalDiscount.getValueCurrency().getCurrencySymbol());
			}
			totalDiscountDto.setValueCurrency(valueCurrency);
			totalDiscountDto.setSpans(getSpans(totalDiscount.getSpans()));
			totalDiscountDto.setConfidence(totalDiscount.getConfidence());
		}
		return totalDiscountDto;

	}

	private AmountDue getAmountDue(DocumentField amountDue) {
		AmountDue amountDueDto = new AmountDue();
		if (amountDue != null) {
			amountDueDto.setContent(amountDue.getContent());
			List<BoundingRegion> boundingRegions = amountDue.getBoundingRegions();
			for (BoundingRegion boundingRegion : boundingRegions) {
				BoundingRegionBox boundingRegion2 = new BoundingRegionBox();
				boundingRegion2.setPageNumber(boundingRegion.getPageNumber());
				boundingRegion2.setPolygon(boundingRegion.getPolygon());
				amountDueDto.setBoundingRegions(List.of(boundingRegion2));
			}
			ValueCurrency valueCurrency = new ValueCurrency();
			if (amountDue.getValueCurrency() == null) {
				log.info("Currency value is null");
			} else {
				valueCurrency.setAmount(amountDue.getValueCurrency().getAmount());
				valueCurrency.setCurrencyCode(amountDue.getValueCurrency().getCurrencyCode());
				valueCurrency.setSymbol(amountDue.getValueCurrency().getCurrencySymbol());
			}
			amountDueDto.setValueCurrency(valueCurrency);
			amountDueDto.setSpans(getSpans(amountDue.getSpans()));
			amountDueDto.setConfidence(amountDue.getConfidence());
		}
		return amountDueDto;

	}

	private Amount getAmount(DocumentField amountDue) {
		Amount amountDueDto = new Amount();
		if (amountDue != null) {
			amountDueDto.setContent(amountDue.getContent());
			List<BoundingRegion> boundingRegions = amountDue.getBoundingRegions();
			for (BoundingRegion boundingRegion : boundingRegions) {
				BoundingRegionBox boundingRegion2 = new BoundingRegionBox();
				boundingRegion2.setPageNumber(boundingRegion.getPageNumber());
				boundingRegion2.setPolygon(boundingRegion.getPolygon());
				amountDueDto.setBoundingRegions(List.of(boundingRegion2));
			}
			ValueCurrency valueCurrency = new ValueCurrency();
			if (amountDue.getValueCurrency() == null) {
				log.info("Currency value is null");
			} else {
				valueCurrency.setAmount(amountDue.getValueCurrency().getAmount());
				valueCurrency.setCurrencyCode(amountDue.getValueCurrency().getCurrencyCode());
				valueCurrency.setSymbol(amountDue.getValueCurrency().getCurrencySymbol());
			}
			amountDueDto.setValueCurrency(valueCurrency);
			amountDueDto.setSpans(getSpans(amountDue.getSpans()));
			amountDueDto.setConfidence(amountDue.getConfidence());
		}
		return amountDueDto;

	}

	private InvoiceDate getInvoiceDate(DocumentField invoiceDate) {

		InvoiceDate invoiceDateDto = new InvoiceDate();
		if (invoiceDate != null) {
			invoiceDateDto.setContent(invoiceDate.getValueDate());
			List<BoundingRegion> boundingRegions = invoiceDate.getBoundingRegions();
			for (BoundingRegion boundingRegion : boundingRegions) {
				BoundingRegionBox boundingRegion2 = new BoundingRegionBox();
				boundingRegion2.setPageNumber(boundingRegion.getPageNumber());
				boundingRegion2.setPolygon(boundingRegion.getPolygon());
				invoiceDateDto.setBoundingRegions(List.of(boundingRegion2));
			}
			invoiceDateDto.setSpans(getSpans(invoiceDate.getSpans()));
			invoiceDateDto.setConfidence(invoiceDate.getConfidence());
		}
		return invoiceDateDto;
	}

	private ServiceStartDate getServiceStartDate(DocumentField serviceStartDate) {

		ServiceStartDate serviceStartDateDto = new ServiceStartDate();
		if (serviceStartDate != null) {
			serviceStartDateDto.setContent(serviceStartDate.getValueDate());
			List<BoundingRegion> boundingRegions = serviceStartDate.getBoundingRegions();
			for (BoundingRegion boundingRegion : boundingRegions) {
				BoundingRegionBox boundingRegion2 = new BoundingRegionBox();
				boundingRegion2.setPageNumber(boundingRegion.getPageNumber());
				boundingRegion2.setPolygon(boundingRegion.getPolygon());
				serviceStartDateDto.setBoundingRegions(List.of(boundingRegion2));
			}
			serviceStartDateDto.setSpans(getSpans(serviceStartDate.getSpans()));
			serviceStartDateDto.setConfidence(serviceStartDate.getConfidence());
		}
		return serviceStartDateDto;
	}

	private ServiceEndDate getServiceEndDate(DocumentField serviceEndDate) {

		ServiceEndDate serviceEndDateDto = new ServiceEndDate();
		if (serviceEndDate != null) {
			serviceEndDateDto.setContent(serviceEndDate.getValueDate());
			List<BoundingRegion> boundingRegions = serviceEndDate.getBoundingRegions();
			for (BoundingRegion boundingRegion : boundingRegions) {
				BoundingRegionBox boundingRegion2 = new BoundingRegionBox();
				boundingRegion2.setPageNumber(boundingRegion.getPageNumber());
				boundingRegion2.setPolygon(boundingRegion.getPolygon());
				serviceEndDateDto.setBoundingRegions(List.of(boundingRegion2));
			}
			serviceEndDateDto.setSpans(getSpans(serviceEndDate.getSpans()));
			serviceEndDateDto.setConfidence(serviceEndDate.getConfidence());
		}
		return serviceEndDateDto;
	}

	private DueDate getDueDate(DocumentField dueDate) {

		DueDate dueDateDto = new DueDate();
		if (dueDate != null) {
			dueDateDto.setContent(dueDate.getValueDate());
			List<BoundingRegion> boundingRegions = dueDate.getBoundingRegions();
			for (BoundingRegion boundingRegion : boundingRegions) {
				BoundingRegionBox boundingRegion2 = new BoundingRegionBox();
				boundingRegion2.setPageNumber(boundingRegion.getPageNumber());
				boundingRegion2.setPolygon(boundingRegion.getPolygon());
				dueDateDto.setBoundingRegions(List.of(boundingRegion2));
			}
			dueDateDto.setSpans(getSpans(dueDate.getSpans()));
			dueDateDto.setConfidence(dueDate.getConfidence());
		}
		return dueDateDto;
	}

	private CustomerName getCustomerName(DocumentField customrName) {
		CustomerName customerName = new CustomerName();
		if (customrName != null && (DocumentFieldType.STRING == customrName.getType())) {
			customerName.setContent(customerName.getContent());
			List<BoundingRegion> boundingRegions = customrName.getBoundingRegions();
			for (BoundingRegion boundingRegion : boundingRegions) {
				BoundingRegionBox boundingRegion2 = new BoundingRegionBox();
				boundingRegion2.setPageNumber(boundingRegion.getPageNumber());
				boundingRegion2.setPolygon(boundingRegion.getPolygon());
				customerName.setBoundingRegions(List.of(boundingRegion2));
			}
			customerName.setSpans(getSpans(customrName.getSpans()));
			customerName.setConfidence(customrName.getConfidence());
			;
		}
		return customerName;

	}

	private CurrencyCode getCurrencyCode(DocumentField currencyCode) {
		CurrencyCode currencyCodeDto = new CurrencyCode();
		if (currencyCode != null && (DocumentFieldType.STRING == currencyCode.getType())) {
			currencyCodeDto.setContent(currencyCode.getContent());
			List<BoundingRegion> boundingRegions = currencyCode.getBoundingRegions();
			for (BoundingRegion boundingRegion : boundingRegions) {
				BoundingRegionBox boundingRegion2 = new BoundingRegionBox();
				boundingRegion2.setPageNumber(boundingRegion.getPageNumber());
				boundingRegion2.setPolygon(boundingRegion.getPolygon());
				currencyCodeDto.setBoundingRegions(List.of(boundingRegion2));
			}
			currencyCodeDto.setSpans(getSpans(currencyCode.getSpans()));
			currencyCodeDto.setConfidence(currencyCode.getConfidence());

		}
		return currencyCodeDto;

	}

	private VendorTaxId getVendorTaxId(DocumentField vendorTaxId) {
		VendorTaxId vendorTaxIdO = new VendorTaxId();
		if (vendorTaxId != null) {
			vendorTaxIdO.setContent(vendorTaxId.getContent());
			List<BoundingRegion> boundingRegions = vendorTaxId.getBoundingRegions();
			for (BoundingRegion boundingRegion : boundingRegions) {
				BoundingRegionBox boundingRegion2 = new BoundingRegionBox();
				boundingRegion2.setPageNumber(boundingRegion.getPageNumber());
				boundingRegion2.setPolygon(boundingRegion.getPolygon());
				vendorTaxIdO.setBoundingRegions(List.of(boundingRegion2));
			}
			vendorTaxIdO.setSpans(getSpans(vendorTaxId.getSpans()));
			vendorTaxIdO.setConfidence(vendorTaxId.getConfidence());
		}
		return vendorTaxIdO;

	}

	private CustomerTaxId getCustomerTaxId(DocumentField customerTaxId) {
		CustomerTaxId customerTaxIdDto = new CustomerTaxId();
		if (customerTaxId != null) {
			customerTaxIdDto.setContent(customerTaxId.getContent());
			List<BoundingRegion> boundingRegions = customerTaxId.getBoundingRegions();
			for (BoundingRegion boundingRegion : boundingRegions) {
				BoundingRegionBox boundingRegion2 = new BoundingRegionBox();
				boundingRegion2.setPageNumber(boundingRegion.getPageNumber());
				boundingRegion2.setPolygon(boundingRegion.getPolygon());
				customerTaxIdDto.setBoundingRegions(List.of(boundingRegion2));
			}
			customerTaxIdDto.setSpans(getSpans(customerTaxId.getSpans()));
			customerTaxIdDto.setConfidence(customerTaxId.getConfidence());
		}
		return customerTaxIdDto;

	}

	private CustomerId getCustomerId(DocumentField customerId) {
		CustomerId customerIdDto = new CustomerId();
		if (customerId != null) {
			customerIdDto.setContent(customerId.getContent());
			List<BoundingRegion> boundingRegions = customerId.getBoundingRegions();
			for (BoundingRegion boundingRegion : boundingRegions) {
				BoundingRegionBox boundingRegion2 = new BoundingRegionBox();
				boundingRegion2.setPageNumber(boundingRegion.getPageNumber());
				boundingRegion2.setPolygon(boundingRegion.getPolygon());
				customerIdDto.setBoundingRegions(List.of(boundingRegion2));
			}
			customerIdDto.setSpans(getSpans(customerId.getSpans()));
			customerIdDto.setConfidence(customerId.getConfidence());
		}
		return customerIdDto;

	}

	private BillingAddress getBillingAddress(DocumentField billingAddress) {
		BillingAddress billingAddres = new BillingAddress();
		if (billingAddress != null) {
			billingAddres.setContent(billingAddress.getContent());
			ValueAddress valueAddress = new ValueAddress();
			valueAddress.setCity(billingAddress.getValueAddress().getCity());
			valueAddress.setHouse(billingAddress.getValueAddress().getHouse());
			valueAddress.setHouseNumber(billingAddress.getValueAddress().getHouseNumber());
			valueAddress.setPostalCode(billingAddress.getValueAddress().getPostalCode());
			valueAddress.setStreetAddress(billingAddress.getValueAddress().getStreetAddress());
			valueAddress.setState(billingAddress.getValueAddress().getState());
			billingAddres.setValueAddress(valueAddress);
			List<BoundingRegion> boundingRegions = billingAddress.getBoundingRegions();
			for (BoundingRegion boundingRegion : boundingRegions) {
				BoundingRegionBox boundingRegion2 = new BoundingRegionBox();
				boundingRegion2.setPageNumber(boundingRegion.getPageNumber());
				boundingRegion2.setPolygon(boundingRegion.getPolygon());
				billingAddres.setBoundingRegions(List.of(boundingRegion2));
			}
			billingAddres.setSpans(getSpans(billingAddress.getSpans()));
			billingAddres.setConfidence(billingAddress.getConfidence());
		}
		return billingAddres;

	}

	private CustomerAddress getCustomerAddress(DocumentField customerAddress) {
		CustomerAddress customerAddressDto = new CustomerAddress();
		if (customerAddress != null) {
			customerAddressDto.setContent(customerAddress.getContent());
			ValueAddress valueAddress = new ValueAddress();
			valueAddress.setCity(customerAddress.getValueAddress().getCity());
			valueAddress.setHouse(customerAddress.getValueAddress().getHouse());
			valueAddress.setHouseNumber(customerAddress.getValueAddress().getHouseNumber());
			valueAddress.setPostalCode(customerAddress.getValueAddress().getPostalCode());
			valueAddress.setStreetAddress(customerAddress.getValueAddress().getStreetAddress());
			valueAddress.setState(customerAddress.getValueAddress().getState());
			customerAddressDto.setValueAddress(valueAddress);
			List<BoundingRegion> boundingRegions = customerAddress.getBoundingRegions();
			for (BoundingRegion boundingRegion : boundingRegions) {
				BoundingRegionBox boundingRegion2 = new BoundingRegionBox();
				boundingRegion2.setPageNumber(boundingRegion.getPageNumber());
				boundingRegion2.setPolygon(boundingRegion.getPolygon());
				customerAddressDto.setBoundingRegions(List.of(boundingRegion2));
			}
			customerAddressDto.setSpans(getSpans(customerAddress.getSpans()));
			customerAddressDto.setConfidence(customerAddress.getConfidence());
		}
		return customerAddressDto;

	}

	private CustomerAddressRecipient getCustomerAddressRecipient(DocumentField customerAddressRecipient) {
		CustomerAddressRecipient customerAddressRecipientDto = new CustomerAddressRecipient();
		if (customerAddressRecipient != null) {
			customerAddressRecipientDto.setContent(customerAddressRecipient.getContent());
			List<BoundingRegion> boundingRegions = customerAddressRecipient.getBoundingRegions();
			for (BoundingRegion boundingRegion : boundingRegions) {
				BoundingRegionBox boundingRegion2 = new BoundingRegionBox();
				boundingRegion2.setPageNumber(boundingRegion.getPageNumber());
				boundingRegion2.setPolygon(boundingRegion.getPolygon());
				customerAddressRecipientDto.setBoundingRegions(List.of(boundingRegion2));
			}
			customerAddressRecipientDto.setSpans(getSpans(customerAddressRecipient.getSpans()));
			customerAddressRecipientDto.setConfidence(customerAddressRecipient.getConfidence());
		}
		return customerAddressRecipientDto;

	}

	private RemittanceAddress getRemittanceAddress(DocumentField remittanceAddress) {
		RemittanceAddress remittanceAddressDto = new RemittanceAddress();
		if (remittanceAddress != null) {
			remittanceAddressDto.setContent(remittanceAddress.getContent());
			ValueAddress valueAddress = new ValueAddress();
			valueAddress.setCity(remittanceAddress.getValueAddress().getCity());
			valueAddress.setHouse(remittanceAddress.getValueAddress().getHouse());
			valueAddress.setHouseNumber(remittanceAddress.getValueAddress().getHouseNumber());
			valueAddress.setPostalCode(remittanceAddress.getValueAddress().getPostalCode());
			valueAddress.setStreetAddress(remittanceAddress.getValueAddress().getStreetAddress());
			valueAddress.setState(remittanceAddress.getValueAddress().getState());
			remittanceAddressDto.setValueAddress(valueAddress);
			List<BoundingRegion> boundingRegions = remittanceAddress.getBoundingRegions();
			for (BoundingRegion boundingRegion : boundingRegions) {
				BoundingRegionBox boundingRegion2 = new BoundingRegionBox();
				boundingRegion2.setPageNumber(boundingRegion.getPageNumber());
				boundingRegion2.setPolygon(boundingRegion.getPolygon());
				remittanceAddressDto.setBoundingRegions(List.of(boundingRegion2));
			}
			remittanceAddressDto.setSpans(getSpans(remittanceAddress.getSpans()));
			remittanceAddressDto.setConfidence(remittanceAddress.getConfidence());
		}
		return remittanceAddressDto;

	}

	private RemittanceAddressRecipient getRemittanceAddressRecipient(DocumentField remittanceAddressRecipient) {
		RemittanceAddressRecipient remittanceAddressRecipientDto = new RemittanceAddressRecipient();
		if (remittanceAddressRecipient != null) {
			remittanceAddressRecipientDto.setContent(remittanceAddressRecipient.getContent());
			List<BoundingRegion> boundingRegions = remittanceAddressRecipient.getBoundingRegions();
			for (BoundingRegion boundingRegion : boundingRegions) {
				BoundingRegionBox boundingRegion2 = new BoundingRegionBox();
				boundingRegion2.setPageNumber(boundingRegion.getPageNumber());
				boundingRegion2.setPolygon(boundingRegion.getPolygon());
				remittanceAddressRecipientDto.setBoundingRegions(List.of(boundingRegion2));
			}
			remittanceAddressRecipientDto.setSpans(getSpans(remittanceAddressRecipient.getSpans()));
			remittanceAddressRecipientDto.setConfidence(remittanceAddressRecipient.getConfidence());
		}
		return remittanceAddressRecipientDto;

	}

	private ServiceAddress getServiceAddress(DocumentField serviceAddress) {
		ServiceAddress serviceAddressDto = new ServiceAddress();
		if (serviceAddress != null) {
			serviceAddressDto.setContent(serviceAddress.getContent());
			ValueAddress valueAddress = new ValueAddress();
			valueAddress.setCity(serviceAddress.getValueAddress().getCity());
			valueAddress.setHouse(serviceAddress.getValueAddress().getHouse());
			valueAddress.setHouseNumber(serviceAddress.getValueAddress().getHouseNumber());
			valueAddress.setPostalCode(serviceAddress.getValueAddress().getPostalCode());
			valueAddress.setStreetAddress(serviceAddress.getValueAddress().getStreetAddress());
			valueAddress.setState(serviceAddress.getValueAddress().getState());
			serviceAddressDto.setValueAddress(valueAddress);
			List<BoundingRegion> boundingRegions = serviceAddress.getBoundingRegions();
			for (BoundingRegion boundingRegion : boundingRegions) {
				BoundingRegionBox boundingRegion2 = new BoundingRegionBox();
				boundingRegion2.setPageNumber(boundingRegion.getPageNumber());
				boundingRegion2.setPolygon(boundingRegion.getPolygon());
				serviceAddressDto.setBoundingRegions(List.of(boundingRegion2));
			}
			serviceAddressDto.setSpans(getSpans(serviceAddress.getSpans()));
			serviceAddressDto.setConfidence(serviceAddress.getConfidence());
		}
		return serviceAddressDto;

	}

	private Items getItems(DocumentField invoiceItemsField) {

		Items items = new Items();
		if (invoiceItemsField != null && (DocumentFieldType.ARRAY == invoiceItemsField.getType())) {
			List<DocumentField> receiptItems = invoiceItemsField.getValueArray();

			List<ValueArray> valueArrays = new ArrayList<>();
			for (DocumentField receiptItem : receiptItems) {
				ValueArray valueArray = new ValueArray();
				if (DocumentFieldType.OBJECT == receiptItem.getType()) {
					Map<String, DocumentField> documentFieldMap = receiptItem.getValueObject();
					ValueObject valueObject = new ValueObject();
					if (documentFieldMap != null) {
						for (Map.Entry<String, DocumentField> entry : documentFieldMap.entrySet()) {
							String key = entry.getKey();
							DocumentField value = entry.getValue();
							if ("Description".equals(key) && (DocumentFieldType.STRING == value.getType())) {

								Description description = new Description();
								List<BoundingRegion> boundingRegions = value.getBoundingRegions();
								for (BoundingRegion boundingRegion : boundingRegions) {
									BoundingRegionBox boundingRegion2 = new BoundingRegionBox();
									boundingRegion2.setPageNumber(boundingRegion.getPageNumber());
									boundingRegion2.setPolygon(boundingRegion.getPolygon());
									description.setBoundingRegions(List.of(boundingRegion2));
								}
								description.setValueString(value.getValueString());
								description.setContent(value.getContent());
								valueObject.setDescription(description);
							}
							if ("Quantity".equals(key)) {
								Quantity quantity = new Quantity();
								List<BoundingRegion> boundingRegions = value.getBoundingRegions();
								for (BoundingRegion boundingRegion : boundingRegions) {
									BoundingRegionBox boundingRegion2 = new BoundingRegionBox();
									boundingRegion2.setPageNumber(boundingRegion.getPageNumber());
									boundingRegion2.setPolygon(boundingRegion.getPolygon());
									quantity.setBoundingRegions(List.of(boundingRegion2));
								}
								quantity.setContent(value.getContent());
								valueObject.setQuantity(quantity);
							}
							if ("UnitPrice".equals(key)) {
								String unitPrice = value.getContent();
								UnitPrice unitPrice2 = new UnitPrice();
								List<BoundingRegion> boundingRegions = value.getBoundingRegions();
								for (BoundingRegion boundingRegion : boundingRegions) {
									BoundingRegionBox boundingRegion2 = new BoundingRegionBox();
									boundingRegion2.setPageNumber(boundingRegion.getPageNumber());
									boundingRegion2.setPolygon(boundingRegion.getPolygon());
									unitPrice2.setBoundingRegions(List.of(boundingRegion2));
								}
								ValueCurrency valueCurrency = new ValueCurrency();
								if (value.getValueCurrency() == null) {
									log.info("Currency value is null");
								} else {
									valueCurrency.setAmount(value.getValueCurrency().getAmount());
									valueCurrency.setCurrencyCode(value.getValueCurrency().getCurrencyCode());
									valueCurrency.setSymbol(value.getValueCurrency().getCurrencySymbol());
								}
								unitPrice2.setValueCurrency(valueCurrency);
								unitPrice2.setContent(unitPrice);
								valueObject.setUnitPrice(unitPrice2);
							}
							if ("Amount".equals(key)) {
								String amount2 = value.getContent();
								Amount amount = new Amount();
								List<BoundingRegion> boundingRegions = value.getBoundingRegions();
								for (BoundingRegion boundingRegion : boundingRegions) {
									BoundingRegionBox boundingRegion2 = new BoundingRegionBox();
									boundingRegion2.setPageNumber(boundingRegion.getPageNumber());
									boundingRegion2.setPolygon(boundingRegion.getPolygon());
									amount.setBoundingRegions(List.of(boundingRegion2));
								}
								ValueCurrency valueCurrency = new ValueCurrency();
								if (value.getValueCurrency() == null) {
									log.info("Currency value is null");
								} else {
									valueCurrency.setAmount(value.getValueCurrency().getAmount());
									valueCurrency.setCurrencyCode(value.getValueCurrency().getCurrencyCode());
									valueCurrency.setSymbol(value.getValueCurrency().getCurrencySymbol());
								}
								amount.setValueCurrency(valueCurrency);
								amount.setContent(amount2);
								valueObject.setAmount(amount);

							}
							if ("Unit".equals(key)) {
								String unitString = value.getContent();
								Unit unit = new Unit();
								List<BoundingRegion> boundingRegions = value.getBoundingRegions();
								for (BoundingRegion boundingRegion : boundingRegions) {
									BoundingRegionBox boundingRegion2 = new BoundingRegionBox();
									boundingRegion2.setPageNumber(boundingRegion.getPageNumber());
									boundingRegion2.setPolygon(boundingRegion.getPolygon());
									unit.setBoundingRegions(List.of(boundingRegion2));
								}
								unit.setContent(unitString);
								valueObject.setUnit(unit);
							}

							if ("Tax".equals(key)) {
								String unitString = value.getContent();
								Tax tax = new Tax();
								List<BoundingRegion> boundingRegions = value.getBoundingRegions();
								for (BoundingRegion boundingRegion : boundingRegions) {
									BoundingRegionBox boundingRegion2 = new BoundingRegionBox();
									boundingRegion2.setPageNumber(boundingRegion.getPageNumber());
									boundingRegion2.setPolygon(boundingRegion.getPolygon());
									tax.setBoundingRegions(List.of(boundingRegion2));
								}
								tax.setContent(unitString);
								valueObject.setTax(tax);
							}

							if ("TaxRate".equals(key)) {
								String unitString = value.getContent();
								TaxRate taxRate = new TaxRate();
								List<BoundingRegion> boundingRegions = value.getBoundingRegions();
								for (BoundingRegion boundingRegion : boundingRegions) {
									BoundingRegionBox boundingRegion2 = new BoundingRegionBox();
									boundingRegion2.setPageNumber(boundingRegion.getPageNumber());
									boundingRegion2.setPolygon(boundingRegion.getPolygon());
									taxRate.setBoundingRegions(List.of(boundingRegion2));
								}
								taxRate.setContent(unitString);
								valueObject.setTaxRate(taxRate);
							}

							if ("ProductCode".equals(key)) {
								String unitString = value.getContent();
								ProductCode productCode = new ProductCode();
								List<BoundingRegion> boundingRegions = value.getBoundingRegions();
								for (BoundingRegion boundingRegion : boundingRegions) {
									BoundingRegionBox boundingRegion2 = new BoundingRegionBox();
									boundingRegion2.setPageNumber(boundingRegion.getPageNumber());
									boundingRegion2.setPolygon(boundingRegion.getPolygon());
									productCode.setBoundingRegions(List.of(boundingRegion2));
								}
								productCode.setContent(unitString);
								valueObject.setProductCode(productCode);
							}

							if ("Date".equals(key)) {
								LocalDate unitString = value.getValueDate();
								Date date = new Date();
								List<BoundingRegion> boundingRegions = value.getBoundingRegions();
								for (BoundingRegion boundingRegion : boundingRegions) {
									BoundingRegionBox boundingRegion2 = new BoundingRegionBox();
									boundingRegion2.setPageNumber(boundingRegion.getPageNumber());
									boundingRegion2.setPolygon(boundingRegion.getPolygon());
									date.setBoundingRegions(List.of(boundingRegion2));
								}
								date.setContent(unitString);
								valueObject.setDate(date);
							}

						}
					}
					valueArray.setValueObject(valueObject);
					valueArrays.add(valueArray);
				}
			}
			items.setType("array");
			items.setValueArray(valueArrays);
		}
		return items;
	}

	private TotalTax getTotalTax(DocumentField totalTax) {
		TotalTax totalTaxO = new TotalTax();
		if (totalTax != null) {
			totalTaxO.setContent(totalTax.getContent());
			List<BoundingRegion> boundingRegions = totalTax.getBoundingRegions();
			for (BoundingRegion boundingRegion : boundingRegions) {
				BoundingRegionBox boundingRegion2 = new BoundingRegionBox();
				boundingRegion2.setPageNumber(boundingRegion.getPageNumber());
				boundingRegion2.setPolygon(boundingRegion.getPolygon());
				totalTaxO.setBoundingRegions(List.of(boundingRegion2));
			}
			ValueCurrency valueCurrency = new ValueCurrency();
			if (totalTax.getValueCurrency() == null) {
				log.info("Currency value is null");
			} else {
				valueCurrency.setAmount(totalTax.getValueCurrency().getAmount());
				valueCurrency.setCurrencyCode(totalTax.getValueCurrency().getCurrencyCode());
				valueCurrency.setSymbol(totalTax.getValueCurrency().getCurrencySymbol());
			}
			totalTaxO.setValueCurrency(valueCurrency);
			totalTaxO.setSpans(getSpans(totalTax.getSpans()));
			totalTaxO.setConfidence(totalTax.getConfidence());
		}
		return totalTaxO;
	}

	private VendorAddressRecipient getVendorAddressRecipient(DocumentField vendorAddressRecipient) {
		VendorAddressRecipient vendorAddressRecipientO = new VendorAddressRecipient();
		if (vendorAddressRecipient != null) {
			vendorAddressRecipientO.setContent(vendorAddressRecipient.getContent());
			List<BoundingRegion> boundingRegions = vendorAddressRecipient.getBoundingRegions();
			for (BoundingRegion boundingRegion : boundingRegions) {
				BoundingRegionBox boundingRegion2 = new BoundingRegionBox();
				boundingRegion2.setPageNumber(boundingRegion.getPageNumber());
				boundingRegion2.setPolygon(boundingRegion.getPolygon());
				vendorAddressRecipientO.setBoundingRegions(List.of(boundingRegion2));
			}
			vendorAddressRecipientO.setSpans(getSpans(vendorAddressRecipient.getSpans()));
			vendorAddressRecipientO.setConfidence(vendorAddressRecipient.getConfidence());
		}
		return vendorAddressRecipientO;

	}

	private VendorName getVendorName(DocumentField vendorNameField) {
		VendorName vendorName = new VendorName();
		if (vendorNameField != null && (DocumentFieldType.STRING == vendorNameField.getType())) {
			vendorName.setValueString(vendorNameField.getValueString());
			vendorName.setContent(vendorNameField.getContent());
			List<BoundingRegion> boundingRegions = vendorNameField.getBoundingRegions();
			for (BoundingRegion boundingRegion : boundingRegions) {
				BoundingRegionBox boundingRegion2 = new BoundingRegionBox();
				boundingRegion2.setPageNumber(boundingRegion.getPageNumber());
				boundingRegion2.setPolygon(boundingRegion.getPolygon());
				vendorName.setBoundingRegions(List.of(boundingRegion2));
			}
			vendorName.setSpans(getSpans(vendorNameField.getSpans()));
			vendorName.setConfidence(vendorNameField.getConfidence());
		}
		return vendorName;
	}

	private List<Span> getSpans(List<DocumentSpan> spans) {
		List<Span> spanList = new ArrayList<>();
		if (spans != null) {
			spans.forEach(span -> {
				Span spanDto = new Span();
				spanDto.setLength(spanDto.getLength());
				spanDto.setOffset(span.getOffset());
				spanList.add(spanDto);
			});
		}
		return spanList;
	}

	private KeyValuePair getKeyValuePair(DocumentKeyValuePair keyValuePair) {
		KeyValuePair keyValuePairDto = new KeyValuePair();
		Key key = getKey(keyValuePair.getKey());
		ValueDto value = getValue(keyValuePair.getValue());
		keyValuePairDto.setKey(key);
		keyValuePairDto.setValue(value);
		keyValuePairDto.setConfidence(keyValuePair.getConfidence());
		return keyValuePairDto;
	}

	private ValueDto getValue(DocumentKeyValueElement value) {
		ValueDto valueDto = new ValueDto();
		if (value == null) {
			log.info("KeyValuePair value is null.");
		} else {
			valueDto.setContent(value.getContent());
//			valueDto.setBoundingRegions(value.getBoundingRegions());
		}
		return valueDto;
	}

	private Key getKey(DocumentKeyValueElement key) {
		Key keyDto = new Key();
		keyDto.setContent(key.getContent());
		// keyDto.setBoundingRegions(key.getBoundingRegions());
		return keyDto;
	}

	
}

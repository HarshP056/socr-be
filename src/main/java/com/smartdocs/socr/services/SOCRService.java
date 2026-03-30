package com.smartdocs.socr.services;

import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.net.MalformedURLException;
import java.net.URL;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

import javax.imageio.ImageIO;

import com.smartdocs.s1.model.PurchaseOrder;
import com.smartdocs.s1.repository.S1PurchaseOrderRepository;
import com.smartdocs.socr.dto.*;
import com.smartdocs.socr.preview.dto.Field;
import org.apache.commons.lang3.StringUtils;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.rendering.ImageType;
import org.apache.pdfbox.rendering.PDFRenderer;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.smartdocs.constant.SOCRConstants;
import com.smartdocs.document.service.DocumentUploadService;
import com.smartdocs.document.service.UploadFilesToSmartStoreService;
import com.smartdocs.dto.response.JsonResponse;
import com.smartdocs.model.InvoiceBuffer;
import com.smartdocs.model.SmartStoreConfiguration;
import com.smartdocs.model.helper.DocumentHelper;
import com.smartdocs.repository.InvoiceBufferRepository;
import com.smartdocs.repository.SmartStoreConfigurationRepository;
import com.smartdocs.rest.service.ExceptionLogService;
import com.smartdocs.service.util.GeneralUtil;
import com.smartdocs.socr.model.MDIResponse;
import com.smartdocs.socr.model.MdiResponsePreview;
import com.smartdocs.socr.model.OCRReqExecutionLog;
import com.smartdocs.socr.model.OcrProject;
import com.smartdocs.socr.model.SOCRRequestData;
import com.smartdocs.socr.model.SOCRResponse;
import com.smartdocs.socr.model.Vendor;
import com.smartdocs.socr.model.helper.OCRProjectFieldMapping;
import com.smartdocs.socr.model.helper.SOCRResponseField;
import com.smartdocs.socr.model.helper.SOCRResponseLineItem;
import com.smartdocs.socr.repository.MDIResponseRepository;
import com.smartdocs.socr.repository.MdiResponsePreviewRepository;
import com.smartdocs.socr.repository.OCRReqExecutionLogRepository;
import com.smartdocs.socr.repository.OcrProjectRepository;
import com.smartdocs.socr.repository.SOCRResponseRepository;
import com.smartdocs.socr.repository.SocrRequestDataRepository;
import com.smartdocs.socr.repository.VendorRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class SOCRService {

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

	private final SocrRequestDataRepository socrRequestDataRepository;
	private final OcrProjectRepository ocrProjectRepository;
	private final ExceptionLogService exceptionLogService;
	private final OCRReqExecutionLogRepository ocrReqExecutionLogRepository;
	private final MDIResponseRepository mdiResponseRepository;
	private final SOCRResponseRepository socrResponseRepository;
	private final InvoiceFieldRulesService invoiceFieldRulesService;
	private final DataDerivationService dataDeriveService;
	private final FormRecognizerService formRecognizerService;
	private final InvoiceBufferRepository invoiceBufferRepository;
	private final OCRRequestDataExceptionLogService ocrRequestDataExceptionLogService;
	private final S1PurchaseOrderRepository purchaseOrderRepository;
	private final VendorRepository vendorRepository;
	private final MdiGaVersionService mdiGaVersionService;
	private final MdiPreviewVersionService mdiPreviewVersionService;
	private final MdiResponsePreviewRepository mdiResponsePreviewRepository;
	private final ReadModelService readModelService;
	private final DocumentUploadService documentUploadService;
	private final SmartStoreConfigurationRepository smartStoreConfigurationRepository;
	private final UploadFilesToSmartStoreService uploadFilesToSmartStoreService;

	private static final String ORDER_NO_REGEX = "(?i)(\\bOrder\\s*No\\b|\\bOrder\\s*Number\\b|\\bOrderNum\\b|\\bOrderNumber\\b)";
	private static final Pattern ORDER_NO_PATTERN = Pattern.compile(ORDER_NO_REGEX);

	public JsonResponse proceedToNextStage(String requestId) {
		Optional<SOCRRequestData> ocrRequestData = socrRequestDataRepository.findByRequestId(requestId);
		if (ocrRequestData.isPresent()) {
			Optional<OcrProject> ocrProject = ocrProjectRepository.findById(ocrRequestData.get().getProjectId());

			switch (ocrRequestData.get().getStage()) {
			case SOCRConstants.OCR_STAGE_NEW: {
				try {
					proceedNewRequest(ocrRequestData.get());
				} catch (Exception e) {
					e.printStackTrace();
				}
				break;
			}
			case SOCRConstants.OCR_STAGE_PAGE_SEPERATION: {
				if (ocrProject.isPresent()) {
					try {
						reconizingProcessing(ocrRequestData.get(), ocrProject.get());
					} catch (Exception e) {
						e.printStackTrace();
					}
				}
				break;
			}
			case SOCRConstants.OCR_STAGE_DATA_RECONIZATION: {
				try {
					executeRules(ocrRequestData.get());
				} catch (Exception e) {
					e.printStackTrace();
				}

				break;
			}
			case SOCRConstants.OCR_STAGE_RULE_ENGINE: {
				try {
					executeDataDerivation(ocrRequestData.get());
				} catch (Exception e) {
					e.printStackTrace();
				}
				break;
			}
			case SOCRConstants.OCR_STAGE_MANUAL_VERIFICATION: {
				log.info("OCR_STAGE_MANUAL_VERIFICATION");
				break;
			}
			case SOCRConstants.OCR_STAGE_EXCEPTION: {
				log.info("OCR_STAGE_EXCEPTION");
				break;
			}
			case SOCRConstants.OCR_STAGE_PROCESSED: {
				return new JsonResponse(JsonResponse.RESULT_FAILED, "Already Proceed", JsonResponse.STATUS_404);
			}
			default:
				log.info("Invalid stage.");
			}
			return new JsonResponse(ocrRequestData.get(), JsonResponse.RESULT_SUCCESS, "", JsonResponse.STATUS_404);
		} else {
			return new JsonResponse(JsonResponse.RESULT_FAILED, "Invalid ", JsonResponse.STATUS_404);
		}

	}

	public void proceedNewRequest(SOCRRequestData socrRequestData) {
		OCRReqExecutionLog ocrReqJobExecutionDetails = new OCRReqExecutionLog(socrRequestData.getRequestId(),
				socrRequestData.getProjectId(), SOCRConstants.OCR_STAGE_PAGE_SEPERATION,
				SOCRConstants.Job_1_MOVE_TO_PAGE_SEPERATION, ZonedDateTime.now(), ZonedDateTime.now());
		ocrReqJobExecutionDetails.setStatus("SUCCESS");
		try {
			pageSeperationAndImageProcessing(socrRequestData);
		} catch (Exception e) {
			e.printStackTrace();
			StringWriter sw = new StringWriter();
			PrintWriter pw = new PrintWriter(sw);
			e.printStackTrace(pw);
			String errorLog = sw.toString();
			exceptionLogService.addLog(e.getMessage(), "CRON", null,
					SOCRConstants.Job_1_MOVE_TO_PAGE_SEPERATION + "EXCEPT", errorLog);

			socrRequestData.setErrorStage(socrRequestData.getStage());
			socrRequestData.setStage(SOCRConstants.OCR_STAGE_EXCEPTION);
			socrRequestData.setState(SOCRConstants.OCR_STATE_EX_COMPLETED);
			socrRequestDataRepository.save(socrRequestData);
			ocrReqJobExecutionDetails.setStage(SOCRConstants.OCR_STAGE_EXCEPTION);
			ocrReqJobExecutionDetails.setStatus("FAILED");
			ocrRequestDataExceptionLogService.addLog(e, socrRequestData.getTaxId(), socrRequestData.getRequestId(),
					SOCRConstants.OCR_STAGE_EXCEPTION, null);
		}
		ocrReqExecutionLogRepository.save(ocrReqJobExecutionDetails);
	}

	public void pageSeperationAndImageProcessing(SOCRRequestData socrRequestData) throws Exception {
		String url = "";
		Optional<SmartStoreConfiguration> configuration = smartStoreConfigurationRepository
				.findById(socrRequestData.getLogicalSystem());
		List<DocumentHelper> newAttachments = new ArrayList<>();

		socrRequestData.setStage(SOCRConstants.OCR_STAGE_PAGE_SEPERATION);
		socrRequestData.setState(SOCRConstants.OCR_STATE_EXECUTING);
		socrRequestData.setModifiedDate(ZonedDateTime.now());
		socrRequestDataRepository.save(socrRequestData);

//		String filePath = socrTempFilePath + File.separator + socrRequestData.getTaxId() + File.separator + socrRequestData.getFileName();
//		File file = new File(filePath);
		if (configuration.isPresent()) {
			url = documentUploadService.buildURL(configuration.get(), socrRequestData.getAttachment().getDocumentid(),
					"get", null);
		}
		byte[] bytes = downloadUrl(url);
		try (PDDocument document = PDDocument.load(bytes)) {
//		try (PDDocument document = PDDocument.load(file)) {
			PDFRenderer pdfRenderer = new PDFRenderer(document);
			for (int page = 0; page < document.getNumberOfPages(); ++page) {
				try(ByteArrayOutputStream baos = new ByteArrayOutputStream()) {
					BufferedImage image = pdfRenderer.renderImageWithDPI(page, 300, ImageType.RGB);
					ImageIO.write(image, "png", baos);
					byte[] bytesImage = baos.toByteArray();
					DocumentHelper pngImage = uploadFilesToSmartStoreService.uploadMimeBodyPart(
							socrRequestData.getLogicalSystem(), "file" + "_" + (page + 1) + ".png", bytesImage);
					newAttachments.add(pngImage);
//					String outputFileNamePathPng = socrTempFilePath + File.separator + socrRequestData.getTaxId() + File.separator
//							+ "file" + "_" + (page + 1) + ".png";
//					ImageIO.write(image, "png", new File(outputFileNamePathPng));
				} catch (Exception e) {
					StringWriter sw = new StringWriter();
					PrintWriter pw = new PrintWriter(sw);
					e.printStackTrace(pw);
					String errorLog = sw.toString();
					exceptionLogService.addLog(e.getMessage(), "CRON", null,
							SOCRConstants.Job_1_MOVE_TO_PAGE_SEPERATION + "EXCEPT", errorLog);
				}
			}
			socrRequestData.setImages(newAttachments);
			socrRequestData.setState(SOCRConstants.OCR_STATE_EX_COMPLETED);
			socrRequestDataRepository.save(socrRequestData);

		} catch (Exception e) {
			StringWriter sw = new StringWriter();
			PrintWriter pw = new PrintWriter(sw);
			e.printStackTrace(pw);
			String errorLog = sw.toString();
			socrRequestData.setErrorStage(socrRequestData.getStage());
			socrRequestData.setStage(SOCRConstants.OCR_STAGE_EXCEPTION);
			socrRequestData.setState(SOCRConstants.OCR_STATE_EX_COMPLETED);
			socrRequestData.setModifiedDate(ZonedDateTime.now());
			socrRequestDataRepository.save(socrRequestData);
			ocrRequestDataExceptionLogService.addLog(e, socrRequestData.getTaxId(), socrRequestData.getRequestId(),
					SOCRConstants.OCR_STAGE_EXCEPTION, null);
			exceptionLogService.addLog(e.getMessage(), "CRON", null,
					SOCRConstants.Job_1_MOVE_TO_PAGE_SEPERATION + "EXCEPT", errorLog);
			throw e;
		}
	}

	public void reconizingProcessing(SOCRRequestData socrRequestData, OcrProject ocrProject) throws Exception {

		if (ocrProject.getMdiModelType().equals(SOCRConstants.OCR_MDI_INOICE_MODEL_TYPE)) {
			if (ocrProject.getMdiModelVersion().equals(SOCRConstants.MDI_INVOICE_MODEL_PREVIEW_VERSION)) {
				mdiPreviewVersionService.reconizingProcessing(socrRequestData, ocrProject);
			} else if (ocrProject.getMdiModelVersion().equals(SOCRConstants.MDI_INVOICE_MODEL_GA_VERSION)) {
				mdiGaVersionService.reconizingProcessing(socrRequestData, ocrProject);
			}

		} else if (ocrProject.getMdiModelType().equals(SOCRConstants.OCR_MDI_READ_MODEL_TYPE)) {
			readModelService.reconizingProcessing(socrRequestData, ocrProject);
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

	private String getPurchaseOrder(MDIResponse mdiResponse) {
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

	public void executeRules(SOCRRequestData socrRequestData) {
		socrRequestData.setStage(SOCRConstants.OCR_STAGE_RULE_ENGINE);
		socrRequestData.setState(SOCRConstants.OCR_STATE_EXECUTING);
		socrRequestData.setModifiedDate(ZonedDateTime.now());
		socrRequestDataRepository.save(socrRequestData);
		OCRReqExecutionLog ocrReqJobExecutionDetails = new OCRReqExecutionLog(socrRequestData.getRequestId(),
				socrRequestData.getProjectId(), SOCRConstants.OCR_STAGE_RULE_ENGINE,
				SOCRConstants.Job_3_MOVE_TO_RULE_ENGINE, ZonedDateTime.now(), ZonedDateTime.now());
		try {

			processRules(socrRequestData, poNumberEnable);
			socrRequestData.setState(SOCRConstants.OCR_STATE_EX_COMPLETED);
			socrRequestDataRepository.save(socrRequestData);
			ocrReqJobExecutionDetails.setStatus("SUCCESS");

		} catch (Exception e) {

			e.printStackTrace();

			StringWriter sw = new StringWriter();
			PrintWriter pw = new PrintWriter(sw);
			e.printStackTrace(pw);
			String errorLog = sw.toString();
			exceptionLogService.addLog(e.getMessage(), "executeRules", null, "executeRules", errorLog);

			socrRequestData.setStage(SOCRConstants.OCR_STAGE_EXCEPTION);
			socrRequestData.setState(SOCRConstants.OCR_STATE_EX_COMPLETED);
			socrRequestData.setModifiedDate(ZonedDateTime.now());
			socrRequestDataRepository.save(socrRequestData);
			ocrReqJobExecutionDetails.setStatus("FAILED");
			ocrReqJobExecutionDetails.setStage(SOCRConstants.OCR_STAGE_EXCEPTION);
			ocrRequestDataExceptionLogService.addLog(e, socrRequestData.getTaxId(), socrRequestData.getRequestId(),
					SOCRConstants.OCR_STAGE_EXCEPTION, null);
		}
		ocrReqExecutionLogRepository.save(ocrReqJobExecutionDetails);

	}

	public void processRules(SOCRRequestData socrRequestData, boolean poNumberEnable) {
		Optional<SOCRResponse> socrResponse = socrResponseRepository.findById(socrRequestData.getRequestId());
		if (socrResponse.isEmpty())
			return;

		Optional<MDIResponse> mdiResponse = mdiResponseRepository.findById(socrRequestData.getRequestId());
		Optional<MdiResponsePreview> mdiResponsePreview = mdiResponsePreviewRepository
				.findByRequestId(socrRequestData.getRequestId());

		if (mdiResponse.isPresent()) {
			processProjectForResponse(socrRequestData, socrResponse.get(), mdiResponse.get(), null, poNumberEnable);
		}

		if (mdiResponsePreview.isPresent()) {
			processProjectForResponse(socrRequestData, socrResponse.get(), null, mdiResponsePreview.get(),
					poNumberEnable);
		}
	}

	private void processProjectForResponse(SOCRRequestData socrRequestData, SOCRResponse socrResponse,
			MDIResponse mdiResponse, MdiResponsePreview mdiResponsePreview, boolean poNumberEnable) {
		String projectId = mdiResponse != null ? mdiResponse.getProjectId() : mdiResponsePreview.getProjectId();
		ocrProjectRepository.findById(projectId).ifPresent(project -> {
			SOCRResponse updatedResponse = invoiceFieldRulesService.executeAllRules(socrResponse, project, mdiResponse,
					mdiResponsePreview);

			if (poNumberEnable) {
				getPONumber(socrRequestData, updatedResponse);
			}

			socrResponseRepository.save(updatedResponse);
		});
	}

	private void getPONumber(SOCRRequestData socrRequestData, SOCRResponse socrResponsen) {
		String fileName = extractFileName(socrRequestData.getFileName());
		List<SOCRResponseField> headerFields = socrResponsen.getHeaderFields();
		updateHeaderFields(headerFields, fileName);
		socrResponseRepository.save(socrResponsen);
	}

	private void updateHeaderFields(List<SOCRResponseField> headerFields, String fileName) {
		for (SOCRResponseField field : headerFields) {
			if ("PurchaseOrder".equalsIgnoreCase(field.getName()) && field.getValue().equals("")) {
				field.setValue(fileName);
			}
		}
	}

	private String extractFileName(String fileName) {
		if (fileName.contains("-")) {
			String[] parts = fileName.split("-");
			if (parts.length > 1) {
				String partAfterHyphen = parts[1].trim();
				String[] subParts = partAfterHyphen.split("[_.]");
				Pattern pattern = Pattern.compile("\\d+");
				Matcher matcher = pattern.matcher(subParts[0]);
				if (matcher.find()) {
					return matcher.group();
				}
			}
		}
		return "";
	}

	public void executeDataDerivation(SOCRRequestData socrRequestData) {
		String vendorId = "";
		String vendorName = "";
		String vendorAddress = "";
		String vendorGst = "";
		String costCenter = "";
		boolean vendorIdDetected = false;
		boolean vendorFieldDetected = false;
		socrRequestData.setStage(SOCRConstants.OCR_STAGE_DATA_DERIVE);
		socrRequestData.setState(SOCRConstants.OCR_STATE_EXECUTING);
		socrRequestData.setModifiedDate(ZonedDateTime.now());
		socrRequestDataRepository.save(socrRequestData);
		OCRReqExecutionLog ocrReqJobExecutionDetails = new OCRReqExecutionLog(socrRequestData.getRequestId(),
				socrRequestData.getProjectId(), SOCRConstants.OCR_STAGE_DATA_DERIVE,
				SOCRConstants.Job_4_MOVE_TO_DATA_DERIVE, ZonedDateTime.now(), ZonedDateTime.now());
		InvoiceBuffer invoiceBuffer = invoiceBufferRepository.findByAbbyBatchId(socrRequestData.getRequestId());

		try {
			Optional<SOCRResponse> socrResponse = socrResponseRepository.findById(socrRequestData.getRequestId());
			Optional<OcrProject> ocrProject = ocrProjectRepository.findById(socrRequestData.getProjectId());
			Optional<MDIResponse> mdiResponse = mdiResponseRepository.findById(socrRequestData.getRequestId());
			Optional<MdiResponsePreview> mdiResponsePreview = mdiResponsePreviewRepository
					.findById(socrRequestData.getRequestId());


			if (ocrProject.isPresent() && socrResponse.isPresent() && (mdiResponse.isPresent() || mdiResponsePreview.isPresent())) {

				List<String> identifiedPo = mdiPreviewVersionService.multiplePoDetection(socrRequestData.getRequestId(), socrResponse.get());

				if(identifiedPo != null && !identifiedPo.isEmpty()) {
					identifiedPo = socrResponse.get().getHeaderFields().stream()
							.filter(f -> ("PurchaseOrder".equalsIgnoreCase(f.getName()))
									&& f.getValue() != null && !f.getValue().trim().isEmpty()).map(f -> f.getValue().trim()).collect(Collectors.toList());

				}

				if(poLineMatchEnable) {
					formRecognizerService.lineItemMatchTest(socrRequestData.getRequestId(), socrResponse.get(),identifiedPo, ocrProject.get());
				}

				if(ocrProject.get().isGrMatch() && identifiedPo.size()>0){
					formRecognizerService.grMatchLineItems(socrRequestData.getRequestId(), socrResponse.get(),identifiedPo.get(0), ocrProject.get());
				}

				ocrProject.get().getDataDerivation().forEach(dataDerivation -> {
					dataDeriveService.execute(ocrProject.get().getLogicalSystem(), ocrProject.get().getPoNumberField(),
							dataDerivation, socrResponse.get(), mdiResponse, mdiResponsePreview);

				});
				socrResponseRepository.save(socrResponse.get());

				List<SOCRResponseField> headerFields = socrResponse.get().getHeaderFields();
				List<SOCRResponseLineItem> lineFields = socrResponse.get().getLineFields();


				if (invoiceBuffer != null && invoiceBuffer.isTraining()) {
					for (SOCRResponseField field : headerFields) {
						if ("VendorId".equalsIgnoreCase(field.getName())) {
							field.setValue(invoiceBuffer.getSupplierId());
							vendorId = invoiceBuffer.getSupplierId();
							vendorIdDetected = true;
						}
						if ("VendorAddressRecipient".equalsIgnoreCase(field.getName()) || "VendorName".equalsIgnoreCase(field.getName())) {
							field.setValue(invoiceBuffer.getSupplier());
						}
					}
				}
				else{
					Optional<SOCRResponseField> vendorIdField = headerFields.stream()
							.filter(f -> "VendorId".equalsIgnoreCase(f.getName()) && f.getValue() != null
									&& !f.getValue().trim().isEmpty()).findFirst();
					if (vendorIdField.isPresent()) {
						vendorId = vendorIdField.get().getValue().trim();
						if(vendorId != null && !vendorId.isEmpty()) {
							vendorIdDetected = true;
						}
					}

					if (!vendorIdDetected && ocrProject.get().isCheckVendorGSTIn()) {
						Optional<SOCRResponseField> gstField = headerFields.stream()
								.filter(f -> "VendorGST".equalsIgnoreCase(f.getName())
										&& f.getValue() != null && !f.getValue().trim().isEmpty()).findFirst();
						if (gstField.isPresent()) {
							Vendor gstVendor = vendorRepository.findFirstByGstNo(gstField.get().getValue().trim());
							if (gstVendor != null) {
								vendorId = gstVendor.getSupplierId();
								if(vendorId != null && !vendorId.isEmpty()) {
									vendorIdDetected = true;
								}
							}
						}
					}

					if (!vendorIdDetected) {
						vendorId = getVendorId(mdiResponse, mdiResponsePreview,ocrProject);
						if(vendorId != null && !vendorId.isEmpty()) {
							vendorIdDetected = true;
						}
					}
				}

				if(vendorIdDetected && vendorId !=null){
					populateVendorDetails(vendorId, socrRequestData, headerFields);
				}

				executeVendorSpecificRules(socrResponse.get(),ocrProject.get());

				if (!vendorIdDetected) {
					Optional<SOCRResponseField> vendorNameField = socrResponse.get().getHeaderFields().stream()
							.filter(f -> ("VendorName".equalsIgnoreCase(f.getName())
									|| "VendorAddressRecipient".equalsIgnoreCase(f.getName()))
									&& f.getValue() != null && !f.getValue().trim().isEmpty())
							.findFirst();
					Optional<SOCRResponseField> vendorAddressField = socrResponse.get().getHeaderFields().stream()
							.filter(f -> ("VendorAddress".equalsIgnoreCase(f.getName()))
									&& f.getValue() != null && !f.getValue().trim().isEmpty())
							.findFirst();
					Optional<SOCRResponseField> vendorIdField = socrResponse.get().getHeaderFields().stream()
							.filter(f -> "VendorId".equalsIgnoreCase(f.getName()))
							.findFirst();
					if (vendorNameField.isPresent() && vendorAddressField.isPresent() &&
							(!vendorIdField.isPresent() || vendorIdField.get().getValue() == null
									|| vendorIdField.get().getValue().trim().isEmpty())) {
						String vendorNameValue = vendorNameField.get().getValue().trim();
						String vendorAddressValue = vendorAddressField.get().getValue().trim();
						if(mdiResponse.isPresent()){
							List<DocumentDto> documents2 = mdiResponse.get().getDocuments();
							for (DocumentDto dto : documents2) {
								Fields fields = dto.getFields();
								if (fields.getVendorName() != null && fields.getVendorName().getContent() == null) {
									fields.getVendorName().setContent(vendorNameValue);
								}
								if (fields.getVendorAddress() != null && fields.getVendorAddress().getContent() == null) {
									fields.getVendorName().setContent(vendorAddressValue);
								}
							}
						}
						else if(mdiResponsePreview.isPresent()) {
							List<com.smartdocs.socr.preview.dto.DocumentDto> documents2 = mdiResponsePreview.get().getDocuments();
							for (com.smartdocs.socr.preview.dto.DocumentDto dto : documents2) {
								com.smartdocs.socr.preview.dto.Fields fields = dto.getFields();
								if (fields.getVendorName() != null && fields.getVendorName().getContent() == null) {
									fields.getVendorName().setContent(vendorNameValue);
								}
								if (fields.getVendorAddress() != null && fields.getVendorAddress().getContent() == null) {
									fields.getVendorAddress().setContent(vendorAddressValue);
								}
							}
                        }
						vendorId = getVendorId(mdiResponse, mdiResponsePreview, ocrProject);
						if (vendorId != null && !vendorId.trim().isEmpty()) {
							vendorIdDetected = true;

							if (vendorIdField.isPresent()) {
								vendorIdField.get().setValue(vendorId);
							}
							if(vendorIdDetected && vendorId !=null){
								populateVendorDetails(vendorId, socrRequestData, socrResponse.get().getHeaderFields());
							}
						}
					}
				}
				currencyRetrievalLogic(socrResponse, ocrProject);

				boolean mandatoryFieldsValid = true;
				boolean mandatoryLineFieldsValid = true;

				if (ocrProject.get().isMandatoryFieldsCheck()) {
					List<OCRProjectFieldMapping> headerMappings = ocrProject.get().getHeaderMappings();
					List<OCRProjectFieldMapping> lineMappings = ocrProject.get().getLineMappings();
					for (OCRProjectFieldMapping mapping : headerMappings) {
						String dataField = mapping.getDataField();
						boolean isFieldNull = false;

						for (SOCRResponseField field : headerFields) {
							if (field.getName().equals(dataField) && (field.getValue() == null || field.getValue().isEmpty())
									&& (mapping.isMandatoryField())) {
								isFieldNull = true;
								break;

							}
						}

						if (isFieldNull) {
							mandatoryFieldsValid = false;
							break;
						}
					}
					for (OCRProjectFieldMapping mapping : lineMappings) {
						String dataField = mapping.getDataField();
						boolean isLineFieldNull = false;

						if(lineFields != null){
							for (SOCRResponseLineItem lineField : lineFields) {
								List<SOCRResponseField> fields = lineField.getFields();
								for (SOCRResponseField field : fields) {
									if (field.getName().equals(dataField) && (field.getValue() == null || field.getValue().isEmpty())
											&& (mapping.isMandatoryField())) {
										isLineFieldNull = true;
										break;
									}
								}
							}
						}

						if (isLineFieldNull) {
							mandatoryLineFieldsValid = false;
							break;
						}
					}
				}

				if (!mandatoryFieldsValid || !mandatoryLineFieldsValid || !ocrProject.get().isAuto()) {
					socrRequestData.setStage(SOCRConstants.OCR_STAGE_MANUAL_VERIFICATION);
				} else {
					socrRequestData.setStage(SOCRConstants.OCR_STAGE_PROCESSED);
					log.info("Document Processed completed.");
				}

				socrRequestData.setState(SOCRConstants.OCR_STATE_EX_COMPLETED);

				if(invoiceBuffer != null) {
					if (ocrProject.get().isFraudDetectionEnable() && !invoiceBuffer.isTraining()) {
						formRecognizerService.fraudDetection(socrRequestData.getRequestId(), socrResponse);
					}

					if (ocrProject.get().isGlAccountAutoCodingEnable() && !invoiceBuffer.isTraining()) {
//					formRecognizerService.matchLineItemGLAccounts(socrRequestData.getRequestId(), socrResponse);
						formRecognizerService.GlCostIdentification(socrRequestData.getRequestId(), socrResponse, ocrProject);
					}
				}

//			if(ocrProject.get().isCostCenterAutoCodingEnable()) {
//				costCenter = formRecognizerService.determineCostCenter(mdiResponse);
//				if(socrResponse.isPresent()) {
//					updateCostCenter(costCenter, socrResponse.get().getLineFields());
//					socrResponse.get().setLineFields(socrResponse.get().getLineFields());
//					socrResponseRepository.save(socrResponse.get());
//				}
//			}
				socrResponseRepository.save(socrResponse.get());
				socrRequestDataRepository.save(socrRequestData);
				ocrReqJobExecutionDetails.setEndDate(ZonedDateTime.now());
				ocrReqJobExecutionDetails.setStatus("SUCCESS");
			}
		} catch (Exception e) {

			e.printStackTrace();

			StringWriter sw = new StringWriter();
			PrintWriter pw = new PrintWriter(sw);
			e.printStackTrace(pw);
			String errorLog = sw.toString();
			exceptionLogService.addLog(e.getMessage(), "executeDataDerivation", null, "executeDataDerivation",
					errorLog);

			socrRequestData.setStage(SOCRConstants.OCR_STAGE_EXCEPTION);
			socrRequestData.setState(SOCRConstants.OCR_STATE_EX_COMPLETED);
			socrRequestData.setModifiedDate(ZonedDateTime.now());
			socrRequestDataRepository.save(socrRequestData);
			ocrReqJobExecutionDetails.setStatus("FAILED");
			ocrReqJobExecutionDetails.setEndDate(ZonedDateTime.now());
			ocrRequestDataExceptionLogService.addLog(e, socrRequestData.getTaxId(), socrRequestData.getRequestId(),
					SOCRConstants.OCR_STAGE_EXCEPTION, null);
		}
		ocrReqExecutionLogRepository.save(ocrReqJobExecutionDetails);

	}

	private void executeVendorDetermination(InvoiceBuffer invoiceBuffer, List<SOCRResponseField> headerFields, Optional<OcrProject> ocrProject, SOCRRequestData socrRequestData,
			String vendorId, String vendorName, String vendorAddress, boolean vendorIdDetected,
			boolean vendorFieldDetected, Optional<MDIResponse> mdiResponse, Optional<MdiResponsePreview> mdiResponsePreview) {

		if (!invoiceBuffer.isTraining()) {
			determineVendorDetails(headerFields, ocrProject, socrRequestData, vendorId, vendorName, vendorAddress,
                    vendorIdDetected, vendorFieldDetected, mdiResponse, mdiResponsePreview);
		} else {
			for (SOCRResponseField field : headerFields) {
				if ("VendorId".equalsIgnoreCase(field.getName())) {
					field.setValue(invoiceBuffer.getSupplierId());
				}
				if (("VendorAddressRecipient".equalsIgnoreCase(field.getName())
						|| "VendorName".equalsIgnoreCase(field.getName()))) {
					field.setValue(invoiceBuffer.getSupplier());
				}
			}

		}
		
		

	}

	private void determineVendorDetails(List<SOCRResponseField> headerFields, Optional<OcrProject> ocrProject, SOCRRequestData socrRequestData,
			String vendorId, String vendorName, String vendorAddress, boolean vendorIdDetected,
			boolean vendorFieldDetected, Optional<MDIResponse> mdiResponse, Optional<MdiResponsePreview> mdiResponsePreview) {
		for (SOCRResponseField field : headerFields) {
			if (("PurchaseOrder".equalsIgnoreCase(field.getName())
					&& (field.getValue() == null || field.getValue().equals("")))
					|| ("PurchaseOrder".equalsIgnoreCase(field.getName())
							&& purchaseOrderRepository.findByPurchaseOrderNumber(field.getValue()) == null)) {

				if (ocrProject.get().isCheckVendorGSTIn()) {
					for (SOCRResponseField field1 : headerFields) {
						if (vendorIdDetected)
							break;
						if ("VendorGST".equalsIgnoreCase(field1.getName()) && field1.getValue() != null) {
							Vendor vendor = vendorRepository.findByGstNo(field1.getValue());
							if (vendor != null) {
								vendorId = vendor.getSupplierId();
								vendorIdDetected = true;
							} else {
								vendorId = getVendorId(mdiResponse, mdiResponsePreview, ocrProject);
								vendorIdDetected = true;
								break;
							}
						} else {
							vendorId = getVendorId(mdiResponse, mdiResponsePreview, ocrProject);
							vendorIdDetected = true;
						}
					}
				} else {
					vendorId = getVendorId(mdiResponse, mdiResponsePreview, ocrProject);
					vendorIdDetected = true;
				}
			}
			if ("VendorId".equalsIgnoreCase(field.getName()) && vendorIdDetected) {
				field.setValue(vendorId);
				break;
			}
		}

		for (SOCRResponseField field : headerFields) {
			if ((field.getValue() != null && "VendorId".equalsIgnoreCase(field.getName())
					&& (field.getValue() != null || !field.getValue().equals("")))
					&& vendorRepository.findBySupplierIdAndLogicalSystem(field.getValue(),
							socrRequestData.getLogicalSystem()) != null) {
				Vendor vendor = vendorRepository.findBySupplierIdAndLogicalSystem(field.getValue(),
						socrRequestData.getLogicalSystem());
				vendorName = vendor.getName();
				vendorAddress = vendor.getAddress().getAddress1() + ", " + vendor.getAddress().getAddress2() + ", "
						+ vendor.getAddress().getCountry() + "- " + vendor.getAddress().getZip();
				vendorFieldDetected = true;
				break;
			}
		}

		for (SOCRResponseField field : headerFields) {
			if (("VendorAddressRecipient".equalsIgnoreCase(field.getName())
					|| "VendorName".equalsIgnoreCase(field.getName())) && vendorFieldDetected) {
				field.setValue(vendorName);
			}
			if ("VendorAddress".equalsIgnoreCase(field.getName()) && vendorFieldDetected) {
				field.setValue(vendorAddress);
			}
		}
		
	}

	public String getVendorId(Optional<MDIResponse> mdiResponse, Optional<MdiResponsePreview> mdiResponsePreview, Optional<OcrProject> ocrProject) {
		String vendorId = null;
		try {
			if (mdiResponse.isPresent()) {
				vendorId = formRecognizerService.detemineVendor(mdiResponse.get(), ocrProject);
			} else if (mdiResponsePreview.isPresent()) {
				vendorId = formRecognizerService.detemineVendor(mdiResponsePreview.get(), ocrProject);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return vendorId;
	}

	private void currencyRetrievalLogic(Optional<SOCRResponse> socrResponse, Optional<OcrProject> ocrProjectOpt) {
		if (socrResponse.isPresent() && ocrProjectOpt.isPresent()) {
			List<SOCRResponseField> response = socrResponse.get().getHeaderFields();
			for (SOCRResponseField field : response) {
				if ("Currency".equalsIgnoreCase(field.getName()) && field.getValue().equals("")) {
					Optional<PurchaseOrder> po = checkPoInvoice(response);
					Vendor vendor = checkVendor(response, ocrProjectOpt.get().getLogicalSystem());
					if (po.isPresent() && po.get().getAmount() != null && po.get().getAmount().getCurrency() != null) {
						String currency = po.get().getAmount().getCurrency();
						field.setValue(currency);
					} else if (vendor != null && vendor.getAddress().getCountry() != null) {
						List<MappedCurrency> mappedCountryCurrency = ocrProjectOpt.get().getMappedCountryCurrency();
						if (mappedCountryCurrency != null && !mappedCountryCurrency.isEmpty()) {
							Optional<MappedCurrency> matchedCurrency = mappedCountryCurrency.stream().filter(
									currency -> currency.getName().equalsIgnoreCase(vendor.getAddress().getCountry()))
									.findFirst();
							if (matchedCurrency.isPresent()) {
								field.setValue(matchedCurrency.get().getValue());
							}
						}
					} else if (ocrProjectOpt.get().getDefaultCurrency() != null) {
						field.setValue(ocrProjectOpt.get().getDefaultCurrency());
					} else {
						field.setValue("");
					}
				}
			}
		}

	}

	private Vendor checkVendor(List<SOCRResponseField> response, String logicalSystem) {
		for (SOCRResponseField field : response) {
			if (("VendorId".equalsIgnoreCase(field.getName()) && (field.getValue() != null))) {
				return vendorRepository.findBySupplierIdAndLogicalSystem(field.getValue(), logicalSystem);
			}
		}
		return null;
	}

	Optional<PurchaseOrder> checkPoInvoice(List<SOCRResponseField> response) {
		for (SOCRResponseField field : response) {
			if (("PurchaseOrder".equalsIgnoreCase(field.getName()) && (field.getValue() != null))) {
				return purchaseOrderRepository.findByPurchaseOrderNumber(field.getValue());
			}
		}
		return null;

	}

	public JsonResponse executeVerification(String requestId, SOCRResponse socrResponse) {
		Optional<SOCRRequestData> ocrRequestData = socrRequestDataRepository.findByRequestId(requestId);
		String itemId = "";
		JsonResponse response = null;
		if (ocrRequestData.isPresent()) {
			SOCRRequestData data = ocrRequestData.get();
			data.setStage(SOCRConstants.OCR_STAGE_PROCESSED);
			data.setState(SOCRConstants.OCR_STATE_EXECUTING);
			data.setModifiedDate(ZonedDateTime.now());
			socrRequestDataRepository.save(data);
			OCRReqExecutionLog ocrReqJobExecutionDetails = new OCRReqExecutionLog(data.getRequestId(),
					data.getProjectId(), SOCRConstants.OCR_STAGE_MANUAL_VERIFICATION,
					SOCRConstants.Job_5_MOVE_TO_PROCESSED, ZonedDateTime.now(), ZonedDateTime.now());
			try {
				response = formRecognizerService.updateHeaderAndLineFields(data.getRequestId(), socrResponse);
				Optional<SOCRRequestData> nextItem = socrRequestDataRepository
						.findFirstByStageAndRequestIdNot(SOCRConstants.OCR_STAGE_MANUAL_VERIFICATION, requestId);
				if (nextItem.isPresent()) {
					itemId = nextItem.get().getRequestId();
				}
				data.setState(SOCRConstants.OCR_STATE_EX_COMPLETED);
				socrRequestDataRepository.save(data);
				ocrReqJobExecutionDetails.setStatus("SUCCESS");
			} catch (Exception e) {
				e.printStackTrace();
				StringWriter sw = new StringWriter();
				PrintWriter pw = new PrintWriter(sw);
				e.printStackTrace(pw);
				String errorLog = sw.toString();
				exceptionLogService.addLog(e.getMessage(), "executeVerification", null, "executeVerification",
						errorLog);

				data.setStage(SOCRConstants.OCR_STAGE_EXCEPTION);
				data.setState(SOCRConstants.OCR_STATE_EX_COMPLETED);
				socrRequestDataRepository.save(data);
				ocrReqJobExecutionDetails.setStatus("FAILED");
				ocrReqJobExecutionDetails.setStage(SOCRConstants.OCR_STAGE_EXCEPTION);
			}
			ocrReqExecutionLogRepository.save(ocrReqJobExecutionDetails);
			return new JsonResponse(itemId, JsonResponse.RESULT_SUCCESS, "Data Saved Successfully",
					JsonResponse.STATUS_200);
		}
		return new JsonResponse(JsonResponse.RESULT_FAILED, JsonResponse.STATUS_400);
	}

	public JsonResponse backToPreviousStage(String requestId) {

		OCRReqExecutionLog ocrReqExecutionLog = null;
		Optional<SOCRRequestData> socrRequestData = socrRequestDataRepository.findByRequestId(requestId);
		if (socrRequestData.isPresent()) {
			List<OCRReqExecutionLog> ocrReqExecutionLogs = ocrReqExecutionLogRepository.findByRequestId(requestId);
			if (ocrReqExecutionLogs != null) {

				ocrReqExecutionLog = ocrReqExecutionLogs.get(ocrReqExecutionLogs.size() - 2);
				socrRequestData.get().setStage(ocrReqExecutionLog.getStage());
				socrRequestDataRepository.save(socrRequestData.get());
			} else {
				return new JsonResponse(JsonResponse.RESULT_FAILED, "OCRExecutionLog not found.",
						JsonResponse.STATUS_404);
			}
		} else {
			return new JsonResponse(JsonResponse.RESULT_FAILED, "OCRRequestData not found.", JsonResponse.STATUS_404);
		}
		return new JsonResponse(socrRequestData.get(), JsonResponse.RESULT_SUCCESS,
				"OCRRequest data move to this stage :" + ocrReqExecutionLog.getStage(), JsonResponse.STATUS_200);

	}

	public JsonResponse reProcessSOCRResponse(String requestId) {

		Optional<SOCRRequestData> socrReqData = socrRequestDataRepository.findByRequestIdAndStage(requestId,
				SOCRConstants.OCR_STAGE_MANUAL_VERIFICATION);

		if (socrReqData.isEmpty()) {
			return new JsonResponse(JsonResponse.RESULT_FAILED, "SOCRRequestData not found.", JsonResponse.STATUS_404);
		}

		Optional<SOCRResponse> socrResponse = socrResponseRepository.findById(socrReqData.get().getRequestId());
		Optional<MDIResponse> mdiResponse = mdiResponseRepository.findByRequestId(requestId);
		Optional<MdiResponsePreview> mdiResponsePreview = mdiResponsePreviewRepository.findByRequestId(requestId);

		if (socrResponse.isEmpty()) {
			return new JsonResponse(JsonResponse.RESULT_FAILED, "SOCRResponse not found.", JsonResponse.STATUS_404);
		}

		SOCRRequestData socrRequestData = socrReqData.get();
		Optional<OcrProject> project = ocrProjectRepository.findById(socrRequestData.getProjectId());

		if (project.isPresent()) {
			if(mdiResponse.isPresent()) {
				executeSOCRResponse(project.get(), mdiResponse.get(), socrResponse.get(), socrRequestData);
			}
			else if(mdiResponsePreview.isPresent()){
				executeSOCRResponse(project.get(), mdiResponsePreview.get(), socrResponse.get(), socrRequestData);
			}
            executeRules(socrRequestData);
			executeDataDerivation(socrRequestData);
		}
		return new JsonResponse(socrResponse.get(), JsonResponse.RESULT_SUCCESS,
				"SOCRResponse reprocessed successfully.", JsonResponse.STATUS_200);
	}

	public void executeSOCRResponse(OcrProject ocrProject, MDIResponse mdiResponse,SOCRResponse socrResponse,
			SOCRRequestData socrRequestData) {
		InvoiceBuffer invoiceBuffer = invoiceBufferRepository.findByAbbyBatchId(socrRequestData.getRequestId());
		if (socrResponse != null) {
			List<OCRProjectFieldMapping> headerMappings = ocrProject.getHeaderMappings();
			reprocessHeaderFields(socrResponse, headerMappings, mdiResponse, invoiceBuffer, socrRequestData);
			reprocessLineFields(socrResponse, ocrProject, mdiResponse);

			socrResponseRepository.save(socrResponse);
		}

	}

	private void reprocessHeaderFields(SOCRResponse response, List<OCRProjectFieldMapping> headerMappings,
			MDIResponse mdiResponse, InvoiceBuffer invoiceBuffer, SOCRRequestData socrRequestData) {

		List<SOCRResponseField> headerFields = response.getHeaderFields();

		socrRequestData.setStage(SOCRConstants.OCR_STAGE_DATA_RECONIZATION);
		socrRequestData.setState(SOCRConstants.OCR_STATE_EXECUTING);
		socrRequestData.setModifiedDate(ZonedDateTime.now());
		socrRequestDataRepository.save(socrRequestData);

		OCRReqExecutionLog ocrReqJobExecutionDetails = new OCRReqExecutionLog(socrRequestData.getRequestId(),
				socrRequestData.getProjectId(), SOCRConstants.OCR_STAGE_DATA_RECONIZATION,
				SOCRConstants.Job_2_MOVE_TO_RECOGNIZING, ZonedDateTime.now(), ZonedDateTime.now());
		List<SOCRResponseField> headerFieldsList = new ArrayList<>();
		Fields fields = mdiResponse.getDocuments().get(0).getFields();
		try {
			headerFields.forEach(field -> {
				for (OCRProjectFieldMapping mapping : headerMappings) {
					if (mapping.isEnable() && field.getName().equals(mapping.getDataField())) {
						SOCRResponseField responseField = new SOCRResponseField(mapping);

						switch (mapping.getDataField()) {
						case "CompanyGST":
							responseField.setValue(field.getValue());
							break;
						case "VendorGST":
							responseField.setValue(field.getValue());
							break;
						case "Currency":
							responseField.setValue(field.getValue());
							break;
						case "InvoiceTotal":
							processInvoiceTotal(responseField, mapping, fields);
							break;
						case "InvoiceDate":
							processInvoiceDate(responseField, mapping, field);
							break;
						case "PurchaseOrder":
							processPurchaseOrder(responseField, invoiceBuffer, field, mdiResponse);
							break;
						case "SubTotal":
							processSubTotal(responseField, fields, mapping);
							break;
						case "TotalTax":
							processTotalTax(responseField, fields, mapping);
							break;
						case "SGST":
							getSGSTField2(responseField, mapping, field);
							break;
						case "CGST":
							getCGSTField2(responseField, mapping, field);
							break;
						case "IGST":
							getIGSTField2(responseField, mapping, responseField);
							break;
						case "Freight":
							getFreight(mdiResponse, mapping, responseField);
							break;
						case "Barcode":
							responseField.setValue(field.getValue());
							responseField.setValueList(field.getValueList());
							break;
						default:
							formatResponseField(responseField, mapping, field);
							break;
						}
						headerFieldsList.add(responseField);
					}
				}

			});
			response.setHeaderFields(headerFieldsList);

			socrRequestDataRepository.save(socrRequestData);
			ocrReqJobExecutionDetails.setEndDate(ZonedDateTime.now());
			ocrReqJobExecutionDetails.setStatus("SUCCESS");
			ocrReqExecutionLogRepository.save(ocrReqJobExecutionDetails);

		} catch (Exception e) {
			e.printStackTrace();

			StringWriter sw = new StringWriter();
			PrintWriter pw = new PrintWriter(sw);
			e.printStackTrace(pw);
			String errorLog = sw.toString();
			exceptionLogService.addLog(e.getMessage(), "reconizing Processing", null, "Reconizing Processing Exception",
					errorLog);

			socrRequestData.setStage(SOCRConstants.OCR_STAGE_EXCEPTION);
			socrRequestData.setState(SOCRConstants.OCR_STATE_EX_COMPLETED);
			socrRequestData.setModifiedDate(ZonedDateTime.now());
			socrRequestDataRepository.save(socrRequestData);

			ocrReqJobExecutionDetails.setEndDate(ZonedDateTime.now());
			ocrReqJobExecutionDetails.setStatus("FAILED");
			ocrReqJobExecutionDetails.setStage(SOCRConstants.OCR_STAGE_EXCEPTION);
			ocrRequestDataExceptionLogService.addLog(e, socrRequestData.getTaxId(), socrRequestData.getRequestId(),
					SOCRConstants.OCR_STAGE_EXCEPTION, null);
			log.error("Exception in Analyzing document.");
			throw e;
		}
	}

	private void getFreight(MDIResponse mdiResponse, OCRProjectFieldMapping mapping, SOCRResponseField responseField) {
		String value = "";
		List<KeyValuePair> keyValuePairs = mdiResponse.getKeyValuePairs();
		Pattern freightPattern = Pattern.compile("freight", Pattern.CASE_INSENSITIVE);

		for (KeyValuePair keyValue : keyValuePairs) {
			String keyContent = keyValue.getKey().getContent();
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
			} catch (Exception e) {
				responseField.setValue("");
			}
		}

	}

	private void getIGSTField2(SOCRResponseField responseField2, OCRProjectFieldMapping mapping,
			SOCRResponseField responseField) {
		if (responseField != null && (responseField.getValue() != null)) {
			try {
				String value = String.valueOf(responseField.getValue());
				if (OCRProjectFieldMapping.NUMBER.equals(mapping.getType())) {
					DecimalFormat decimalFormat = decimalFormat(mapping);
					value = decimalFormat.format(Double.valueOf(value));
				}
				responseField2.setValue(value);
			} catch (Exception e) {
				responseField2.setValue("");
			}

		}

	}

	private void getSGSTField2(SOCRResponseField responseField2, OCRProjectFieldMapping mapping,
			SOCRResponseField responseField) {
		if (responseField != null && (responseField.getValue() != null)) {
			try {
				String value = String.valueOf(responseField.getValue());
				if (OCRProjectFieldMapping.NUMBER.equals(mapping.getType())) {
					DecimalFormat decimalFormat = decimalFormat(mapping);
					value = decimalFormat.format(Double.valueOf(value));
				}
				responseField2.setValue(value);
			} catch (Exception e) {
				responseField2.setValue("");
			}

		}
	}

	private void getCGSTField2(SOCRResponseField responseField, OCRProjectFieldMapping mapping,
			SOCRResponseField field) {
		if (field != null && (field.getValue() != null)) {
			try {
				String value = String.valueOf(field.getValue());
				if (OCRProjectFieldMapping.NUMBER.equals(mapping.getType())) {
					DecimalFormat decimalFormat = decimalFormat(mapping);
					value = decimalFormat.format(Double.valueOf(value));
				}
				responseField.setValue(value);
			} catch (Exception e) {
				responseField.setValue("");
			}

		}

	}

	private void formatResponseField(SOCRResponseField responseField, OCRProjectFieldMapping mapping,
			SOCRResponseField field) {
		try {
			if (OCRProjectFieldMapping.NUMBER.equals(mapping.getType())) {
				DecimalFormat decimalFormat = decimalFormat(mapping);
				String decimalValue = decimalFormat.format(Double.valueOf(field.getValue()));
				responseField.setValue(decimalValue);
			} else if (OCRProjectFieldMapping.DATE.equals(mapping.getType())) {
				String date = GeneralUtil.formatDateToString(field.getValue(), mapping.getDateFormat());
				String newDate = date.contains("-") ? date.replace("-", mapping.getDateSeparator())
						: date.contains("/") ? date.replace("/", mapping.getDateSeparator()) : date;
				responseField.setValue(newDate);
			} else {
				responseField.setValue(field.getValue());
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void processTotalTax(SOCRResponseField responseField, Fields fields, OCRProjectFieldMapping mapping) {
		if (fields != null && fields.getTotalTax().getValueCurrency() != null) {
			try {
				if (OCRProjectFieldMapping.NUMBER.equals(mapping.getType())) {
					DecimalFormat decimalFormat = decimalFormat(mapping);
					String decimalValue = decimalFormat
							.format(Double.valueOf(fields.getTotalTax().getValueCurrency().getAmount()));
					responseField.setValue(decimalValue);
				} else {
					responseField.setValue(String.valueOf(fields.getTotalTax().getValueCurrency().getAmount()));
				}
			} catch (Exception e) {
				responseField.setValue("");
			}
		}
	}

	private void processSubTotal(SOCRResponseField responseField, Fields fields, OCRProjectFieldMapping mapping) {
		if (fields != null && fields.getSubTotal().getValueCurrency() != null) {
			try {
				if (OCRProjectFieldMapping.NUMBER.equals(mapping.getType())) {
					DecimalFormat decimalFormat = decimalFormat(mapping);
					String decimalValue = decimalFormat
							.format(Double.valueOf(fields.getSubTotal().getValueCurrency().getAmount()));
					responseField.setValue(decimalValue);
				} else {
					responseField.setValue(String.valueOf(fields.getSubTotal().getValueCurrency().getAmount()));
				}
			} catch (Exception e) {
				responseField.setValue("");
			}
		}
	}

	private void processPurchaseOrder(SOCRResponseField responseField, InvoiceBuffer invoiceBuffer,
			SOCRResponseField field, MDIResponse mdiResponse) {
		if (invoiceBuffer != null && invoiceBuffer.getPoNumber() != null && !invoiceBuffer.getPoNumber().isEmpty()) {
			responseField.setValue(invoiceBuffer.getPoNumber());
		} else {
			if (field.getValue() == null) {
				responseField.setValue(getPurchaseOrder(mdiResponse));
			} else {
				responseField.setValue(field.getValue());
				responseField.setValueList(field.getValueList());
			}
		}
	}

	private void processInvoiceDate(SOCRResponseField responseField, OCRProjectFieldMapping mapping,
			SOCRResponseField field) {
		if (field.getValue() != null) {
			try {
				if (OCRProjectFieldMapping.DATE.equals(mapping.getType())) {
					String date = GeneralUtil.formatDateToString(field.getValue(), mapping.getDateFormat());
					String newDate;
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
					responseField.setValue(String.valueOf(field.getValue()));
				}
			} catch (Exception e) {
				responseField.setValue("");
			}
		}
	}

	private void processInvoiceTotal(SOCRResponseField responseField, OCRProjectFieldMapping mapping, Fields fields) {

		if (fields.getInvoiceTotal() != null && fields.getInvoiceTotal().getValueCurrency() != null) {
			try {
				if (OCRProjectFieldMapping.NUMBER.equals(mapping.getType())) {
					DecimalFormat decimalFormat = decimalFormat(mapping);
					String decimalValue = decimalFormat
							.format(Double.valueOf(fields.getInvoiceTotal().getValueCurrency().getAmount()));
					log.info("decimalFormat {}", decimalValue);
					responseField.setValue(decimalValue);
				} else {
					responseField.setValue(String.valueOf(fields.getInvoiceTotal().getValueCurrency().getAmount()));
				}
			} catch (Exception e) {
				responseField.setValue("");
			}
		}
	}

	private void reprocessLineFields(SOCRResponse response, OcrProject ocrProject, MDIResponse mdiResponse) {
		Items itemsField = getItemsField(mdiResponse);
		if (itemsField == null)
			return;

		List<ValueArray> valueArray = itemsField.getValueArray();
		response.setLineFields(new ArrayList<>());
		List<OCRProjectFieldMapping> lineMappings = ocrProject.getLineMappings();
		Set<String> existingDescriptions = new HashSet<>();

		for (ValueArray lineItem : valueArray) {
			ValueObject field = lineItem.getValueObject();
			if (field == null)
				continue;

			List<SOCRResponseField> lineItemFields = processLineItemFields(field, lineMappings, mdiResponse,
					ocrProject);
			String description = getFieldValueByName(lineItemFields, "Description");

			if (description != null && isNewDescription(existingDescriptions, description)) {
				existingDescriptions.add(description.trim());
			}

			response.getLineFields().add(new SOCRResponseLineItem(lineItemFields));
		}
	}

	private Items getItemsField(MDIResponse mdiResponse) {
		return mdiResponse.getDocuments().get(0).getFields().getItems();
	}

	private List<SOCRResponseField> processLineItemFields(ValueObject field, List<OCRProjectFieldMapping> lineMappings,
			MDIResponse mdiResponse, OcrProject ocrProject) {
		List<SOCRResponseField> lineItemFields = new ArrayList<>();
		for (OCRProjectFieldMapping lineMapping : lineMappings) {
			if (!lineMapping.isEnable())
				continue;

			SOCRResponseField lineResponseField = new SOCRResponseField(lineMapping);
			lineResponseField.setSkeyField(lineMapping.getSkeyField());

			String value = processFieldValue(lineMapping, field, mdiResponse, ocrProject);
			lineResponseField.setValue(value);
			lineItemFields.add(lineResponseField);
		}
		return lineItemFields;
	}

	private String processFieldValue(OCRProjectFieldMapping lineMapping, ValueObject field, MDIResponse mdiResponse,
			OcrProject ocrProject) {
		String value = null;

		switch (lineMapping.getDataField()) {
		case "ProductCode":
			value = processProductCodeField(field, mdiResponse, ocrProject);
			break;
		case "Amount":
			value = processAmountField(field, lineMapping);
			break;
		case "UnitPrice":
			value = processUnitPriceField(field, lineMapping);
			break;
		case "Quantity":
			value = processQuantityField(field, lineMapping);
			break;
		case "Unit":
			value = processUnitField(field, lineMapping);
			break;
		case "Description":
			value = processDescriptionField(field, lineMapping);
			break;
		default:
			value = "";
		}

		return value;
	}

	private String processProductCodeField(ValueObject field, MDIResponse mdiResponse, OcrProject ocrProject) {
		if (field.getProductCode() == null || field.getProductCode().getContent() == null)
			return null;

		for (Table table : mdiResponse.getTables()) {
			String result = processCustomFieldsForLineItem(table.getCells(), ocrProject);
			if (result != null && !result.isEmpty()) {
				return field.getProductCode().getContent();
			}
		}
		return null;
	}

	public String processCustomFieldsForLineItem(List<Cell> cells, OcrProject ocrProject) {
		if (cells == null || ocrProject == null) {
			return "";
		}

		List<OCRProjectFieldMapping> customMappings = ocrProject.getCustomMappings();

		for (OCRProjectFieldMapping mapping : customMappings) {
			if (isHSNField(mapping)) {
				switch (mapping.getFieldType()) {
				case SOCRConstants.CUSTOM_FIELD_TYPE_POSSIBLE_VALUE:
					return processPossibleValueFieldForLine(cells, mapping);
				case SOCRConstants.CUSTOM_FIELD_TYPE_SCRIPT:
					// Implement custom script processing if required
					break;
				case SOCRConstants.CUSTOM_FIELD_TYPE_REGX:
					return processRegxValueFieldForLine(cells, mapping);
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

	private String[] getPossibleFieldNames(String customFieldRuleValue) {
		return customFieldRuleValue.split(",");
	}

	private boolean isFieldNameMatch(String[] fieldNames, String key) {
		return Arrays.stream(fieldNames).anyMatch(fieldName -> key.toLowerCase().contains(fieldName.toLowerCase()));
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

	private String processAmountField(ValueObject field, OCRProjectFieldMapping lineMapping) {
		if (field.getAmount() == null)
			return null;

		try {
			double amount = field.getAmount().getValueCurrency().getAmount();
			return formatValue(lineMapping, amount);
		} catch (Exception e) {
			return "";
		}
	}

	private String processUnitPriceField(ValueObject field, OCRProjectFieldMapping lineMapping) {
		if (field.getUnitPrice() == null)
			return null;

		try {
			double unitPrice = field.getUnitPrice().getValueCurrency().getAmount();
			return formatValue(lineMapping, unitPrice);
		} catch (Exception e) {
			return "";
		}
	}

	private String processQuantityField(ValueObject field, OCRProjectFieldMapping lineMapping) {
		try {
			String content = field.getQuantity().getContent();
			return processFieldType(lineMapping, content);
		} catch (Exception e) {
			return "";
		}
	}

	private String processUnitField(ValueObject field, OCRProjectFieldMapping lineMapping) {
		try {
			String content = field.getUnit().getContent();
			return processFieldType(lineMapping, content);
		} catch (Exception e) {
			return "";
		}
	}

	private String processDescriptionField(ValueObject field, OCRProjectFieldMapping lineMapping) {
		try {
			String content = field.getDescription().getContent();
			return processFieldType(lineMapping, content);
		} catch (Exception e) {
			return "";
		}
	}

	private String processFieldType(OCRProjectFieldMapping lineMapping, String content) {
		if (OCRProjectFieldMapping.NUMBER.equals(lineMapping.getType())) {
			return formatValue(lineMapping, Double.valueOf(content));
		} else if (OCRProjectFieldMapping.DATE.equals(lineMapping.getType())) {
			return formatDate(content, lineMapping.getDateFormat(), lineMapping.getDateSeparator());
		} else {
			return content;
		}
	}

	private String formatValue(OCRProjectFieldMapping lineMapping, double value) {
		try {
			DecimalFormat decimalFormat = decimalFormat(lineMapping);
			return decimalFormat.format(value);
		} catch (Exception e) {
			return "";
		}
	}

	private String formatDate(String date, String dateFormat, String dateSeparator) {
		String formattedDate = GeneralUtil.formatDateToString(date, dateFormat);
		if (formattedDate.contains("-")) {
			return formattedDate.replace("-", dateSeparator);
		} else if (formattedDate.contains("/")) {
			return formattedDate.replace("/", dateSeparator);
		} else {
			return formattedDate;
		}
	}

	private boolean isNewDescription(Set<String> existingDescriptions, String description) {
		String normalizedDescription = description.replace("\n", " ").trim();
		return existingDescriptions.stream().map(desc -> desc.replace("\n", " ").trim())
				.noneMatch(normalizedDescription::equals);
	}

	private String getFieldValueByName(List<SOCRResponseField> lineItemFields, String fieldName) {
		for (SOCRResponseField field : lineItemFields) {
			if (field.getName().equalsIgnoreCase(fieldName)) {
				return field.getValue();
			}
		}
		return null;
	}

	private void updateCostCenter(String costCenter, List<SOCRResponseLineItem> lines) {
		if (lines != null && !lines.isEmpty()) {
			for (SOCRResponseLineItem lineItem : lines) {
				for (SOCRResponseField field : lineItem.getFields()) {
					if ("CostCenter".equals(field.getName())) {
						field.setValue(costCenter);
					}
				}
			}
		}
	}

	public JsonResponse socrProcess() {
		List<SOCRRequestData> ocrRequestDataList = socrRequestDataRepository.findByStageNotIn(
				Arrays.asList(SOCRConstants.OCR_STAGE_MANUAL_VERIFICATION, SOCRConstants.OCR_STAGE_PROCESSED));

		if (ocrRequestDataList.isEmpty()) {
			return new JsonResponse(JsonResponse.RESULT_FAILED, "No unprocessed OCR Request Data found",
					JsonResponse.STATUS_404);
		}

		for (SOCRRequestData requestData : ocrRequestDataList) {
			try {
				Optional<OcrProject> ocrProject = ocrProjectRepository.findById(requestData.getProjectId());

				if (!ocrProject.isPresent()) {
					return new JsonResponse(JsonResponse.RESULT_FAILED, "OCR Project Not Found",
							JsonResponse.STATUS_404);
				}

				processNewRequest(requestData);
				processPageSeparation(requestData, ocrProject.get());
				processDataRecognition(requestData);
				processRuleEngine(requestData);

			} catch (Exception e) {
				e.printStackTrace();
				return new JsonResponse(JsonResponse.RESULT_FAILED, "Error in processing: " + e.getMessage(),
						JsonResponse.STATUS_500);
			}
		}

		return new JsonResponse(JsonResponse.RESULT_SUCCESS, "Process completed", JsonResponse.STATUS_200);
	}

	private void processNewRequest(SOCRRequestData requestData) {
		if (SOCRConstants.OCR_STAGE_NEW.equals(requestData.getStage())) {
			proceedNewRequest(requestData);
		}
	}

	private void processPageSeparation(SOCRRequestData requestData, OcrProject ocrProject) {
		if (SOCRConstants.OCR_STAGE_PAGE_SEPERATION.equals(requestData.getStage())) {
			try {
				reconizingProcessing(requestData, ocrProject);
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
	}

	private void processDataRecognition(SOCRRequestData requestData) {
		if (SOCRConstants.OCR_STAGE_DATA_RECONIZATION.equals(requestData.getStage())) {
			try {
				executeRules(requestData);
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
	}

	private void processRuleEngine(SOCRRequestData requestData) {
		if (SOCRConstants.OCR_STAGE_RULE_ENGINE.equals(requestData.getStage())) {
			try {
				executeDataDerivation(requestData);
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
	}

	private byte[] downloadUrl(String url) throws IOException {
		URL toDownload = new URL(url);
		try (InputStream stream = toDownload.openStream();
			 ByteArrayOutputStream outputStream = new ByteArrayOutputStream()) {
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

	private void executeVendorSpecificRules(SOCRResponse socrResponse,OcrProject ocrProject) throws Exception {
		formRecognizerService.applyVendorSpecificRules(socrResponse, ocrProject);
	}

	private boolean populateVendorDetails(String vendorId, SOCRRequestData socrRequestData, List<SOCRResponseField> headerFields) {
		Vendor vendor = vendorRepository.findBySupplierIdAndLogicalSystem(vendorId,
				socrRequestData.getLogicalSystem());
		if(vendor != null) {
			String vendorName = vendor.getName();
			String vendorAddress = vendor.getAddress().getAddress1() + ", " + vendor.getAddress().getAddress2() + ", "
					+ vendor.getAddress().getCountry() + "- " + vendor.getAddress().getZip();
			for (SOCRResponseField field : headerFields) {
				if ("VendorId".equalsIgnoreCase(field.getName())) {
					field.setValue(vendorId);
				}
				if (("VendorAddressRecipient".equalsIgnoreCase(field.getName())
						|| "VendorName".equalsIgnoreCase(field.getName()))) {
					field.setValue(vendorName);
				}
				if ("VendorAddress".equalsIgnoreCase(field.getName())) {
					field.setValue(vendorAddress);
				}
			}
			return true;
		}
		return false;
	}

	private void reprocessHeaderFields(SOCRResponse response, List<OCRProjectFieldMapping> headerMappings,
									   MdiResponsePreview mdiResponsePreview, InvoiceBuffer invoiceBuffer, SOCRRequestData socrRequestData) {

		List<SOCRResponseField> headerFields = response.getHeaderFields();

		socrRequestData.setStage(SOCRConstants.OCR_STAGE_DATA_RECONIZATION);
		socrRequestData.setState(SOCRConstants.OCR_STATE_EXECUTING);
		socrRequestData.setModifiedDate(ZonedDateTime.now());
		socrRequestDataRepository.save(socrRequestData);

		OCRReqExecutionLog ocrReqJobExecutionDetails = new OCRReqExecutionLog(socrRequestData.getRequestId(),
				socrRequestData.getProjectId(), SOCRConstants.OCR_STAGE_DATA_RECONIZATION,
				SOCRConstants.Job_2_MOVE_TO_RECOGNIZING, ZonedDateTime.now(), ZonedDateTime.now());
		List<SOCRResponseField> headerFieldsList = new ArrayList<>();
		com.smartdocs.socr.preview.dto.Fields fields = mdiResponsePreview.getDocuments().get(0).getFields();
		try {
			headerFields.forEach(field -> {
				for (OCRProjectFieldMapping mapping : headerMappings) {
					if (mapping.isEnable() && field.getName().equals(mapping.getDataField())) {
						SOCRResponseField responseField = new SOCRResponseField(mapping);

						switch (mapping.getDataField()) {
							case "CompanyGST":
								responseField.setValue(field.getValue());
								break;
							case "VendorGST":
								responseField.setValue(field.getValue());
								break;
							case "Currency":
								responseField.setValue(field.getValue());
								break;
							case "InvoiceTotal":
								processInvoiceTotal(responseField, mapping, fields);
								break;
							case "InvoiceDate":
								processInvoiceDate(responseField, mapping, field);
								break;
							case "PurchaseOrder":
								processPurchaseOrder(responseField, invoiceBuffer, field, mdiResponsePreview);
								break;
							case "SubTotal":
								processSubTotal(responseField, fields, mapping);
								break;
							case "TotalTax":
								processTotalTax(responseField, fields, mapping);
								break;
							case "SGST":
								getSGSTField2(responseField, mapping, field);
								break;
							case "CGST":
								getCGSTField2(responseField, mapping, field);
								break;
							case "IGST":
								getIGSTField2(responseField, mapping, responseField);
								break;
							case "Freight":
								getFreight(mdiResponsePreview, mapping, responseField);
								break;
							case "Barcode":
								responseField.setValue(field.getValue());
								responseField.setValueList(field.getValueList());
								break;
							default:
								formatResponseField(responseField, mapping, field);
								break;
						}
						headerFieldsList.add(responseField);
					}
				}

			});
			response.setHeaderFields(headerFieldsList);

			socrRequestDataRepository.save(socrRequestData);
			ocrReqJobExecutionDetails.setEndDate(ZonedDateTime.now());
			ocrReqJobExecutionDetails.setStatus("SUCCESS");
			ocrReqExecutionLogRepository.save(ocrReqJobExecutionDetails);

		} catch (Exception e) {
			e.printStackTrace();

			StringWriter sw = new StringWriter();
			PrintWriter pw = new PrintWriter(sw);
			e.printStackTrace(pw);
			String errorLog = sw.toString();
			exceptionLogService.addLog(e.getMessage(), "reconizing Processing", null, "Reconizing Processing Exception",
					errorLog);

			socrRequestData.setStage(SOCRConstants.OCR_STAGE_EXCEPTION);
			socrRequestData.setState(SOCRConstants.OCR_STATE_EX_COMPLETED);
			socrRequestData.setModifiedDate(ZonedDateTime.now());
			socrRequestDataRepository.save(socrRequestData);

			ocrReqJobExecutionDetails.setEndDate(ZonedDateTime.now());
			ocrReqJobExecutionDetails.setStatus("FAILED");
			ocrReqJobExecutionDetails.setStage(SOCRConstants.OCR_STAGE_EXCEPTION);
			ocrRequestDataExceptionLogService.addLog(e, socrRequestData.getTaxId(), socrRequestData.getRequestId(),
					SOCRConstants.OCR_STAGE_EXCEPTION, null);
			log.error("Exception in Analyzing document.");
			throw e;
		}
	}

	private void processInvoiceTotal(SOCRResponseField responseField, OCRProjectFieldMapping mapping, com.smartdocs.socr.preview.dto.Fields fields) {

		if (fields.getInvoiceTotal() != null && fields.getInvoiceTotal().getValueCurrency() != null) {
			try {
				if (OCRProjectFieldMapping.NUMBER.equals(mapping.getType())) {
					DecimalFormat decimalFormat = decimalFormat(mapping);
					String decimalValue = decimalFormat
							.format(Double.valueOf(fields.getInvoiceTotal().getValueCurrency().getAmount()));
					log.info("decimalFormat {}", decimalValue);
					responseField.setValue(decimalValue);
				} else {
					responseField.setValue(String.valueOf(fields.getInvoiceTotal().getValueCurrency().getAmount()));
				}
			} catch (Exception e) {
				responseField.setValue("");
			}
		}
	}

	private void processPurchaseOrder(SOCRResponseField responseField, InvoiceBuffer invoiceBuffer,
									  SOCRResponseField field, MdiResponsePreview mdiResponsePreview) {
		if (invoiceBuffer != null && invoiceBuffer.getPoNumber() != null && !invoiceBuffer.getPoNumber().isEmpty()) {
			responseField.setValue(invoiceBuffer.getPoNumber());
		} else {
			if (field.getValue() == null) {
				responseField.setValue(getPurchaseOrder(mdiResponsePreview));
			} else {
				responseField.setValue(field.getValue());
				responseField.setValueList(field.getValueList());
			}
		}
	}

	private String getPurchaseOrder(MdiResponsePreview mdiResponsePreview) {
		if (mdiResponsePreview == null || mdiResponsePreview.getKeyValuePairs() == null) {
			return "";
		}
		for (com.smartdocs.socr.preview.dto.KeyValuePair keyValuePair : mdiResponsePreview.getKeyValuePairs()) {
			if (keyValuePair != null && keyValuePair.getKey() != null
					&& isOrderNoField(keyValuePair.getKey().getContent()) && (keyValuePair.getValue() != null)) {
				return keyValuePair.getValue().getContent();
			}
		}
		return "";
	}

	private void processSubTotal(SOCRResponseField responseField, com.smartdocs.socr.preview.dto.Fields fields, OCRProjectFieldMapping mapping) {
		if (fields != null && fields.getSubTotal().getValueCurrency() != null) {
			try {
				if (OCRProjectFieldMapping.NUMBER.equals(mapping.getType())) {
					DecimalFormat decimalFormat = decimalFormat(mapping);
					String decimalValue = decimalFormat
							.format(Double.valueOf(fields.getSubTotal().getValueCurrency().getAmount()));
					responseField.setValue(decimalValue);
				} else {
					responseField.setValue(String.valueOf(fields.getSubTotal().getValueCurrency().getAmount()));
				}
			} catch (Exception e) {
				responseField.setValue("");
			}
		}
	}

	private void processTotalTax(SOCRResponseField responseField, com.smartdocs.socr.preview.dto.Fields fields, OCRProjectFieldMapping mapping) {
		if (fields != null && fields.getTotalTax().getValueCurrency() != null) {
			try {
				if (OCRProjectFieldMapping.NUMBER.equals(mapping.getType())) {
					DecimalFormat decimalFormat = decimalFormat(mapping);
					String decimalValue = decimalFormat
							.format(Double.valueOf(fields.getTotalTax().getValueCurrency().getAmount()));
					responseField.setValue(decimalValue);
				} else {
					responseField.setValue(String.valueOf(fields.getTotalTax().getValueCurrency().getAmount()));
				}
			} catch (Exception e) {
				responseField.setValue("");
			}
		}
	}

	private void getFreight(MdiResponsePreview mdiResponsePreview, OCRProjectFieldMapping mapping, SOCRResponseField responseField) {
		String value = "";
		List<com.smartdocs.socr.preview.dto.KeyValuePair> keyValuePairs = mdiResponsePreview.getKeyValuePairs();
		Pattern freightPattern = Pattern.compile("freight", Pattern.CASE_INSENSITIVE);

		for (com.smartdocs.socr.preview.dto.KeyValuePair keyValue : keyValuePairs) {
			String keyContent = keyValue.getKey().getContent();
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
			} catch (Exception e) {
				responseField.setValue("");
			}
		}
	}

	private void reprocessLineFields(SOCRResponse response, OcrProject ocrProject, MdiResponsePreview mdiResponsePreview) {
		com.smartdocs.socr.preview.dto.Items itemsField = getItemsField(mdiResponsePreview);
		if (itemsField == null)
			return;

		List<com.smartdocs.socr.preview.dto.ValueArray> valueArray = itemsField.getValueArray();
		response.setLineFields(new ArrayList<>());
		List<OCRProjectFieldMapping> lineMappings = ocrProject.getLineMappings();
		Set<String> existingDescriptions = new HashSet<>();

		for (com.smartdocs.socr.preview.dto.ValueArray lineItem : valueArray) {
			com.smartdocs.socr.preview.dto.ValueObject field = lineItem.getValueObject();
			if (field == null)
				continue;

			List<SOCRResponseField> lineItemFields = processLineItemFields(field, lineMappings, mdiResponsePreview,
					ocrProject);
			String description = getFieldValueByName(lineItemFields, "Description");

			if (description != null && isNewDescription(existingDescriptions, description)) {
				existingDescriptions.add(description.trim());
			}

			response.getLineFields().add(new SOCRResponseLineItem(lineItemFields));
		}
	}

	private com.smartdocs.socr.preview.dto.Items getItemsField(MdiResponsePreview mdiResponsePreview) {
		return mdiResponsePreview.getDocuments().get(0).getFields().getItems();
	}

	private List<SOCRResponseField> processLineItemFields(com.smartdocs.socr.preview.dto.ValueObject field, List<OCRProjectFieldMapping> lineMappings,
														  MdiResponsePreview mdiResponsePreview, OcrProject ocrProject) {
		List<SOCRResponseField> lineItemFields = new ArrayList<>();
		for (OCRProjectFieldMapping lineMapping : lineMappings) {
			if (!lineMapping.isEnable())
				continue;

			SOCRResponseField lineResponseField = new SOCRResponseField(lineMapping);
			lineResponseField.setSkeyField(lineMapping.getSkeyField());

			String value = processFieldValue(lineMapping, field, mdiResponsePreview, ocrProject);
			lineResponseField.setValue(value);
			lineItemFields.add(lineResponseField);
		}
		return lineItemFields;
	}

	private String processFieldValue(OCRProjectFieldMapping lineMapping, com.smartdocs.socr.preview.dto.ValueObject field, MdiResponsePreview mdiResponsePreview,
									 OcrProject ocrProject) {
		String value = null;

		switch (lineMapping.getDataField()) {
			case "ProductCode":
				value = processProductCodeField(field, mdiResponsePreview, ocrProject);
				break;
			case "Amount":
				value = processAmountField(field, lineMapping);
				break;
			case "UnitPrice":
				value = processUnitPriceField(field, lineMapping);
				break;
			case "Quantity":
				value = processQuantityField(field, lineMapping);
				break;
			case "Unit":
				value = processUnitField(field, lineMapping);
				break;
			case "Description":
				value = processDescriptionField(field, lineMapping);
				break;
			default:
				value = "";
		}

		return value;
	}

	private String processProductCodeField(com.smartdocs.socr.preview.dto.ValueObject field, MdiResponsePreview mdiResponsePreview, OcrProject ocrProject) {
		if (field.getProductCode() == null || field.getProductCode().getContent() == null)
			return null;

		for (com.smartdocs.socr.preview.dto.Table table : mdiResponsePreview.getTables()) {
			String result = processCustomFieldsForLineItemPreview(table.getCells(), ocrProject);
			if (result != null && !result.isEmpty()) {
				return field.getProductCode().getContent();
			}
		}
		return null;
	}

	public String processCustomFieldsForLineItemPreview(List<com.smartdocs.socr.preview.dto.Cell> cells, OcrProject ocrProject) {
		if (cells == null || ocrProject == null) {
			return "";
		}

		List<OCRProjectFieldMapping> customMappings = ocrProject.getCustomMappings();

		for (OCRProjectFieldMapping mapping : customMappings) {
			if (isHSNField(mapping)) {
				switch (mapping.getFieldType()) {
					case SOCRConstants.CUSTOM_FIELD_TYPE_POSSIBLE_VALUE:
						return processPossibleValueFieldForLinePreview(cells, mapping);
					case SOCRConstants.CUSTOM_FIELD_TYPE_SCRIPT:
						// Implement custom script processing if required
						break;
					case SOCRConstants.CUSTOM_FIELD_TYPE_REGX:
						return processRegxValueFieldForLinePreview(cells, mapping);
					default:
						break;
				}
			}
		}
		return "";
	}

	private String processPossibleValueFieldForLinePreview(List<com.smartdocs.socr.preview.dto.Cell> cells, OCRProjectFieldMapping mapping) {
		String[] possibleFieldNames = getPossibleFieldNames(mapping.getPossibleValues());

		for (com.smartdocs.socr.preview.dto.Cell cell : cells) {
			if (isFieldNameMatch(possibleFieldNames, cell.getContent())) {
				return cell.getContent(); // Return the first matching content
			}
		}
		return "";
	}

	private String processRegxValueFieldForLinePreview(List<com.smartdocs.socr.preview.dto.Cell> cells, OCRProjectFieldMapping mapping) {
		Pattern fieldPattern = Pattern.compile(mapping.getRegularExpression());

		for (com.smartdocs.socr.preview.dto.Cell cell : cells) {
			Matcher fieldMatcher = fieldPattern.matcher(cell.getContent());
			if (fieldMatcher.find()) {
				return fieldMatcher.group(); // Return the first regex match
			}
		}
		return "";
	}
	private String processAmountField(com.smartdocs.socr.preview.dto.ValueObject field, OCRProjectFieldMapping lineMapping) {
		if (field.getAmount() == null)
			return null;

		try {
			double amount = field.getAmount().getValueCurrency().getAmount();
			return formatValue(lineMapping, amount);
		} catch (Exception e) {
			return "";
		}
	}

	private String processUnitPriceField(com.smartdocs.socr.preview.dto.ValueObject field, OCRProjectFieldMapping lineMapping) {
		if (field.getUnitPrice() == null)
			return null;

		try {
			double unitPrice = field.getUnitPrice().getValueCurrency().getAmount();
			return formatValue(lineMapping, unitPrice);
		} catch (Exception e) {
			return "";
		}
	}

	private String processQuantityField(com.smartdocs.socr.preview.dto.ValueObject field, OCRProjectFieldMapping lineMapping) {
		try {
			String content = field.getQuantity().getContent();
			return processFieldType(lineMapping, content);
		} catch (Exception e) {
			return "";
		}
	}

	private String processUnitField(com.smartdocs.socr.preview.dto.ValueObject field, OCRProjectFieldMapping lineMapping) {
		try {
			String content = field.getUnit().getContent();
			return processFieldType(lineMapping, content);
		} catch (Exception e) {
			return "";
		}
	}

	private String processDescriptionField(com.smartdocs.socr.preview.dto.ValueObject field, OCRProjectFieldMapping lineMapping) {
		try {
			String content = field.getDescription().getContent();
			return processFieldType(lineMapping, content);
		} catch (Exception e) {
			return "";
		}
	}

	public void executeSOCRResponse(OcrProject ocrProject, MdiResponsePreview mdiResponsePreview,SOCRResponse socrResponse,
									SOCRRequestData socrRequestData) {
		InvoiceBuffer invoiceBuffer = invoiceBufferRepository.findByAbbyBatchId(socrRequestData.getRequestId());
		if (socrResponse != null) {
			List<OCRProjectFieldMapping> headerMappings = ocrProject.getHeaderMappings();

			reprocessHeaderFields(socrResponse, headerMappings, mdiResponsePreview, invoiceBuffer, socrRequestData);
			reprocessLineFields(socrResponse, ocrProject, mdiResponsePreview);

			socrResponseRepository.save(socrResponse);
		}

	}
}

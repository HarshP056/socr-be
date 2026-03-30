package com.smartdocs.socr.services;

import java.io.File;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.nio.file.Files;
import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.azure.ai.documentintelligence.DocumentIntelligenceClient;
import com.azure.ai.documentintelligence.DocumentIntelligenceClientBuilder;
import com.azure.ai.documentintelligence.models.AnalyzeDocumentRequest;
import com.azure.ai.documentintelligence.models.AnalyzeResult;
import com.azure.ai.documentintelligence.models.AnalyzeResultOperation;
import com.azure.ai.documentintelligence.models.DocumentLine;
import com.azure.ai.documentintelligence.models.DocumentPage;
import com.azure.ai.documentintelligence.models.DocumentParagraph;
import com.azure.ai.documentintelligence.models.DocumentSpan;
import com.azure.ai.documentintelligence.models.DocumentWord;
import com.azure.core.credential.AzureKeyCredential;
import com.azure.core.util.polling.SyncPoller;
import com.smartdocs.constant.EmailTemplatesConstants;
import com.smartdocs.constant.SOCRConstants;
import com.smartdocs.model.EmailTemplates;
import com.smartdocs.model.LicenseConfig;
import com.smartdocs.mongo.AdminEmailConfig;
import com.smartdocs.repository.AdminEmailConfigRepository;
import com.smartdocs.repository.EmailTemplatesRepository;
import com.smartdocs.repository.LicenseConfigRepository;
import com.smartdocs.rest.service.ExceptionLogService;
import com.smartdocs.service.SendEmailService;
import com.smartdocs.socr.dto.InvoiceNumValDto;
import com.smartdocs.socr.dto.Paragraphs;
import com.smartdocs.socr.model.MdiResponsePreview;
import com.smartdocs.socr.model.OCRReqExecutionLog;
import com.smartdocs.socr.model.OcrProject;
import com.smartdocs.socr.model.SOCRRequestData;
import com.smartdocs.socr.model.SOCRResponse;
import com.smartdocs.socr.model.helper.OCRProjectFieldMapping;
import com.smartdocs.socr.model.helper.SOCRResponseField;
import com.smartdocs.socr.preview.dto.Line;
import com.smartdocs.socr.preview.dto.PageDto;
import com.smartdocs.socr.preview.dto.Span;
import com.smartdocs.socr.preview.dto.Word;
import com.smartdocs.socr.repository.MdiResponsePreviewRepository;
import com.smartdocs.socr.repository.OCRReqExecutionLogRepository;
import com.smartdocs.socr.repository.SOCRResponseRepository;
import com.smartdocs.socr.repository.SocrRequestDataRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
@RequiredArgsConstructor
public class ReadModelService {

	private final SocrRequestDataRepository socrRequestDataRepository;
	private final ExceptionLogService exceptionLogService;
	private final OCRReqExecutionLogRepository ocrReqExecutionLogRepository;
	private final MdiResponsePreviewRepository mdiResponseRepository;
	private final SOCRResponseRepository socrResponseRepository;
	private final OCRRequestDataExceptionLogService ocrRequestDataExceptionLogService;
	private final LicenseConfigRepository licenseConfigRepository;
	private final EmailTemplatesRepository emailTemplatesRepository;
	private final SendEmailService sendEmailService;
	private final AdminEmailConfigRepository adminEmailConfigRepository;

	@Value("${socrTempFilePath}")
	private String socrTempFilePath;

	public void reconizingProcessing(SOCRRequestData socrRequestData, OcrProject ocrProject) {
		Optional<LicenseConfig> licenseOpt = licenseConfigRepository.findById(LicenseConfig.LICENSE_ID);
		Optional<AdminEmailConfig> adminOpt = adminEmailConfigRepository.findById(AdminEmailConfig.ADMIN_EMAIL);

		if (licenseOpt.isPresent() && adminOpt.isPresent()) {

			LicenseConfig licenseConfig = licenseOpt.get();
			AdminEmailConfig adminEmailConfig = adminOpt.get();

			triggerAlertLicenseMail(licenseConfig,adminEmailConfig);

			if (licenseConfig.getTotalPages() > 0
					&& licenseConfig.getRemainingPages() >= socrRequestData.getTotalPageNo()) {
				socrRequestData.setStage(SOCRConstants.OCR_STAGE_DATA_RECONIZATION);
				socrRequestData.setState(SOCRConstants.OCR_STATE_EXECUTING);
				socrRequestData.setModifiedDate(ZonedDateTime.now());
				socrRequestDataRepository.save(socrRequestData);
				OCRReqExecutionLog ocrReqJobExecutionDetails = new OCRReqExecutionLog(socrRequestData.getRequestId(),
						socrRequestData.getProjectId(), SOCRConstants.OCR_STAGE_DATA_RECONIZATION,
						SOCRConstants.Job_2_MOVE_TO_RECOGNIZING, ZonedDateTime.now(), ZonedDateTime.now());

				File file = new File(socrTempFilePath + File.separator + socrRequestData.getTaxId() + File.separator
						+ socrRequestData.getFileName());

				if (socrRequestData != null) {
					try {
						log.info("Document Recognitionin started.");
						DocumentIntelligenceClient client = new DocumentIntelligenceClientBuilder()
								.credential(new AzureKeyCredential(licenseConfig.getLicenseKey())).endpoint(licenseConfig.getUrl())
								.buildClient();

						SyncPoller<AnalyzeResultOperation, AnalyzeResult> analyzeLayoutResultPoller = client
								.beginAnalyzeDocument(SOCRConstants.OCR_MDI_READ_MODEL_TYPE, null, null, null,
										null, null, null, null,
										new AnalyzeDocumentRequest()
												.setBase64Source(Files.readAllBytes(file.toPath())));

						AnalyzeResult finalResult = analyzeLayoutResultPoller.getFinalResult();

						MdiResponsePreview mdiResponse = new MdiResponsePreview();
						mdiResponse.setId(socrRequestData.getRequestId());
						mdiResponse.setRequestId(socrRequestData.getRequestId());
						mdiResponse.setFileName(socrRequestData.getAttachment().getFilename());
						mdiResponse.setModelId(finalResult.getModelId());
						mdiResponse.setPages(getPages(finalResult.getPages()));
						mdiResponse.setContent(finalResult.getContent());
						mdiResponse.setProjectId(ocrProject.getId());
						mdiResponse.setApiVersion(finalResult.getApiVersion());
						mdiResponse.setParagraphs(getParagraphs(finalResult.getParagraphs()));
						mdiResponseRepository.save(mdiResponse);
						InvoiceNumValDto invoiceNumbers = getInvoiceNumbers(finalResult.getPages());
						SOCRResponse socrResponse = getResponse(socrRequestData.getRequestId(), ocrProject,invoiceNumbers);
						socrResponseRepository.save(socrResponse);

						socrRequestData.setState(SOCRConstants.OCR_STATE_EX_COMPLETED);
						socrRequestDataRepository.save(socrRequestData);

						log.info("Analyzed document saved successfully.");
						ocrReqJobExecutionDetails.setEndDate(ZonedDateTime.now());
						ocrReqJobExecutionDetails.setStatus("SUCCESS");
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
	
	public SOCRResponse getResponse(String requestId, OcrProject ocrProject, InvoiceNumValDto invoiceNumbers) {
		SOCRResponse response = new SOCRResponse();
		response.setRequestId(requestId);
		response.setAnalysisDate(ZonedDateTime.now());
		response.setHeaderFields(new ArrayList<>());
		response.setCustomFields(new ArrayList<>());

		List<OCRProjectFieldMapping> headerMappings = ocrProject.getHeaderMappings();
		processHeaderFields(response, headerMappings,invoiceNumbers);

		return response;
	}
	
	private SOCRResponse processHeaderFields(SOCRResponse response, List<OCRProjectFieldMapping> headerMappings, InvoiceNumValDto invoiceNumbers) {
		for (OCRProjectFieldMapping mapping : headerMappings) {
			if (mapping.isEnable()) {
				SOCRResponseField responseField = new SOCRResponseField(mapping);

				switch (mapping.getDataField()) {
				case "FirstInvoiceNumber":
					responseField.setValue(invoiceNumbers.getFirstInvNum());
					break;
				case "SecondInvoiceNumber":
					responseField.setValue(invoiceNumbers.getSecondInvNum());
					break;
				case "FinalInvoiceNumber":
					responseField.setValue(invoiceNumbers.getFinalInvNum());
					break;
				default:

					break;
				}
				response.getHeaderFields().add(responseField);

			}
		}
		return response;
	}
	
	
	private InvoiceNumValDto getInvoiceNumbers(List<DocumentPage> pages){
		String finalInvNum = "";
		StringBuilder sb = new StringBuilder();
		for (DocumentPage page : pages) {

			page.getLines().forEach(documentLine -> sb.append(documentLine.getContent()));
		}
		String str = sb.toString();
		Pattern invPatter1 = Pattern.compile("A#\\s(\\d+)\\s#A");
		Pattern invPatter2 = Pattern.compile("#<\\s(\\d+)\\s>#");
		Matcher matcher1 = invPatter1.matcher(str);
		Matcher matcher2 = invPatter2.matcher(str);
        InvoiceNumValDto invoiceNumValDto = new InvoiceNumValDto();
		String firstInvNum = "";
		String secondInvNum = "";
		if (matcher1.find()) {
			firstInvNum = matcher1.group(1);
		}
		if (matcher2.find()) {
			secondInvNum = matcher2.group(1);
		}

		if (firstInvNum.equalsIgnoreCase(secondInvNum)) {
			finalInvNum = firstInvNum;
		} else if (!firstInvNum.equalsIgnoreCase("")) {
			finalInvNum = firstInvNum;
		} else {
			finalInvNum = secondInvNum;
		}
		invoiceNumValDto.setFirstInvNum(firstInvNum);
		invoiceNumValDto.setSecondInvNum(secondInvNum);
		invoiceNumValDto.setFinalInvNum(finalInvNum);
		return invoiceNumValDto;
		
	}

	private List<Paragraphs> getParagraphs(List<DocumentParagraph> paragraphs) {
		List<Paragraphs> paragraphList = new ArrayList<>();
		if (paragraphs != null) {
			paragraphs.forEach(paragraph -> {
				Paragraphs paragraphsDto = new Paragraphs();
				paragraphsDto.setContent(paragraph.getContent());
				paragraphList.add(paragraphsDto);
			});
		}
		return paragraphList;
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
			page.setWords(getWords(documentPage.getWords()));
			page.setLines(getLines(documentPage.getLines()));
			pageList.add(page);
		}
		return pageList;

	}

	private List<Word> getWords(List<DocumentWord> words) {

		List<Word> wordList = new ArrayList<>();
		words.forEach(word -> {
			Word wordDto = new Word();
			wordDto.setContent(word.getContent());
			wordDto.setConfidence(word.getConfidence());
			wordDto.setPolygon(word.getPolygon());
			wordDto.setSpan(getSpan(word.getSpan()));
			wordList.add(wordDto);
		});
		return wordList;
	}

	private Span getSpan(DocumentSpan span) {
		Span spanDto = new Span();
		spanDto.setLength(spanDto.getLength());
		spanDto.setOffset(span.getOffset());
		return spanDto;

	}

	private List<Line> getLines(List<DocumentLine> lines) {
		List<Line> lineList = new ArrayList<>();
		lines.forEach(line -> {
			Line lineDto = new Line();
			lineDto.setContent(line.getContent());
			lineDto.setPolygon(line.getPolygon());
			lineList.add(lineDto);
		});
		return lineList;

	}

	private void updateLicenseConfig(LicenseConfig licenseConfig, SOCRRequestData socrRequestData) {
		long totalPagesUsed = socrRequestData.getTotalPageNo();
		long remainingPages = licenseConfig.getRemainingPages() - totalPagesUsed;
		long pagesConsumed = licenseConfig.getPagesConsumed() + totalPagesUsed;
		licenseConfig.setPagesConsumed(pagesConsumed);
		licenseConfig.setRemainingPages(remainingPages);
		boolean isExhausted = remainingPages <= 0;
		licenseConfig.setLicensePageExhausted(isExhausted);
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

}

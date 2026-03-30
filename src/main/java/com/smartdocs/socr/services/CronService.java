package com.smartdocs.socr.services;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.time.ZonedDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import com.smartdocs.model.InvoiceBuffer;
import com.smartdocs.repository.InvoiceBufferRepository;
import com.smartdocs.service.SendEmailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.smartdocs.constant.SOCRConstants;
import com.smartdocs.rest.service.ExceptionLogService;
import com.smartdocs.socr.model.OCRReqExecutionLog;
import com.smartdocs.socr.model.OCRRequestJobDetails;
import com.smartdocs.socr.model.OcrProject;
import com.smartdocs.socr.model.SOCRRequestData;
import com.smartdocs.socr.repository.OCRReqExecutionLogRepository;
import com.smartdocs.socr.repository.OCRRequestJobDetailsRepository;
import com.smartdocs.socr.repository.OcrProjectRepository;
import com.smartdocs.socr.repository.SocrRequestDataRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
@RequiredArgsConstructor
public class CronService {

	private final OCRRequestJobDetailsRepository ocrRequestJobDetailsRepository;
	private final SocrRequestDataRepository socrRequestDataRepository;
	private final OCRReqExecutionLogRepository ocrReqExecutionLogRepository;
	private final OcrProjectRepository ocrProjectRepository;

	private final ExceptionLogService exceptionLogService;

	@Value("${socrTempFilePath}")
	private String socrTempFilePath;

	@Value("${cron.expression.ocr.request.new}")
	private boolean newEnabled;

	@Value("${cron.expression.ocr.request.recognizing}")
	private boolean recognizingEnabled;

	@Autowired
	private SOCRService socrService;

    @Autowired
    private InvoiceBufferRepository invoiceBufferRepository;

	@Autowired
	private SendEmailService sendEmailService;

	@Scheduled(fixedDelay = 30000)
	public void convertPdfToPngNewDoc() {
		if (newEnabled) {
			log.info(".............Inside convert pdf to image new document job........");
			convertPdfToPngNewDoc(false);

		}
	}

	public void convertPdfToPngNewDoc(boolean runManually) {
		Optional<OCRRequestJobDetails> ocrReqJobDetails = ocrRequestJobDetailsRepository
				.findById(SOCRConstants.Job_1_MOVE_TO_PAGE_SEPERATION);

		if (ocrReqJobDetails.isPresent() && (runManually || ocrReqJobDetails.get().isEnable())) {
			ocrReqJobDetails.get().setLastExecution(ZonedDateTime.now());
			ocrRequestJobDetailsRepository.save(ocrReqJobDetails.get());
			List<SOCRRequestData> socrRequestDataList = socrRequestDataRepository
					.findByStage(SOCRConstants.OCR_STAGE_NEW);
			for (SOCRRequestData ocrRequestData : socrRequestDataList) {
				proceedNewRequest(ocrRequestData);
			}
		}
	}

	public void proceedNewRequest(SOCRRequestData socrRequestData) {
		OCRReqExecutionLog ocrReqJobExecutionDetails = new OCRReqExecutionLog(socrRequestData.getRequestId(),
				socrRequestData.getProjectId(), SOCRConstants.OCR_STAGE_PAGE_SEPERATION,
				SOCRConstants.Job_1_MOVE_TO_PAGE_SEPERATION, ZonedDateTime.now(), ZonedDateTime.now());
		ocrReqJobExecutionDetails.setStatus("SUCCESS");
		try {
			socrService.pageSeperationAndImageProcessing(socrRequestData);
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
			ocrReqJobExecutionDetails.setStatus("FAILED");
		}
		ocrReqExecutionLogRepository.save(ocrReqJobExecutionDetails);
	}

	@Scheduled(fixedDelay = 30000)
	public void executeMDI() {
		if (recognizingEnabled) {
			log.info(".............Inside execute MDI job........");
			executeMDI(false);
		}
	}

	@Scheduled(fixedDelay = 30000)
	public void executeDataDerivation() {
		if (recognizingEnabled) {
			log.info(".............Inside execute data derivation job........");
			executeDataDerivation(false);
		}
	}

	public void executeDataDerivation(boolean runManually) {
		List<SOCRRequestData> socrRequestDataList = socrRequestDataRepository
				.findByStageAndState(SOCRConstants.OCR_STAGE_RULE_ENGINE, SOCRConstants.OCR_STATE_EX_COMPLETED);
		Optional<OCRRequestJobDetails> ocrReqJobDetails = ocrRequestJobDetailsRepository
				.findById(SOCRConstants.Job_4_MOVE_TO_DATA_DERIVE);
		if (ocrReqJobDetails.isPresent() && (runManually || ocrReqJobDetails.get().isEnable())) {
			for (SOCRRequestData socrRequestData : socrRequestDataList) {
				try {
					Optional<OcrProject> ocrProject = ocrProjectRepository.findById(socrRequestData.getProjectId());
					if (ocrProject.isPresent()) {
						socrService.executeDataDerivation(socrRequestData);
					} else {
						socrRequestData.setErrorStage(socrRequestData.getStage());
					}
				} catch (Exception e) {
					e.printStackTrace();
					StringWriter sw = new StringWriter();
					PrintWriter pw = new PrintWriter(sw);
					e.printStackTrace(pw);
					String errorLog = sw.toString();
					exceptionLogService.addLog(e.getMessage(), "CRON", null,
							SOCRConstants.Job_4_MOVE_TO_DATA_DERIVE + "EXCEPT", errorLog);
					socrRequestData.setErrorStage(socrRequestData.getStage());
					socrRequestData.setStage(SOCRConstants.OCR_STAGE_EXCEPTION);
					socrRequestDataRepository.save(socrRequestData);
				}
			}
			ocrReqJobDetails.get().setLastExecution(ZonedDateTime.now());
			ocrRequestJobDetailsRepository.save(ocrReqJobDetails.get());
		}
	}

	public void executeMDI(boolean runManually) {
		List<SOCRRequestData> socrRequestDataList = socrRequestDataRepository
				.findByStageAndState(SOCRConstants.OCR_STAGE_PAGE_SEPERATION, SOCRConstants.OCR_STATE_EX_COMPLETED);
		Optional<OCRRequestJobDetails> ocrReqJobDetails = ocrRequestJobDetailsRepository
				.findById(SOCRConstants.Job_2_MOVE_TO_RECOGNIZING);
		if (ocrReqJobDetails.isPresent() && (runManually || ocrReqJobDetails.get().isEnable())) {
			for (SOCRRequestData socrRequestData : socrRequestDataList) {
				try {
					Optional<OcrProject> ocrProject = ocrProjectRepository.findById(socrRequestData.getProjectId());
					if (ocrProject.isPresent()) {

						socrService.reconizingProcessing(socrRequestData, ocrProject.get());
					} else {
						socrRequestData.setErrorStage(socrRequestData.getStage());
					}
				} catch (Exception e) {
					e.printStackTrace();
					StringWriter sw = new StringWriter();
					PrintWriter pw = new PrintWriter(sw);
					e.printStackTrace(pw);
					String errorLog = sw.toString();
					exceptionLogService.addLog(e.getMessage(), "CRON", null,
							SOCRConstants.Job_2_MOVE_TO_RECOGNIZING + "EXCEPT", errorLog);
					socrRequestData.setErrorStage(socrRequestData.getStage());
					socrRequestData.setStage(SOCRConstants.OCR_STAGE_EXCEPTION);
					socrRequestDataRepository.save(socrRequestData);
				}
			}
			ocrReqJobDetails.get().setLastExecution(ZonedDateTime.now());
			ocrRequestJobDetailsRepository.save(ocrReqJobDetails.get());
		}
	}

	@Scheduled(fixedDelay = 30000)
	public void executeRuleEngine() {
		if (recognizingEnabled) {
			executeRuleEngine(false);
		}
	}

	public void executeRuleEngine(boolean runManually) {
		log.info(".............Inside execute MDI job........");
		List<SOCRRequestData> socrRequestDataList = socrRequestDataRepository
				.findByStageAndState(SOCRConstants.OCR_STAGE_DATA_RECONIZATION, SOCRConstants.OCR_STATE_EX_COMPLETED);
		Optional<OCRRequestJobDetails> ocrReqJobDetails = ocrRequestJobDetailsRepository
				.findById(SOCRConstants.Job_3_MOVE_TO_RULE_ENGINE);
		if (ocrReqJobDetails.isPresent() && (runManually || ocrReqJobDetails.get().isEnable())) {
			for (SOCRRequestData socrRequestData : socrRequestDataList) {
				try {
					socrService.executeRules(socrRequestData);
				} catch (Exception e) {
					e.printStackTrace();
					StringWriter sw = new StringWriter();
					PrintWriter pw = new PrintWriter(sw);
					e.printStackTrace(pw);
					String errorLog = sw.toString();
					exceptionLogService.addLog(e.getMessage(), "CRON", null,
							SOCRConstants.Job_3_MOVE_TO_RULE_ENGINE + "EXCEPT", errorLog);
					socrRequestData.setErrorStage(socrRequestData.getStage());
					socrRequestData.setStage(SOCRConstants.OCR_STAGE_EXCEPTION);
					socrRequestDataRepository.save(socrRequestData);
				}
			}
			ocrReqJobDetails.get().setLastExecution(ZonedDateTime.now());
			ocrRequestJobDetailsRepository.save(ocrReqJobDetails.get());
		}

	}

	@Scheduled(fixedDelay = 600000)
	public void sendEmailForStuckInvoices() {
		try {
			ZonedDateTime cutoffTime = ZonedDateTime.now().minusMinutes(30);
			List<InvoiceBuffer> invoiceBuffer = invoiceBufferRepository.findUnnotifiedOcrBefore(Arrays.asList("INIT", "OCR"), cutoffTime);
			if(!invoiceBuffer.isEmpty()) {
				sendEmailService.notifyToSupportTeamIfAnyInvoiceGotStuck(invoiceBuffer);
			}
		}catch(Exception ex) {
			log.error("Exception in sendNotifyToSupportTeamIfAnyInvoiceGotStuck: ", ex);
		}
	}
}

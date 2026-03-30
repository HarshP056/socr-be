package com.smartdocs.rest.service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.smartdocs.constant.SOCRConstants;
import com.smartdocs.dao.ChannelDao;
import com.smartdocs.dao.CommonDao;
import com.smartdocs.dao.InvoiceBufferDao;
import com.smartdocs.dto.ChannelEmailCountDto;
import com.smartdocs.dto.DashboardDto;
import com.smartdocs.dto.InvoiceCount;
import com.smartdocs.dto.StlNavigationDTO;
import com.smartdocs.dto.StlNavigationL2DTO;
import com.smartdocs.dto.model.InvoiceBufferDto;
import com.smartdocs.dto.response.JsonResponse;
import com.smartdocs.log.model.OCRStatusLog;
import com.smartdocs.model.Channels;
import com.smartdocs.model.InvoiceBuffer;
import com.smartdocs.model.LicenseConfig;
import com.smartdocs.repository.InvoiceBufferRepository;
import com.smartdocs.repository.LicenseConfigRepository;
import com.smartdocs.repository.OCRStatusLogRepository;
import com.smartdocs.security.service.UserPrincipal;
import com.smartdocs.service.util.GeneralUtil;
import com.smartdocs.socr.dao.SocrRequestDataDao;


@Service
public class InvoiceBufferService {

	@Autowired
	private InvoiceBufferRepository invoiceBufferRepository;
	
	@Autowired
	private InvoiceBufferDao invoiceBufferDao;
	
	@Autowired
	private OCRStatusLogRepository ocrStatusLogRepository;
	
	@Autowired
	private ChannelDao channelDao;
	
	@Autowired
	private LicenseConfigRepository licenseConfigRepository;
	
	@Autowired
	private SocrRequestDataDao socrRequestDataDao;
	
	@Autowired
	private ExceptionLogService exceptionLogService;
	
	@Autowired
	private CommonDao commonDao;

	public JsonResponse saveInvoiceBuffer(InvoiceBufferDto invoiceBufferDto) {
		InvoiceBuffer invoiceBuffer = new InvoiceBuffer();
		BeanUtils.copyProperties(invoiceBufferDto, invoiceBuffer);
		invoiceBuffer.setErpSync(false);
		invoiceBufferRepository.save(invoiceBuffer);
		return new JsonResponse(JsonResponse.RESULT_SUCCESS, "Successfully Saved ", JsonResponse.STATUS_200);
	}

	public Optional<InvoiceBuffer> findById(String id) {
		return invoiceBufferRepository.findById(id);
	}
	//@Transactional
	public InvoiceBuffer save(InvoiceBuffer invoiceBuffer) {
		return invoiceBufferRepository.save(invoiceBuffer);
	}
	public List<InvoiceBuffer> findAllInvoiceBuffers() {
		return invoiceBufferRepository.findAll();
	}

	public Page<InvoiceBuffer> getAll(String from, String to, String subject, String batchId, String docId,
			String status, String fromDate, String toDate, String orderBy, int page, int size, String clientTz,
			String channel, Boolean isScanned, String tagName,Boolean training) {
		Map<String, Object> queryParam = new HashMap<>();
		if (!StringUtils.isBlank(from)) {
			queryParam.put("fromEmail", from);
		}
		
		if (!StringUtils.isBlank(subject)) {
			queryParam.put("subject", subject);
		}
		if (!StringUtils.isBlank(batchId)) {
			queryParam.put("abbyBatchId", batchId);
		}
		if (!StringUtils.isBlank(docId)) {
			Long requestId = Long.parseLong(docId);
			queryParam.put("requestId", requestId);
		}
		if (!StringUtils.isBlank(channel)) {
			queryParam.put("channel", channel);
		}
		if (!StringUtils.isBlank(tagName)) {
			queryParam.put("tagName", tagName);
		}
		Pageable pageable = GeneralUtil.getSortPageRequest(orderBy, page, size);
		return invoiceBufferDao.findAllInvoiceBuffer(queryParam, GeneralUtil.getFromDate(fromDate, clientTz),
				GeneralUtil.getToDate(toDate, clientTz), pageable, status, isScanned,to,training);
	}

	public JsonResponse removeInvoiceBuffer(String id) {
		try {
			invoiceBufferRepository.deleteById(id);
			return new JsonResponse(JsonResponse.RESULT_SUCCESS, JsonResponse.STATUS_200);
		} catch (Exception e) {
			exceptionLogService.addLog("InvoiceBufferService", e, "removeInvoiceBuffer");
			return new JsonResponse(JsonResponse.RESULT_FAILED, JsonResponse.STATUS_400);
		}
	}

	public JsonResponse statusUpdate(String id, String status) {
		Optional<InvoiceBuffer> invoiceBuffer = invoiceBufferRepository.findById(id);
		if (invoiceBuffer.isPresent()) {
			InvoiceBuffer invoice = invoiceBuffer.get();
			if (status.equals(InvoiceBuffer.STATUS_JUNK)) {
				invoiceBuffer.get().setStatus(status);
				ocrStatusLogRepository.save(new OCRStatusLog("Invoice in " + invoice.getStatus() + " moved to JUNK", invoice.getInvoiceDocId(), invoice.getFromEmail(), invoice.getChannelEmail(), invoice.getSubject()));
			}
			if (status.equals(InvoiceBuffer.STATUS_INIT)) {
				invoiceBuffer.get().setStatus(status);
				ocrStatusLogRepository.save(new OCRStatusLog("Invoice in " + invoice.getStatus() + " moved to INIT", invoice.getInvoiceDocId(), invoice.getFromEmail(), invoice.getChannelEmail(), invoice.getSubject()));
			}
			invoiceBufferRepository.save(invoiceBuffer.get());
			return new JsonResponse(JsonResponse.RESULT_SUCCESS, "Invoice moved to " + status, JsonResponse.STATUS_200);
		}
		return new JsonResponse(JsonResponse.RESULT_FAILED, "Invoice does not exist", JsonResponse.STATUS_400);
	}

	public JsonResponse updateErpSyncFlag(String id, boolean sync) {
		Optional<InvoiceBuffer> invoiceBuffer = invoiceBufferRepository.findById(id);
		if (invoiceBuffer.isPresent()) {
			invoiceBuffer.get().setErpSync(!sync);
			invoiceBufferRepository.save(invoiceBuffer.get());
			return new JsonResponse(JsonResponse.RESULT_SUCCESS, "Erp Sync Flag updated", JsonResponse.STATUS_200);
		}
		return new JsonResponse(JsonResponse.RESULT_FAILED, "Document not found", JsonResponse.STATUS_404);
	}

	public JsonResponse invoiceBufferStatusUpdateBulk(List<String> ids, String status) {
		for(String id : ids) {
			Optional<InvoiceBuffer> invoiceBuffer = invoiceBufferRepository.findById(id);
			if (invoiceBuffer.isPresent()) {
				InvoiceBuffer invoice = invoiceBuffer.get();
				if (status.equals(InvoiceBuffer.STATUS_JUNK)) {
					invoiceBuffer.get().setStatus(status);
					ocrStatusLogRepository.save(new OCRStatusLog("Invoice in " + invoice.getStatus() + " moved to JUNK", invoice.getInvoiceDocId(), invoice.getFromEmail(), invoice.getChannelEmail(), invoice.getSubject()));
				}
				if (status.equals(InvoiceBuffer.STATUS_INIT)) {
					invoiceBuffer.get().setStatus(status);
					ocrStatusLogRepository.save(new OCRStatusLog("Invoice in " + invoice.getStatus() + " moved to INIT", invoice.getInvoiceDocId(), invoice.getFromEmail(), invoice.getChannelEmail(), invoice.getSubject()));
				}
				invoiceBufferRepository.save(invoiceBuffer.get());
				
			}
		}
		return new JsonResponse(JsonResponse.RESULT_SUCCESS, "Invoice moved to " + status, JsonResponse.STATUS_200);
	}

	public long findAllCountSTL(List<String> status, String channel, Boolean isScanned, String tagName,Boolean training) {
		return invoiceBufferDao.findAllCount(status, channel, isScanned, tagName,training);
	}

	public InvoiceBuffer findByJobId(String txId) {
		return invoiceBufferRepository.findByJobId(txId);
	}

	public void addLevel2Details(StlNavigationDTO nav, String channel, Boolean isScanned, String tagName) {
		List<Channels> channelsList = channelDao.findAllByChannelAndTagNameAndIsScanned(channel, tagName);
		if (channelsList != null && !channelsList.isEmpty()) {
			for (Channels channels : channelsList) {
				if(!channels.getUsernameId().equals("Invoice Training")) {
					StlNavigationL2DTO l2 = new StlNavigationL2DTO();
					l2.setTitle(channels.getUsernameId());
					l2.setNewCount(invoiceBufferRepository.countByChannelEmailAndStatusInAndIsScannedAndTagName(channels.getUsernameId(),
							new ArrayList<>(Arrays.asList(InvoiceBuffer.STATUS_NEW)), isScanned, tagName));
					l2.setInitCount(invoiceBufferRepository.countByChannelEmailAndStatusInAndIsScannedAndTagName(channels.getUsernameId(),
							new ArrayList<>(Arrays.asList(InvoiceBuffer.STATUS_INIT)), isScanned, tagName));
					l2.setOcrCount(invoiceBufferRepository.countByChannelEmailAndStatusInAndIsScannedAndTagName(channels.getUsernameId(),
							new ArrayList<>(Arrays.asList(InvoiceBuffer.STATUS_OCR)), isScanned, tagName));
					l2.setOcrCompletedCount(invoiceBufferRepository.countByChannelEmailAndStatusInAndIsScannedAndTagName(channels.getUsernameId(),
							new ArrayList<>(Arrays.asList(InvoiceBuffer.STATUS_OCR_COMPLETED)),isScanned, tagName));
					l2.setJunkCount(invoiceBufferRepository.countByChannelEmailAndStatusInAndIsScannedAndTagName(channels.getUsernameId(),
							new ArrayList<>(Arrays.asList(InvoiceBuffer.STATUS_JUNK)), isScanned,tagName));
					l2.setProcessedCount(invoiceBufferRepository.countByChannelEmailAndStatusInAndIsScannedAndTagName(channels.getUsernameId(),
							new ArrayList<>(Arrays.asList(InvoiceBuffer.STATUS_PROCESSED)), isScanned, tagName));
					nav.getLevel2().add(l2);
				}
			}

		}
	}
	
	public DashboardDto dashBoardCount(String channel,String ocrProject) {
		DashboardDto dto=new DashboardDto();
		dto.setTotalInvoiceCount(commonDao.findInvoiceCount(channel,ocrProject));
		Optional<LicenseConfig> licenseConfig = licenseConfigRepository.findById("LICENSE");
		if(licenseConfig.isPresent()) {
			dto.setTotalConsumedPagesCount(commonDao.findInvoiceCountPages(channel,ocrProject));
			dto.setTotalRemainingPagesCount(licenseConfig.get().getRemainingPages());
			dto.setTotalLicensePagesCount(licenseConfig.get().getTotalPages());
		}
		dto.setNewCount(commonDao.findInvoiceStagesCount(channel,ocrProject, SOCRConstants.OCR_STAGE_NEW));
		dto.setPageSeparationCount(commonDao.findInvoiceStagesCount(channel,ocrProject, SOCRConstants.OCR_STAGE_PAGE_SEPERATION));
		dto.setDataRecognizationCount(commonDao.findInvoiceStagesCount(channel,ocrProject, SOCRConstants.OCR_STAGE_DATA_RECONIZATION));
		dto.setRuleEngineCount(commonDao.findInvoiceStagesCount(channel,ocrProject, SOCRConstants.OCR_STAGE_RULE_ENGINE));
		dto.setDataDerivationCount(commonDao.findInvoiceStagesCount(channel,ocrProject, SOCRConstants.OCR_STAGE_DATA_DERIVE));
		dto.setVerificationCount(commonDao.findInvoiceStagesCount(channel,ocrProject, SOCRConstants.OCR_STAGE_MANUAL_VERIFICATION));
		dto.setProcessedCount(commonDao.findInvoiceStagesCount(channel,ocrProject, SOCRConstants.OCR_STAGE_PROCESSED));
		dto.setExceptionCount(commonDao.findInvoiceStagesCount(channel,ocrProject, SOCRConstants.OCR_STAGE_EXCEPTION));
		return dto;
		
	}
	
	public ChannelEmailCountDto count(String emailChannel,String ocrProfileId) {
		return invoiceBufferDao.getChannelEmailCount(emailChannel,ocrProfileId);
	}
	
	public Map<String, InvoiceCount> getInvoiceCount(UserPrincipal loggedInUser,String dateRange,String dateFrom,String dateTo,String clientTz) {
		Map<String, InvoiceCount> countInvoicesByDateRange = socrRequestDataDao.countInvoicesByRange(loggedInUser.getEmail(),dateRange,GeneralUtil.getFromDate(dateFrom, clientTz), GeneralUtil.getToDate(dateTo, clientTz));
	     return countInvoicesByDateRange;
	}
	
	
	
	
}

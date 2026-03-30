package com.smartdocs.socr.services;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.smartdocs.dto.response.JsonResponse;
import com.smartdocs.service.util.GeneralUtil;
import com.smartdocs.socr.dao.OCRReqExecutionLogDao;
import com.smartdocs.socr.dto.OCRRequestJobDetailsDto;
import com.smartdocs.socr.model.OCRReqExecutionLog;
import com.smartdocs.socr.model.OCRRequestJobDetails;
import com.smartdocs.socr.repository.OCRRequestJobDetailsRepository;

@Service
public class OCRReqJobDetailsService {

	@Autowired
	private OCRRequestJobDetailsRepository ocrRequestJobDetailsRepository;
	
	@Autowired
	private OCRReqExecutionLogDao ocReqExecutionLogDao;
		
	public Page<OCRRequestJobDetails> getPage(String orderBy, int page, int size){
		Pageable pageable = GeneralUtil.getSortPageRequest(orderBy, page, size);
		return ocrRequestJobDetailsRepository.findAll(pageable);
	}
	
	public Page<OCRReqExecutionLog> getJobExecutionLogs(String orderBy, int page, int size, String requestId, String txId, String projectId,String jobId) {
		Map<String, Object> queryParam = new HashMap<>();
		if (!StringUtils.isBlank(requestId)) {
			queryParam.put("requestId", requestId);
		}
		if (!StringUtils.isBlank(txId)) {
			queryParam.put("txId", txId);
		}
		if (!StringUtils.isBlank(projectId)) {
			queryParam.put("projectId", projectId);
		}
		if (!StringUtils.isBlank(jobId)) {
			queryParam.put("jobId", jobId);
		}
		Pageable pageable = GeneralUtil.getSortPageRequest(orderBy, page, size);
		return ocReqExecutionLogDao.findAll(queryParam, pageable);
	}
	
	public JsonResponse runJob(String id) {

//		Optional<OCRRequestJobDetails> ocrRequestJobDetails = ocrRequestJobDetailsRepository.findById(id);
//		if (ocrRequestJobDetails.isPresent()) {
//			if(SOCRConstants.Job_1_MOVE_TO_PAGE_SEPERATION.equals(ocrRequestJobDetails.get().getId())){
//				cronService.convertPdfToPngNewDoc(true);
//			}
//			else if(SOCRConstants.Job_2_MOVE_TO_RECOGNIZING.equals(ocrRequestJobDetails.get().getId())){
//				cronService.executeMDI(true);
//			}
//			else if(SOCRConstants.Job_3_MOVE_TO_RULE_ENGINE.equals(ocrRequestJobDetails.get().getId())){
//				cronService.executeRuleEngine(true);
//			} else if (SOCRConstants.Job_4_MOVE_TO_DATA_DERIVE.equals(ocrRequestJobDetails.get().getId())) {
//				cronService.executeDataDerivation(true);
//			}
//			else {
//				return new JsonResponse(JsonResponse.RESULT_FAILED, "Invalid OCRRequestJobDetails id.",JsonResponse.STATUS_404);
//			}
//		}
//		else{
//			return new JsonResponse(JsonResponse.RESULT_FAILED, "Invalid OCRRequestJobDetails id.",JsonResponse.STATUS_404);
//		}
		return new JsonResponse(JsonResponse.RESULT_SUCCESS, "Job Successfully triggered.",JsonResponse.STATUS_200);
	}
		

	public JsonResponse updateOCRRequestJobDetails(String id, OCRRequestJobDetailsDto ocrRequestJobDetailsDto) {
		Optional<OCRRequestJobDetails> ocrRequestJobDetails = ocrRequestJobDetailsRepository.findById(id);
		if (ocrRequestJobDetails.isPresent()) {
			ocrRequestJobDetails.get().setDescription(ocrRequestJobDetailsDto.getDescription());
			ocrRequestJobDetails.get().setPettern(ocrRequestJobDetailsDto.getPettern());
			ocrRequestJobDetails.get().setEnable(ocrRequestJobDetailsDto.isEnable());
			ocrRequestJobDetailsRepository.save(ocrRequestJobDetails.get());
			return new JsonResponse(JsonResponse.RESULT_SUCCESS, "OCRRequestJobDetails updated successfully.",
					JsonResponse.STATUS_200);
		}
		return new JsonResponse(JsonResponse.RESULT_FAILED, "Invalid OCRRequestJobDetails id.",
				JsonResponse.STATUS_404);
	}	
}

package com.smartdocs.rest.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.smartdocs.dao.CommonDao;
import com.smartdocs.dto.model.WorkflowConfigDto;
import com.smartdocs.dto.response.JsonResponse;
import com.smartdocs.model.WorkflowConfig;
import com.smartdocs.repository.WorkFlowConfigRepository;
import com.smartdocs.service.util.GeneralUtil;

@Service
public class WorkflowConfigService {
		
	@Autowired
	private WorkFlowConfigRepository workFlowConfigRepository;
	
	@Autowired
	private CommonDao commonDao;
	
	public JsonResponse createWFConfig(WorkflowConfigDto dto) {
		if (dto != null) {
			WorkflowConfig workflowConfig = new WorkflowConfig(dto);
			workFlowConfigRepository.save(workflowConfig);
			return new JsonResponse(JsonResponse.RESULT_SUCCESS, "Workflow Config created successfully",
					JsonResponse.STATUS_200);
		}
		return new JsonResponse(JsonResponse.RESULT_FAILED, "The provided data is null.", JsonResponse.STATUS_404);
	}

	public JsonResponse updateWFConfig(String id, WorkflowConfigDto dto) {
		if (dto != null) {
			WorkflowConfig workflowConfig = new WorkflowConfig(dto);
			workflowConfig.setId(id);
			workFlowConfigRepository.save(workflowConfig);
			return new JsonResponse(JsonResponse.RESULT_SUCCESS, "Workflow Config updated successfully",
					JsonResponse.STATUS_200);
		}
		return new JsonResponse(JsonResponse.RESULT_FAILED, "The provided data is null.", JsonResponse.STATUS_404);
	}

	public JsonResponse getWFConfigById(String id) {
		Optional<WorkflowConfig> wfOpt = workFlowConfigRepository.findById(id);
		if (wfOpt.isPresent()) {
			return new JsonResponse(wfOpt.get(), JsonResponse.RESULT_SUCCESS, "Workflow Config found.",
					JsonResponse.STATUS_200);
		}
		return new JsonResponse(JsonResponse.RESULT_SUCCESS, "Workflow Config not found.",
				JsonResponse.STATUS_404);
	}
	
	public List<WorkflowConfig> getAllWF() {
		return workFlowConfigRepository.findAll();
	}
	
	public Page<WorkflowConfig> getWFPages(String classifierId, String name, String orderBy, int pageIndex, int size) {
		Map<String, Object> queryParam = new HashMap<>();
		if (!StringUtils.isBlank(name)) {
			queryParam.put("name", name);
		}
		Pageable pageable = GeneralUtil.getSortPageRequest(orderBy, pageIndex, size);
		return commonDao.findAllWFs(classifierId, queryParam, pageable);
	}

	public JsonResponse deleteWFConfig(String id) {
		workFlowConfigRepository.deleteById(id);
		return new JsonResponse(JsonResponse.RESULT_SUCCESS, "Workflow Config deleted successfully",
				JsonResponse.STATUS_200);
	}

}

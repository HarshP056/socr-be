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
import com.smartdocs.dto.WorkflowConditionsDto;
import com.smartdocs.dto.response.JsonResponse;
import com.smartdocs.model.WorkflowConditions;
import com.smartdocs.repository.WfConditionsRepository;
import com.smartdocs.service.util.GeneralUtil;

@Service
public class WfConditionsService {
		
	@Autowired
	private WfConditionsRepository wfConditionsRepository;
	
	@Autowired
	private CommonDao commonDao;
	
	public JsonResponse createWFConditions(WorkflowConditionsDto dto) {
		if (dto != null) {
			WorkflowConditions workflowConditions = new WorkflowConditions(dto);
			wfConditionsRepository.save(workflowConditions);
			return new JsonResponse(JsonResponse.RESULT_SUCCESS, "Workflow Conditions created successfully",
					JsonResponse.STATUS_200);
		}
		return new JsonResponse(JsonResponse.RESULT_FAILED, "The provided data is null.", JsonResponse.STATUS_404);
	}

	public JsonResponse updateWFConditions(String id, WorkflowConditionsDto dto) {
		if (dto != null) {
			WorkflowConditions workflowConditions = new WorkflowConditions(dto);
			workflowConditions.setId(id);
			wfConditionsRepository.save(workflowConditions);
			return new JsonResponse(JsonResponse.RESULT_SUCCESS, "Workflow Conditions updated successfully",
					JsonResponse.STATUS_200);
		}
		return new JsonResponse(JsonResponse.RESULT_FAILED, "The provided data is null.", JsonResponse.STATUS_404);
	}

	public JsonResponse getWFConditionsById(String id) {
		Optional<WorkflowConditions> wfOpt = wfConditionsRepository.findById(id);
		if (wfOpt.isPresent()) {
			return new JsonResponse(wfOpt.get(), JsonResponse.RESULT_SUCCESS, "Workflow Conditions found.",
					JsonResponse.STATUS_200);
		}
		return new JsonResponse(JsonResponse.RESULT_SUCCESS, "Workflow Conditions not found.",
				JsonResponse.STATUS_404);
	}
	
	public List<WorkflowConditions> getAllWFConditions() {
		return wfConditionsRepository.findAll();
	}
	
	public Page<WorkflowConditions> getWFConditionsPages(String name, String orderBy, int pageIndex, int size) {
		Map<String, Object> queryParam = new HashMap<>();
		if (!StringUtils.isBlank(name)) {
			queryParam.put("name", name);
		}
		Pageable pageable = GeneralUtil.getSortPageRequest(orderBy, pageIndex, size);
		return commonDao.findAllWFCondition(queryParam, pageable);
	}

	public JsonResponse deleteWFConditions(String id) {
		wfConditionsRepository.deleteById(id);
		return new JsonResponse(JsonResponse.RESULT_SUCCESS, "Workflow Conditions deleted successfully",
				JsonResponse.STATUS_200);
	}

}

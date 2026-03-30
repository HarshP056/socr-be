package com.smartdocs.rest.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.smartdocs.dto.model.AICriteriaDto;
import com.smartdocs.dto.response.JsonResponse;
import com.smartdocs.model.AICriteria;
import com.smartdocs.repository.AICriteriaRepository;

@Service
public class AICriteriaService {

	@Autowired
	private AICriteriaRepository aiCriteriaRepository;

	public JsonResponse getAICriteria(String id) {

		Optional<AICriteria> aiCriteria = aiCriteriaRepository.findById(id);
		if (aiCriteria.isPresent()) {
			return new JsonResponse(aiCriteria.get(), JsonResponse.RESULT_SUCCESS, JsonResponse.STATUS_200);
		}
		return new JsonResponse(JsonResponse.RESULT_FAILED, "AI Criteria not found.", JsonResponse.STATUS_404);

	}

	public JsonResponse saveOrUpdateAICriteria(AICriteriaDto aiCriteriaDto, String id) {
		Optional<AICriteria> aiCriteria = aiCriteriaRepository.findById(id);
		AICriteria aiCriteriaObj = new AICriteria(aiCriteriaDto);
		if (aiCriteria.isPresent()) {
			aiCriteriaObj.setId(id);
			aiCriteriaRepository.save(aiCriteriaObj);
			return new JsonResponse(aiCriteriaObj, JsonResponse.RESULT_SUCCESS, "AI Criteria updated successfully.",
					JsonResponse.STATUS_200);
		} else {
			aiCriteriaRepository.save(aiCriteriaObj);
			return new JsonResponse(aiCriteriaDto, JsonResponse.RESULT_SUCCESS, "AI Criteria created successfully.",
					JsonResponse.STATUS_200);
		}

	}

}

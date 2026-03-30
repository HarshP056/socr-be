package com.smartdocs.socr.services;

import java.util.HashMap;
import java.util.Map;

import org.apache.commons.lang3.StringUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.smartdocs.dto.response.JsonResponse;
import com.smartdocs.service.util.GeneralUtil;
import com.smartdocs.socr.dao.ConditionalMappingDao;
import com.smartdocs.socr.model.ConditionalMapping;
import com.smartdocs.socr.repository.ConditionalMappingRepository;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class ConditionalMappingService {

	private final ConditionalMappingRepository conditionalMappingRepository;
	private final ConditionalMappingDao conditionalMappingDao;
	
	
	public JsonResponse create(ConditionalMapping mapping) {

		conditionalMappingRepository.save(mapping);
		return new JsonResponse(mapping, JsonResponse.RESULT_SUCCESS, "Mapping created successfully.",
				JsonResponse.RESULT_SUCCESS);
	}

	public JsonResponse get(String id) {
		ConditionalMapping mapping = conditionalMappingRepository.findById(id).orElse(null);
		if (mapping == null) {
			return new JsonResponse(JsonResponse.RESULT_FAILED, "Mapping not found.", JsonResponse.STATUS_404);
		}
		return new JsonResponse(mapping, JsonResponse.RESULT_SUCCESS, "Mapping found.", JsonResponse.STATUS_200);
	}

	public JsonResponse remove(String id) {
		if (conditionalMappingRepository.existsById(id)) {
			conditionalMappingRepository.deleteById(id);
			return new JsonResponse(JsonResponse.RESULT_SUCCESS, "Mapping deleted successfully.",
					JsonResponse.STATUS_200);
		}
		return new JsonResponse(JsonResponse.RESULT_FAILED, "Mapping not found.", JsonResponse.STATUS_404);
	}

	public JsonResponse update(ConditionalMapping mapping, String id) {
		if (conditionalMappingRepository.existsById(id) && mapping != null) {
			mapping.setId(id);
			conditionalMappingRepository.save(mapping);
			return new JsonResponse(JsonResponse.RESULT_SUCCESS, JsonResponse.STATUS_200);
		}
		return new JsonResponse(JsonResponse.RESULT_FAILED, "Mapping Id not found.", JsonResponse.STATUS_400);
	}
	public Page<ConditionalMapping> getPage(String orderBy, int page, int size, String logicalSystem){
		Map<String, Object> queryParam = new HashMap<>();
		if (!StringUtils.isBlank(logicalSystem)) {
			queryParam.put("logicalSystem", logicalSystem);
		}
		Pageable pageable = GeneralUtil.getSortPageRequest(orderBy, page, size);
		return conditionalMappingDao.findAllConditionalMapping(queryParam, pageable);

	}
}

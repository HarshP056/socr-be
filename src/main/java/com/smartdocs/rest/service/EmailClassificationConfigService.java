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
import com.smartdocs.dto.model.EmailClassificationsDto;
import com.smartdocs.dto.response.JsonResponse;
import com.smartdocs.model.EmailClassifications;
import com.smartdocs.repository.EmailClassificationConfigRepository;
import com.smartdocs.service.util.GeneralUtil;

@Service
public class EmailClassificationConfigService {
		
	@Autowired
	private EmailClassificationConfigRepository emailClassificationConfigRepository;
	
	@Autowired
	private CommonDao commonDao;
	
	public JsonResponse createEmailClassificationConfig(EmailClassificationsDto dto) {
		if (dto != null) {
			EmailClassifications emailClassifications = new EmailClassifications(dto);
			emailClassificationConfigRepository.save(emailClassifications);
			return new JsonResponse(JsonResponse.RESULT_SUCCESS, "Email Classification Config created successfully",
					JsonResponse.STATUS_200);
		}
		return new JsonResponse(JsonResponse.RESULT_FAILED, "The provided data is null.", JsonResponse.STATUS_404);
	}

	public JsonResponse updateEmailClassificationConfig(String id, EmailClassificationsDto dto) {
		if (dto != null) {
			EmailClassifications emailClassifications = new EmailClassifications(dto);
			emailClassifications.setId(id);
			emailClassificationConfigRepository.save(emailClassifications);
			return new JsonResponse(JsonResponse.RESULT_SUCCESS, "Email Classification Config updated successfully",
					JsonResponse.STATUS_200);
		}
		return new JsonResponse(JsonResponse.RESULT_FAILED, "The provided data is null.", JsonResponse.STATUS_404);
	}

	public JsonResponse getEmailClassificationConfigById(String id) {
		Optional<EmailClassifications> emailOptional = emailClassificationConfigRepository.findById(id);
		if (emailOptional.isPresent()) {
			return new JsonResponse(emailOptional.get(), JsonResponse.RESULT_SUCCESS, "Email Classification Config found.",
					JsonResponse.STATUS_200);
		}
		return new JsonResponse(JsonResponse.RESULT_SUCCESS, "Email Classification Config not found.",
				JsonResponse.STATUS_404);
	}
	
	public List<EmailClassifications> getAllEmailClassfications() {
		return emailClassificationConfigRepository.findAll();
	}
	
	public Page<EmailClassifications> getEmailClassificationPages(String query, String orderBy, int pageIndex, int size) {
		Map<String, Object> queryParam = new HashMap<>();
		if (!StringUtils.isBlank(query)) {
			queryParam.put("query", query);
		}
		Pageable pageable = GeneralUtil.getSortPageRequest(orderBy, pageIndex, size);
		return commonDao.findAllEmailClassifications(queryParam, pageable);
	}

	public JsonResponse deleteEmailClassificationConfig(String id) {
		emailClassificationConfigRepository.deleteById(id);
		return new JsonResponse(JsonResponse.RESULT_SUCCESS, "Email Classification Config deleted successfully",
				JsonResponse.STATUS_200);
	}

}

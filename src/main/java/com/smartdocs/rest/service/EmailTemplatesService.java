package com.smartdocs.rest.service;

import java.io.ByteArrayInputStream;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.smartdocs.dao.EmailTemplatesDao;
import com.smartdocs.dto.model.EmailTemplatesDto;
import com.smartdocs.dto.response.JsonResponse;
import com.smartdocs.model.EmailTemplates;
import com.smartdocs.repository.EmailTemplatesRepository;
import com.smartdocs.service.util.ExcelGeneratorService;
import com.smartdocs.service.util.GeneralUtil;

@Service
public class EmailTemplatesService {

	@Autowired
	private EmailTemplatesRepository emailTemplatesRepository;
	
	@Autowired
	private EmailTemplatesDao emailTemplatesDao;
	
	@Autowired
	private ExcelGeneratorService excelGeneratorService;

	/**
	 * Creates a new {@link EmailTemplates} with the provided information.
	 * 
	 *
	 * @param dto as EmailTemplatesDto carries {@link EmailTemplates} data to be
	 *            processed for creation
	 * @return {@link JsonResponse}
	 * 
	 * @implNote This method always returns immediately, whether or not the create
	 *           EmailTemplates
	 */
	public JsonResponse createEmailTemplates(EmailTemplatesDto emailTemplatesDto) {
		if (emailTemplatesDto != null) {
			EmailTemplates emailTemplates = new EmailTemplates(emailTemplatesDto);
			emailTemplatesRepository.save(emailTemplates);
			return new JsonResponse(JsonResponse.RESULT_SUCCESS, "EmailTemplate created successfully",
					JsonResponse.STATUS_201);
		}
		return new JsonResponse(JsonResponse.RESULT_FAILED, "The provided data is null", JsonResponse.STATUS_400);

	}

	/**
	 * retrieves {@link EmailTemplates} entities in a {@link Page} format
	 * 
	 * @param name Uses the name input parameter for searching based name
	 * @return {@link Page}
	 */
	public Page<EmailTemplates> getAll(String type, int pageIndex, int pageSize,
			String orderBy) {
		Pageable pageable = GeneralUtil.getSortPageRequest(orderBy, pageIndex, pageSize);
		return emailTemplatesDao.findAllEmailTempaltes(type, pageable);
	}

	/**
	 * This method retrieves an {@link EmailTemplates} and encapsulates it within a
	 * {@link JsonResponse} object data variable
	 * 
	 * @return {@link JsonResponse}
	 */
	public JsonResponse getById(String id) {
		Optional<EmailTemplates> existEmailTemplate = emailTemplatesRepository.findById(id);
		if (existEmailTemplate.isPresent()) {
			return new JsonResponse(existEmailTemplate.get(), JsonResponse.RESULT_SUCCESS, "Activity Found.",
					JsonResponse.STATUS_200);
		}
		return new JsonResponse(JsonResponse.RESULT_FAILED,
				String.format("The requested resource with ID %s was not found in the EmailTemplate.", id),
				JsonResponse.STATUS_404);

	}

	/**
	 * First checks if an {@link EmailTemplates} is present and then updates it with the provided
	 * information.
	 * 
	 * @param dto as {@link EmailTemplatesDto} carries {@link EmailTemplates} data to be processed for updating
	 * @return {@link JsonResponse}
	 * 
	 * @implNote This method always returns immediately, whether or not the update
	 *           activity.
	 */
	public JsonResponse updateEmailTemplates(String id, EmailTemplatesDto dto) {
		 EmailTemplates emailTemplates  = emailTemplatesRepository.findById(id).get();
		 if (emailTemplates != null) {
			 BeanUtils.copyProperties(dto, emailTemplates);
			 emailTemplatesRepository.save(emailTemplates);
			 return new JsonResponse(JsonResponse.RESULT_SUCCESS, JsonResponse.STATUS_200);
		}
		return new JsonResponse(JsonResponse.RESULT_FAILED,
				"The requested resource with ID %s was not found in the EmailTemplate or the provided data is null.",
				JsonResponse.STATUS_400);
	}
	
	/**
	 * This method deletes an {@link EmailTemplates} from the table.
	 * 
	 * @return {@link JsonResponse}
	 */
	public JsonResponse deleteEmailTemplates(String id) {
		emailTemplatesRepository.deleteById(id);
		return new JsonResponse(JsonResponse.RESULT_SUCCESS, "Delete all records", JsonResponse.STATUS_200);
		
	}

	public List<EmailTemplates> getAllEmailTemplates() {
		return emailTemplatesRepository.findAll();
	}
	
	public Map<ByteArrayInputStream, String> downloadEmailTemplatesData(List<String> ids) {
		long totalRecords = emailTemplatesDao.getEmailTemplatesCount(ids);
		if (totalRecords > 0) {
			return excelGeneratorService.emailTemplatesToExcel(ids);
		}
		return null;
	}

}

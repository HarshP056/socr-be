package com.smartdocs.socr.services;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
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
import com.smartdocs.dao.SequenceDao;
import com.smartdocs.dto.response.JsonResponse;
import com.smartdocs.dto.response.OCRConfigResponse;
import com.smartdocs.model.DocIdRange;
import com.smartdocs.service.util.ExcelGeneratorService;
import com.smartdocs.service.util.GeneralUtil;
import com.smartdocs.socr.dao.OcrProjectDao;
import com.smartdocs.socr.dto.CustomFieldDto;
import com.smartdocs.socr.dto.OcrProjectDto;
import com.smartdocs.socr.model.OcrProject;
import com.smartdocs.socr.model.helper.OCRProjectFieldMapping;
import com.smartdocs.socr.repository.OcrProjectRepository;

@Service
public class OcrProjectService {

	@Autowired
	private OcrProjectRepository ocrProjectRepository;

	@Autowired
	private OcrProjectDao ocrProjectDao;

	@Autowired
	private SequenceDao sequenceDao;
	
	@Autowired
	private ExcelGeneratorService excelGeneratorService;

	public JsonResponse createOcrProject(OcrProjectDto ocrProjectDto) {
		String projectId = sequenceDao.getNextSequenceIdString(DocIdRange.SEQUENCE_PROJECTS);

		OcrProject ocrProject = new OcrProject();
		BeanUtils.copyProperties(ocrProjectDto, ocrProject);
		ocrProject.setId(projectId);
		ocrProject.setProjectId(projectId);
		ocrProject.setOpenAiLineItemDetermineConfig(ocrProjectDto.getOpenAiLineItemDetermineConfig());
		ocrProject.setGrMatch(ocrProjectDto.isGrMatch());
		ocrProjectRepository.save(ocrProject);
		return new JsonResponse(JsonResponse.RESULT_SUCCESS, "Successfully Created ", JsonResponse.STATUS_200);
	}
	
	public List<OcrProject> getAllOcrProject() {
		return ocrProjectRepository.findAll();
	}
	
	public Optional<OcrProject> getOcrProjectById(String id) {
		return ocrProjectRepository.findById(id);
	}
	
	public JsonResponse remove(String id) {
		try {
			ocrProjectRepository.deleteById(id);
			return new JsonResponse(JsonResponse.RESULT_SUCCESS, JsonResponse.STATUS_200);
		} catch (Exception e) {
			return new JsonResponse(JsonResponse.RESULT_FAILED, JsonResponse.STATUS_400);
		}
	}

	public Page<OcrProject> findOcrProjectPages(String name, int pageIndex, int size, String orderBy) {
		Map<String, Object> queryParam = new HashMap<>();
		if (!StringUtils.isBlank(name)) {
			queryParam.put("name", name);
		}

		Pageable pageable = GeneralUtil.getSortPageRequest(orderBy, pageIndex, size);
		return ocrProjectDao.findAll(queryParam, pageable);

	}
	
	public List<OCRConfigResponse> getAllNames() {
		return ocrProjectRepository.findViewByNameNotNullOrderByName();
	}
	
	public JsonResponse updateOCRProject(String id, OcrProjectDto dto) {
		if (ocrProjectRepository.existsById(id) && dto != null) {
			OcrProject ocrConfig = new OcrProject(dto);
			ocrConfig.setPageSize(dto.getPageSize());
			ocrConfig.setAuto(dto.isAuto());
			ocrConfig.setProjectId(id);
			ocrConfig.setId(id);
			ocrConfig.setOpenAiLineItemDetermineConfig(dto.getOpenAiLineItemDetermineConfig());
			ocrProjectRepository.save(ocrConfig);
			return new JsonResponse(JsonResponse.RESULT_SUCCESS, "OcrConfig updated successfully",
					JsonResponse.STATUS_200);
		}
		return new JsonResponse(JsonResponse.RESULT_FAILED,
				"The requested resource with ID %s was not found in the OcrConfig or the provided data is null.",
				JsonResponse.STATUS_400);
	}
	
	public JsonResponse createDuplicate(String id) {

		Optional<OcrProject> existOcrProject = ocrProjectRepository.findById(id);
		if (existOcrProject.isPresent()) {
			String projectId = sequenceDao.getNextSequenceIdString(DocIdRange.SEQUENCE_PROJECTS);
			OcrProject ocrProject = new OcrProject(existOcrProject.get());
			ocrProject.setProjectId(String.valueOf(projectId));
			ocrProject.setId(String.valueOf(projectId));
			ocrProjectRepository.save(ocrProject);
			return new JsonResponse(JsonResponse.RESULT_SUCCESS, "Successfully Created ", JsonResponse.STATUS_200);
		}
		return new JsonResponse(JsonResponse.RESULT_FAILED, "Invalid projectId.", JsonResponse.STATUS_404);

	}

	public JsonResponse createCustomRule(CustomFieldDto customFieldDto, String projectId) {
		Optional<OcrProject> optionalProject = ocrProjectRepository.findById(projectId);
		if (optionalProject.isEmpty()) {
			return new JsonResponse(JsonResponse.RESULT_FAILED, "Invalid projectId.", JsonResponse.STATUS_404);
		}
		OcrProject ocrProject = optionalProject.get();
		OCRProjectFieldMapping fieldMapping = findFieldMapping(ocrProject, customFieldDto.getFieldName());
		if (fieldMapping == null) {
			return new JsonResponse(JsonResponse.RESULT_FAILED, "Field not found.", JsonResponse.STATUS_404);
		}

		if (customFieldDto.getCustomType().equals(SOCRConstants.CUSTOM_FIELD_TYPE_POSSIBLE_VALUE)) {

			fieldMapping.setPossibleValues(customFieldDto.getStringValue());
		} else if (customFieldDto.getCustomType().equals(SOCRConstants.CUSTOM_FIELD_TYPE_REGX)) {

			fieldMapping.setRegularExpression(customFieldDto.getStringValue());
		} else if (customFieldDto.getCustomType().equals(SOCRConstants.CUSTOM_FIELD_TYPE_SCRIPT)) {

			fieldMapping.setScript(customFieldDto.getStringValue());
		}

		fieldMapping.setFieldType(customFieldDto.getCustomType());

		ocrProjectRepository.save(ocrProject);

		return new JsonResponse(JsonResponse.RESULT_SUCCESS, "Custom field rule successfully created.",
				JsonResponse.STATUS_200);
	}

	private OCRProjectFieldMapping findFieldMapping(OcrProject ocrProject, String fieldName) {

		return ocrProject.getCustomMappings().stream().filter(mapping -> mapping.getDataField().equals(fieldName))
				.findFirst().orElse(null);
	}
	
	public Map<ByteArrayInputStream, String> downloadOCRProjectData(String projectNameOrGuid, List<String> ids) throws IOException {
		long totalRecords = ocrProjectDao.getOCRPRojectCount(projectNameOrGuid, ids);
		if (totalRecords > 0) {
			return excelGeneratorService.ocrProjectDataToExcel(projectNameOrGuid, ids);
		}
		return null;
	}

	public JsonResponse convertExcelDataToOCRProject(InputStream inputStream) throws IOException {
		return excelGeneratorService.convertExcelDataToOCRProject(inputStream);
	}

}
package com.smartdocs.rest.service;

import java.io.ByteArrayInputStream;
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

import com.smartdocs.dao.MetaDataConfigDao;
import com.smartdocs.dto.model.MetaDataConfigDto;
import com.smartdocs.dto.response.JsonResponse;
import com.smartdocs.model.MetaDataConfig;
import com.smartdocs.repository.MetaDataConfigRepository;
import com.smartdocs.service.util.ExcelGeneratorService;
import com.smartdocs.service.util.GeneralUtil;

@Service
public class MetaDataConfigService {
	
	@Autowired
	private MetaDataConfigDao metaDataConfigDao;
	
	@Autowired
	private MetaDataConfigRepository metaDataConfigRepository;

	@Autowired
	private ExceptionLogService exceptionLogService;
	
	@Autowired
	private ExcelGeneratorService excelGeneratorService;

	public JsonResponse createMetaDataConfig(MetaDataConfigDto metaDataConfigDto) {
		MetaDataConfig metaDataConfig = new MetaDataConfig(metaDataConfigDto);
		metaDataConfigRepository.save(metaDataConfig);
		return new JsonResponse(JsonResponse.RESULT_SUCCESS, "Successfully created ", JsonResponse.STATUS_200);
	}

	public List<MetaDataConfig> getAllMetaDataConfig() {
		return metaDataConfigRepository.findAll();
	}

	public Optional<MetaDataConfig> getMetaMapperConfigById(String id) {
		return metaDataConfigRepository.findById(id);
	}

	public JsonResponse remove(String id) {
		try {
			metaDataConfigRepository.deleteById(id);
			return new JsonResponse(JsonResponse.RESULT_SUCCESS, JsonResponse.STATUS_200);
		} catch (Exception e) {
			exceptionLogService.addLog("MetaDataConfigService", e, "remove");
			return new JsonResponse(JsonResponse.RESULT_FAILED, JsonResponse.STATUS_400);
		}	
	}

	public Page<MetaDataConfig> findMetaMapperConfigPages(String name, int pageIndex, int size, String orderBy) {
		Map<String, Object> queryParam = new HashMap<>();
		if (!StringUtils.isBlank(name)) {
			queryParam.put("name", name);
		}
		Pageable pageable = GeneralUtil.getSortPageRequest(orderBy, pageIndex, size);
		return metaDataConfigDao.findAll(queryParam, pageable);
	}

	public JsonResponse updateMetaMapperConfig(MetaDataConfigDto metaDataConfigDto, String id) {
		if(metaDataConfigRepository.existsById(id) && metaDataConfigDto != null) {
			MetaDataConfig metaDataConfig = new MetaDataConfig();
			BeanUtils.copyProperties(metaDataConfigDto, metaDataConfig);
			metaDataConfig.setId(id);
			metaDataConfigRepository.save(metaDataConfig);
			return new JsonResponse(JsonResponse.RESULT_SUCCESS, JsonResponse.STATUS_200);
		}
		return new JsonResponse(JsonResponse.RESULT_FAILED, "Id not found", JsonResponse.STATUS_400);
	}

	public Optional<MetaDataConfig> getMetaMapperConfigByName(String name) {
		return metaDataConfigRepository.findByName(name);
	}
	
	public Map<ByteArrayInputStream, String> downloadMetaDataMapping(String name, List<String> ids) {
		long totalRecords = metaDataConfigDao.getMetaDataMappingCount(name, ids);
		if (totalRecords > 0) {
			return excelGeneratorService.metaDataMappingToExcel(name, ids);
		}
		return null;
	}

}

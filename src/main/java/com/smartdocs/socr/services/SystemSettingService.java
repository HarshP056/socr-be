package com.smartdocs.socr.services;

import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.smartdocs.model.SmartStoreConfiguration;
import com.smartdocs.socr.model.OpenAIConfig;
import com.smartdocs.socr.model.helper.SystemConstant;
import com.smartdocs.socr.model.helper.SystemSettings;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class SystemSettingService {

	private final MongoTemplate mongoTemplate;

	public void update(String systemDefaultId, Object object) throws JsonProcessingException {
		SystemConstant value = SystemConstant.getValue(systemDefaultId);
		ObjectMapper objectMapper = new ObjectMapper();
		objectMapper.registerModule(new JavaTimeModule());
		objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
		var json = objectMapper.writeValueAsString(object);
		switch (value) {
		case OPEN_API_CONFIG:
			var openApiConfig = objectMapper.readValue(json, OpenAIConfig.class);
			openApiConfig.setId(systemDefaultId);
			mongoTemplate.save(openApiConfig);
			break;
		case SMART_STORE_CONFIG:
			var configuration = objectMapper.readValue(json, SmartStoreConfiguration.class);
			configuration.setId(systemDefaultId);
			mongoTemplate.save(configuration);
			break;
		default:
			throw new IllegalArgumentException("Unsupported system default: " + value);

		}
	}

	public SystemSettings get(String systemDefaultId) {
		SystemConstant value = SystemConstant.getValue(systemDefaultId);
		SystemSettings systemSettings = null;
		switch (value) {
		case OPEN_API_CONFIG:
			systemSettings = mongoTemplate.findById(systemDefaultId, OpenAIConfig.class);
			break;
		case SMART_STORE_CONFIG:
			systemSettings = mongoTemplate.findById(systemDefaultId, SmartStoreConfiguration.class);
			break;
		default:
			throw new IllegalArgumentException("Unsupported system default: " + value);
		}
		if (systemSettings == null) {
			systemSettings = new SystemSettings(systemDefaultId);
		}
		return systemSettings;
	}

}

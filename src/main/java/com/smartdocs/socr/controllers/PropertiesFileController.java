package com.smartdocs.socr.controllers;
import lombok.RequiredArgsConstructor;

import org.springframework.boot.env.OriginTrackedMapPropertySource;
import org.springframework.context.ApplicationContext;
import org.springframework.core.env.ConfigurableEnvironment;
import org.springframework.core.env.PropertySource;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/propertiesFile")
@CrossOrigin(origins = "*", maxAge = 3600)
@RequiredArgsConstructor
public class PropertiesFileController {

	private final ApplicationContext applicationContext;
	

	private Map<String, Object> getApplicationProperties() {
		ConfigurableEnvironment environment = (ConfigurableEnvironment) applicationContext.getEnvironment();
		Map<String, Object> propertiesMap = new HashMap<>();

		for (PropertySource<?> propertySource : environment.getPropertySources()) {
			if (propertySource instanceof OriginTrackedMapPropertySource) {
				OriginTrackedMapPropertySource mapPropertySource= (OriginTrackedMapPropertySource) propertySource; 
                propertiesMap.putAll(mapPropertySource.getSource());
			}
		}
		return propertiesMap;
	}

	@GetMapping
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN') or hasRole('COMPANY_USER')")
	public Map<String, String> printApplicationProperties() {
		return getApplicationProperties().entrySet().stream()
                .collect(Collectors.toMap(Map.Entry::getKey, entry -> entry.getValue().toString()));
	}
}

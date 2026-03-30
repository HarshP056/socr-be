package com.smartdocs.azureopenai.repository;

import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.smartdocs.azureopenai.model.AzureConfig;

@Repository
public interface AzureConfigRepository extends MongoRepository<AzureConfig, String> {
	
	Optional<AzureConfig> findByName(String name);
}

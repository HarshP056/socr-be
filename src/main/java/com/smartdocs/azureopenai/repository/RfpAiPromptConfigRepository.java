package com.smartdocs.azureopenai.repository;

import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.smartdocs.azureopenai.model.RfpAiPromptConfig;

@Repository
public interface RfpAiPromptConfigRepository extends MongoRepository<RfpAiPromptConfig, String>{
	
	Optional<RfpAiPromptConfig> findByName(String name);
}

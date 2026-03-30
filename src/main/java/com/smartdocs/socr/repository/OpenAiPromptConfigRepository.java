package com.smartdocs.socr.repository;

import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.smartdocs.socr.model.OpenAiPromptConfig;

public interface OpenAiPromptConfigRepository extends MongoRepository<OpenAiPromptConfig, String>{

	long removeByPromptName(String promptName);

	Optional<OpenAiPromptConfig> findByPromptName(String promptName);

}

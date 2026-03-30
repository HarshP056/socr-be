package com.smartdocs.socr.repository;

import com.smartdocs.socr.model.LLMData;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LLMDataRepository extends MongoRepository <LLMData, String>{
}

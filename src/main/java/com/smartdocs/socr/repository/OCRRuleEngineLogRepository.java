package com.smartdocs.socr.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.smartdocs.socr.model.OCRRuleEngineLog;

@Repository
public interface OCRRuleEngineLogRepository extends MongoRepository<OCRRuleEngineLog, String>{

}

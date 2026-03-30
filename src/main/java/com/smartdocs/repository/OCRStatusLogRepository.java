package com.smartdocs.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.smartdocs.log.model.OCRStatusLog;

@Repository
public interface OCRStatusLogRepository extends MongoRepository<OCRStatusLog, String>{

}

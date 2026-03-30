package com.smartdocs.socr.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.smartdocs.socr.model.OCRRequestDataExceptionLog;

@Repository
public interface OCRRequestDataExceptionLogRepository extends MongoRepository<OCRRequestDataExceptionLog, String> {

	OCRRequestDataExceptionLog findByRequestId(String requestId);

}

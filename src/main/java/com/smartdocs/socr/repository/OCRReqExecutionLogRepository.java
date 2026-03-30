package com.smartdocs.socr.repository;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.smartdocs.socr.model.OCRReqExecutionLog;

@Repository
public interface OCRReqExecutionLogRepository extends MongoRepository<OCRReqExecutionLog, String>{

	List<OCRReqExecutionLog> findByRequestId(String requestId);

}

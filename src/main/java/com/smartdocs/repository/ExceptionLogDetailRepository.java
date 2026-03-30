package com.smartdocs.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.smartdocs.log.model.ExceptionLogDetail;

@Repository
public interface ExceptionLogDetailRepository extends MongoRepository<ExceptionLogDetail, String> {
	
	ExceptionLogDetail findByTxId(String txId);
	
}

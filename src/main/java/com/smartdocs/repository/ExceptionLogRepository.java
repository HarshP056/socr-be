package com.smartdocs.repository;

import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.smartdocs.log.model.ExceptionLog;

@Repository
public interface ExceptionLogRepository extends MongoRepository<ExceptionLog, String> {
	
	Optional<ExceptionLog> findByTxId(String txId);
}

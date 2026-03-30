package com.smartdocs.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.smartdocs.log.model.ApplicationLog;


@Repository
public interface ApplicationLogRepository extends MongoRepository<ApplicationLog, String> {
	
}

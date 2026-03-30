package com.smartdocs.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.smartdocs.model.AlertLog;

@Repository
public interface AlertLogRepository extends MongoRepository<AlertLog, String>{

	long countByIsReadFalse();

}

package com.smartdocs.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.smartdocs.log.model.InitToOCRCronLog;

@Repository
public interface InitToOCRCronLogRepository extends MongoRepository<InitToOCRCronLog, String>{

}

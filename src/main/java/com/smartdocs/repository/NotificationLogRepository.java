package com.smartdocs.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.smartdocs.log.model.NotificationLog;

@Repository
public interface NotificationLogRepository extends MongoRepository<NotificationLog, String>{

}

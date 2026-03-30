package com.smartdocs.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.smartdocs.log.model.DocIdLog;

@Repository
public interface DocIdLogRepository extends MongoRepository<DocIdLog, String>{

}

package com.smartdocs.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.smartdocs.mongo.FailedFileLogs;

@Repository
public interface FailedFileRepo extends MongoRepository<FailedFileLogs, String>{

	FailedFileLogs findByFileName(String file);

}

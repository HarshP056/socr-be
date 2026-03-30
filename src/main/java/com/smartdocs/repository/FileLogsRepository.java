package com.smartdocs.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.smartdocs.log.model.FileLogs;

@Repository
public interface FileLogsRepository extends MongoRepository<FileLogs, String>{

}

package com.smartdocs.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.smartdocs.model.EmailClassifications;

@Repository
public interface EmailClassificationConfigRepository extends MongoRepository<EmailClassifications, String>{

}

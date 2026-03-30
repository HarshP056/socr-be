package com.smartdocs.socr.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.smartdocs.socr.model.OCRRequestJobDetails;

@Repository
public interface OCRRequestJobDetailsRepository extends MongoRepository<OCRRequestJobDetails, String> {

}

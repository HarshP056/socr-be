package com.smartdocs.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.smartdocs.model.LicenseConfig;

@Repository
public interface LicenseConfigRepository extends MongoRepository<LicenseConfig, String>{
	
	

}

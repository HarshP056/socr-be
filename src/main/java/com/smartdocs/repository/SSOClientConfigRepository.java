package com.smartdocs.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.smartdocs.model.SSOClientConfig;

@Repository
public interface SSOClientConfigRepository extends MongoRepository<SSOClientConfig, String>{

	SSOClientConfig findByType(String type);
	
}

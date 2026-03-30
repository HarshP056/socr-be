package com.smartdocs.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.smartdocs.model.OAuthClientConfig;

@Repository
public interface OAuthClientConfigRepository extends MongoRepository<OAuthClientConfig, String>{
	
	OAuthClientConfig findOneByClientId(String clientId);
}

package com.smartdocs.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.smartdocs.model.SmartStoreConfiguration;

@Repository
public interface SmartStoreConfigurationRepository extends MongoRepository<SmartStoreConfiguration, String>{

	SmartStoreConfiguration findOneById(String id);

}

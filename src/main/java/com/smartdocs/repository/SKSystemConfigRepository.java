package com.smartdocs.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.smartdocs.model.SKSystemConfig;

@Repository
public interface SKSystemConfigRepository extends MongoRepository<SKSystemConfig, String>{


}

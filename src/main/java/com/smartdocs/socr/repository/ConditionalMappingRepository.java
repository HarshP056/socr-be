package com.smartdocs.socr.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.smartdocs.socr.model.ConditionalMapping;

@Repository
public interface ConditionalMappingRepository extends MongoRepository<ConditionalMapping, String> {

}

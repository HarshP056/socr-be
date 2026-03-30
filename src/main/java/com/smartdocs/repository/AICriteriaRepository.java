package com.smartdocs.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.smartdocs.model.AICriteria;

@Repository
public interface AICriteriaRepository extends MongoRepository<AICriteria, String> {

}

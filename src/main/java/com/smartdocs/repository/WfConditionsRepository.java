package com.smartdocs.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.smartdocs.model.WorkflowConditions;

@Repository
public interface WfConditionsRepository extends MongoRepository<WorkflowConditions, String>{

}

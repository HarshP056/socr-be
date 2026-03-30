package com.smartdocs.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.smartdocs.model.WorkflowConfig;

@Repository
public interface WorkFlowConfigRepository extends MongoRepository<WorkflowConfig, String>{

}

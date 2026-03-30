package com.smartdocs.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.smartdocs.model.LogicalSystem;

@Repository
public interface LogicalSystemRepository extends MongoRepository<LogicalSystem, String>{

}

package com.smartdocs.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.smartdocs.mongo.AdminEmailConfig;

@Repository
public interface AdminEmailConfigRepository extends MongoRepository<AdminEmailConfig, String>{

}

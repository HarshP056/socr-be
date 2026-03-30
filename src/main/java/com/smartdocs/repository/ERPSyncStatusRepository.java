package com.smartdocs.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.smartdocs.log.model.ERPSyncStatus;

@Repository
public interface ERPSyncStatusRepository extends MongoRepository<ERPSyncStatus, String> {

}

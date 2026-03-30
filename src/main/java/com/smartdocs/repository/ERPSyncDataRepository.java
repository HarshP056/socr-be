package com.smartdocs.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.google.common.base.Optional;
import com.smartdocs.log.model.ERPSyncData;

@Repository
public interface ERPSyncDataRepository extends MongoRepository<ERPSyncData, String> {
	
	Optional<ERPSyncData>  findByUuid(String uuid);
}

package com.smartdocs.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.smartdocs.model.Region;

@Repository
public interface RegionRepository extends MongoRepository<Region, String>{

	Region findByName(String region);

	
}

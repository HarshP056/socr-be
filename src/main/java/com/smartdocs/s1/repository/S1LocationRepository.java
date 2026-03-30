package com.smartdocs.s1.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.smartdocs.s1.model.Location;

@Repository
public interface S1LocationRepository extends MongoRepository<Location, String>{

	Location findByName(String customerName);

	Location findByAddress_Zip(String zip);

}

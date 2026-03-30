package com.smartdocs.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.smartdocs.model.SpringJobDetail;

@Repository
public interface SpringJobRepository extends MongoRepository<SpringJobDetail, String>{

	SpringJobDetail findByJob(String readEmail);

}

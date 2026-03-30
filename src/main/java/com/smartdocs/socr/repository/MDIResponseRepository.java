package com.smartdocs.socr.repository;

import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.smartdocs.socr.model.MDIResponse;

@Repository
public interface MDIResponseRepository extends MongoRepository<MDIResponse, String>{
	
	Optional<MDIResponse> findByRequestId(String requestId);

}

package com.smartdocs.socr.repository;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import com.smartdocs.socr.model.SOCRResponse;

@Repository
public interface SOCRResponseRepository extends MongoRepository<SOCRResponse, String>{

	@Query("{ 'headerFields.name': ?0, 'headerFields.value': ?1 }")
	Page<SOCRResponse> findByHeaderFieldsNameAndValue(String name, String value, Pageable pageable);

	Optional<SOCRResponse> findByRequestId(String requestId);

}

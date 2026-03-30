package com.smartdocs.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.smartdocs.model.DocIdRange;

@Repository
public interface DocIdRangeRepository extends MongoRepository<DocIdRange, String>{

}

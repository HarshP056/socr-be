package com.smartdocs.socr.repository;

import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.smartdocs.socr.model.CompanyGSTNumbers;

@Repository
public interface CompanyGstRepository extends MongoRepository<CompanyGSTNumbers, String>{

	Optional<CompanyGSTNumbers> findByGstNo(String gstNo);

}

package com.smartdocs.s1.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.smartdocs.s1.model.CompanyCode;

@Repository
public interface S1CompanyCodeRepository extends MongoRepository<CompanyCode, String>{

	CompanyCode findOneByCompanycode(String companyCode);

}

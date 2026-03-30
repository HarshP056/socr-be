package com.smartdocs.s1.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.smartdocs.s1.model.CostCenter;

@Repository
public interface S1CostCenterRepository extends MongoRepository<CostCenter, String>{

	CostCenter findByCenterCode(String costCenter);

	CostCenter findByCenterCodeAndStatus(String costCenter, String status);

}

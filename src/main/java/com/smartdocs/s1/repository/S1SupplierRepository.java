package com.smartdocs.s1.repository;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import com.smartdocs.s1.model.Supplier;

@Repository
public interface S1SupplierRepository extends MongoRepository<Supplier, String>{

	List<Supplier> findAllByLogicalSystem(String logicalSystem);

	@Query("{ '$or': [ { 'syncToSOCR': null }, { 'syncToSOCR': false } ] }")
	List<Supplier> findSupplierWithSyncToSOCRNullOrFalse();
}

package com.smartdocs.s1.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import com.smartdocs.s1.model.PurchaseOrder;

@Repository
public interface S1PurchaseOrderRepository extends MongoRepository<PurchaseOrder, String>{

	Optional<PurchaseOrder> findByPurchaseOrderNumber(String poNumber);

	List<PurchaseOrder> findAllByLogicalSystemAndSyncToSocrFalse(String logicalSystem);

	List<PurchaseOrder> findAllByLogicalSystem(String logicalSystem);

	Optional<PurchaseOrder> findByPurchaseOrderNumberAndLogicalSystem(String poNumber, String logicalSystem);

	@Query("{ '$or': [ { 'syncToSOCR': null }, { 'syncToSOCR': false } ] }")
	List<PurchaseOrder> findPurchaseOrdersWithSyncToSOCRNullOrFalse();

	PurchaseOrder findOneByLogicalSystemAndPurchaseOrderNumber(String logicalSystem, String poNumber);
}

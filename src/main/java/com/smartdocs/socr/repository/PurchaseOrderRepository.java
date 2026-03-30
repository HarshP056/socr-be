package com.smartdocs.socr.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.smartdocs.socr.model.PurchaseOrder;

@Repository
public interface PurchaseOrderRepository extends MongoRepository<PurchaseOrder, String>{

	PurchaseOrder findOneByLogicalSystemAndPurchaseOrderNumber(String logicalSystem, String purchaseOrderNumber);

	PurchaseOrder findByPurchaseOrderNumber(String po);

}

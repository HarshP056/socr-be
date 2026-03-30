package com.smartdocs.s1.repository;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import com.smartdocs.s1.model.Invoice;

@Repository
public interface S1InvoiceRepository extends MongoRepository<Invoice, String> {
	
	
//	@Query(value = "{ 'isSAPSynchACK': true, 'supplierId': ?0 }", sort = "{ 'SAPSynchDate': -1 }")
//	List<Invoice> findTop10BySupplierIdOrderBySAPSynchDateDesc(String supplierId);

	@Query(value = "{'supplierId': ?0 }", sort = "{ 'SAPSynchDate': -1 }")
	List<Invoice> findTop10BySupplierIdOrderBySAPSynchDateDesc(String supplierId);

	List<Invoice> findTop300ByHistoricalInvoiceAndTrainingStatus(boolean b, String status);

	List<Invoice> findByPoNumberAndStatusNotIn(String poNumber, List<String> invalidStatuses);
}

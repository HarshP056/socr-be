package com.smartdocs.s1.repository;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import com.smartdocs.s1.model.InvoiceBuffer;

@Repository
public interface S1InvoiceBufferRepository extends MongoRepository<InvoiceBuffer, String>{

	InvoiceBuffer findOneBySspInvoiceReferenceNo(String sspRefNo);

	List<InvoiceBuffer> findAllByStatusAndIsSAPSynchACK(String statusProcessed, boolean b);

	List<InvoiceBuffer> findByStatus(String status);

	List<InvoiceBuffer> findByStatusAndInvoiceCreatedFalse(String statusOcrCompleted);
	
	@Query(value = "{ 'supplierId': ?0, 'status': 'OCR_COMPLETED' }", sort = "{ 'createdDate': -1 }")
    List<InvoiceBuffer> findTop10ByVendorIdAndStatusOrderByCreatedDateDesc(String vendorId);

	@Query(value = "{'status':'OCR_COMPLETED','invoiceCreated':false,'training':false}")
	List<InvoiceBuffer> findByStatusAndInvoiceCreatedAndTraining();

}

package com.smartdocs.repository;

import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import com.smartdocs.model.InvoiceBuffer;
import com.smartdocs.model.helper.DocumentHelper;

@Repository
public interface InvoiceBufferRepository extends MongoRepository<InvoiceBuffer, String>{

	List<InvoiceBuffer> findByStatus(String statusOcr);
	
	List<InvoiceBuffer> findAllByLogicalSystemAndErpSyncFalseAndStatusNot(String logicalSystem, String status);
	
	
	List<InvoiceBuffer> findAllByStatusAndErpSyncFalse(String status);

	Optional<InvoiceBuffer> findByRequestId(Long id);

    DocumentHelper findAttachmentByInvoiceDocId(String invoiceDocId);

	List<InvoiceBuffer> findAllByLogicalSystemAndErpSyncFalseAndStatus(String logicalSystem, String status);

	List<InvoiceBuffer> findAllByS1SyncFalseAndStatus(String statusOcrCompleted);

	long countByChannelEmailAndStatusIn(String channel,List<String> status);

	InvoiceBuffer findByJobId(String txId);

	long countByChannelEmailAndStatusInAndIsScanned(String usernameId, ArrayList arrayList, Boolean isScanned);

	InvoiceBuffer findByAbbyBatchId(String requestId);

	long countByChannelEmailAndStatusInAndIsScannedAndTagName(String usernameId, ArrayList arrayList, Boolean isScanned,
			String tagName);

	@Query("{ '$and': [ "
			+ "  { '$or': [ { 'notifiedToSupport': false }, { 'notifiedToSupport': { '$exists': false } } ] }, "
			+ "  { 'status': { '$in': ?0 } }, "
			+ "  { 'receivedDate': { '$lt': ?1 } } "
			+ "  { 'training': false } "
			+ "] }")
	List<InvoiceBuffer> findUnnotifiedOcrBefore(List<String> status, ZonedDateTime cutoffTime);
}

package com.smartdocs.socr.repository;


import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.smartdocs.socr.model.VectorDocuments;

@Repository
public interface VectorDocumentsRepository extends MongoRepository<VectorDocuments, String> {

	void deleteByDocumentId(String documentId);
}

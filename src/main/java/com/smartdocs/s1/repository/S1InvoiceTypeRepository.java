package com.smartdocs.s1.repository;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.smartdocs.s1.model.InvoiceType;

@Repository
public interface S1InvoiceTypeRepository extends MongoRepository<InvoiceType, String>{

	InvoiceType findByName(String invoiceType);

	List<InvoiceType> findByCategory(String string);

}

package com.smartdocs.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.smartdocs.model.ConsumedInvoicesPages;

@Repository
public interface ConsumedInvoicePagesRepository extends MongoRepository<ConsumedInvoicesPages, String>{

}

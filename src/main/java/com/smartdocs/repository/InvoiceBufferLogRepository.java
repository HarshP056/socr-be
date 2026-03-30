package com.smartdocs.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.smartdocs.model.InvoiceBufferLog;

@Repository
public interface InvoiceBufferLogRepository extends MongoRepository<InvoiceBufferLog, String>{

}

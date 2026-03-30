package com.smartdocs.s1.repository;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.smartdocs.socr.model.RemitToAddress;

@Repository
public interface S1RemitToAddressRepository extends MongoRepository<RemitToAddress, String>{

	List<RemitToAddress> findBySupplierId(String supplierId);

}

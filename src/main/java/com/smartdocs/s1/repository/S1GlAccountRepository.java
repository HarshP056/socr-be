package com.smartdocs.s1.repository;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.smartdocs.s1.model.GLAccount;

@Repository
public interface S1GlAccountRepository extends MongoRepository<GLAccount, String>{

	List<GLAccount> findByAiEnableAndLogicalSystem(boolean b, String string);

	GLAccount findByAccountNo(String glCode);

	GLAccount findByAccountNoAndStatus(String glAccountCode, String status);

}

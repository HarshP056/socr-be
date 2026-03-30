package com.smartdocs.socr.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.smartdocs.socr.model.LlmRules;

@Repository
public interface LlmRulesRepository extends MongoRepository<LlmRules, String>{

	Page<LlmRules> findByRuleNameContainingIgnoreCase(String ruleName, Pageable pageable);
	List<LlmRules> findByProjectIdAndVendorId(String projectId, String vendorId);


}
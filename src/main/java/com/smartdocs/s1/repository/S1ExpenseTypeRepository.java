package com.smartdocs.s1.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.smartdocs.s1.model.ExpenseType;

@Repository
public interface S1ExpenseTypeRepository extends MongoRepository<ExpenseType, String>{

	ExpenseType findByName(String expenseType);

	ExpenseType findByGlCode(String glAccountCode);

}

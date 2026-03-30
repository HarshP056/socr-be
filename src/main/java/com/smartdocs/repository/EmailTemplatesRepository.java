package com.smartdocs.repository;

import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.smartdocs.model.EmailTemplates;

@Repository
public interface EmailTemplatesRepository extends MongoRepository<EmailTemplates,String>{
	
	long removeById(String id);

	EmailTemplates findOneById(String id);

	Optional<EmailTemplates> findById(String id);

	EmailTemplates findOneByTypeAndEnabled(String id, boolean b);

	EmailTemplates findOneByIdAndEnabled(String id, boolean enabled);

}

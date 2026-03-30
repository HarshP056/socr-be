package com.smartdocs.repository;

import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.smartdocs.model.MetaDataConfig;

@Repository
public interface MetaDataConfigRepository extends MongoRepository<MetaDataConfig, String>{

	Optional<MetaDataConfig> findByName(String metaDataMapping);

}

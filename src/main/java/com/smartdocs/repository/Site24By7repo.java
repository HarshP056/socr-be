package com.smartdocs.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.smartdocs.mongo.Site24By7;

@Repository
public interface Site24By7repo extends MongoRepository<Site24By7, String>{

}

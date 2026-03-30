package com.smartdocs.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.smartdocs.log.model.SpringJobLog;

@Repository
public interface SpringJobLogRepository extends MongoRepository<SpringJobLog, String>{

	Page<SpringJobLog> findByJobId(String jobName, Pageable sortPageRequest);

}

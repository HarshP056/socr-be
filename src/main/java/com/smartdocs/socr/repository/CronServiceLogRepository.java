package com.smartdocs.socr.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.smartdocs.model.CronServiceLog;

@Repository
public interface CronServiceLogRepository extends MongoRepository<CronServiceLog, String> {

	Page<CronServiceLog> findByJobId(String jobName, Pageable pageable);
}

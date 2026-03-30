package com.smartdocs.socr.dao;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Collation;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Repository;

import com.smartdocs.socr.model.OCRReqExecutionLog;

@Repository
public class OCRReqExecutionLogDao {

	@Autowired
	@Qualifier("socrMongoTemplate")
	MongoTemplate mongoOperation;

	public Page<OCRReqExecutionLog> findAll(Map<String, Object> queryParam, Pageable pageable) {
		Criteria cd = Criteria.where("id").ne("0");

		for (Map.Entry<String, Object> entry : queryParam.entrySet()) {
			if ("taxId".equals(entry.getKey())) {
				cd.and(entry.getKey()).is(entry.getValue());
			} else {
				cd.and(entry.getKey()).regex(entry.getValue().toString(), "i");
			}
		}
		final Query query = new Query(cd).collation(Collation.of("en")).with(pageable);
		List<OCRReqExecutionLog> list = mongoOperation.find(query, OCRReqExecutionLog.class);
		return new PageImpl<>(list, pageable, mongoOperation.count(new Query(cd), OCRReqExecutionLog.class));

	}

}
package com.smartdocs.dao;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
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

import com.smartdocs.log.model.DocIdLog;

@Repository
public class DocIdLogDao {
	
	@Autowired
	@Qualifier("socrMongoTemplate")
	private MongoTemplate mongoOperation;

	public Page<DocIdLog> findAll(String docId, String region, String status, Pageable pageable) {
		Criteria cd = Criteria.where("id").ne("0");
		if (StringUtils.isNotEmpty(docId)) {
			cd.and("docId").regex(docId, "i");
		}
		if (StringUtils.isNotEmpty(region)) {
			cd.and("region").regex(region, "i");
		}
		if (StringUtils.isNotEmpty(status)) {
			cd.and("status").regex(status, "i");
		}
		
		final Query mongoQuery = new Query(cd).collation(Collation.of("en")).with(pageable);

		List<DocIdLog> list = mongoOperation.find(mongoQuery, DocIdLog.class);

		return new PageImpl<>(list, pageable, mongoOperation.count(new Query(cd), DocIdLog.class));
	}

}

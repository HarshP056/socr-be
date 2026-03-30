package com.smartdocs.socr.dao;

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

import com.smartdocs.socr.model.Rules;


@Repository
public class RulesDao {
	
	@Autowired
	@Qualifier("socrMongoTemplate")
	MongoTemplate mongoOperation;

	public Page<Rules> findAll(String projectId, Pageable pageable) {
		Criteria cd = Criteria.where("id").ne("0");
		if (StringUtils.isNotEmpty(projectId)) {
			cd.and("projectId").regex(projectId, "i");
		}			
		final Query mongoQuery = new Query(cd).collation(Collation.of("en")).with(pageable);
		List<Rules> list = mongoOperation.find(mongoQuery, Rules.class);
		return new PageImpl<>(list, pageable, mongoOperation.count(new Query(cd), Rules.class));
	}

}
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

import com.smartdocs.model.EmailTemplates;

@Repository
public class EmailTemplatesDao {
	
	@Autowired
	@Qualifier("socrMongoTemplate")
	private MongoTemplate mongoOperation;

	public Page<EmailTemplates> findAllEmailTempaltes(String type, Pageable pageable) {
		Criteria cd = Criteria.where("id").ne("0");
		if (StringUtils.isNotEmpty(type)) {
			cd.and("type").regex(type, "i");
		}
		
		final Query mongoQuery = new Query(cd).collation(Collation.of("en")).with(pageable);

		List<EmailTemplates> list = mongoOperation.find(mongoQuery, EmailTemplates.class);

		return new PageImpl<>(list, pageable, mongoOperation.count(new Query(cd), EmailTemplates.class));
	}
	
	public long getEmailTemplatesCount(List<String> ids) {
		Criteria cd = null;
		if (ids!=null && !ids.isEmpty()) {
			cd=Criteria.where("id").in(ids);
		}
		else {
			 cd=Criteria.where("id").ne("0");
		}	
		final Query mongoQuery = new Query(cd).collation(Collation.of("en"));
		return mongoOperation.count(mongoQuery, EmailTemplates.class);
	}

	public Page<EmailTemplates> findAllEmailTemplates(List<String> ids, Pageable pageable) {
		Criteria cd=new Criteria();
		if(ids!=null && !ids.isEmpty()) {
			cd.and("id").in(ids);	
		}	
		final Query mongoQuery = new Query(cd).collation(Collation.of("en")).with(pageable);
		List<EmailTemplates> list = mongoOperation.find(mongoQuery, EmailTemplates.class);
		return new PageImpl<>(list, pageable, mongoOperation.count(new Query(cd), EmailTemplates.class));
	}

}

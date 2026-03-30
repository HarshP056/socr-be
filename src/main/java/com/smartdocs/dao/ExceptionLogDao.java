package com.smartdocs.dao;

import java.time.ZonedDateTime;
import java.util.Date;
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

import com.smartdocs.log.model.ExceptionLog;

@Repository
public class ExceptionLogDao {
	
	@Autowired
	@Qualifier("socrMongoTemplate")
	private MongoTemplate mongoOperation;

	public Page<ExceptionLog> getPage(Map<String, Object> queryParam, ZonedDateTime fromDate, ZonedDateTime toDate,
			Pageable pageable) {
		Criteria cd = Criteria.where("id").ne("0");	
		for (Map.Entry<String, Object> entry : queryParam.entrySet()) {			
			cd.and(entry.getKey()).regex(entry.getValue().toString(), "i");
		}
			
		if (fromDate != null && toDate != null) {
			cd = cd.andOperator(Criteria.where("dateTime").gte(Date.from(fromDate.toInstant())), Criteria.where("dateTime").lt(Date.from(toDate.toInstant())));
		} else if (fromDate != null) {
			cd = cd.gte(Criteria.where("dateTime").gte(Date.from(fromDate.toInstant())));
		} else if (toDate != null) {
			cd = cd.lt(Criteria.where("dateTime").lt(Date.from(toDate.toInstant())));
		}
		
		final Query query = new Query(cd).collation(Collation.of("en")).with(pageable);

		List<ExceptionLog> list = mongoOperation.find(query, ExceptionLog.class);
		return new PageImpl<>(list,pageable,mongoOperation.count(new Query(cd), ExceptionLog.class));
	}

}

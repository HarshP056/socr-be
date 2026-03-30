package com.smartdocs.socr.dao;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Collation;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Repository;

import com.smartdocs.socr.model.ConditionalMapping;

import lombok.AllArgsConstructor;

@Repository
@AllArgsConstructor
public class ConditionalMappingDao {

	@Qualifier("socrMongoTemplate")
	public final MongoTemplate mongoTemplate;
	
	public Page<ConditionalMapping> findAllConditionalMapping(Map<String, Object> queryParam,Pageable pageable) {
		Criteria cd = Criteria.where("id").ne("0");
		
		for (Map.Entry<String, Object> entry : queryParam.entrySet()) {	
			cd.and(entry.getKey()).is(entry.getValue().toString());
			
		}
		
		final Query  query = new Query(cd).collation(Collation.of("en")).with(pageable);
		List<ConditionalMapping> list = mongoTemplate.find(query, ConditionalMapping.class);
		return new PageImpl<>(list,pageable,mongoTemplate.count(new Query(cd), ConditionalMapping.class));
	}
}

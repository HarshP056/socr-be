package com.smartdocs.socr.dao;

import java.util.List;
import java.util.Map;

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

import com.smartdocs.socr.model.OcrProject;

@Repository
public class OcrProjectDao {
	
	@Autowired
	@Qualifier("socrMongoTemplate")
	MongoTemplate mongoOperation;

	public Page<OcrProject> findAll(Map<String, Object> queryParam, Pageable pageable) {
		
		Criteria cd = Criteria.where("id").ne("0");
		for (Map.Entry<String, Object> entry : queryParam.entrySet()) {			
			cd.and(entry.getKey()).regex(entry.getValue().toString(), "i");
		}
	
		final Query  query = new Query(cd).collation(Collation.of("en")).with(pageable);
		List<OcrProject> list = mongoOperation.find(query, OcrProject.class);
		return new PageImpl<>(list,pageable,mongoOperation.count(new Query(cd), OcrProject.class));
	}
	
	public long getOCRPRojectCount(String projectNameOrGuid, List<String> ids) {
		Criteria cd = null;
		if (ids!=null && !ids.isEmpty()) {
			cd=Criteria.where("id").in(ids);
		}
		else {
			 cd=Criteria.where("id").ne("0");
		}
		if (StringUtils.isNotEmpty(projectNameOrGuid)) {
			cd.and("projectNameOrGuid").regex(projectNameOrGuid, "i");
		}	
		final Query mongoQuery = new Query(cd).collation(Collation.of("en"));
		return mongoOperation.count(mongoQuery, OcrProject.class);
	}

	public Page<OcrProject> findAllOCRProjects(String projectNameOrGuid, List<String> ids, Pageable pageable) {
		Criteria cd=new Criteria();
		if(ids!=null && !ids.isEmpty()) {
			cd.and("id").in(ids);	
		}
		if (StringUtils.isNotEmpty(projectNameOrGuid)) {
			cd.and("projectNameOrGuid").regex(projectNameOrGuid, "i");
		}		
		final Query mongoQuery = new Query(cd).collation(Collation.of("en")).with(pageable);
		List<OcrProject> list = mongoOperation.find(mongoQuery, OcrProject.class);
		return new PageImpl<>(list, pageable, mongoOperation.count(new Query(cd), OcrProject.class));
	}

}
package com.smartdocs.dao;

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

import com.smartdocs.model.MetaDataConfig;

@Repository
public class MetaDataConfigDao {
	
	@Autowired
	@Qualifier("socrMongoTemplate")
	private MongoTemplate mongoOperation;

	public Page<MetaDataConfig> findAll(Map<String, Object> queryParam, Pageable pageable) {
		Criteria cd = Criteria.where("id").ne("0");
		for (Map.Entry<String, Object> entry : queryParam.entrySet()) {			
			cd.and(entry.getKey()).regex(entry.getValue().toString(), "i");
		}
		final Query  query = new Query(cd).collation(Collation.of("en")).with(pageable);
		List<MetaDataConfig> list = mongoOperation.find(query, MetaDataConfig.class);
		return new PageImpl<>(list,pageable,mongoOperation.count(new Query(cd), MetaDataConfig.class));
	}
	
	public long getMetaDataMappingCount(String name, List<String> ids) {
		Criteria cd = null;
		if (ids!=null && !ids.isEmpty()) {
			cd=Criteria.where("id").in(ids);
		}
		else {
			 cd=Criteria.where("id").ne("0");
		}
		if (StringUtils.isNotEmpty(name)) {
			cd.and("name").regex(name, "i");
		}	
		final Query mongoQuery = new Query(cd).collation(Collation.of("en"));
		return mongoOperation.count(mongoQuery, MetaDataConfig.class);
	}

	public Page<MetaDataConfig> findAllMetadataConfig(String name, List<String> ids, Pageable pageable) {
		Criteria cd=new Criteria();
		if(ids!=null && !ids.isEmpty()) {
			cd.and("id").in(ids);	
		}
		if (StringUtils.isNotEmpty(name)) {
			cd.and("name").regex(name, "i");
		}		
		final Query mongoQuery = new Query(cd).collation(Collation.of("en")).with(pageable);
		List<MetaDataConfig> list = mongoOperation.find(mongoQuery, MetaDataConfig.class);
		return new PageImpl<>(list, pageable, mongoOperation.count(new Query(cd), MetaDataConfig.class));
	}

}

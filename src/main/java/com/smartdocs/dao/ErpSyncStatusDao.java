package com.smartdocs.dao;

import java.time.ZonedDateTime;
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

import com.smartdocs.log.model.ERPSyncData;
import com.smartdocs.log.model.ERPSyncStatus;

@Repository
public class ErpSyncStatusDao {
	
	@Autowired
	@Qualifier("socrMongoTemplate")
	private MongoTemplate mongoOperation;

	public Page<ERPSyncStatus> findAllERPSyncStatus(String logicalSystem, String uuId, String type, Pageable pageable, ZonedDateTime fromDate, ZonedDateTime toDate, String subType) {
		Criteria cd = Criteria.where("id").ne("0");
		if (StringUtils.isNotEmpty(logicalSystem)) {
			cd.and("logicalSystem").regex(logicalSystem, "i");
		}
		if (StringUtils.isNotEmpty(uuId)) {
			cd.and("uuid").regex(uuId, "i");
		}
		if (StringUtils.isNotEmpty(type)) {
			cd.and("type").is(type);
		}

		if (StringUtils.isNotEmpty(subType)) {
			cd.and("subType").is(subType);
		}
		if(fromDate!=null && toDate!=null) {
            cd= cd.andOperator(Criteria.where("lastUpdated").gte(fromDate),Criteria.where("lastUpdated").lt(toDate));
        }
        else if(fromDate!=null) {
        	   cd= cd.gte(Criteria.where("lastUpdated").gte(fromDate));
        }
        else if(toDate!=null) {
        	cd= cd.lt(Criteria.where("lastUpdated").lt(toDate));
        }
		final Query mongoQuery = new Query(cd).collation(Collation.of("en")).with(pageable);

		List<ERPSyncStatus> list = mongoOperation.find(mongoQuery, ERPSyncStatus.class);

		return new PageImpl<>(list, pageable, mongoOperation.count(new Query(cd), ERPSyncStatus.class));
	}

	public Page<ERPSyncData> getSAPLogs(String logicalSystem, Pageable pageable, String query, ZonedDateTime fromDate,
			ZonedDateTime toDate) {
		Criteria cd = Criteria.where("id").ne("0").and("data").regex(query);
		if (fromDate != null && toDate != null) {
			cd = cd.andOperator(Criteria.where("lastUpdated").lt(toDate), Criteria.where("lastUpdated").gte(fromDate));
		} else if (fromDate != null) {
			cd = cd.and("lastUpdated").gte(fromDate);
		} else if (toDate != null) {
			cd = cd.and("lastUpdated").lt(toDate);
		}

		final Query mongoQuery = new Query(cd).collation(Collation.of("en")).with(pageable);
		List<ERPSyncData> list = mongoOperation.find(mongoQuery, ERPSyncData.class);
		return new PageImpl<>(list, pageable,
				 mongoOperation.count(new Query(cd), ERPSyncData.class));

	}

}

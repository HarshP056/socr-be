package com.smartdocs.dao;

import java.time.ZonedDateTime;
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

import com.smartdocs.log.model.ChannelExecutionLog;
import com.smartdocs.model.Channels;

@Repository
public class ChannelDao {
	
	@Autowired
	@Qualifier("socrMongoTemplate")
	private MongoTemplate mongoOperation;

	public Page<Channels> findAllChannel(Map<String, Object> queryParam, Pageable pageable) {
		Criteria cd = Criteria.where("id").ne("0");
		for (Map.Entry<String, Object> entry : queryParam.entrySet()) {			
			cd.and(entry.getKey()).regex(entry.getValue().toString(), "i");
		}
		final Query  query = new Query(cd).collation(Collation.of("en")).with(pageable);
		List<Channels> list = mongoOperation.find(query, Channels.class);
		return new PageImpl<>(list,pageable,mongoOperation.count(new Query(cd), Channels.class));
	}

	public Page<ChannelExecutionLog> findAllChannelExecutionLog(ZonedDateTime fromDate, ZonedDateTime toDate,
			Pageable pageable, String status, String channelId) {
	    Criteria cd = Criteria.where("channeld").is(channelId).and("id").ne("0");

		if (StringUtils.isNotEmpty(status)) {
			cd.and("status").regex(status,"i");
		}
		if (fromDate != null && toDate != null) {
			cd = cd.andOperator(Criteria.where("startTime").gte(fromDate),
					Criteria.where("startTime").lt(toDate));
		} else if (fromDate != null) {
			cd = cd.gte(Criteria.where("startTime").gte(fromDate));
		} else if (toDate != null) {
			cd = cd.lt(Criteria.where("startTime").lt(toDate));
		}
		final Query query = new Query(cd).collation(Collation.of("en")).with(pageable);
		List<ChannelExecutionLog> list = mongoOperation.find(query, ChannelExecutionLog.class);
		return new PageImpl<>(list, pageable, mongoOperation.count(new Query(cd), ChannelExecutionLog.class));
	}

	public List<Channels> findAllByChannelAndTagNameAndIsScanned(String channel,String tagName) {
		Criteria cd=Criteria.where("id").ne("0");
		if (Channels.SCANNER_CHANNEL.equals(channel)) {
			if (Channels.TAG_SCANNER.equals(tagName)) {
				cd.and("tagName").is(tagName);
			} 
		}
		else {
			cd.and("channels").is(channel);
			cd.and("tagName").is(tagName);
		}
		final Query query = new Query(cd).collation(Collation.of("en"));
		return mongoOperation.find(query, Channels.class);
	}

}

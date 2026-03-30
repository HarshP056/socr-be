package com.smartdocs.dao;

import java.time.ZonedDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.mongodb.client.result.UpdateResult;
import org.apache.commons.lang3.StringUtils;
import org.bson.Document;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.aggregation.Aggregation;
import org.springframework.data.mongodb.core.aggregation.AggregationResults;
import org.springframework.data.mongodb.core.query.Collation;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;
import org.springframework.stereotype.Repository;

import com.smartdocs.dto.ChannelEmailCountDto;
import com.smartdocs.model.Channels;
import com.smartdocs.model.InvoiceBuffer;

@Repository
public class InvoiceBufferDao {
	
	@Autowired
	@Qualifier("socrMongoTemplate")
	private MongoTemplate mongoOperation;

	public Page<InvoiceBuffer> findAllInvoiceBuffer(Map<String, Object> queryParam, ZonedDateTime fromDate,
			ZonedDateTime toDate, Pageable pageable, String status, Boolean isScanned, String to,Boolean training) {
		Criteria cd = Criteria.where("id").ne("0");
		
		for (Map.Entry<String, Object> entry : queryParam.entrySet()) {	
			if ("requestId".equals(entry.getKey())) {
		        cd.and(entry.getKey()).is(entry.getValue());
		    }
			else {
				cd.and(entry.getKey()).regex(entry.getValue().toString(), "i");
			}
		}
		if (StringUtils.isNotEmpty(status)) {
			cd.and("status").is(status);
		}
		if (isScanned != null) {
			cd.and("isScanned").is(isScanned);
		}
		if (to != null && !to.equals("")) {
			cd.and("channelEmail").is(to);
		}
		if(fromDate!=null && toDate!=null) {
            cd= cd.andOperator(Criteria.where("receivedDate").gte(fromDate),Criteria.where("receivedDate").lt(toDate));
        }
        else if(fromDate!=null) {
        	   cd= cd.gte(Criteria.where("receivedDate").gte(fromDate));
        }
        else if(toDate!=null) {
        	cd= cd.lt(Criteria.where("receivedDate").lt(toDate));
        }
        else if(training!=null) {
        	cd.and("training").is(training);
        	//cd= cd.lt(Criteria.where("training").is(training));
        }
		
		final Query  query = new Query(cd).collation(Collation.of("en")).with(pageable);
		List<InvoiceBuffer> list = mongoOperation.find(query, InvoiceBuffer.class);
		return new PageImpl<>(list,pageable,mongoOperation.count(new Query(cd), InvoiceBuffer.class));

	}

	public void updateInvoiceBufferAck(long refNo, String docId) {
		Criteria cd = Criteria.where("requestId").is(refNo);
        Update update = new Update()
            .set("sspInvoiceReferenceNo", docId)
            .set("erpSync", true)
        	.set("status", InvoiceBuffer.STATUS_PROCESSED);
        Query query = new Query(cd);
        mongoOperation.updateFirst(query, update, InvoiceBuffer.class);	
	}
 
	public long findAllCount(List<String> status, String channel, Boolean isScanned, String tagName,Boolean training) {
		Criteria cd=Criteria.where("id").ne("0").and("channelEmail").ne("Invoice Training");
		
		if (Channels.SCANNER_CHANNEL.equals(channel)) {
			if (Channels.TAG_SCANNER.equals(tagName)) {
				cd.and("tagName").is(tagName);
			} 
		}
		else {
			cd.and("channel").is(channel);
			cd.and("tagName").is(tagName);
		}
		if(training!=null) {
	        	cd.and("training").is(training);
	        	//cd= cd.lt(Criteria.where("training").is(training));
	    }
		cd.and("status").in(status);
		cd.and("isScanned").is(isScanned);
		final Query query = new Query(cd).collation(Collation.of("en"));
		return mongoOperation.count(query, InvoiceBuffer.class);
	}

	public long findInvoiceCount(String channelEmail, String ocrProfileId) {
		Criteria cd=Criteria.where("id").ne("0");
		
		if (StringUtils.isNotEmpty(channelEmail)) {
	        cd.and("channelEmail").is(channelEmail);
	    }
		
		if (StringUtils.isNotEmpty(ocrProfileId)) {
	        cd.and("ocrProfileId").is(ocrProfileId);
	    }
	
		final Query query = new Query(cd).collation(Collation.of("en"));
		return mongoOperation.count(query, InvoiceBuffer.class);
	}



	public ChannelEmailCountDto getChannelEmailCount(String channelEmail, String ocrProfileId) {
	    Criteria criteria = Criteria.where("channelEmail").is(channelEmail);

	    if (ocrProfileId != null) {
	        criteria.and("ocrProfileId").is(ocrProfileId);
	    }

	    long count = mongoOperation.count(Query.query(criteria), InvoiceBuffer.class);

	    ChannelEmailCountDto result = new ChannelEmailCountDto();
	    result.setChannelEmail(channelEmail);
	    result.setCount(count);

	    return result;
	}

	public Map<String, Integer> level1Criteria(String channel, Boolean isScanned, String tagName) {
		Criteria matchCriteria = Criteria.where("id").ne("0");
		if (Channels.SCANNER_CHANNEL.equals(channel)) {
			if (Channels.TAG_SCANNER.equals(tagName)) {
				matchCriteria.and("tagName").is(tagName);
			}
		} else {
			matchCriteria.and("channel").is(channel);
			matchCriteria.and("tagName").is(tagName);
		}
		matchCriteria.and("isScanned").is(isScanned);
		Aggregation aggregation = Aggregation.newAggregation(Aggregation.match(matchCriteria),
				Aggregation.group("status").count().as("count"), Aggregation.project("status", "count"));
		AggregationResults<Document> results = mongoOperation.aggregate(aggregation, InvoiceBuffer.class,
				Document.class);
		Map<String, Integer> statusCountMap = new HashMap<>();
		for (Document document : results) {
			String st = document.getString("_id");
			int count = document.getInteger("count", 0);
			statusCountMap.put(st, count);
		}
		return statusCountMap;
		
	}

	public Map<String, Integer> level2Criteria(Channels channels, Boolean isScanned, String tagName) {
		Aggregation aggregation = Aggregation.newAggregation(
				Aggregation.match(Criteria.where("channelEmail").is(channels.getUsernameId()).and("isScanned")
						.is(isScanned).and("tagName").is(tagName)),
				Aggregation.group("status").count().as("count"), Aggregation.project("status", "count"));

		AggregationResults<Document> results = mongoOperation.aggregate(aggregation, "invoiceBuffer",
				Document.class);
		Map<String, Integer> statusCountMap = new HashMap<>();

		for (Document document : results) {
			String status = document.getString("_id");
			int count = document.getInteger("count", 0);
			statusCountMap.put(status, count);
		}
		return statusCountMap;
		
	}

	public boolean updateInvoiceBuffer(List<String> id) {

		Query refQuery = new Query(Criteria.where("id").in(id));
		Update update =   new Update();
		update = update.set("notifiedToSupport", true );
		UpdateResult writeResult = mongoOperation.updateMulti(refQuery, update, InvoiceBuffer.class);
		if (writeResult.getMatchedCount()>0)
			return true;
		else
			return false;
	}
	
}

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
import org.springframework.data.mongodb.core.aggregation.Aggregation;
import org.springframework.data.mongodb.core.aggregation.AggregationResults;
import org.springframework.data.mongodb.core.aggregation.GroupOperation;
import org.springframework.data.mongodb.core.aggregation.MatchOperation;
import org.springframework.data.mongodb.core.query.Collation;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Repository;

import com.smartdocs.dto.AggregationResult;
import com.smartdocs.model.ConsumedInvoicesPages;
import com.smartdocs.model.EmailClassifications;
import com.smartdocs.model.WorkflowConditions;
import com.smartdocs.model.WorkflowConfig;
import com.smartdocs.socr.model.CompanyGSTNumbers;
import com.smartdocs.socr.model.SOCRRequestData;

@Repository
public class CommonDao {
	
	@Autowired
	@Qualifier("socrMongoTemplate")
	private MongoTemplate mongoOperation;

	public Page<CompanyGSTNumbers> findGSTPages(Map<String, Object> queryParam, Pageable pageable) {
		Criteria cd = Criteria.where("id").ne("0");
		for (Map.Entry<String, Object> entry : queryParam.entrySet()) {			
			cd.and(entry.getKey()).regex(entry.getValue().toString(), "i");
		}
	
		final Query  query = new Query(cd).collation(Collation.of("en")).with(pageable);
		List<CompanyGSTNumbers> list = mongoOperation.find(query, CompanyGSTNumbers.class);
		return new PageImpl<>(list,pageable,mongoOperation.count(new Query(cd), CompanyGSTNumbers.class));
	}
	
	public long findInvoiceCount(String channel, String ocrProject) {
		Criteria cd = Criteria.where("id").ne("0");
		if (StringUtils.isNotEmpty(channel)) {
			cd.and("channel").is(channel);
		}
		if (StringUtils.isNotEmpty(ocrProject)) {
			cd.and("ocrProject").is(ocrProject);
		}
		final Query query = new Query(cd).collation(Collation.of("en"));
		return mongoOperation.count(query, ConsumedInvoicesPages.class);
	}
	
	public long findInvoiceCountPages(String channel, String ocrProject) {
		Criteria cd = Criteria.where("id").ne("0");
		if (StringUtils.isNotEmpty(channel)) {
			cd.and("channel").is(channel);
		}
		if (StringUtils.isNotEmpty(ocrProject)) {
			cd.and("ocrProject").is(ocrProject);
		}
		MatchOperation match = Aggregation.match(cd);
	    GroupOperation group = Aggregation.group().sum("pageCount").as("totalPageCount");

	    Aggregation aggregation = Aggregation.newAggregation(match, group);

	    AggregationResults<AggregationResult> results = mongoOperation.aggregate(
	        aggregation,
	        ConsumedInvoicesPages.class,
	        AggregationResult.class
	    );

	    AggregationResult aggregationResult = results.getUniqueMappedResult();
	    return aggregationResult != null ? aggregationResult.getTotalPageCount() : 0L;
	}
	
	public long findInvoiceStagesCount(String channel, String ocrProject, String stage) {
		Criteria cd = Criteria.where("id").ne("0");
		cd.and("stage").is(stage);
		if (StringUtils.isNotEmpty(channel)) {
			cd.and("createdBy").is(channel);
		}
		if (StringUtils.isNotEmpty(ocrProject)) {
			cd.and("projectId").is(ocrProject);
		}
		final Query query = new Query(cd).collation(Collation.of("en"));
		return mongoOperation.count(query, SOCRRequestData.class);
	}

	public Page<EmailClassifications> findAllEmailClassifications(Map<String, Object> queryParam, Pageable pageable) {
		Criteria cd = Criteria.where("id").ne("0");
		for (Map.Entry<String, Object> entry : queryParam.entrySet()) {			
			if (entry.getKey().equalsIgnoreCase("query")) {
				cd.orOperator(Criteria.where("name").is(entry.getValue().toString()),
		                Criteria.where("desc").is(entry.getValue().toString()));
			}
			else {
				cd.and(entry.getKey()).regex(entry.getValue().toString(), "i");
			}
		}
		final Query  query = new Query(cd).collation(Collation.of("en")).with(pageable);
		List<EmailClassifications> list = mongoOperation.find(query, EmailClassifications.class);
		return new PageImpl<>(list,pageable,mongoOperation.count(new Query(cd), EmailClassifications.class));
	}

	public Page<WorkflowConfig> findAllWFs(String classifierId, Map<String, Object> queryParam, Pageable pageable) {
	    Criteria cd = Criteria.where("classifierId").is(classifierId).and("id").ne("0");
		for (Map.Entry<String, Object> entry : queryParam.entrySet()) {			
			cd.and(entry.getKey()).regex(entry.getValue().toString(), "i");
		}
		final Query  query = new Query(cd).collation(Collation.of("en")).with(pageable);
		List<WorkflowConfig> list = mongoOperation.find(query, WorkflowConfig.class);
		return new PageImpl<>(list,pageable,mongoOperation.count(new Query(cd), WorkflowConfig.class));
	}

	public Page<WorkflowConditions> findAllWFCondition(Map<String, Object> queryParam, Pageable pageable) {
		Criteria cd = Criteria.where("id").ne("0");
		for (Map.Entry<String, Object> entry : queryParam.entrySet()) {
			cd.and(entry.getKey()).regex(entry.getValue().toString(), "i");
		}
		final Query query = new Query(cd).collation(Collation.of("en")).with(pageable);
		List<WorkflowConditions> list = mongoOperation.find(query, WorkflowConditions.class);
		return new PageImpl<>(list, pageable, mongoOperation.count(new Query(cd), WorkflowConditions.class));
	}

}

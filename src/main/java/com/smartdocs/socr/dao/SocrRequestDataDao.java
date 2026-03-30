package com.smartdocs.socr.dao;

import java.time.ZonedDateTime;
import java.time.temporal.TemporalAdjusters;
import java.util.LinkedHashMap;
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

import com.smartdocs.dto.InvoiceCount;
import com.smartdocs.socr.model.SOCRRequestData;

@Repository
public class SocrRequestDataDao {

	@Autowired
	@Qualifier("socrMongoTemplate")
	MongoTemplate mongoOperation;

	public Page<SOCRRequestData> findAllSOCRRequestData(Map<String, Object> queryParam,Pageable pageable, ZonedDateTime fromDate, ZonedDateTime toDate) {
		Criteria cd = Criteria.where("id").ne("0");
		
		for (Map.Entry<String, Object> entry : queryParam.entrySet()) {	
			if ("docId".equals(entry.getKey())) {
		        cd.and(entry.getKey()).is(entry.getValue());
		    }
			else {
				cd.and(entry.getKey()).regex(entry.getValue().toString(), "i");
			}
		}
		if(fromDate!=null && toDate!=null) {
            cd= cd.andOperator(Criteria.where("createdDate").gte(fromDate),Criteria.where("createdDate").lt(toDate));
        }
        else if(fromDate!=null) {
        	   cd= cd.gte(Criteria.where("createdDate").gte(fromDate));
        }
        else if(toDate!=null) {
        	cd= cd.lt(Criteria.where("createdDate").lt(toDate));
        }
		final Query  query = new Query(cd).collation(Collation.of("en")).with(pageable);
		List<SOCRRequestData> list = mongoOperation.find(query, SOCRRequestData.class);
		return new PageImpl<>(list,pageable,mongoOperation.count(new Query(cd), SOCRRequestData.class));

	}
	
	
	
	public Map<String, InvoiceCount> countInvoicesByRange(String email, String dateRange,ZonedDateTime  dateFrom,ZonedDateTime dateTo) {
	    Map<String, InvoiceCount> resultMap = new LinkedHashMap<>();
	    ZonedDateTime now = ZonedDateTime.now();
	    ZonedDateTime startDate = null;
	    ZonedDateTime endDate = null;
	    Criteria criteria = new Criteria();


	    if ("week".equalsIgnoreCase(dateRange)) {
	        // Day-wise count for the current week
	        startDate = now.with(java.time.DayOfWeek.MONDAY).withHour(0).withMinute(0).withSecond(0).withNano(0);
	        endDate = now.with(java.time.DayOfWeek.SUNDAY).withHour(23).withMinute(59).withSecond(59).withNano(999999999);
	        for (int i = 0; i < 7; i++) {
	            ZonedDateTime currentDayStart = startDate.plusDays(i);
	            ZonedDateTime currentDayEnd = currentDayStart.withHour(23).withMinute(59).withSecond(59).withNano(999999999);
	            processCountForDateRange(email, currentDayStart, currentDayEnd, resultMap, currentDayStart.getDayOfWeek().toString());
	        }
	    } else if ("month".equalsIgnoreCase(dateRange)) {
	        // Week-wise count for the current month
	        startDate = now.with(TemporalAdjusters.firstDayOfMonth()).withHour(0).withMinute(0).withSecond(0).withNano(0);
	        endDate = now.with(TemporalAdjusters.lastDayOfMonth()).withHour(23).withMinute(59).withSecond(59).withNano(999999999);
	        ZonedDateTime currentWeekStart = startDate;
	        int weekCounter = 1;

	        while (currentWeekStart.isBefore(endDate)) {
	            ZonedDateTime currentWeekEnd = currentWeekStart.plusDays(6).withHour(23).withMinute(59).withSecond(59).withNano(999999999);
	            if (currentWeekEnd.isAfter(endDate)) {
	                currentWeekEnd = endDate;
	            }
	            processCountForDateRange(email, currentWeekStart, currentWeekEnd, resultMap, "Week " + weekCounter);
	            currentWeekStart = currentWeekEnd.plusDays(1);
	            weekCounter++;
	        }
	    } else if ("year".equalsIgnoreCase(dateRange)) {
	        // Month-wise count for the current year
	        startDate = now.with(TemporalAdjusters.firstDayOfYear()).withHour(0).withMinute(0).withSecond(0).withNano(0);
	        endDate = now.with(TemporalAdjusters.lastDayOfYear()).withHour(23).withMinute(59).withSecond(59).withNano(999999999);

	        for (int i = 0; i < 12; i++) {
	            ZonedDateTime currentMonthStart = startDate.plusMonths(i).with(TemporalAdjusters.firstDayOfMonth()).withHour(0).withMinute(0).withSecond(0).withNano(0);
	            ZonedDateTime currentMonthEnd = currentMonthStart.with(TemporalAdjusters.lastDayOfMonth()).withHour(23).withMinute(59).withSecond(59).withNano(999999999);
	            processCountForDateRange(email, currentMonthStart, currentMonthEnd, resultMap, currentMonthStart.getMonth().toString());
	        }
	    }
	    else if ("custom".equalsIgnoreCase(dateRange)) {
	        // Handle custom date range
	        if (dateFrom != null && dateTo != null) {
	            criteria = criteria.andOperator(
	                    Criteria.where("createdDate").gte(dateFrom),
	                    Criteria.where("createdDate").lt(dateTo)
	            );
	        } else if (dateFrom != null) {
	            criteria = criteria.and("createdDate").gte(dateFrom);
	        } else if (dateTo != null) {
	            criteria = criteria.and("createdDate").lt(dateTo);
	        } else {
	            throw new IllegalArgumentException("Both dateFrom and dateTo cannot be null for custom range.");
	        }
	    
	        processCountForDateRangeByCriteria(email, criteria, resultMap, "Custom Range");
	    }
	    else {
	        throw new IllegalArgumentException("Invalid date range type. Must be 'week', 'month', or 'year'.");
	    }

	    return resultMap;
	}

	private void processCountForDateRange(String email, ZonedDateTime startDate, ZonedDateTime endDate, Map<String, InvoiceCount> resultMap, String rangeKey) {
	    Criteria dayCriteria = new Criteria().and("modifiedDate").gte(startDate).lte(endDate);
	    dayCriteria.and("stage").is("Processed");

	    Query query = new Query(dayCriteria);
	    List<SOCRRequestData> invoiceList = mongoOperation.find(query, SOCRRequestData.class);

	    long processedCount = invoiceList.stream().filter(invoice -> "Processed".equals(invoice.getStage())).count();

	    InvoiceCount invoiceCount = new InvoiceCount();
	    invoiceCount.setProcessedInvoiceCount(processedCount);

	    resultMap.put(rangeKey, invoiceCount);
	}
	
	private void processCountForDateRangeByCriteria(String email, Criteria criteria, Map<String, InvoiceCount> resultMap, String rangeKey) {
	    criteria.and("stage").is("Processed");

	    Query query = new Query(criteria);
	    List<SOCRRequestData> invoiceList = mongoOperation.find(query, SOCRRequestData.class);

	    long processedCount = invoiceList.stream().filter(invoice -> "Processed".equals(invoice.getStage())).count();

	    InvoiceCount invoiceCount = new InvoiceCount();
	    invoiceCount.setProcessedInvoiceCount(processedCount);

	    resultMap.put(rangeKey, invoiceCount);
	}
}

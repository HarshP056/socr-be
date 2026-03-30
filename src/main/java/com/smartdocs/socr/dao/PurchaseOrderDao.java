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

import com.smartdocs.socr.model.PurchaseOrder;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Repository
public class PurchaseOrderDao {
	
	@Autowired
	@Qualifier("socrMongoTemplate")
	MongoTemplate mongoOperation;
	
	public Page<PurchaseOrder> findAllPurchase(Map<String, Object> queryParams, Pageable pageable) {
	    Criteria criteria = Criteria.where("id").ne("0");

	    queryParams.forEach((key, value) -> {
	        if (value != null && StringUtils.isNotEmpty(key)) {
	            criteria.and(key).regex(value.toString(), "i");
	        }
	    });

	    Query query = new Query(criteria).collation(Collation.of("en")).with(pageable);
	    List<PurchaseOrder> purchaseOrders = mongoOperation.find(query, PurchaseOrder.class);
	    long total = mongoOperation.count(new Query(criteria), PurchaseOrder.class);

	    return new PageImpl<>(purchaseOrders, pageable, total);
	}


	public PurchaseOrder save(PurchaseOrder po) {
		log.info("Purchase Order Dao Impl:createOrUpdatePo" + po.getPurchaseOrderNumber() + "<<");
		if (po.getPurchaseOrderNumber() != null && !po.getPurchaseOrderNumber().equals("")) {
			mongoOperation.save(po);
			return po;
		}
		return null;
	}

}

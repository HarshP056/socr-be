package com.smartdocs.s1.dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;
import org.springframework.stereotype.Repository;

import com.smartdocs.s1.model.PurchaseOrder;
import com.smartdocs.s1.model.Supplier;

@Repository
public class S1CommonDao {
	
	@Autowired
	@Qualifier("s1MongoTemplate")
	MongoTemplate mongoOperation;
	
	public void updatePoSyncToSocrStatus(PurchaseOrder s1Po) {
		Criteria cd = Criteria.where("id").is(s1Po.getId());
        Update update = new Update()
            .set("syncToSOCR", true);
        Query query = new Query(cd);
        mongoOperation.updateFirst(query, update, PurchaseOrder.class);		
	}

	public void updateVendorSyncToSocrStatus(Supplier s1Supplier) {
		Criteria cd = Criteria.where("id").is(s1Supplier.getId());
        Update update = new Update()
            .set("syncToSOCR", true);
        Query query = new Query(cd);
        mongoOperation.updateFirst(query, update, Supplier.class);		
		
	}

}

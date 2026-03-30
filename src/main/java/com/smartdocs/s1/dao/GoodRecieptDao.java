package com.smartdocs.s1.dao;

import com.smartdocs.s1.helper.GRItemTable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.aggregation.*;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public class GoodRecieptDao {

    @Autowired
    @Qualifier("s1MongoTemplate")
    MongoTemplate mongoOperation;

    public List<GRItemTable> getInvoiceLineItemView(String poNumber) {
        MatchOperation match = Aggregation.match(Criteria.where("ponumber").is(poNumber));

        UnwindOperation unwind = Aggregation.unwind("items");

        ProjectionOperation project = Aggregation.project("ponumber", "grRefNo", "grNo")
                .and("items").as("items");

        Aggregation aggregation = Aggregation.newAggregation(match, unwind, project);

        AggregationResults<GRItemTable> results = mongoOperation.aggregate(
                aggregation,
                "goodsReceipt",
                GRItemTable.class
        );

        return results.getMappedResults();
    }
}

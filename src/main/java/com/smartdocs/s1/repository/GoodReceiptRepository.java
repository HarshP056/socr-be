package com.smartdocs.s1.repository;

import com.smartdocs.s1.model.GoodReceipt;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface GoodReceiptRepository extends MongoRepository<GoodReceipt,String> {

    List<GoodReceipt> findByPonumber(String ponumber);
}

package com.smartdocs.dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.mongodb.core.FindAndModifyOptions;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;
import org.springframework.stereotype.Repository;

import com.smartdocs.model.DocIdRange;
import com.smartdocs.rest.service.ExceptionLogService;

@Repository
public class SequenceDao {

	@Autowired
	@Qualifier("socrMongoTemplate")
	private MongoTemplate mongoOperation;
	
	@Autowired
	private ExceptionLogService exceptionLogService;
	
	public long getNextSequenceId(String key) {
		try {
			Query query = new Query(Criteria.where("id").is(key));

			Update update = new Update();
			update.inc("sequence", 1);

			FindAndModifyOptions options = new FindAndModifyOptions();
			options.returnNew(true);

			DocIdRange docId = mongoOperation.findAndModify(query, update, options, DocIdRange.class);

			if (docId == null) {
				throw new Exception("Unable to get sequence id for key" + key);
			}
			return docId.getSequence();
		} catch (Exception ex) {
			exceptionLogService.addLog("SequenceDao", ex, "getNextSequenceId");
			return 0;
		}
	}
	
	public String getNextSequenceIdString(String key) {
		try {
			return String.valueOf(getNextSequenceId(key));
		} catch (Exception ex) {
			exceptionLogService.addLog("SequenceDao", ex, "getNextSequenceIdString");
			return null;
		}
	}

	public long getRegionNextSequenceId(String key, String value) {
		try {
			Query query = new Query(Criteria.where("id").is(key+"_"+value));

			Update update = new Update();
			update.inc("sequence", 1);

			FindAndModifyOptions options = new FindAndModifyOptions();
			options.returnNew(true);

			DocIdRange docId = mongoOperation.findAndModify(query, update, options, DocIdRange.class);

			if (docId == null) {
				throw new Exception("Unable to get sequence id for key" + key);
			}
			return docId.getSequence();
		} catch (Exception ex) {
			exceptionLogService.addLog("SequenceDao", ex, "getRegionNextSequenceId");
			return 0;
		}
		
	}

	public long getPlantBasedNextSequenceId(String key, String plant, String fiscalYear) {
		try {
    		String cd = plant+fiscalYear.substring(2,4);
    		Query query = new Query(Criteria.where("id").is(key+"_"+cd));
    		Update update = new Update();
    		update.inc("seq", 1);
    		FindAndModifyOptions options = new FindAndModifyOptions();
    		
			DocIdRange docId = mongoOperation.findAndModify(query, update, options, DocIdRange.class);

    		options.returnNew(true);
    		if (docId == null) {
    			docId = new DocIdRange();
    			
    			docId.setId(key+"_"+cd);
    			docId.setSeqStart(100000L);
    			docId.setSeqEnd(999999L);
    			docId.setSequence(docId.getSeqStart());
    			mongoOperation.save(docId);
    		}
    		return Long.valueOf(cd+docId.getSequence());
    	}
    	catch(Exception ex) {
    		ex.printStackTrace();
			exceptionLogService.addLog("SequenceDao", ex, "getPlantBasedNextSequenceId");
    		return 0;
    	}
		
	}
}

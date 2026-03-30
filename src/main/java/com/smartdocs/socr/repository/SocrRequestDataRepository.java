package com.smartdocs.socr.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.smartdocs.socr.model.SOCRRequestData;

@Repository
public interface SocrRequestDataRepository extends MongoRepository<SOCRRequestData, String>{

	int countByStageAndProjectId(String stage, String projectId);

	int countByStage(String stage);

	Optional<SOCRRequestData> findByRequestId(String id);

	SOCRRequestData findByTaxId(String docId);

	List<SOCRRequestData> findByStageAndState(String ocrStageRuleEngine, int ocrStateExCompleted);

	List<SOCRRequestData> findByStage(String ocrStageNew);

	Optional<SOCRRequestData> findByDocId(Long requestId);
	
	Optional<SOCRRequestData> findByRequestIdAndStage(String requestId, String stage);

	Optional<SOCRRequestData> findFirstByStageAndRequestIdNot(String ocrStageManualVerification, String requestId);

	List<SOCRRequestData> findByStageNotIn(List<String> asList);

}

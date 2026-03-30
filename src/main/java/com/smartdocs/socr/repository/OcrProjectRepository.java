package com.smartdocs.socr.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import com.smartdocs.dto.response.OCRConfigResponse;
import com.smartdocs.socr.model.OcrProject;

@Repository
public interface OcrProjectRepository extends MongoRepository<OcrProject, String>{

	List<OCRConfigResponse> findViewByNameNotNullOrderByName();
	
    @Query("{ 'projectNameOrGuid': ?0 }")
	Optional<OcrProject> findByProjectNameOrGuid(String projectNameOrGuid);
    
    Optional<OcrProject> findByMdiModelVersion(String mdiModelVersion);
    
    @Query("SELECT o FROM OCRConfigResponse o WHERE o.projectNameOrGuid IS NOT NULL ORDER BY o.projectNameOrGuid")
    List<OCRConfigResponse> findViewByProjectNameOrGuidNotNullOrderByProjectNameOrGuid();

}

package com.smartdocs.socr.repository;

import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.smartdocs.socr.model.MdiResponsePreview;

@Repository
public interface MdiResponsePreviewRepository extends MongoRepository<MdiResponsePreview, String> {

	Optional<MdiResponsePreview> findByRequestId(String requestId);

}

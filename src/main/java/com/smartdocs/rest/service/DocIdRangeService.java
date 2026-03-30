package com.smartdocs.rest.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.smartdocs.dto.model.DocIdRangeDto;
import com.smartdocs.dto.response.JsonResponse;
import com.smartdocs.model.DocIdRange;
import com.smartdocs.repository.DocIdRangeRepository;

@Service
public class DocIdRangeService {

	@Autowired
	private DocIdRangeRepository docIdRangeRepository;

	public JsonResponse createDocId(DocIdRangeDto docIdRangeDto) {
		if (docIdRangeDto != null) {
			DocIdRange docIdRange = new DocIdRange(docIdRangeDto);
			docIdRangeRepository.save(docIdRange);
			return new JsonResponse(JsonResponse.RESULT_SUCCESS, "DocID Range Successfully created",
					JsonResponse.STATUS_200);
		}
		return new JsonResponse(JsonResponse.RESULT_FAILED, "Data is null", JsonResponse.STATUS_400);
	}

	public List<DocIdRange> getAllDocIdRanges() {
		return docIdRangeRepository.findAll();
	}

	public DocIdRange getDocIdRangeById(String id) {
		Optional<DocIdRange> docIdRange = docIdRangeRepository.findById(id);
		return docIdRange.isPresent() ? docIdRange.get() : null;
	}

	public JsonResponse removeDocIdRange(String id) {
		docIdRangeRepository.deleteById(id);
		return new JsonResponse(JsonResponse.RESULT_SUCCESS, "DocId Range deleted successfully",
				JsonResponse.STATUS_200);
	}

	public JsonResponse updateDocId(String id, DocIdRangeDto docIdRangeDto) {
		if (docIdRangeRepository.existsById(id) && docIdRangeDto != null) {
			DocIdRange docIdRange = new DocIdRange(docIdRangeDto);
			docIdRange.setId(id);
			docIdRangeRepository.save(docIdRange);
			return new JsonResponse(JsonResponse.RESULT_SUCCESS, "DocId Range Successfully updated",
					JsonResponse.STATUS_200);
		}
		return new JsonResponse(JsonResponse.RESULT_FAILED, "Requested resosurce with %id not present",
				JsonResponse.STATUS_400);
	}

}

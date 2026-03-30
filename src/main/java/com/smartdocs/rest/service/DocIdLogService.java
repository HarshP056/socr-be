package com.smartdocs.rest.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.smartdocs.dao.DocIdLogDao;
import com.smartdocs.dto.response.JsonResponse;
import com.smartdocs.log.model.DocIdLog;
import com.smartdocs.repository.DocIdLogRepository;
import com.smartdocs.service.util.GeneralUtil;

@Service
public class DocIdLogService {

	@Autowired
	private DocIdLogRepository docIdLogRepository;
	
	@Autowired
	private DocIdLogDao docIdLogDao;
	
	public Page<DocIdLog> findAll(String docId, String region, String status, String orderBy, int page, int size) {
		Pageable pageable = GeneralUtil.getSortPageRequest(orderBy, page, size);
		return docIdLogDao.findAll(docId, region, status, pageable);
	}

	public JsonResponse deleteAll() {
		docIdLogRepository.deleteAll();
		return new JsonResponse(JsonResponse.RESULT_SUCCESS, "Delete all records", JsonResponse.STATUS_200);
	}

}

package com.smartdocs.rest.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.smartdocs.log.model.ApplicationLog;
import com.smartdocs.repository.ApplicationLogRepository;
import com.smartdocs.service.util.GeneralUtil;

@Service
public class ApplicationLogService {

	@Autowired
	private ApplicationLogRepository applicationLogRepository;

	public Page<ApplicationLog> findAll(String orderBy, int page, int size) {
		Pageable pageable = GeneralUtil.getSortPageRequest(orderBy, page, size);
		return applicationLogRepository.findAll(pageable);
	}

}

package com.smartdocs.rest.service;

import java.util.HashMap;
import java.util.Map;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.smartdocs.dao.NotificationLogDao;
import com.smartdocs.log.model.NotificationLog;
import com.smartdocs.service.util.GeneralUtil;

@Service
public class NotificationLogService {

	@Autowired
	private NotificationLogDao notificationLogDao;

	public Page<NotificationLog> getAllNotificationLog(String query, int page, int size, String orderBy) {
		Map<String, Object> queryParam = new HashMap<>();
		if (!StringUtils.isBlank(query)) {
			queryParam.put("query", query);
		}
		Pageable pageable = GeneralUtil.getSortPageRequest(orderBy, page, size);
		return notificationLogDao.findAll(queryParam, pageable);

	}
	
	
}

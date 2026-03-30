package com.smartdocs.rest.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.smartdocs.dto.response.JsonResponse;
import com.smartdocs.model.AlertLog;
import com.smartdocs.repository.AlertLogRepository;

@Service
public class AlertLogService {

	@Autowired
	private AlertLogRepository alertLogRepository;
	
	public JsonResponse markAlertLogAsRead(String id) {
		Optional<AlertLog> alertLogs = alertLogRepository.findById(id);
		if((alertLogs.isPresent())) {
			AlertLog alertLog = alertLogs.get();
			alertLog.setRead(true);
			alertLogRepository.save(alertLog);
		}
		return new JsonResponse(JsonResponse.RESULT_SUCCESS, "Alert log marked as read.", JsonResponse.STATUS_200);	
	}

	public long countUnreadAlertLogs() {
		return alertLogRepository.countByIsReadFalse();
	}

}

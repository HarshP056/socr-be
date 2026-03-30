package com.smartdocs.rest.service;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.time.ZonedDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.smartdocs.dao.ExceptionLogDao;
import com.smartdocs.dto.response.JsonResponse;
import com.smartdocs.log.model.ExceptionLog;
import com.smartdocs.log.model.ExceptionLogDetail;
import com.smartdocs.repository.ExceptionLogDetailRepository;
import com.smartdocs.repository.ExceptionLogRepository;
import com.smartdocs.security.service.UserPrincipal;
import com.smartdocs.service.util.GeneralUtil;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class ExceptionLogService {

	@Autowired
	private ExceptionLogRepository exceptionLogRepository;

	@Autowired
	private ExceptionLogDetailRepository exceptionLogDetailRepository;
	
	@Autowired
	private ExceptionLogDao exceptionLogDao;
	

	public void addLog(String errorCode, Exception ex,String uri) {
		StringWriter sw = new StringWriter();
		PrintWriter pw = new PrintWriter(sw);
		ex.printStackTrace(pw);
		String errorLog = sw.toString();
		addLog(ex.getMessage(), uri, null, errorCode, errorLog);

	}
	
	public String addLog(String title, String uri, String request, String erorCode, String errorLog) {

		UUID uuid = UUID.randomUUID();
		String txId = uuid.toString();
		try {

			ExceptionLog exLog = new ExceptionLog();
			exLog.setTitle(title);
			exLog.setTxId(txId);
			exLog.setUri(uri);
			exLog.setErrorCode(erorCode);
			exLog.setStatus("NEW");
			exceptionLogRepository.save(exLog);

			ExceptionLogDetail logDetail = new ExceptionLogDetail(txId, request, errorLog);
			exceptionLogDetailRepository.save(logDetail);
		} catch (Exception ex) {
			log.error(txId);
			log.error(request);
			log.error(errorLog);
			log.error(ex.getMessage());
		}
		return txId;
	}

	public ExceptionLogDetail getExceptionLogDetail(String txId) {
		return exceptionLogDetailRepository.findByTxId(txId);
	}

	/**
	 * retrieves {@link ExceptionLog} entities in a {@link Page} format
	 * 
	 * @return {@link Page}
	 */
	public Page<ExceptionLog> getExceptionLogLogs(String title, String txId, String uri, String errorCode,
			String status, String fromDateStr, String toDateStr, String orderBy, int pageIndex, int size,
			String clientTz) {
		Map<String, Object> queryParam = new HashMap<>();
		if (!StringUtils.isBlank(title)) {
			queryParam.put("title", title);
		}
		if (!StringUtils.isBlank(txId)) {
			queryParam.put("txId", txId);
		}
		if (!StringUtils.isBlank(uri)) {
			queryParam.put("uri", uri);
		}
		if (!StringUtils.isBlank(errorCode)) {
			queryParam.put("errorCode", errorCode);
		}
		if (!StringUtils.isBlank(status)) {
			queryParam.put("status", status);
		}
		
		Pageable pageable = GeneralUtil.getSortPageRequest(orderBy, pageIndex, size);
		return exceptionLogDao.getPage(queryParam, GeneralUtil.getFromDate(fromDateStr, clientTz),
				GeneralUtil.getToDate(toDateStr, clientTz), pageable);
	}

	/**
	 * This method deletes all records from  {@link ExceptionLog } and  {@link ExceptionLogDetail } from the tables.
	 * 
	 * @return {@link JsonResponse}
	 */
	public JsonResponse deleteAllRecords() {
		exceptionLogRepository.deleteAll();
		exceptionLogDetailRepository.deleteAll();
		return new JsonResponse(JsonResponse.RESULT_SUCCESS, "Delete all records", JsonResponse.STATUS_200);
	}

	/**
	 * First checks if an Exception Log is present and then updates status with the provided
	 * information such as comment.
	 * 
	 * @return {@link JsonResponse}
	 */
	public JsonResponse resolveException(String comment, String txId, String status) {
		Optional<ExceptionLog> existExpLog = exceptionLogRepository.findByTxId(txId);
		if (existExpLog.isPresent()) {
			existExpLog.get().setComment(comment);
			existExpLog.get().setResolvedDateTime(ZonedDateTime.now());
			existExpLog.get().setStatus(status);
			Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
			UserPrincipal loggedInUser = (UserPrincipal) authentication.getPrincipal();
			existExpLog.get().setResolvedBy(loggedInUser.getEmail());
			exceptionLogRepository.save(existExpLog.get());
			return new JsonResponse(JsonResponse.RESULT_SUCCESS, "Action perform successfully",
					JsonResponse.STATUS_200);
		}
		return new JsonResponse(JsonResponse.RESULT_FAILED,
				String.format("The requested resource with TXId %s was not found in the Exception Log", txId),
				JsonResponse.STATUS_404);
	}
}

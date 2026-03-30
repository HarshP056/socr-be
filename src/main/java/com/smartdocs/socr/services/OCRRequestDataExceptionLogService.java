package com.smartdocs.socr.services;

import java.io.PrintWriter;
import java.io.StringWriter;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.smartdocs.socr.model.OCRRequestDataExceptionLog;
import com.smartdocs.socr.repository.OCRRequestDataExceptionLogRepository;

@Service
public class OCRRequestDataExceptionLogService {
	
	@Autowired
	private OCRRequestDataExceptionLogRepository ocrRequestDataExceptionLogRepository;

	public void addLog(Exception ex,String txId,String requestId,String stage,String projectId) {
		StringWriter sw = new StringWriter();
		PrintWriter pw = new PrintWriter(sw);
		ex.printStackTrace(pw);
		String errorLog = sw.toString();
		OCRRequestDataExceptionLog ocrRequestDataExceptionLog = new OCRRequestDataExceptionLog(txId, requestId, stage, projectId, ex.getMessage(), errorLog);
		ocrRequestDataExceptionLogRepository.save(ocrRequestDataExceptionLog);
	}

	public OCRRequestDataExceptionLog getByRequestId(String requestId) {
		return ocrRequestDataExceptionLogRepository.findByRequestId(requestId);
	}
}

package com.smartdocs.socr.model;

import java.time.ZonedDateTime;

import org.springframework.data.mongodb.core.mapping.Document;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@Getter
@Setter
@Document(collection = "ocrRequestDataExceptionLog")
public class OCRRequestDataExceptionLog {

	private String id;
	private String txId;
	private String requestId;
	private String stage;
	private String projectId;
	private String title;
	private String errorLog;
	private ZonedDateTime createdDate;

	public OCRRequestDataExceptionLog(String txId, String requestId, String stage, String projectId, String title,
			String errorLog) {
		this.txId = txId;
		this.requestId = requestId;
		this.stage = stage;
		this.projectId = projectId;
		this.title = title;
		this.errorLog = errorLog;
		this.createdDate = ZonedDateTime.now();
	}

}

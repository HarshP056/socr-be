package com.smartdocs.socr.model;

import java.time.ZonedDateTime;

import org.springframework.data.mongodb.core.mapping.Document;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@Setter
@Getter
@Document(collection = "ocrReqExecutionLog")
public class OCRReqExecutionLog {

	private String id;
	private String txId;
	private String requestId;
	private String jobId;
	private String projectId;
	private String status;
	private String stage;
	private ZonedDateTime startDate;
	private ZonedDateTime endDate;

	public OCRReqExecutionLog(String requestId, String projectId, String stage, String jobId, ZonedDateTime startDate,
			ZonedDateTime endDate) {
		this.jobId = jobId;
		this.requestId = requestId;
		this.projectId = projectId;
		this.stage = stage;
		
		this.startDate = startDate;
		this.endDate = endDate;

	}
	public OCRReqExecutionLog(String requestId, String projectId, String stage, String status,String jobId, ZonedDateTime startDate,
			ZonedDateTime endDate) {
		this.jobId = jobId;
		this.requestId = requestId;
		this.projectId = projectId;
		this.stage = stage;
		this.status = status;
		this.startDate = startDate;
		this.endDate = endDate;

	}
}

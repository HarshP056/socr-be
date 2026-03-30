package com.smartdocs.log.model;

import java.time.ZonedDateTime;

import org.springframework.data.mongodb.core.mapping.Document;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;


@Data
@Getter
@Setter
@AllArgsConstructor
@Document
public class ExceptionLogDetail {
	
	@Id
	private String id;
	private String txId;
	private String requestBody;
	private String errorLog;
	private ZonedDateTime lastUpdated;
	
	
	public ExceptionLogDetail() {
		super();
		this.lastUpdated=ZonedDateTime.now();
	}

	public ExceptionLogDetail(String txId,String request,String errorLog) {
		super();
		this.txId = txId;
		this.requestBody=request;
		this.lastUpdated=ZonedDateTime.now();
		this.errorLog=errorLog;
	}

}

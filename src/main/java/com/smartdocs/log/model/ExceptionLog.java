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
public class ExceptionLog {

	@Id
	private String id;
	
	private String ip;
	
	private ZonedDateTime dateTime;
	
	private String type;
	
	private String uri;
	private String title; 
	
	private String txId;
	private String  app;
	private String  errorCode;
	
	private String status;
	private String resolvedBy;
	private ZonedDateTime resolvedDateTime;
	private String comment;
	
	public ExceptionLog() {
		this.dateTime=ZonedDateTime.now();
		this.app="PORTAL";
	}

}

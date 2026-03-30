package com.smartdocs.dto.model;

import java.time.ZonedDateTime;

import lombok.Data;

@Data
public class EmailDto {

	private String subject;
	private String type;
	private String to;
	private String cc;
	private String body;
	private ZonedDateTime dateTime;
	private String templateId;
	private String fromEmail;
	private String status;
	private boolean emailSent;
	private String engine;
	
	public EmailDto() {
		super();
	}
	
	public EmailDto(String subject, String type, String to, String cc, String body, String fromEmail) {
		super();
		this.subject = subject;
		this.type = type;
		this.to = to;
		this.cc = cc;
		this.body = body;
		this.dateTime = ZonedDateTime.now();
		this.fromEmail = fromEmail;
	}

}

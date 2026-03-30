package com.smartdocs.model;

import java.time.ZonedDateTime;


import org.springframework.data.mongodb.core.mapping.Document;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;

@Data
@Getter
@Setter
@NoArgsConstructor
@Document
@AllArgsConstructor
public class AlertLog {

	@Id
	private String id;
	private String fromEmail;
	private String subject;
	private ZonedDateTime date;
	private boolean isRead;
	
	public AlertLog(String from, String subject) {
		this.fromEmail = from;
		this.subject = subject;
		this.date = ZonedDateTime.now();
		this.isRead = false;
	}
	
}

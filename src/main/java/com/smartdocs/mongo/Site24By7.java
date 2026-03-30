package com.smartdocs.mongo;

import java.time.ZonedDateTime;

import org.springframework.data.mongodb.core.mapping.Document;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "site24By7")
public class Site24By7 {


	public static final String READ_EMAIL_CRON= "ReadEmailCron";
	
	private String id;
	private ZonedDateTime lastExecutedDate;
	private ZonedDateTime nextExecutedDate;
	private String pattern ;

	public Site24By7(String pattern) {
		this.id = READ_EMAIL_CRON;
		this.lastExecutedDate = ZonedDateTime.now();
		this.nextExecutedDate =  ZonedDateTime.now().plusMinutes(1);
		this.pattern = pattern;
	}
}

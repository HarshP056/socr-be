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
@AllArgsConstructor
@Document
public class CronServiceLog {

	@Id
	private String id;
	private ZonedDateTime dateTime;
	private String description;
	private String direction;
	private ZonedDateTime startTime;
	private ZonedDateTime endTime;
	private String jobId;
	private String name;
	private String status;
	private String type;
	private String cronExpr;
	
	
	
}

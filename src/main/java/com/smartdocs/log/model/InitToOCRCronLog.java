package com.smartdocs.log.model;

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
public class InitToOCRCronLog {

	@Id
	private String id;
	private ZonedDateTime startTime;
	private ZonedDateTime endTime;
	private int invoiceBuffersCount;
	private int ocrStatus;
	private int errorStatus;
	private String jobExecution;
	
	public InitToOCRCronLog(ZonedDateTime startTime, ZonedDateTime endTime, int count, String jobExecution) {
		this.startTime = startTime;
		this.endTime = endTime;
		this.invoiceBuffersCount = count;
		this.jobExecution = jobExecution;
	}
}

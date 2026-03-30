package com.smartdocs.model;

import org.springframework.data.mongodb.core.mapping.Document;

import com.smartdocs.dto.model.SpringJobDto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

import org.springframework.data.annotation.Id;


@Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Document
public class SpringJobDetail {

	public static final String READ_EMAIL="RM";
	public static final String SEND_TO_OCR="STO";
	public static final String RECOGNIZE_OCR="RO";
	public static final String SPLIT_PAGE="SP";
	public static final String INVOICE_CREATION = "INVOICE_CREATION";
	
	@Id
	private String id;
	private String jobName;
	private String cronType;
	private String job;
	private String jobDesc;

	private LocalDateTime createdDate;

	private LocalDateTime lastUpdated;

	private String status = "OPEN";
	private Integer hour;
	private Integer minute;
	private Integer dayOfWeek;
	private Integer dayOfMonth;
	private String cronExpession;
	
	public SpringJobDetail(SpringJobDto springJobDto) {
		this.jobName = springJobDto.getJobName();
		this.cronType = springJobDto.getCronType();
		this.job = springJobDto.getJob();
		this.jobDesc = springJobDto.getJobDesc();
		this.hour = springJobDto.getHour();
		this.minute = springJobDto.getMinute();
		this.dayOfWeek = springJobDto.getDayOfWeek();
		this.dayOfMonth = springJobDto.getDayOfMonth();
		this.cronExpession = springJobDto.getCronExpession();
	}
	
}

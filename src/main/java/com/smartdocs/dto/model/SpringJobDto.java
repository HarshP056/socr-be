package com.smartdocs.dto.model;

import org.jetbrains.annotations.NotNull;
import com.fasterxml.jackson.annotation.JsonIgnore;

import lombok.Data;

@Data
public class SpringJobDto {

	private String cronType;
	private int hour;
	private int minute;
	private int dayOfWeek;
	private int dayOfMonth;
	private String cronExpession;
	@JsonIgnore
	private String jobName;
	@NotNull
	private String job;
	@NotNull
	private String jobDesc;
}

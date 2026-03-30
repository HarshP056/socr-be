package com.smartdocs.socr.model;

import java.time.ZonedDateTime;

import org.springframework.data.mongodb.core.mapping.Document;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@Document(collection = "ocrRequestJobDetails")
public class OCRRequestJobDetails {
	
	private String id;
	private String description;
	private ZonedDateTime lastExecution;
	private String pettern;
	private boolean isEnable;

}
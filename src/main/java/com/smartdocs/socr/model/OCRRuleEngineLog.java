package com.smartdocs.socr.model;

import java.time.ZonedDateTime;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;


import lombok.Data;
import lombok.NoArgsConstructor;

@Document(collection = "ruleEngineLog")
@Data
@NoArgsConstructor
public class OCRRuleEngineLog {

	@Id
	private String id;
	private String requestId;
	private ZonedDateTime date;
	private String ruleId;
	private String fieldType;
	private String fieldId;
	private String oldValue;
	private String newValue;
	
	public OCRRuleEngineLog(String requestId, String ruleId, String fieldType, String fieldId,
			String oldValue, String newValue) {
		super();
		this.requestId = requestId;
		this.date = ZonedDateTime.now();
		this.ruleId = ruleId;
		this.fieldType = fieldType;
		this.fieldId = fieldId;
		this.oldValue = oldValue;
		this.newValue = newValue;
	}
	
}

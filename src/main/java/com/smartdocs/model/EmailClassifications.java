package com.smartdocs.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import com.smartdocs.dto.model.EmailClassificationsDto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Document
public class EmailClassifications {
	
	@Id
	private String id;
	private String name;
	private String desc;
	private double confidence;
	private boolean enabled;
	
	public EmailClassifications(EmailClassificationsDto dto) {
		super();
		this.name = dto.getName();
		this.desc = dto.getDesc();
		this.confidence = dto.getConfidence();
		this.enabled = dto.isEnabled();
	}
	
	
}

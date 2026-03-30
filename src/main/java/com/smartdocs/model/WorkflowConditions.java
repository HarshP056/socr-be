package com.smartdocs.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import com.smartdocs.dto.WorkflowConditionsDto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Document
public class WorkflowConditions {
	
	@Id
	private String id;
	private String name;
	private String type;
	
	public WorkflowConditions(WorkflowConditionsDto dto) {
		super();
		this.name = dto.getName();
		this.type = dto.getType();
	}
	
	
}

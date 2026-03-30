package com.smartdocs.model;

import java.util.List;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import com.smartdocs.dto.model.WorkflowConfigDto;
import com.smartdocs.model.helper.DocumentHelper;
import com.smartdocs.model.helper.WFConditions;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Document
public class WorkflowConfig {
	
	@Id
	private String id;
	private String classifierId;
	private String name;
	private String type;
	private List<WFConditions> conditions;
	private boolean isDefault;
	private boolean enabled;
	private List<DocumentHelper> attachments;
	
	public WorkflowConfig(WorkflowConfigDto dto) {
		super();
		this.classifierId = dto.getClassifierId();
		this.name = dto.getName();
		this.type = dto.getType();
		this.conditions = dto.getConditions();
		this.isDefault = dto.isDefault();
		this.attachments = dto.getAttachments();
	}
	
	

}

package com.smartdocs.dto.model;

import java.util.List;

import com.smartdocs.model.helper.DocumentHelper;
import com.smartdocs.model.helper.WFConditions;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class WorkflowConfigDto {
	
	private String classifierId;
	private String name;
	private String type;
	private List<WFConditions> conditions;
	private boolean isDefault;
	private List<DocumentHelper> attachments;

}

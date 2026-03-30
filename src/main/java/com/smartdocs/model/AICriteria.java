package com.smartdocs.model;

import java.util.List;

import org.springframework.data.mongodb.core.mapping.Document;

import com.smartdocs.dto.model.AICriteriaDto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
@Document
public class AICriteria {

	private String id;
	private List<String> prompt;
	private List<String> criteria;

	public AICriteria(AICriteriaDto aiCriteriaDto) {
		this.prompt = aiCriteriaDto.getPrompt();
		this.criteria = aiCriteriaDto.getCriteria();
	}
}
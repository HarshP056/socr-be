package com.smartdocs.dto.model;

import java.util.List;

import lombok.Data;

@Data
public class AICriteriaDto {

	private List<String> prompt;
	private List<String> criteria;

}

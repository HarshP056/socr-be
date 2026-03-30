package com.smartdocs.socr.dto;

import java.util.List;

import com.smartdocs.socr.model.helper.RuleItems;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class RulesDto {

	private String fieldName;
	private int limit;
	private String limitCharacterOrDigit;
	private String projectId;
	private String regexValue;
	private String type;
	private String value;
	private int decimalLimit;
	private int integerLimit;
	private List<RuleItems> items;
	private String scriptValue;
	private boolean keyValueEnabled;

}

package com.smartdocs.socr.model;

import java.util.List;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import com.smartdocs.socr.dto.RulesDto;
import com.smartdocs.socr.model.helper.RuleItems;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Document(collection = "rules")
@NoArgsConstructor
public class Rules {

	public static final String TYPE_REMOVE_SPECIAL_CHAR = "removeSpecialChar";

	public static final String TYPE_REPLACE_TEXT = "replaceText";

	public static final String TYPE_REGEX = "regex";
	
	public static final String TYPE_CHARACTER_OR_DIGIT = "LimitTheCharacterOrDigit";
	public static final String TYPE_SCRIPT = "Script";
	
	@Id
	private String id;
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
	
	public Rules(RulesDto dto) {
		super();
		this.fieldName = dto.getFieldName();
		this.limit = dto.getLimit();
		this.limitCharacterOrDigit = dto.getLimitCharacterOrDigit();
		this.projectId = dto.getProjectId();
		this.regexValue = dto.getRegexValue();
		this.type = dto.getType();
		this.value = dto.getValue();
		this.decimalLimit = dto.getDecimalLimit();
		this.integerLimit = dto.getIntegerLimit();
		this.items = dto.getItems();
		this.scriptValue = dto.getScriptValue();
		this.keyValueEnabled = dto.isKeyValueEnabled();
	}
	

	
}

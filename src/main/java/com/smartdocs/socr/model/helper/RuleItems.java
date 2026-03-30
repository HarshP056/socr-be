package com.smartdocs.socr.model.helper;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class RuleItems {

	private String where;
	private String with;
	private String withText;
	private String replaceCharacter;
	private String replaceText;
	private String match;
}

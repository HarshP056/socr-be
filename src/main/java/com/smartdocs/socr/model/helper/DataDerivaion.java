package com.smartdocs.socr.model.helper;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DataDerivaion {
	
	private String type;
	private String dataField;
	private boolean condition;
	private String fixedValue;
	private String key;
	private boolean checkRule;   
	
}
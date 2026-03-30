package com.smartdocs.model.helper;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class WFConditions {
	
	private String name;
	private String type;
	private String value;
}

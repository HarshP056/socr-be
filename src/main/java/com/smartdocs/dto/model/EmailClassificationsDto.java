package com.smartdocs.dto.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EmailClassificationsDto {

	private String name;
	private String desc;
	private double confidence;
	private boolean enabled;
}

package com.smartdocs.socr.dto;

import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@NoArgsConstructor
public class OCRRequestJobDetailsDto {
	
	private String description;
	private String pettern;
	private boolean isEnable;

}
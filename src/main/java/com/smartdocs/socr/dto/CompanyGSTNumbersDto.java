package com.smartdocs.socr.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CompanyGSTNumbersDto {
	
	private String gstNo;
	private String logicalSystem;
}

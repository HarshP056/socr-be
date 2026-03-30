package com.smartdocs.socr.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import com.smartdocs.socr.dto.CompanyGSTNumbersDto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "companyGST")
public class CompanyGSTNumbers {
	
	@Id
	private String id;
	private String gstNo;
	private String logicalSystem;
	
	public CompanyGSTNumbers(CompanyGSTNumbersDto dto) {
		this.gstNo = dto.getGstNo();
		this.logicalSystem = dto.getLogicalSystem();
	}

}

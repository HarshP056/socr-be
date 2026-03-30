package com.smartdocs.s1.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.Data;

@Data
@Document(collection = "CostCenter")
public class CostCenter {
	
	@Id
	private String id;
	private String centerCode;
	private String name;
	private String description;
	private String logicalSystem;
	private String clientId;
	private String companyCode;
	private String profitCenter;
	private String status;
	
}

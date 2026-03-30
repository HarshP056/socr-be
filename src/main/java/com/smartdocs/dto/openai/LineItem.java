package com.smartdocs.dto.openai;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;

@Data
public class LineItem {

	private String amount;
	private String description;
	private String quantity;
	private String unit;
	private String unitPrice;
	
	@JsonProperty("glAccount")
	private String glAccount;
	
	private String costCenter;

}

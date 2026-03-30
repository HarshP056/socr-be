package com.smartdocs.socr.preview.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;

@Data
public class ValueObject {

	@JsonProperty("Amount")
	private Amount amount;
	
	@JsonProperty("Description")
	private Description description;
	
	@JsonProperty("Quantity")
	private Quantity quantity;
	
	@JsonProperty("Unit")
	private Unit unit;
	
	@JsonProperty("UnitPrice")
	private UnitPrice unitPrice;
	
	@JsonProperty("Tax")
	private Tax tax;
	
	@JsonProperty("TaxRate")
	private TaxRate taxRate;
	
	@JsonProperty("Date")
	private Date date;
	
	@JsonProperty("ProductCode")
	private ProductCode productCode;
}

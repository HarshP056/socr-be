package com.smartdocs.socr.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;

@Data
public class ValueObjectTax {

	@JsonProperty("Amount")
	private Amount amount;
	@JsonProperty("Rate")
	private Rate rate;

}
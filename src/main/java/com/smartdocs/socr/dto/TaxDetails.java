package com.smartdocs.socr.dto;

import java.util.List;

import lombok.Data;

@Data
public class TaxDetails {

	private String type;
	private List<ValueArrayTax> valueArrayTax;

}

package com.smartdocs.socr.preview.dto;

import lombok.Data;

@Data
public class ValueAddress {
	
	private String postalCode;
	private String city;
	private String streetAddress;
	private String house;
	private String houseNumber;
	private String state;
}

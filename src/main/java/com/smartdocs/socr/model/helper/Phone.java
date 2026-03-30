package com.smartdocs.socr.model.helper;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Phone {
	
	private String countryCode;
	private String number;
	private String extension;
	
	public Phone(String number) {
		super();
		this.number = number;
	}
	public Phone(String countryCode, String number) {
		super();
		this.countryCode = countryCode;
		this.number = number;
	}
		
}

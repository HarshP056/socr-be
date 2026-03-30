package com.smartdocs.socr.dto;

import lombok.Data;

@Data
public class KeyValuePair {

	private Key key;
	private ValueDto value;
	private double confidence;
}

package com.smartdocs.socr.preview.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@NoArgsConstructor
@AllArgsConstructor
@Data
public class KeyValuePair {

	private Key key;
	private ValueDto value;
	private double confidence;
}

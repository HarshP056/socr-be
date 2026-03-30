package com.smartdocs.socr.dto;

import java.util.List;

import lombok.Data;

@Data
public class Items {
	
	private String type;
	private List<ValueArray> valueArray;
}

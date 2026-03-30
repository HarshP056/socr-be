package com.smartdocs.socr.preview.dto;

import java.util.List;

import lombok.Data;

@Data
public class Items {
	
	private String type;
	private List<ValueArray> valueArray;
}

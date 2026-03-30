package com.smartdocs.socr.preview.dto;

import java.util.List;

import lombok.Data;

@Data
public class BoundingRegionBox {
	
	private int pageNumber;
	private List<Double> polygon;
}

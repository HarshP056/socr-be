package com.smartdocs.socr.dto;

import java.util.List;

import com.azure.ai.formrecognizer.documentanalysis.models.Point;

import lombok.Data;

@Data
public class BoundingRegionBox {
	
	private int pageNumber;
	private List<Point> polygon;
}

package com.smartdocs.socr.dto;

import java.util.List;

import com.azure.ai.formrecognizer.documentanalysis.models.BoundingRegion;

import lombok.Data;

@Data
public class Cell {
	
	//private String kind;
	private int rowIndex;
	private int columnIndex;
	private String content;
	private List<BoundingRegion> boundingRegions;
	//private List<Span> spans;
}

package com.smartdocs.socr.dto;

import java.util.List;

import lombok.Data;

@Data
public class Table {
	
	private int rowCount;
	private int columnCount;
	private List<Cell> cells;
	private List<BoundingRegionBox> boundingRegions;
	//private List<Span> spans;
}

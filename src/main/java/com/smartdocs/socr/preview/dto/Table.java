package com.smartdocs.socr.preview.dto;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@NoArgsConstructor
@AllArgsConstructor
@Data
public class Table {
	
	private int rowCount;
	private int columnCount;
	private List<Cell> cells;
	private List<BoundingRegionBox> boundingRegions;
	//private List<Span> spans;
}

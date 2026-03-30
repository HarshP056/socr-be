package com.smartdocs.socr.preview.dto;

import java.util.List;


import lombok.Data;
@Data
public class Cell{
	
	private int rowIndex;
	private int columnIndex;
	private String content;
	private List<BoundingRegionBox> boundingRegions;
}

package com.smartdocs.socr.preview.dto;

import java.util.List;

import lombok.Data;

@Data
public class CustomerName {
	
	private String type;
    private String valueString;
    private String content;
    private List<BoundingRegionBox> boundingRegions;
    private double confidence;
    private List<Span> spans;
}

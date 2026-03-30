package com.smartdocs.socr.preview.dto;

import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CustomerTaxId {
	
	private String type;
	private String valueString;
	private String content;
	private List<BoundingRegionBox> boundingRegions;
	private double confidence;
	private List<Span> spans;

}

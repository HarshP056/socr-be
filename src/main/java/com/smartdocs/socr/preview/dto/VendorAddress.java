package com.smartdocs.socr.preview.dto;

import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class VendorAddress {
	
	private String type;
	private String content;
	private String valueString;
	private List<BoundingRegionBox> boundingRegions;
	private double confidence;
	private List<Span> spans;
	private ValueAddress valueAddress;
}

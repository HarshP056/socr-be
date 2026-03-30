package com.smartdocs.socr.preview.dto;

import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class VendorAddressRecipient {
	
	private String type;
	private String valueString;
	private String content;
	private List<BoundingRegionBox> boundingRegions;
	private double confidence;
	private List<Span> spans;
}

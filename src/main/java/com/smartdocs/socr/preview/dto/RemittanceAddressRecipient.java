package com.smartdocs.socr.preview.dto;

import java.util.List;

import lombok.Data;

@Data
public class RemittanceAddressRecipient {

	private String type;
	private String content;
	private String valueString;
	private List<BoundingRegionBox> boundingRegions;
	private double confidence;
	private List<Span> spans;
	private ValueAddress valueAddress;

}

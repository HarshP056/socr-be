package com.smartdocs.socr.preview.dto;

import java.util.List;

import lombok.Data;
@Data
public class PreviousUnpaidBalance {
	
	private String type;
	private ValueCurrency valueCurrency;
	private String content;
	private String valueString;
	private List<BoundingRegionBox> boundingRegions;
	private double confidence;
	private List<Span> spans;

}

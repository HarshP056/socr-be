package com.smartdocs.socr.preview.dto;

import java.util.List;

import com.azure.ai.documentintelligence.models.BoundingRegion;

import lombok.Data;

@Data
public class ValueArrayTax {

	private ValueObjectTax valueObject;
	private String content;
	private List<BoundingRegion> boundingRegions;
	private List<Span> spans;

}

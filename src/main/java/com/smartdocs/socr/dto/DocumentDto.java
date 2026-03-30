package com.smartdocs.socr.dto;

import java.util.List;

import com.azure.ai.formrecognizer.documentanalysis.models.BoundingRegion;

import lombok.Data;

@Data
public class DocumentDto {

	private String docType;
	private List<BoundingRegion> boundingRegions;
	private Fields fields;
	private float confidence;
	private List<Span> spans;
	
}

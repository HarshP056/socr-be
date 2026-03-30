package com.smartdocs.socr.preview.dto;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@NoArgsConstructor
@AllArgsConstructor
@Data
public class DocumentDto {

	private String docType;
	//private List<BoundingRegion> boundingRegions;
	private Fields fields;
	private double confidence;
	private List<Span> spans;
	
}

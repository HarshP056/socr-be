package com.smartdocs.socr.preview.dto;

import java.time.LocalDate;
import java.util.List;

import lombok.Data;

@Data
public class ServiceStartDate {

	private String type;
	private String valueDate;
	private String valueString;
	private LocalDate content;
	private List<BoundingRegionBox> boundingRegions;
	private double confidence;
	private List<Span> spans;

}

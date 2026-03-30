package com.smartdocs.socr.dto;

import java.util.List;

import com.azure.ai.formrecognizer.documentanalysis.models.Point;

import lombok.Data;

@Data
public class Line {
	
	private String content;
	private List<Point> polygon;
	private List<Span> spans;
}

package com.smartdocs.socr.preview.dto;

import java.util.List;

import lombok.Data;

@Data
public class Line {
	
	private String content;
	private List<Double> polygon;
	private List<Span> spans;
}

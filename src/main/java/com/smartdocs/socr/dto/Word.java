package com.smartdocs.socr.dto;

import java.util.List;

import lombok.Getter;
import lombok.Setter;

import com.azure.ai.formrecognizer.documentanalysis.models.Point;

@Setter
@Getter
public class Word {
	
	private String content;
	private List<Point> polygon;
	private double confidence;
	private Span span;
}

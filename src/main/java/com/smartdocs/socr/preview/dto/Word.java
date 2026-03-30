package com.smartdocs.socr.preview.dto;

import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class Word {
	
	private String content;
	private List<Double> polygon;
	private double confidence;
	private Span span;
}

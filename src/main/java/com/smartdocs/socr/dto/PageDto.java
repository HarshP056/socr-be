package com.smartdocs.socr.dto;

import java.util.List;

import lombok.Data;

@Data
public class PageDto {
	
	private int pageNumber;
	private float angle;
	private double width;
	private float height;
//	private List<Word> words;
//	private List<Line> lines;
//	private List<Span> spans;
	
}

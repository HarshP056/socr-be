package com.smartdocs.socr.preview.dto;

import java.util.List;

import lombok.Data;

@Data
public class PageDto {

	private int pageNumber;
	private double angle;
	private double width;
	private double height;
	private List<Word> words;
	private List<Line> lines;
	private List<Span> spans;

}

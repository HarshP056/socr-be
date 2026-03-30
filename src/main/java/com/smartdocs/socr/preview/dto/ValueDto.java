package com.smartdocs.socr.preview.dto;

import java.util.List;

import com.azure.ai.documentintelligence.models.BoundingRegion;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@NoArgsConstructor
@AllArgsConstructor
@Data
public class ValueDto {

	private String content;
//	private List<BoundingRegion> boundingRegions;
	//private List<Span> spans;
}

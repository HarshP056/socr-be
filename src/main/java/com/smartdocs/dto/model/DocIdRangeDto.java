package com.smartdocs.dto.model;

import lombok.Data;

@Data
public class DocIdRangeDto {
	
	private String id;
	private Long sequence;
	private Long seqStart;
	private Long seqEnd;
}

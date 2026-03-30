package com.smartdocs.socr.preview.dto;

import java.util.List;

import lombok.Data;

@Data
public class FinalResponse {

	private List<String> positionSignature;
	private List<Object> positionStamp;
	private boolean signature;
	private boolean stamp;

}

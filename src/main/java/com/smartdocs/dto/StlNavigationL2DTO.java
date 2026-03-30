package com.smartdocs.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class StlNavigationL2DTO {

	private String title;
	private long newCount;
	private long initCount;
	private long ocrCount;
	private long ocrCompletedCount;
	private long junkCount;
	private long processedCount;
	
}
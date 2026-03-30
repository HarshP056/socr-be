package com.smartdocs.dto;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class StlNavigationDTO {

	private long newCount;
	private long initCount;
	private long ocrCount;
	private long ocrCompletedCount;
	private long junkCount;
	private long processedCount;
	
	private List<StlNavigationL2DTO> level2;

	public List<StlNavigationL2DTO> getLevel2() {
		return level2;
	}
}
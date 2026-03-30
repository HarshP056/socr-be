package com.smartdocs.dto.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LicenseConfigDto {

	private String licenseKey;
	private Long totalPages;
	private Long pagesConsumed;
	private Long remainingPages;
	private String url;

}

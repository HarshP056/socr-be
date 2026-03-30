package com.smartdocs.model;

import org.springframework.data.annotation.Id;

import com.smartdocs.dto.model.LicenseConfigDto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LicenseConfig {
	
	public static final String LICENSE_ID = "LICENSE";

	@Id
	private String id;
	private String licenseKey;
	private Long totalPages;
	private Long pagesConsumed;
	private Long remainingPages;
	private boolean licensePageExhausted;
	private boolean alertTriggered;
	private String url;
	
	public LicenseConfig(LicenseConfigDto dto) {
		this.licenseKey = dto.getLicenseKey();
		this.totalPages = dto.getTotalPages();
		this.pagesConsumed = dto.getPagesConsumed();
		this.remainingPages = dto.getRemainingPages();
		this.url = dto.getUrl();
	}

}

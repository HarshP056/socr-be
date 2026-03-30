package com.smartdocs.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DashboardDto {
	
	private long totalInvoiceCount;
	private long totalConsumedPagesCount;
	private long totalRemainingPagesCount;
	private long totalLicensePagesCount;
	private long newCount;
	private long pageSeparationCount;
	private long dataRecognizationCount;
	private long ruleEngineCount;
	private long dataDerivationCount;
	private long verificationCount;
	private long processedCount;
	private long exceptionCount;
	
}

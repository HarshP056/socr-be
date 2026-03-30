package com.smartdocs.s1.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DiverseBusinessStatus {

	private Boolean isMinorityBusinessEnterprise;
	private Long minorityBusinessEnterpriseDate;
	
	private Boolean isWomenBusinessEnterprise;
	private Long womenBusinessEnterpriseDate;
	
	private Boolean isSmallBusinessEnterprise;
	private Long smallBusinessEnterpriseDate;
	
	private Boolean isVeteranBusinessEnterprise;
	private Long veteranBusinessEnterpriseDate;
	
	private Boolean isServiceBusinessEnterprise;
	private Long serviceBusinessEnterpriseDate;
	

}

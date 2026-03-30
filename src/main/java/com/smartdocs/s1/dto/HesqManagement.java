package com.smartdocs.s1.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class HesqManagement {
	
	private boolean integratedMangamentSystem;
	private boolean hseqIsoCertified;
	private boolean hsePolicy;
	private boolean fatality;
	private boolean lostTimeInjury;
	private boolean restrictedWorkCase;
	private boolean medicalTreatmentCase;
	private boolean environmentalImpactIncident;
	private boolean assetDamage;
	private boolean legalIncidentProcess;
	private String legalIncidentProcessName;
	private boolean departmentSafetyMangement;
	private String departmentSafetyMangementName;
	private boolean healthImpactSystem;
	private String healthImpactSystemName;
	private boolean asbestosFreeCertificate;
	private String isoCertifiedDes;
	private String freeCertificateDesc;

}

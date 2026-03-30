package com.smartdocs.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SmartkeyDTO {
	
	private String name;
	private String email;
	private String data;
	private String invoiceCategory;
	private String companyCode;
	private String pONumber;
	private String invoiceNumber;
	private String profileId;
	private String vehicleNumber;
	private String remarks;
	private String deliveryChallanNumb;
	private String plant;
	private String fiscalYear;
	private String vehicleEntryDate;
	private String vehicleEntryTime;
	private String challanDate;
	private String poChecked;
	private String vehicleRcChecked;
	private String invEwayBillsChecked;
	private String vehicleRoadWorthy;
	private String safetyInstructionGiven;
	private String vehiclePucChecked;
	private String vehicleInsuranceChecked;
	private String driverLicenseChecked;
	private String docId;
	private String workStationName;
		
}
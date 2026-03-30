package com.smartdocs.dto;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CustomDTO {

	private String name;
	private String email;
	private String data;
	private MultipartFile file;
	private List<MultipartFile> supportingDoc;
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
	private Long docId;
	private String workStationName;
	
}
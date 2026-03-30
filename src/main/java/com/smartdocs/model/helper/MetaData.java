package com.smartdocs.model.helper;

import java.time.ZonedDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class MetaData {

	private String plant;
	private String poNumber;
	private String invoiceNumber;
	private String vehicleNumber;
	private String remarks;
	private int fiscalYear;
	private ZonedDateTime challanDate;
	private boolean poChecked;
	private String invoiceCategory;
	private String companyCode;
	private String deliveryChallanNumb;
	private ZonedDateTime vehicleEntryDate;
	private boolean vehicleRcChecked;
	private boolean invEwayBillsChecked;
	private boolean vehicleRoadWorthy;
	private boolean safetyInstructionGiven;
	private boolean vehiclePucChecked;
	private boolean vehicleInsuranceChecked;
	private boolean driverLicenseChecked;
	private String workStationName;
}

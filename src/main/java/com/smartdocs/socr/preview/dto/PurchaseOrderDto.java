package com.smartdocs.socr.preview.dto;

import java.util.List;

import com.smartdocs.socr.model.helper.Amount;
import com.smartdocs.socr.model.helper.POitmHelper;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class PurchaseOrderDto {
	
	private String purchaseOrderNumber;
	private String PODesc;
	private String companyCode;
	private Amount amount;
	private String purchasingOrg;
	private String purchasingGroup;
	private String poType;
	private String paymentTerms;
	private String logicalSystem;
	private String contractNo;
	private String buyer;
	private String status;
	private String supplierId;
	private String supplierName;
	private String notes;
	private List<POitmHelper> poitms = null;

}

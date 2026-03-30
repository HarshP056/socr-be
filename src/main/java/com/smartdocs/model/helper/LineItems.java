package com.smartdocs.model.helper;

import java.time.ZonedDateTime;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class LineItems {

	private String poNumber;
	private String poLineNumber;
	private String poDesc;
	private String grnNo;
	private String sesNo;
	private String materialCode;
	private String materialGroup;
	private String materialDescription;
	private Double quantity;
	private String unitofmeasure;
	private double unitPrice;
	private double invUnitPrice;
	private double discountAmount;
	private double netAmount;
	private double tax;
	private double taxPercent;
	private double subTotal;
	private double total;
	private ZonedDateTime deliveryDate;

	private Address shipToAddress;
    
	private String glAccountCode;
	private String glAccountDesc;
	private String costCenter;
	private String costCenterDesc;
	private String wbsElement;
	private String wbsElementDesc;
	private String supplierPartNo;
	private String datesOfService;
	private String storageLocation;
	private String storageLocationDesc;
	private String itemText;
	private String fundNumber;
	private String assetCode;
	private String companyCode;
	private String companyCodeDesc;
	private String orderNumber;
	private String plant;
	private String plantDesc;
	private Long per;
	private String ioOrder;
	private Double grQuantity;
	private String unitOfMeasureDesc;
	private double freightAmount;
	private String lineNumber;
	private String debitOrCreditIndicator;
	private String assignmentNumber;
	private String text;
	private String taxCode;
	private String taxJurisdiction;
	private String segment;
	private String salesOrder;
	private String materialNumber;
	private String profitCenter;
	private boolean matched;
	private String deliveryNote;
	private String grsesLineNo;
	private String businessPlace;
	private String businessPlaceDesc;
	private String baseUOM;
	private String hsnCode;
	private String hsnCodeDesc;	
	private boolean isReturn;
	private String baseUOMDesc;
	private String taxCodeDesc;
	private String erpCode;
	private String poFreightVendor;
	private List<GRLines> grLines;
	private boolean grMatched;
	private String originalUOM;

}

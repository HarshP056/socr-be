package com.smartdocs.socr.model;

import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import com.smartdocs.model.helper.Address;
import com.smartdocs.model.helper.DocumentHelper;
import com.smartdocs.service.util.GeneralUtil;
import com.smartdocs.socr.dto.PurchaseOrderDto;
import com.smartdocs.socr.model.helper.Amount;
import com.smartdocs.socr.model.helper.POitmHelper;
import com.smartdocs.socr.xml.ADDRESS;
import com.smartdocs.socr.xml.PurchaseOrderHeaderData;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "purchaseorder")
public class PurchaseOrder {

	@Id
	private String id;
	private String purchaseOrderNumber;
	private String PODesc;
	private String companyCode;
	private ZonedDateTime deliveryDate;
	private Amount amount;
	private String purchasingOrg;
	private String purchasingGroup;
	private String poType;
	private ZonedDateTime poDate;
	private String paymentTerms;
	private String contractNo;
	private String buyer;
	private String status;
	private String requestor;
	private List<Address> remitToAddress = null;
	private List<Address> shipToAddress = null;
	private String supplierId;
	private String supplierName;
	private String logicalSystem;
	private String notes;
	private List<POitmHelper> poitms = null;
	private List<DocumentHelper> attachments = null;
	private List<DocumentHelper> originalDocuments = null;
	private boolean isupdate;
	private boolean bgExists;
	private boolean ldExists;
	private boolean retentionClause;
	private boolean hundi;
	private boolean billOFEntry;
	private boolean isUpdateSynchWithSAP;
	private String shipmentType;
	private boolean orderAcknowledged;
	private boolean sapOrderAcknowledged;
	private boolean notified;
	private boolean syncToAbby;
	private String companyGST;
	private String primaryPlant;
	private String systemType;
	private String poCategory;
	private double taxAmount;
	private ZonedDateTime validPeriod;
	private boolean blanketPo;
	private String department;
	private boolean hideAmount;
	private String vessalPrNo;
	private String poNcr;
	private String grfStatus;
	private Double allocatedBudget;
	private Double consumedBudget;
	private Double availableBudget;
	private boolean poGrn;

	public PurchaseOrder(PurchaseOrderDto purchaseOrderDto) {
		this.id = purchaseOrderDto.getPurchaseOrderNumber()+"_"+purchaseOrderDto.getLogicalSystem();
		this.purchaseOrderNumber = purchaseOrderDto.getPurchaseOrderNumber();
		this.PODesc = purchaseOrderDto.getPODesc();
		this.companyCode = purchaseOrderDto.getCompanyCode();
		this.deliveryDate = ZonedDateTime.now();
		this.amount = purchaseOrderDto.getAmount();
		this.purchasingOrg = purchaseOrderDto.getPurchasingOrg();
		this.purchasingGroup = purchaseOrderDto.getPurchasingGroup();
		this.poType = purchaseOrderDto.getPoType();
		this.poDate = ZonedDateTime.now();
		this.paymentTerms = purchaseOrderDto.getPaymentTerms();
		this.contractNo = purchaseOrderDto.getContractNo();
		this.buyer = purchaseOrderDto.getBuyer();
		this.status = purchaseOrderDto.getStatus();
		this.supplierId = purchaseOrderDto.getSupplierId();
		this.supplierName = purchaseOrderDto.getSupplierName();
		this.notes = purchaseOrderDto.getNotes();
		this.poitms = purchaseOrderDto.getPoitms();
	}
	
	public PurchaseOrder(PurchaseOrderHeaderData header, String logicalSystem) {
    	this.setDeliveryDate(GeneralUtil.longSAPStringtoZonedDateTime(header.DLVRY_DATE));
		this.setPoDate(GeneralUtil.longSAPStringtoZonedDateTime(header.PODATE));
		this.setId(header.PO + "_" + logicalSystem);
		this.setLogicalSystem(logicalSystem);
		this.setPurchaseOrderNumber(header.PO);
		this.setPODesc(header.PO_DESC);
		this.setPurchasingOrg(header.PORG);
		this.setPurchasingGroup(header.PGRP);
		this.setContractNo(header.RCONTRACT_NO);
		this.setPoType(header.POTYPE);
		this.setAmount(new Amount(header.PO_AMT, header.PO_CUR));
		this.setUpdateSynchWithSAP(true);
		this.setCompanyCode(header.CCODE);
		this.setPaymentTerms(header.PAY_TERMS);
		this.setRequestor(header.REQUESTOR);
		this.setStatus(header.STATUS);
		this.setSupplierId(header.SUPPLR_ID);
		this.setBuyer(header.BUYER);
		this.setCompanyGST(header.COMP_GST);
		this.bgExists = header.BG_EXISTS;
		this.retentionClause = header.RETENTION_CLAUSE;
		this.poCategory = header.PO_CATEGORY;
		this.ldExists = header.LD_EXISTS;
		if(header.TAX_AMT!=null)
		{
			this.setTaxAmount(header.TAX_AMT);
		}
		else {
			this.setTaxAmount(0.00);
		}
		List<Address> remitToAddress = null;
		if (header.RMT_ADDRESS != null && !header.RMT_ADDRESS.isEmpty()) {
			remitToAddress = new ArrayList<>();
			for (ADDRESS rmtAddress : header.RMT_ADDRESS) {
				remitToAddress.add(new Address(rmtAddress));
			}
		}
		this.setRemitToAddress(remitToAddress);
		List<Address> shpToAddress = null;
		if (header.SHP_ADDRESS != null && !header.SHP_ADDRESS.isEmpty()) {
			shpToAddress = new ArrayList<>();
			for (ADDRESS shpAddress : header.SHP_ADDRESS) {
				shpToAddress.add(new Address(shpAddress));
			}
		}
		this.setRemitToAddress(shpToAddress);
		this.setShipmentType(header.SHIPMENT_TYPE);
		if (header.ORDER_ACK_STATUS != null && header.ORDER_ACK_STATUS == true) {
			this.sapOrderAcknowledged = header.ORDER_ACK_STATUS;
		}
		this.notified = true;
		this.primaryPlant = header.PRIMARY_PLANT;
		this.poCategory=header.PO_CATEGORY;
		this.blanketPo=header.BLANKET_PO;
		this.validPeriod=GeneralUtil.longSAPStringtoZonedDateTime(header.VALID_PERIOD);
		if (StringUtils.isNotBlank(header.DEPARTMENT)) {
			this.department=header.DEPARTMENT;
		}
		this.hideAmount=header.HIDE_AMT == null ? false : header.HIDE_AMT;
		this.vessalPrNo = header.VESSEL_PR_NO;
		this.poNcr = header.PO_NCR;
		this.grfStatus = header.GRF_STATUS;
		this.allocatedBudget = header.ALLOCATED_BUDGET;
		this.consumedBudget = header.CONSUMED_BUDGET;
		this.availableBudget = header.AVAILABLE_BUDGET;
	}
}

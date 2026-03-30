package com.smartdocs.s1.model;


import java.time.ZonedDateTime;
import java.util.List;

import com.smartdocs.socr.dto.PurchaseOrderDto;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import com.smartdocs.model.helper.Address;
import com.smartdocs.model.helper.DocumentHelper;
import com.smartdocs.socr.model.helper.Amount;
import com.smartdocs.socr.model.helper.POitmHelper;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@Document(collection = "purchaseorder")
@NoArgsConstructor
@AllArgsConstructor
public class PurchaseOrder {

	public static final String STATUS_OPEN = "Open";
	public static final String STATUS_CLOSE = "Closed";

	@Id
	private String id;

	@Field("purchaseOrderNumber")
	private String purchaseOrderNumber;
	@Field("PODesc")
	private String poDesc;

	@Field("companycode")
	private String companyCode;

	@Field("deliverydate")
	private ZonedDateTime deliveryDate;

	@Field("amount")
	private Amount amount;

	@Field("purchasingOrg")
	private String purchasingOrg;

	@Field("purchasingGroup")
	private String purchasingGroup;

	@Field("poType")
	private String poType;

	@Field("poDate")
	private ZonedDateTime poDate;

	@Field("paymentTerms")
	private String paymentTerms;

	@Field("contractNo")
	private String contractNo;

	@Field("buyer")
	private String buyer;

	@Field("status")
	private String status;

	@Field("requestor")
	private String requestor;

	@Field("remittoaddress")
	private List<Address> remitToAddress = null;

	@Field("shiptoaddress")
	private List<Address> shipToAddress = null;

	@Field("supplierId")
	private String supplierId;
	
	private boolean synapseSyncStatus;

	private String supplierName;

	@Field("notes")
	private String notes;

	private List<DocumentHelper> attachments = null;
	private List<DocumentHelper> originalDocuments = null;
	private List<POitmHelper> poitms = null;

	@Field("isupdate")
	private boolean isUpdate;
	
	private boolean bgExists;
	private boolean hundi;
	private boolean billOFEntry;
	private boolean ldExists;
	private boolean retentionClause;

	@Field("isUpdateSynchWithSAP")
	private boolean isUpdateSynchWithSAP;

	private String shipmentType;

	private boolean orderAcknowledged;
	private ZonedDateTime orderAcknowledgedDate;
	
	private boolean sapOrderAcknowledged;
	private ZonedDateTime sapOrderAcknowledgedDate;

	private String purchasingOrgDesc;

	private String purchasingGroupDesc;
    
	private String paymentTermsDesc;
	
	private String statusDesc;
	
	private boolean notified;
	
	private String logicalSystem;
	private String logicalSystemDesc;
	private String clientId;
	private String companyGST;
	private String taxCode;
	private double taxAmount;
	private boolean syncToAbby;
	private String primaryPlant;
	private boolean grnRequired;
	private String porRequestId;
	
	private String prrRequestId;
	private boolean blanketPo;
	private String poCategory;
	private ZonedDateTime validPeriod;
	private String department;
	private boolean syncToSocr;
	private boolean hideAmount;
	private String vessalPrNo;
	private String poNcr;
	private String grfStatus;
	private Double allocatedBudget;
	private Double consumedBudget;
	private Double availableBudget;
	private boolean poGrn;
	private boolean syncToSOCR;
		
	public PurchaseOrder(String purchaseOrderNumber, String logicalSystem) {
		this.purchaseOrderNumber = purchaseOrderNumber;
		this.logicalSystem = logicalSystem;
	}

	public PurchaseOrder(PurchaseOrderDto purchaseOrderDto) {
		this.id = purchaseOrderDto.getPurchaseOrderNumber()+"_"+purchaseOrderDto.getLogicalSystem();
		this.purchaseOrderNumber = purchaseOrderDto.getPurchaseOrderNumber();
		this.poDesc = purchaseOrderDto.getPODesc();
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

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getPurchaseOrderNumber() {
		return purchaseOrderNumber;
	}

	public void setPurchaseOrderNumber(String purchaseOrderNumber) {
		this.purchaseOrderNumber = purchaseOrderNumber;
	}

	public String getCompanyCode() {
		return companyCode;
	}

	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}

	public ZonedDateTime getDeliveryDate() {
		return deliveryDate;
	}

	public void setDeliveryDate(ZonedDateTime deliveryDate) {
		this.deliveryDate = deliveryDate;
	}

	public String getPurchasingOrg() {
		return purchasingOrg;
	}

	public void setPurchasingOrg(String purchasingOrg) {
		this.purchasingOrg = purchasingOrg;
	}

	public String getPurchasingGroup() {
		return purchasingGroup;
	}

	public void setPurchasingGroup(String purchasingGroup) {
		this.purchasingGroup = purchasingGroup;
	}

	public String getPoType() {
		return poType;
	}

	public void setPoType(String poType) {
		this.poType = poType;
	}

	public ZonedDateTime getPoDate() {
		return poDate;
	}

	public void setPoDate(ZonedDateTime poDate) {
		this.poDate = poDate;
	}

	public String getPaymentTerms() {
		return paymentTerms;
	}

	public void setPaymentTerms(String paymentTerms) {
		this.paymentTerms = paymentTerms;
	}

	public String getContractNo() {
		return contractNo;
	}

	public void setContractNo(String contractNo) {
		this.contractNo = contractNo;
	}

	public String getBuyer() {
		return buyer;
	}

	public void setBuyer(String buyer) {
		this.buyer = buyer;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getRequestor() {
		return requestor;
	}

	public void setRequestor(String requestor) {
		this.requestor = requestor;
	}

	public List<Address> getRemitToAddress() {
		return remitToAddress;
	}

	public void setRemitToAddress(List<Address> remitToAddress) {
		this.remitToAddress = remitToAddress;
	}

	public List<Address> getShipToAddress() {
		return shipToAddress;
	}

	public void setShipToAddress(List<Address> shipToAddress) {
		this.shipToAddress = shipToAddress;
	}

	public String getSupplierId() {
		return supplierId;
	}

	public void setSupplierId(String supplierId) {
		this.supplierId = supplierId;
	}

	public List<DocumentHelper> getAttachments() {
		return attachments;
	}

	public void setAttachments(List<DocumentHelper> attachments) {
		this.attachments = attachments;
	}

	public List<POitmHelper> getPoitms() {
		return poitms;
	}

	public void setPoitms(List<POitmHelper> poitms) {
		this.poitms = poitms;
	}

	public boolean isUpdate() {
		return isUpdate;
	}

	public void setUpdate(boolean isUpdate) {
		this.isUpdate = isUpdate;
	}

	public boolean isUpdateSynchWithSAP() {
		return isUpdateSynchWithSAP;
	}

	public void setUpdateSynchWithSAP(boolean isUpdateSynchWithSAP) {
		this.isUpdateSynchWithSAP = isUpdateSynchWithSAP;
	}

	public Amount getAmount() {
		return amount;
	}

	public void setAmount(Amount amount) {
		this.amount = amount;
	}

	public List<DocumentHelper> getOriginalDocuments() {
		return originalDocuments;
	}

	public void setOriginalDocuments(List<DocumentHelper> originalDocuments) {
		this.originalDocuments = originalDocuments;
	}

	public String getShipmentType() {
		return shipmentType;
	}

	public void setShipmentType(String shipmentType) {
		this.shipmentType = shipmentType;
	}

	public String getPoDesc() {
		return poDesc;
	}

	public void setPoDesc(String poDesc) {
		this.poDesc = poDesc;
	}

	public boolean isOrderAcknowledged() {
		return orderAcknowledged;
	}

	public void setOrderAcknowledged(boolean orderAcknowledged) {
		this.orderAcknowledged = orderAcknowledged;
	}

	public String getSupplierName() {
		return supplierName;
	}

	public void setSupplierName(String supplierName) {
		this.supplierName = supplierName;
	}

	public String getPoCategory() {
		return poCategory;
	}

	public void setPoCategory(String poCategory) {
		this.poCategory = poCategory;
	}

	public String getPurchasingOrgDesc() {
		return purchasingOrgDesc;
	}

	public void setPurchasingOrgDesc(String purchasingOrgDesc) {
		this.purchasingOrgDesc = purchasingOrgDesc;
	}

	public String getPurchasingGroupDesc() {
		return purchasingGroupDesc;
	}

	public void setPurchasingGroupDesc(String purchasingGroupDesc) {
		this.purchasingGroupDesc = purchasingGroupDesc;
	}

	public ZonedDateTime getOrderAcknowledgedDate() {
		return orderAcknowledgedDate;
	}

	public void setOrderAcknowledgedDate(ZonedDateTime orderAcknowledgedDate) {
		this.orderAcknowledgedDate = orderAcknowledgedDate;
	}

	public String getStatusDesc() {
		return statusDesc;
	}

	public void setStatusDesc(String statusDesc) {
		this.statusDesc = statusDesc;
	}

	public boolean isSapOrderAcknowledged() {
		return sapOrderAcknowledged;
	}

	public ZonedDateTime getSapOrderAcknowledgedDate() {
		return sapOrderAcknowledgedDate;
	}

	public void setSapOrderAcknowledged(boolean sapOrderAcknowledged) {
		this.sapOrderAcknowledged = sapOrderAcknowledged;
	}

	public void setSapOrderAcknowledgedDate(ZonedDateTime sapOrderAcknowledgedDate) {
		this.sapOrderAcknowledgedDate = sapOrderAcknowledgedDate;
	}

	public boolean isNotified() {
		return notified;
	}

	public void setNotified(boolean notified) {
		this.notified = notified;
	}

	public String getLogicalSystem() {
		return logicalSystem;
	}

	public void setLogicalSystem(String logicalSystem) {
		this.logicalSystem = logicalSystem;
	}

	public String getTaxCode() {
		return taxCode;
	}

	public void setTaxCode(String taxCode) {
		this.taxCode = taxCode;
	}

	public double getTaxAmount() {
		return taxAmount;
	}

	public void setTaxAmount(double taxAmount) {
		this.taxAmount = taxAmount;
	}

	public String getPaymentTermsDesc() {
		return paymentTermsDesc;
	}

	public void setPaymentTermsDesc(String paymentTermsDesc) {
		this.paymentTermsDesc = paymentTermsDesc;
	}

	public boolean isSyncToAbby() {
		return syncToAbby;
	}

	public void setSyncToAbby(boolean syncToAbby) {
		this.syncToAbby = syncToAbby;
	}

	public String getClientId() {
		return clientId;
	}

	public void setClientId(String clientId) {
		this.clientId = clientId;
	}

	public boolean isBgExists() {
		return bgExists;
	}

	public void setBgExists(boolean bgExists) {
		this.bgExists = bgExists;
	}

	public boolean isLdExists() {
		return ldExists;
	}

	public void setLdExists(boolean ldExists) {
		this.ldExists = ldExists;
	}

	public boolean isRetentionClause() {
		return retentionClause;
	}

	public void setRetentionClause(boolean retentionClause) {
		this.retentionClause = retentionClause;
	}

	public String getLogicalSystemDesc() {
		return logicalSystemDesc;
	}

	public void setLogicalSystemDesc(String logicalSystemDesc) {
		this.logicalSystemDesc = logicalSystemDesc;
	}

	public String getNotes() {
		return notes;
	}

	public void setNotes(String notes) {
		this.notes = notes;
	}

	public boolean isHundi() {
		return hundi;
	}

	public void setHundi(boolean hundi) {
		this.hundi = hundi;
	}

	public boolean isBillOFEntry() {
		return billOFEntry;
	}

	public void setBillOFEntry(boolean billOFEntry) {
		this.billOFEntry = billOFEntry;
	}

	public String getCompanyGST() {
		return companyGST;
	}

	public void setCompanyGST(String companyGST) {
		this.companyGST = companyGST;
	}

	public String getPrimaryPlant() {
		return primaryPlant;
	}

	public void setPrimaryPlant(String primaryPlant) {
		this.primaryPlant = primaryPlant;
	}

	public boolean isSynapseSyncStatus() {
		return synapseSyncStatus;
	}

	public void setSynapseSyncStatus(boolean synapseSyncStatus) {
		this.synapseSyncStatus = synapseSyncStatus;
	}

	public boolean isGrnRequired() {
		return grnRequired;
	}

	public void setGrnRequired(boolean grnRequired) {
		this.grnRequired = grnRequired;
	}

	public String getPorRequestId() {
		return porRequestId;
	}

	public void setPorRequestId(String porRequestId) {
		this.porRequestId = porRequestId;
	}

	public String getPrrRequestId() {
		return prrRequestId;
	}

	public void setPrrRequestId(String prrRequestId) {
		this.prrRequestId = prrRequestId;
	}

	public boolean isBlanketPo() {
		return blanketPo;
	}

	public void setBlanketPo(boolean blanketPo) {
		this.blanketPo = blanketPo;
	}

	public ZonedDateTime getValidPeriod() {
		return validPeriod;
	}

	public void setValidPeriod(ZonedDateTime validPeriod) {
		this.validPeriod = validPeriod;
	}

	public String getDepartment() {
		return department;
	}

	public void setDepartment(String department) {
		this.department = department;
	}

	public boolean isSyncToSocr() {
		return syncToSocr;
	}

	public void setSyncToSocr(boolean syncToSocr) {
		this.syncToSocr = syncToSocr;
	}

	public String getVessalPrNo() {
		return vessalPrNo;
	}

	public void setVessalPrNo(String vessalPrNo) {
		this.vessalPrNo = vessalPrNo;
	}

	public String getPoNcr() {
		return poNcr;
	}

	public void setPoNcr(String poNcr) {
		this.poNcr = poNcr;
	}

	public Double getAllocatedBudget() {
		return allocatedBudget;
	}

	public void setAllocatedBudget(Double allocatedBudget) {
		this.allocatedBudget = allocatedBudget;
	}

	public String getGrfStatus() {
		return grfStatus;
	}

	public void setGrfStatus(String grfStatus) {
		this.grfStatus = grfStatus;
	}

	public Double getConsumedBudget() {
		return consumedBudget;
	}

	public void setConsumedBudget(Double consumedBudget) {
		this.consumedBudget = consumedBudget;
	}

	public Double getAvailableBudget() {
		return availableBudget;
	}

	public void setAvailableBudget(Double availableBudget) {
		this.availableBudget = availableBudget;
	}

	public boolean isPoGrn() {
		return poGrn;
	}

	public void setPoGrn(boolean poGrn) {
		this.poGrn = poGrn;
	}

	public boolean isHideAmount() {
		return hideAmount;
	}

	public void setHideAmount(boolean hideAmount) {
		this.hideAmount = hideAmount;
	}

	public boolean isSyncToSOCR() {
		return syncToSOCR;
	}

	public void setSyncToSOCR(boolean syncToSOCR) {
		this.syncToSOCR = syncToSOCR;
	}
	
	
}

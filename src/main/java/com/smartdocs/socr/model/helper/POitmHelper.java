package com.smartdocs.socr.model.helper;

import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.List;

import com.smartdocs.model.helper.Address;
import com.smartdocs.service.util.GeneralUtil;
import com.smartdocs.socr.xml.POConditionalLines;
import com.smartdocs.socr.xml.POItm;

public class POitmHelper {

	private Integer PO_LNE;
	private String MAT_CODE;
	private String MAT_DES;
	private Double PO_QTY;
	private Double OC_QTY;
	private String PO_UOM;
	private Double PO_UNT_PRCE;
	private String PLANT;
	private String SPARTNO;
	private String SLOCATION;
	private String storageLocationDesc;
	private ZonedDateTime DLVRY_DATE;
	private Address shipToAddress;
	private boolean grnRequired;
	private String manuFactorePartNo;
	private Double Original_OTY;
	private Double grQuantity;
	private ZonedDateTime ackDeliveryDate;
	private String plantDesc;
	private String PO_UOMDesc;
	
	private String perUOM;
	private Long per;
	private Double netValue;
	private Double pendingTolerance ;
	private boolean deleted;
    private double freightAmount;
    private double taxAmount;
    private boolean DELIVERY_COMP_IND;
    private String taxCode;
    private String itemCategory;
    private String itemCategoryDesc;
    private String HSN_CODE;
    private double taxPercentage;
    private boolean advPayExist;
	private List<POConditionalLine> poConditionalLines;
	private String glAccount;
	private String costCenter;
	public POitmHelper() {
		super();
	}
	
	public POitmHelper(POItm item) {
		super();
		this.PO_LNE=item.PO_LNE;
		this.MAT_CODE=item.MAT_CODE;
		this.MAT_DES=item.MAT_DES;
		this.PO_QTY=item.PO_QTY;
		this.PO_UOM=item.PO_UOM;
		this.freightAmount=item.FRGHT_AMT;
		this.PO_UNT_PRCE=item.PO_UNT_PRCE;
		this.PLANT=item.PLANT;
		this.taxAmount = item.TAX_AMT;
		this.DELIVERY_COMP_IND = item.DELIVERY_COMP_IND;
		this.SPARTNO=item.SPARTNO;
		this.SLOCATION=item.SLOCATION;
		this.DLVRY_DATE=GeneralUtil.longSAPStringtoZonedDateTime(item.DLVRY_DATE);
		if(item.SHIP_TO_ADDRESS!=null)
			this.shipToAddress=new Address(item.SHIP_TO_ADDRESS);
		this.grnRequired=item.GRN_REQUIRED;
		this.manuFactorePartNo=item.MNFC_PART;
		this.per=item.PER;
		this.perUOM=item.PER_UOM;
		this.netValue=item.NET_VALUE;
		this.deleted=item.DELETED;
		this.taxCode=item.TAX_CODE;
		this.HSN_CODE = item.HSN_CODE;
		this.taxPercentage=item.TAX_PRCNTG;
		this.itemCategory=item.ITM_CAT;
		this.itemCategoryDesc=item.ITM_CAT_DES;
		this.advPayExist=item.ADV_PAY_EXIST;
		List<POConditionalLine> lines = null;
		if(item.PO_CONDITIONAL_LINES != null && !item.PO_CONDITIONAL_LINES.isEmpty()) {
			lines = new ArrayList<>();
			for (POConditionalLines po : item.PO_CONDITIONAL_LINES) {
				lines.add(new POConditionalLine(po));
			}
		}
		this.setPoConditionalLines(lines);
	}
	

	public Integer getPO_LNE() {
		return PO_LNE;
	}

	public void setPO_LNE(Integer pO_LNE) {
		PO_LNE = pO_LNE;
	}

	public String getMAT_CODE() {
		return MAT_CODE;
	}

	public void setMAT_CODE(String mAT_CODE) {
		MAT_CODE = mAT_CODE;
	}

	public String getMAT_DES() {
		return MAT_DES;
	}

	public void setMAT_DES(String mAT_DES) {
		MAT_DES = mAT_DES;
	}

	public Double getPO_QTY() {
		return PO_QTY;
	}

	public void setPO_QTY(Double pO_QTY) {
		PO_QTY = pO_QTY;
	}

	public String getPO_UOM() {
		return PO_UOM;
	}

	public void setPO_UOM(String pO_UOM) {
		PO_UOM = pO_UOM;
	}

	public Double getPO_UNT_PRCE() {
		return PO_UNT_PRCE;
	}

	public void setPO_UNT_PRCE(Double pO_UNT_PRCE) {
		PO_UNT_PRCE = pO_UNT_PRCE;
	}

	public ZonedDateTime getDLVRY_DATE() {
		return DLVRY_DATE;
	}

	public void setDLVRY_DATE(ZonedDateTime dLVRY_DATE) {
		DLVRY_DATE = dLVRY_DATE;
	}

	public String getPLANT() {
		return PLANT;
	}

	public void setPLANT(String pLANT) {
		PLANT = pLANT;
	}

	public String getSPARTNO() {
		return SPARTNO;
	}

	public void setSPARTNO(String sPARTNO) {
		SPARTNO = sPARTNO;
	}

	public String getSLOCATION() {
		return SLOCATION;
	}

	public void setSLOCATION(String sLOCATION) {
		SLOCATION = sLOCATION;
	}

	public Address getShipToAddress() {
		return shipToAddress;
	}

	public void setShipToAddress(Address shipToAddress) {
		this.shipToAddress = shipToAddress;
	}

	public Double getOC_QTY() {
		return OC_QTY;
	}

	public void setOC_QTY(Double oC_QTY) {
		OC_QTY = oC_QTY;
	}

	public boolean isGrnRequired() {
		return grnRequired;
	}

	public void setGrnRequired(boolean grnRequired) {
		this.grnRequired = grnRequired;
	}

	public String getManuFactorePartNo() {
		return manuFactorePartNo;
	}

	public void setManuFactorePartNo(String manuFactorePartNo) {
		this.manuFactorePartNo = manuFactorePartNo;
	}

	public Double getOriginal_OTY() {
		return Original_OTY;
	}

	public void setOriginal_OTY(Double original_OTY) {
		Original_OTY = original_OTY;
	}

	public String getStorageLocationDesc() {
		return storageLocationDesc;
	}

	public void setStorageLocationDesc(String storageLocationDesc) {
		this.storageLocationDesc = storageLocationDesc;
	}

	public Double getGrQuantity() {
		return grQuantity;
	}

	public void setGrQuantity(Double grQuantity) {
		this.grQuantity = grQuantity;
	}

	public ZonedDateTime getAckDeliveryDate() {
		return ackDeliveryDate;
	}

	public void setAckDeliveryDate(ZonedDateTime ackDeliveryDate) {
		this.ackDeliveryDate = ackDeliveryDate;
	}

	public String getPlantDesc() {
		return plantDesc;
	}

	public void setPlantDesc(String plantDesc) {
		this.plantDesc = plantDesc;
	}

	public String getPO_UOMDesc() {
		return PO_UOMDesc;
	}

	public void setPO_UOMDesc(String pO_UOMDesc) {
		PO_UOMDesc = pO_UOMDesc;
	}

	public Long getPer() {
		return per;
	}

	public Double getNetValue() {
		return netValue;
	}

	public void setPer(Long per) {
		this.per = per;
	}

	public void setNetValue(Double netValue) {
		this.netValue = netValue;
	}

	public String getPerUOM() {
		return perUOM;
	}

	public void setPerUOM(String perUOM) {
		this.perUOM = perUOM;
	}

	public Double getPendingTolerance() {
		return pendingTolerance;
	}

	public void setPendingTolerance(Double pendingTolerance) {
		this.pendingTolerance = pendingTolerance;
	}

	public boolean isDeleted() {
		return deleted;
	}

	public void setDeleted(boolean deleted) {
		this.deleted = deleted;
	}

	public double getFreightAmount() {
		return freightAmount;
	}

	public void setFreightAmount(double freightAmount) {
		this.freightAmount = freightAmount;
	}

	public double getTaxAmount() {
		return taxAmount;
	}

	public void setTaxAmount(double taxAmount) {
		this.taxAmount = taxAmount;
	}

	public boolean isDELIVERY_COMP_IND() {
		return DELIVERY_COMP_IND;
	}

	public void setDELIVERY_COMP_IND(boolean dELIVERY_COMP_IND) {
		DELIVERY_COMP_IND = dELIVERY_COMP_IND;
	}

	public String getTaxCode() {
		return taxCode;
	}

	public void setTaxCode(String taxCode) {
		this.taxCode = taxCode;
	}

	public String getItemCategory() {
		return itemCategory;
	}

	public void setItemCategory(String itemCategory) {
		this.itemCategory = itemCategory;
	}

	public String getItemCategoryDesc() {
		return itemCategoryDesc;
	}

	public void setItemCategoryDesc(String itemCategoryDesc) {
		this.itemCategoryDesc = itemCategoryDesc;
	}

	public String getHSN_CODE() {
		return HSN_CODE;
	}

	public void setHSN_CODE(String hSN_CODE) {
		HSN_CODE = hSN_CODE;
	}

	public double getTaxPercentage() {
		return taxPercentage;
	}

	public void setTaxPercentage(double taxPercentage) {
		this.taxPercentage = taxPercentage;
	}

	public boolean isAdvPayExist() {
		return advPayExist;
	}

	public void setAdvPayExist(boolean advPayExist) {
		this.advPayExist = advPayExist;
	}

	public List<POConditionalLine> getPoConditionalLines() {
		return poConditionalLines;
	}

	public void setPoConditionalLines(List<POConditionalLine> poConditionalLines) {
		this.poConditionalLines = poConditionalLines;
	}

	@Override
	public String toString() {
		return "POitmHelper [PO_LNE=" + PO_LNE + ", MAT_CODE=" + MAT_CODE + ", MAT_DES=" + MAT_DES + ", PO_QTY="
				+ PO_QTY + ", OC_QTY=" + OC_QTY + ", PO_UOM=" + PO_UOM + ", PO_UNT_PRCE=" + PO_UNT_PRCE + ", PLANT="
				+ PLANT + ", SPARTNO=" + SPARTNO + ", SLOCATION=" + SLOCATION + ", storageLocationDesc="
				+ storageLocationDesc + ", DLVRY_DATE=" + DLVRY_DATE + ", shipToAddress=" + shipToAddress
				+ ", grnRequired=" + grnRequired + ", manuFactorePartNo=" + manuFactorePartNo + ", Original_OTY="
				+ Original_OTY + ", grQuantity=" + grQuantity + ", ackDeliveryDate=" + ackDeliveryDate + ", plantDesc="
				+ plantDesc + ", PO_UOMDesc=" + PO_UOMDesc + ", perUOM=" + perUOM + ", per=" + per + ", netValue="
				+ netValue + ", pendingTolerance=" + pendingTolerance + ", deleted=" + deleted + ", freightAmount="
				+ freightAmount + ", taxAmount=" + taxAmount + ", DELIVERY_COMP_IND=" + DELIVERY_COMP_IND + ", taxCode="
				+ taxCode + ", itemCategory=" + itemCategory + ", itemCategoryDesc=" + itemCategoryDesc + ", HSN_CODE="
				+ HSN_CODE + ", taxPercentage=" + taxPercentage + ", advPayExist=" + advPayExist
				+ ", poConditionalLines=" + poConditionalLines + "]";
	}


	public String getGlAccount() {
		return glAccount;
	}

	public void setGlAccount(String glAccount) {
		this.glAccount = glAccount;
	}

	public String getCostCenter() {
		return costCenter;
	}

	public void setCostCenter(String costCenter) {
		this.costCenter = costCenter;
	}
}

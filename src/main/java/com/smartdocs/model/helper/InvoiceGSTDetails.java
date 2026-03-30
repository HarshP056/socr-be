package com.smartdocs.model.helper;

import com.fasterxml.jackson.annotation.JsonIgnoreType;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreType
public class InvoiceGSTDetails {

	@JsonProperty("SellerGstin")
	private String sellerGstin;
	
	@JsonProperty("BuyerGstin")
	private String buyerGstin;
	
	@JsonProperty("DocNo")
    private String docNo;
	
	@JsonProperty("DocTyp")
	private String docTyp;
	
	@JsonProperty("DocDt")
	private String docDt;
	
	@JsonProperty("TotInvVal")
	private Double totInvVal;
	
	@JsonProperty("ItemCnt")
	private int itemCnt;
	
	@JsonProperty("MainHsnCode")
	private String mainHsnCode;
	
	@JsonProperty("Irn")
	private Object irn;
	
	@JsonProperty("IrnDt")
	private String irnDt;

	public String getSellerGstin() {
		return sellerGstin;
	}

	public void setSellerGstin(String sellerGstin) {
		this.sellerGstin = sellerGstin;
	}

	public String getBuyerGstin() {
		return buyerGstin;
	}

	public void setBuyerGstin(String buyerGstin) {
		this.buyerGstin = buyerGstin;
	}

	public String getDocNo() {
		return docNo;
	}

	public void setDocNo(String docNo) {
		this.docNo = docNo;
	}

	public String getDocTyp() {
		return docTyp;
	}

	public void setDocTyp(String docTyp) {
		this.docTyp = docTyp;
	}

	public String getDocDt() {
		return docDt;
	}

	public void setDocDt(String docDt) {
		this.docDt = docDt;
	}

	public Double getTotInvVal() {
		return totInvVal;
	}

	public void setTotInvVal(Double totInvVal) {
		this.totInvVal = totInvVal;
	}

	public int getItemCnt() {
		return itemCnt;
	}

	public void setItemCnt(int itemCnt) {
		this.itemCnt = itemCnt;
	}

	public String getMainHsnCode() {
		return mainHsnCode;
	}

	public void setMainHsnCode(String mainHsnCode) {
		this.mainHsnCode = mainHsnCode;
	}

	public Object getIrn() {
		return irn;
	}

	public void setIrn(Object irn) {
		this.irn = irn;
	}

	public String getIrnDt() {
		return irnDt;
	}

	public void setIrnDt(String irnDt) {
		this.irnDt = irnDt;
	}

	@Override
	public String toString() {
		return "InvoiceGSTDetails [sellerGstin=" + sellerGstin + ", buyerGstin=" + buyerGstin + ", docNo=" + docNo
				+ ", docTyp=" + docTyp + ", docDt=" + docDt + ", totInvVal=" + totInvVal + ", itemCnt=" + itemCnt
				+ ", mainHsnCode=" + mainHsnCode + ", irn=" + irn + ", irnDt=" + irnDt + "]";
	}

	public InvoiceGSTDetails() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
	
}

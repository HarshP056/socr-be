package com.smartdocs.erp.xml;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "LINES")
public class InvoiceLineItem {
	
	@XmlElement
	public Double QTY;
	
	@XmlElement
	public Double UNT_PRCE;
	
	@XmlElement
	public String COMPANY_CODE;
	
	@XmlElement
	public String ASSET_CODE;
	
	@XmlElement
	public String ORDER_NUMBER;
	
	@XmlElement
	public String DEBIT_CREDIT_INDICATOR;
	
	@XmlElement
	public String GL_ACC_NO;
	
	@XmlElement
	public String GL_ACC_DESC;
	
	@XmlElement
	public String COST_CENTER;
	
	@XmlElement
	public String COST_CENTER_DESC;
	
	@XmlElement
	public String WBS_ELEMENT_NO;
	
	@XmlElement
	public String ITEM_TEXT;
	
	@XmlElement
	public String FUND_NO;
	
	@XmlElement
	public String BUSINESS_PLACE;
	
	@XmlElement
	public String BUSINESS_PLACE_DESC;
	
	@XmlElement
	public String BASE_UOM;
	
	@XmlElement
	public String BASE_UOM_DESC;
	
	@XmlElement
	public String TAXCODE;
	
	@XmlElement
	public Double TAX_AMT;
	
	@XmlElement
	public String HSN_CODE;
	
	@XmlElement
	public String HSN_DESC;
	
	@XmlElement
	public String DATES_OF_SERVICE;

}

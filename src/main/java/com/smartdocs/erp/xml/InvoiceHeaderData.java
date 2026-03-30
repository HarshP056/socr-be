package com.smartdocs.erp.xml;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "INVOICE_HDATA")
public class InvoiceHeaderData {

	@XmlElement(name = "SYSTEM_ID")
	public String SYSTEM_ID;

	@XmlElement(name = "CLIENT_ID")
	public String CLIENT_ID;
	
	@XmlElement(name = "SSP_INVOICE_NO")
	public String SSP_INVOICE_NO;

	@XmlElement(name = "VENDOR_INV_REFNO")
	public String VENDOR_INV_REFNO;

	@XmlElement(name = "CHANNEL")
	public String CHANNEL;

	@XmlElement(name = "CREDIT_MEMO")
	public boolean CREDIT_MEMO;

	@XmlElement(name = "SUPPLIER_ID")
	public String SUPPLIER_ID;
	
	@XmlElement(name = "SUPPLIER")
	public String SUPPLIER;

	@XmlElement(name = "INV_DATE")
	public String INV_DATE;

	@XmlElement(name = "PO_NUMBER")
	public String PO_NUMBER;
	
	@XmlElement(name = "CREATED_DATE")
	public String CREATED_DATE;

	@XmlElement(name = "CREATED_TIME")
	public String CREATED_TIME;
	
	@XmlElement(name = "CURRENCY")
	public String CURRENCY;

	@XmlElement(name = "SAP_INVOICE_NO")
	public String SAP_INVOICE_NO;

	@XmlElement(name = "YEAR")
	public String YEAR;
	
	@XmlElement(name = "INV_AMOUNT")
	public Double INV_AMOUNT;

}

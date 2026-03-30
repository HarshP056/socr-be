package com.smartdocs.socr.xml;

import java.util.List;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlElementWrapper;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "COMPANY_DATA")
public class VendorCompanyData {
	
	@XmlElement(name = "COMPANY_CODE")
	public String COMPANY_CODE;
	
	@XmlElement(name = "PAYMENT_TERM")
	public String PAYMENT_TERM;
	
	@XmlElement(name = "PAYMENT_BLOCK")
	public boolean PAYMENT_BLOCK;
	
	@XmlElementWrapper(name = "TAX_DATA")
	@XmlElement(name = "TAX")
	public List<WithHoldingTaxXml> TAX;
}

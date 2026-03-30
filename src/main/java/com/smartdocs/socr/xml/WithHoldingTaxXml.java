package com.smartdocs.socr.xml;

import jakarta.xml.bind.annotation.XmlElement;

public class WithHoldingTaxXml {

	@XmlElement
	public String WTH_HLDNG_TAX_TYPE;
	
	@XmlElement
	public String WTH_HLDNG_TAX;
	
	@XmlElement
	public String WTH_HLDNG_TAX_DESC;
	
	@XmlElement
	public String WTH_HLDNG_TAX_TYPE_DESC;
	
}

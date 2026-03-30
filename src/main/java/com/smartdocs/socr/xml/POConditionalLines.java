package com.smartdocs.socr.xml;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "PO_COND_LINE")
public class POConditionalLines {

	@XmlElement
	public String PO_COND;
	
	@XmlElement
	public String PO_COND_DESC;
	
	@XmlElement
	public String PO_COND_CALTYPE;
	
	@XmlElement
	public Double PO_COND_BASEAMT;
	
	@XmlElement
	public Double PO_COND_RATE;

	@XmlElement
	public Double PO_COND_AMT;
	
	@XmlElement
	public String PO_FRIEGHT_VENDOR;

}

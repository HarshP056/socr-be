package com.smartdocs.socr.xml;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "DIVERSE_BUSINESS")
public class SelectedDiverseBuisnessXML {

	@XmlElement(name = "REF_ID")
	public String REF_ID;

	@XmlElement(name = "DBE")
	public String dbe;
	
	@XmlElement(name = "DBE_DES")
	public String DBE_DES;
	
	@XmlElement(name = "DOC_TYPE")
	public String DOC_TYPE;
	
	@XmlElement(name = "EXPIRATION_DATE")
	public String EXPIRATION_DATE;
	
	public SelectedDiverseBuisnessXML() {
		super();
	}
	
	public SelectedDiverseBuisnessXML(String refId, String dbe,String docType, String expirationDate) {
		super();
		this.REF_ID = refId;
		this.dbe = dbe;
		this.DOC_TYPE=docType;
		this.EXPIRATION_DATE=expirationDate;
	}

}

package com.smartdocs.socr.xml;

import java.util.List;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlElementWrapper;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "PO_DATA")
public class PurchaseOrderData {
	
	@XmlElement(name = "HEADER")
	public PurchaseOrderHeaderData HEADER;

	@XmlElementWrapper(name = "ATTCHMNTS")
	@XmlElement(name = "ATTCHMNT")
	public List<Attachments> ATTCHMNTS;
	
	@XmlElementWrapper(name = "LINEITEMS")
	@XmlElement(name = "LINEITEM")
	public List<POItm> PO_ITMS;
	
	@XmlElementWrapper(name = "ORIGINAL_DOCUMENTS")
	@XmlElement(name = "ORIGINAL_DOCUMENT")
	public List<Attachments> ORIGINAL_DOCUMENTS;
		
	@XmlElement(name = "RESET_ASN")
	public Boolean RESET_ASN;
	@XmlElement(name = "RESET_OA")
	public Boolean RESET_OA;
	@XmlElement(name = "NOTIFY")
	public Boolean NOTIFY;
	
	@XmlElement(name = "RESPONSE")
	public String RESPONSE;
	
	@XmlElement(name = "ERROR")
	public ErrorResponse ERROR ;
	
}

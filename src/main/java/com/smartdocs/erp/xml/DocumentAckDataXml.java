package com.smartdocs.erp.xml;

import jakarta.xml.bind.annotation.XmlElement;

public class DocumentAckDataXml {

	@XmlElement(name = "REF_NO")
	public String refno;
	
	@XmlElement(name = "DOC_ID")
	public String docId;

	public DocumentAckDataXml() {
		super();
	}
	
	
}

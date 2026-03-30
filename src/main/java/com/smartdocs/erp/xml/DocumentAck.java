package com.smartdocs.erp.xml;

import java.util.List;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name="DOCUMENT_ACK_DATA")
public class DocumentAck {

	@XmlElement(name = "DOCUMENT_ACK")
	public List<DocumentAckDataXml> DOCUMENT_ACK;

	public DocumentAck() {
		super();
		
	}

	
}

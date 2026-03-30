package com.smartdocs.socr.xml;

import java.util.List;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "DOCUMENT_DATA")
public class SOCRDocumentReceive {
	
	@XmlElement(name = "DOCUMENT_CONTAINER")
	public List<SOCRDocumentContainer> DOCUMENT_CONTAINER;
	
	public SOCRDocumentReceive() {
		super();
	}

	public SOCRDocumentReceive(List<SOCRDocumentContainer> docContainer) {
		super();
		DOCUMENT_CONTAINER = docContainer;
	}
	
}

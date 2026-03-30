package com.smartdocs.erp.xml;

import java.util.List;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "DOCUMENT_DATA_RECEIVE")
public class DocumentRecv {
	
	@XmlElement(name = "DOC_CONTAINER")
	public List<DocumentContainer> DOC_CONTAINER;
	
	public DocumentRecv() {
		super();
	}

	public DocumentRecv(List<DocumentContainer> docContainer) {
		super();
		DOC_CONTAINER = docContainer;
	}
	
}

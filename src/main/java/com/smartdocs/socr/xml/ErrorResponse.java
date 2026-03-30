package com.smartdocs.socr.xml;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "ERROR")
public class ErrorResponse {
	
	@XmlElement(name = "ERROR")
	public String ERROR;
	
	@XmlElement(name = "DESCRIPTION")
	public String DESCRIPTION;

	public ErrorResponse() {
		super();
	}
	public ErrorResponse(String eRROR, String dESCRIPTION) {
		super();
		ERROR = eRROR;
		DESCRIPTION = dESCRIPTION;
	}

	
}

package com.smartdocs.erp.xml;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "DOC_ID_CONTAINER")
public class DocIdGenerationRequest {

	@XmlElement(name = "REGION")
	public String REGION;
	
	@XmlElement(name = "PROCESS_MODE")
	public String PROCESS_MODE;
	
	@XmlElement(name = "DOC_ID")
	public String DOC_ID;
	
	@XmlElement(name = "STATUS")
	public String STATUS;
	
	@XmlElement(name = "DOCTYPE")
	public String DOCTYPE;
	
}

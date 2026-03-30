package com.smartdocs.socr.xml;

import java.util.List;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlElementWrapper;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "VENDOR_MASTER_DOC")
public class VendorMasterDocument {

	@XmlElement
	public String DOC_TYPE;
	
	@XmlElement
	public String STATUS;
	
	@XmlElement(name = "LATEST_ATTACHMNT")
	public Attachments LATEST_ATTACHMNT;
	
	@XmlElementWrapper(name = "ATTACHMNTS")
	@XmlElement(name = "ATTACHMNT")
	public List<Attachments> ATTACHMNTS;
	
	@XmlElementWrapper(name = "FIELD_VALUES")
	@XmlElement(name = "FIELD")
	public List<FieldValuesXML> FIELDS;
	
}

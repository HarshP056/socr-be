package com.smartdocs.socr.xml;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.smartdocs.erp.xml.MapAdapter;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlElementWrapper;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.adapters.XmlJavaTypeAdapter;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@XmlRootElement(name = "DOC_CONTAINER")
public class SOCRDocumentContainer {

	@XmlElement(name = "REQUEST_ID")
	public String REQUEST_ID;

	@XmlElement(name = "CREATED_BY")
	public String CREATED_BY;
	
	@XmlElement(name = "SENDER_EMAIL")
	public String SENDER_EMAIL;

	@XmlElement(name = "CREATED_DATE")
	public String CREATED_DATE;

	@XmlElement(name = "STATUS")
	public String STATUS;

	@XmlElement(name = "LAST_UPDATED")
	public String LAST_UPDATED;
	
	@XmlElement(name = "INVOICE_TYPE")
	public String INVOICE_TYPE;

	@XmlElement(name = "FILE_NAME")
	public String FILE_NAME;
	
	@XmlElement(name = "FILE_TYPE")
	public String FILE_TYPE;

	@XmlElement(name = "PLANT")
	public String PLANT;

	@XmlElement(name = "NOTES")
	public String NOTES;

	@XmlElement(name = "DEPT")
	public String DEPT;
	
	@XmlElement(name = "PROCESS_STATION")
	public String PROCESS_STATION;

	@XmlElement(name = "PROCESSMODE")
	public String PROCESSMODE;
	
	@XmlElement(name = "SGST_CGST")
	public String SGST_CGST;

	@XmlElement(name = "COMPANYCODE")
	public String COMPANYCODE;

	@XmlElement(name = "INVOICE_CAT")
	public String INVOICE_CAT;

	@XmlElement(name = "SMTP_ADDR")
	public String SMTP_ADDR;
	
	@XmlElement(name = "SMTP_ADDR1")
	public String SMTP_ADDR1;

	@XmlElement(name = "REQUESTOR")
	public String REQUESTOR;
	
	@XmlElement(name = "LOCATION")
	public String LOCATION;

	@XmlElement(name = "SAP_NAMESPACE")
	public String SAP_NAMESPACE;
	
	@XmlElement(name = "DOCTYPE")
	public String DOCTYPE;

	@XmlElement(name = "HEADER_DATA")
	@XmlJavaTypeAdapter(MapAdapter.class)
	public List<Map<String, String>> D_DATA = new ArrayList<>();
	
	@XmlElementWrapper(name = "LINES")
	@XmlJavaTypeAdapter(MapAdapter.class)
	public List<Map<String, String>> LINE_DATA = new ArrayList<>();
	
	@XmlElement(name = "DERIVED_DATA")
	@XmlJavaTypeAdapter(MapAdapter.class)
	public Map<String, String> DATA = new HashMap<String, String>();
	
	
}

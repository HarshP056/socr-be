package com.smartdocs.erp.xml;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.smartdocs.model.InvoiceBuffer;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlElementWrapper;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.adapters.XmlJavaTypeAdapter;

@XmlRootElement(name = "DOC_CONTAINER")
public class DocumentContainer {
	
	@XmlElement(name = "REF_ID")
	public long id;
	
	@XmlElement(name = "FROM_EMAIL")
	public String FROM;
	
	@XmlElement(name = "TO_EMAIL")
	public String TO;

	@XmlElement(name = "SUBJECT")
	public String SUBJECT;

	@XmlElement(name = "CHANNEL")
	public String CHANNEL;
	
	@XmlElement(name = "STATUS")
	public String STATUS;
	
	@XmlElement(name = "INVOICE_CATEGORY")
	public String INVOICE_CATEGORY;
	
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
	
	@XmlElement(name = "DOC_TYPE")
	public String DOC_TYPE;

	@XmlElementWrapper(name = "ATTCHMNTS")
	@XmlElement(name = "ATTCHMNT")
	public List<Attachment> attachments = null;
	
	
	@XmlElement(name = "DYN_DATA")
	@XmlJavaTypeAdapter(MapAdapter.class)
	public Map<String, String> DATA = new HashMap<String, String>();
	
	
	
	@XmlJavaTypeAdapter(MapAdapter.class)
	public Map<String, String> HEADER_DATA = new HashMap<String, String>();
	
	@XmlElementWrapper(name = "LINES")
	public List<DataDynamicLinesContrainer> LINE_DATA = new ArrayList<DataDynamicLinesContrainer>();
	
	@XmlJavaTypeAdapter(MapAdapter.class)
	public Map<String, String> CUSTOM_DATA = new HashMap<String, String>();
	
	@XmlElement(name = "REQUEST_ID")
	public Long REQUEST_ID;
	
	public DocumentContainer() {
		super();
	
	}

	public DocumentContainer(InvoiceBuffer invoiceBuffer, List<Attachment> attachments) {
		super();
		this.id = invoiceBuffer.getRequestId();
		this.SUBJECT=invoiceBuffer.getTitle();
		this.FROM=invoiceBuffer.getFromEmail();
		this.TO=invoiceBuffer.getChannelEmail();
		this.attachments = attachments;
		this.REQUEST_ID = invoiceBuffer.getRequestId();
		this.STATUS=invoiceBuffer.getStatus();
		this.INVOICE_CATEGORY = invoiceBuffer.getInvoiceCategory();
		this.INVOICE_TYPE = invoiceBuffer.getInvoiceType();
		this.FILE_NAME = invoiceBuffer.getPrimaryFileName();
		this.FILE_TYPE = invoiceBuffer.getPrimaryFileType();
		this.PLANT = invoiceBuffer.getPlant();
		this.NOTES = invoiceBuffer.getNotes();
		this.DEPT = invoiceBuffer.getDepartment();
		this.PROCESS_STATION = invoiceBuffer.getProcessStation();
		this.PROCESSMODE = invoiceBuffer.getProcessMode();
		this.SGST_CGST = invoiceBuffer.getTaxFlag();
		this.COMPANYCODE = invoiceBuffer.getCompanyCode();
		this.SMTP_ADDR = invoiceBuffer.getSmtpAddress();
		this.SMTP_ADDR1 = invoiceBuffer.getSmtpAddress1();
		this.REQUESTOR = invoiceBuffer.getRequestor();
		this.LOCATION = invoiceBuffer.getLocation();
		this.SAP_NAMESPACE = invoiceBuffer.getSapNamespace();
		this.DOC_TYPE = invoiceBuffer.getDocType();
	}
	
	
}

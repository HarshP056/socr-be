package com.smartdocs.socr.xml;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

import com.smartdocs.model.helper.DocumentHelper;
import com.smartdocs.service.util.GeneralUtil;

@XmlRootElement(name = "ATTACHMENTS")
public class Attachments {

	@XmlElement
	public String REF_ID;
	
	@XmlElement
	public String SUPPLIER_ID;
	
	@XmlElement
	public String PARENT_AR_DOC_ID;

	@XmlElement
	public String AR_ID;
	
	@XmlElement
	public String AR_DOCID;
	
	@XmlElement
	public String FL_NAME;
	
	@XmlElement
	public String FL_TYPE;
	
	@XmlElement
	public String ATTID;
	
	@XmlElement
	public String CR_DATE;
	
	@XmlElement
	public String CR_TIME;
	
	@XmlElement
	public String CREATOR;
	
	@XmlElement
	public String VERSION_NO;
	
	@XmlElement
	public String VERSION_TYPE;
	
	@XmlElement
	public String DOC_TYPE;

	@XmlElement
	public String UPLOAD;
	
	@XmlElement
	public String DOC_EXPIRY_DATE;
	
	@XmlElement
	public String DOC_EXPIRY_TIME;
	
	@XmlElement
	public String CREATED_DATE;
	
	@XmlElement
	public String CREATED_TIME;
	
	@XmlElement
	public String DESC;
	
	@XmlElement
	public String DOC_URL;
	
	@XmlElement
	public String ERP_DOCID;
	
	public Attachments(String refId, DocumentHelper doc) {
		super();
		REF_ID=refId;
		AR_ID=doc.getArid();
		AR_DOCID=doc.getDocumentid();
		FL_NAME=doc.getFilename();
		FL_TYPE=doc.getFiletype();
		ATTID=doc.getAttid();	
		CREATED_DATE=GeneralUtil.dateFormatter(doc.getUploadedDate());
		CREATED_TIME=GeneralUtil.timeFormatter(doc.getUploadedDate());		
		CREATOR=doc.getUploadedBy();
		DOC_TYPE=doc.getDocumentType();
		UPLOAD=doc.getUploadedBy();
	}
	 

	@Override
	public String toString() {
		return "Attachment [REF_ID=" + REF_ID + ", SUPPLIER_ID=" + SUPPLIER_ID
				+ ", AR_ID=" + AR_ID + ", AR_DOCID=" + AR_DOCID + ", FL_NAME="
				+ FL_NAME + ", FL_TYPE=" + FL_TYPE + ", ATTID=" + ATTID
				+ ", CR_DATE=" + CR_DATE + ", CR_TIME=" + CR_TIME
				+ ", CREATOR=" + CREATOR + ", UPLOAD=" + UPLOAD + "]";
	}
	
	public Attachments() {
		super();
	}
	
}

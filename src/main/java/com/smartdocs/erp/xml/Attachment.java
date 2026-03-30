package com.smartdocs.erp.xml;

import com.smartdocs.model.helper.DocumentHelper;
import com.smartdocs.service.util.GeneralUtil;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "ATTCHMNT")
public class Attachment {

	@XmlElement
	public String REF_ID;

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
	public String DOCUMENT_NO;
	@XmlElement
	public String DOC_EXPIRY_DATE;
	@XmlElement
	public String DOC_EXPIRY_TIME;

	@XmlElement
	public String CREATED_DATE;

	@XmlElement
	public String CREATED_TIME;

	@XmlElement
	public String CREATOR;

	@XmlElement
	public String DOC_TYPE;
	
	@XmlElement
	public String CATEGORY;
	
	@XmlElement
	public String PRIMARY;

	public Attachment(String refId, DocumentHelper doc) {

		REF_ID = refId;
		AR_ID = doc.getArid();
		AR_DOCID = doc.getDocumentid();
		FL_NAME = doc.getFilename();
		FL_TYPE = doc.getFilename();
		ATTID = doc.getAttid();
		DOCUMENT_NO = doc.getDocumentNo();
		CREATED_DATE = GeneralUtil.dateFormatterWithoutZone(doc.getUploadedDate());
		CREATED_TIME = GeneralUtil.timeFormatter(doc.getUploadedDate());
		CREATOR = doc.getUploadedBy();
		DOC_TYPE = doc.getDocumentType();
		CATEGORY = doc.getCategory();
		PRIMARY = doc.getPrimary();

	}

	@Override
	public String toString() {
		return "Attachment [REF_ID=" + REF_ID + ", AR_ID=" + AR_ID + ", AR_DOCID=" + AR_DOCID + ", FL_NAME=" + FL_NAME
				+ ", FL_TYPE=" + FL_TYPE + ", ATTID=" + ATTID + ", DOCUMENT_NO=" + DOCUMENT_NO + ", DOC_EXPIRY_DATE="
				+ DOC_EXPIRY_DATE + ", DOC_EXPIRY_TIME=" + DOC_EXPIRY_TIME + ", CREATED_DATE=" + CREATED_DATE
				+ ", CREATED_TIME=" + CREATED_TIME + ", DOC_TYPE=" + DOC_TYPE + "]";
	}

	public Attachment() {

	}
}

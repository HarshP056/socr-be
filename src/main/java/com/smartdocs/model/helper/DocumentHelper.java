package com.smartdocs.model.helper;

import java.time.ZonedDateTime;

import com.smartdocs.service.util.GeneralUtil;
import com.smartdocs.socr.xml.Attachments;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class DocumentHelper {
	
	public static final String CATEGORY_PRIMARY = "Primary Doc";
	public static final String CATGEORY_SECONDARY = "Secondary Doc";
	public static final String CATEGORY_SUPPORTING = "Supporting Doc";

	private String systemId; 
	private String documentid;
	private String filename;
	private String filetype;
	private String fileSize;
	private String attid;
	private String arid;
	private String documentNo;
	private String documentType;
	private String uploadedBy;
	private ZonedDateTime uploadedDate;
	private boolean primaryDoc;
	private String category;
	private String documentTypeDesc;
	private String primary;

	public DocumentHelper(String systemId,String documentId, String filename, String filetype, String attid, String arid, String category, String primary) {
		super();
		this.systemId=systemId;
		this.documentid = documentId;
		this.filetype = filetype;
		this.attid = attid;
		this.arid = arid;
		this.category = category;
		this.filename = filename;
		this.primary = primary;
	}

	public DocumentHelper(DocumentHelper eml, String category) {
		this.systemId=eml.getSystemId();
		this.documentid=eml.getDocumentid();
		this.filetype=eml.getFiletype();
		this.attid=eml.getAttid();
		this.arid=eml.getArid();
		this.category=category;
		this.filename=eml.getFilename();
		
	}
	
	public DocumentHelper(Attachments attchmnt) {
		super();
		if(attchmnt!=null) {
			this.arid=attchmnt.AR_ID ; 
			this.documentid=attchmnt.AR_DOCID ;
			this.filename=attchmnt.FL_NAME;
			this.filetype=attchmnt.FL_TYPE;
			this.documentType=attchmnt.DOC_TYPE;
			this.attid=attchmnt.ATTID;
			this.uploadedBy=attchmnt.CREATOR;
			this.setUploadedDate(GeneralUtil.longSAPStringtoZonedDateTimeEDT(attchmnt.CREATED_DATE,attchmnt.CREATED_TIME)); 			
		}
	}

	public DocumentHelper(Attachments attchmnt, String logicalSystem) {
		super();
		if (attchmnt != null) {
			this.arid = attchmnt.AR_ID;
			this.documentid = attchmnt.AR_DOCID;
			this.filename = attchmnt.FL_NAME;
			this.filetype = attchmnt.FL_TYPE;
			this.documentType = attchmnt.DOC_TYPE;
			this.attid = attchmnt.ATTID;
			this.uploadedBy = attchmnt.CREATOR;
			this.setUploadedDate(
					GeneralUtil.longSAPStringtoZonedDateTimeEDT(attchmnt.CREATED_DATE, attchmnt.CREATED_TIME));
			this.systemId  = logicalSystem;
		}
	}
	
}

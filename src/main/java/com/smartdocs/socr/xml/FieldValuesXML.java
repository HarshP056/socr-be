package com.smartdocs.socr.xml;

import com.smartdocs.service.util.GeneralUtil;
import com.smartdocs.socr.dto.FieldValues;
import com.smartdocs.socr.dto.FormField;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "FIELD")
public class FieldValuesXML {

	@XmlElement
	public String REF_ID;
	
	@XmlElement
	public String NAME;
	
	@XmlElement
	public String TITLE;
	
	@XmlElement
	public String TYPE;
	
	@XmlElement
	public String VALUE;
	
	public FieldValuesXML() {
		
	}
	
	public FieldValuesXML(FormField field,String refId) {
		this.REF_ID=refId;		
		this.TYPE=field.getType();
		this.TITLE=field.getFieldTitle();
		this.NAME=field.getFieldId();		
	}
	
	public FieldValuesXML(FieldValues field,String refId) {
		this.TYPE=field.getFieldType();
		this.TITLE=field.getTitle();
		this.NAME=field.getName();
		this.REF_ID=refId;
		if("Date".equalsIgnoreCase(field.getFieldType()) ){
			this.VALUE=GeneralUtil.formatDateFromFormatedStringtoSAPCompaitable(field.getValue());
		}
		else {
			this.VALUE=field.getValue();
		}
	}
		 		
}

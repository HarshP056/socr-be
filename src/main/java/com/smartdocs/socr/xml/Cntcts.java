package com.smartdocs.socr.xml;

import com.smartdocs.socr.model.helper.Contact;
import com.smartdocs.socr.model.helper.Phone;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "CNTCTS")
public class Cntcts {

	@XmlElement
	public String REF_ID;
	
	@XmlElement
	public String CNTCT_ID;
	
	@XmlElement
	public String FRST_NAME;
	
	@XmlElement
	public String LST_NAME;
	
	@XmlElement
	public String EMAL;
	
	@XmlElement
	public String CNTCT;
	
	@XmlElement
	public String PHONE_NUMBER;

	@XmlElement
	public String PHONE_CNTRYCODE;
	
	@XmlElement
	public String PHONE_EXT;
	
	@XmlElement
	public String FAX_NUMBER;
	
	@XmlElement
	public String FAX_CNTRYCODE;
	
	@XmlElement
	public String MOBILE_NUMBER;
	
	@XmlElement
	public String MOBILE_CNTRYCODE;
	 
	
	@XmlElement
	public String FUNC_NAME;
	
	@XmlElement
	public boolean ADMIN;
	
	@XmlElement
	public boolean SET_AS_PRIMARY_EMAIL;

	public Cntcts() {
		super();
	}

	public Cntcts(String refId,String fRST_NAME, String lST_NAME, String eMAL) {
		super();
		System.out.println("inside contact dow constructor");
		REF_ID= refId;
		FRST_NAME = fRST_NAME;
		LST_NAME = lST_NAME;
		EMAL = eMAL;
	}
	
	public Cntcts(String refId,Contact contact) {
		super();
		System.out.println("inside contact dow constructor");
		REF_ID= refId;
		CNTCT_ID=contact.getContactId();
		FRST_NAME = contact.getFirstname()==null?"":contact.getFirstname();
		LST_NAME = contact.getLastname()==null?"":contact.getLastname();
		EMAL = contact.getEmail()==null?"":contact.getEmail();
		FUNC_NAME = contact.getFunctionName()==null?"":contact.getFunctionName();
		if(contact.getPhonenumber()!=null) {
			this.PHONE_NUMBER =contact.getPhonenumber().getNumber()==null?"":contact.getPhonenumber().getNumber();
			this.PHONE_EXT =contact.getPhonenumber().getExtension()==null?"":contact.getPhonenumber().getExtension();
			this.PHONE_CNTRYCODE =contact.getPhonenumber().getCountryCode()==null?"":contact.getPhonenumber().getCountryCode();
		}
		else {
			this.PHONE_NUMBER ="";
			this.PHONE_EXT ="";
			this.PHONE_CNTRYCODE ="";
		}
		if(contact.getFax()!=null) {
			this.FAX_NUMBER =contact.getFax().getNumber()==null?"":contact.getFax().getNumber();
			this.FAX_CNTRYCODE =contact.getFax().getCountryCode()==null?"":contact.getFax().getCountryCode();
		}
		else {
			this.FAX_NUMBER ="";
			this.FAX_CNTRYCODE ="";
		}
		
		if(contact.getMobile()!=null) {
			this.MOBILE_NUMBER =contact.getMobile().getNumber()==null?"":contact.getMobile().getNumber();
			this.MOBILE_CNTRYCODE =contact.getMobile().getCountryCode()==null?"":contact.getMobile().getCountryCode();
		}
		else
		{
			this.MOBILE_NUMBER ="";
			this.MOBILE_CNTRYCODE="";
		}
		this.ADMIN=contact.isAdmin();
		this.SET_AS_PRIMARY_EMAIL=contact.isAsPrimaryEmail();
	}
	
	public Cntcts(String refId,String contactId,String fRST_NAME, String lST_NAME, String eMAL,String function, Phone phone,Phone fax,Phone mobile,boolean ADMIN,boolean setAsPrimaryEmail) {
		super();
		System.out.println("inside contact dow constructor");
		REF_ID= refId;
		CNTCT_ID=contactId;
		FRST_NAME = fRST_NAME==null?"":fRST_NAME;
		LST_NAME = lST_NAME==null?"":lST_NAME;
		EMAL = eMAL==null?"":eMAL;
		FUNC_NAME = function==null?"":function;
		if(phone!=null) {
			this.PHONE_NUMBER =phone.getNumber()==null?"":phone.getNumber();
			this.PHONE_EXT =phone.getExtension()==null?"":phone.getExtension();
			this.PHONE_CNTRYCODE =phone.getCountryCode()==null?"":phone.getCountryCode();
		}
		else {
			this.PHONE_NUMBER ="";
			this.PHONE_EXT ="";
			this.PHONE_CNTRYCODE ="";
		}
		if(fax!=null) {
			this.FAX_NUMBER =fax.getNumber()==null?"":fax.getNumber();
			this.FAX_CNTRYCODE =fax.getCountryCode()==null?"":fax.getCountryCode();
		}
		else {
			this.FAX_NUMBER ="";
			this.FAX_CNTRYCODE ="";
		}
		
		if(mobile!=null) {
			this.MOBILE_NUMBER =mobile.getNumber()==null?"":mobile.getNumber();
			this.MOBILE_CNTRYCODE =mobile.getCountryCode()==null?"":mobile.getCountryCode();
		}
		else
		{
			this.MOBILE_NUMBER ="";
			this.MOBILE_CNTRYCODE="";
		}
		this.ADMIN=ADMIN;
		this.SET_AS_PRIMARY_EMAIL=setAsPrimaryEmail;
	}

}

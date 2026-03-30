package com.smartdocs.socr.xml;

import com.smartdocs.model.helper.Address;

import jakarta.xml.bind.annotation.XmlElement;

public class PayeeRemitetance {
	
	@XmlElement
	public String REF_ID;
	
	@XmlElement
	public String PAYEE_NAME;
	
	@XmlElement
	public String ADDRESS1;
	
	@XmlElement
	public String ADDRESS2;
	
	@XmlElement
	public String ADDRESS3;
	
	@XmlElement
	public String CITY;
	
	@XmlElement
	public String STATE;
	
	@XmlElement
	public String CNTRY;
	
	@XmlElement
	public String ZIP;
	
	@XmlElement
	public String LOCATION;
	
	public PayeeRemitetance() {
		super();
	}
	
	public PayeeRemitetance(String rEF_ID, String pAYEE_NAME, String aDDRESS1, String aDDRESS2, String aDDRESS3, String cITY,String state, String cNTRY, String zIP, String location) {
		super();
		REF_ID = rEF_ID;
		PAYEE_NAME = pAYEE_NAME==null?"":pAYEE_NAME;
		ADDRESS1 = aDDRESS1==null?"":aDDRESS1;
		ADDRESS2 = aDDRESS2==null?"":aDDRESS2;
		ADDRESS3 = aDDRESS3;
		CITY = cITY==null?"":cITY;
		CNTRY = cNTRY==null?"":cNTRY;
		ZIP = zIP==null?"":zIP;
		LOCATION=location;
		STATE=state==null?"":state;
	}
	
	public PayeeRemitetance(String rEF_ID, String pAYEE_NAME, Address address) {
		super();
		REF_ID = rEF_ID;
		PAYEE_NAME = pAYEE_NAME==null?"":pAYEE_NAME;
		ADDRESS1 = address.getAddress1()==null?"":address.getAddress1();
		ADDRESS2 = address.getAddress2()==null?"":address.getAddress2();
		ADDRESS3 = address.getAddress3()==null?"":address.getAddress3();
		CITY = address.getCity()==null?"":address.getCity();
		CNTRY = address.getCountry()==null?"":address.getCountry();;
		ZIP = address.getZip()==null?"":address.getZip();
		LOCATION=address.getLocation()==null?"":address.getLocation();
		STATE=address.getState()==null?"":address.getState();
	}
	
}

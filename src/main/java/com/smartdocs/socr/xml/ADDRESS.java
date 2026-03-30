package com.smartdocs.socr.xml;

import com.smartdocs.model.helper.Address;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "ADDRESS")
public class ADDRESS {

	@XmlElement
	public String REF_ID;
	
	@XmlElement
	public String NAME;
	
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
	 
	public ADDRESS() {
		super();
	}
	
	public ADDRESS(String refId, Address address) {
		super();
		REF_ID= refId;
		NAME= address.getName()==null?"":address.getName();
		ADDRESS1 = address.getAddress1()==null?"":address.getAddress1();
		ADDRESS2 = address.getAddress2()==null?"":address.getAddress2();
		ADDRESS3 = address.getAddress3()==null?"":address.getAddress3();
		CITY = address.getCity()==null?"":address.getCity();
		CNTRY = address.getCountry()==null?"":address.getCountry();;
		ZIP = address.getZip()==null?"":address.getZip();
		LOCATION=address.getLocation()==null?"":address.getLocation();
		STATE=address.getState()==null?"":address.getState();
	}
	
	public ADDRESS(Address address) {
		super();
		ADDRESS1 = address.getAddress1()==null?"":address.getAddress1();
		ADDRESS2 = address.getAddress2()==null?"":address.getAddress2();
		ADDRESS3 = address.getAddress3()==null?"":address.getAddress3();
		CITY = address.getCity()==null?"":address.getCity();
		CNTRY = address.getCountry()==null?"":address.getCountry();;
		ZIP = address.getZip()==null?"":address.getZip();
		LOCATION=address.getLocation()==null?"":address.getLocation();
		STATE=address.getState()==null?"":address.getState();
	}
	
	public ADDRESS(String refId, String aDDRESS1, String aDDRESS2, String aDDRESS3, String cITY,String state, String cNTRY, String zIP, String location) {
		super();
		REF_ID= refId;
		ADDRESS1 = aDDRESS1==null?"":aDDRESS1;
		ADDRESS2 = aDDRESS2==null?"":aDDRESS2;
		ADDRESS3 = aDDRESS3==null?"":aDDRESS3;
		CITY = cITY==null?"":cITY;
		CNTRY = cNTRY==null?"":cNTRY;
		ZIP = zIP==null?"":zIP;
		LOCATION=location==null?"":location;
		STATE=state==null?"":state;
	}
}
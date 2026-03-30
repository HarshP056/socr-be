package com.smartdocs.socr.model.helper;

import java.time.ZonedDateTime;
import java.util.List;

import com.smartdocs.socr.xml.Cntcts;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Contact {

	private String contactId;
	private String firstname;
	private String lastname;
	private String email;
	private Phone  phonenumber;
	private Phone  fax;
	private Phone  mobile;
	private String  functionName;
	private boolean admin;
	
	private boolean asPrimaryEmail;
	
	private boolean isPortalAccount;
	
	private List<String> roles;

	private ZonedDateTime date;
	
	public Contact(Cntcts singleCn) {
		super();
		this.contactId=singleCn.CNTCT_ID;
		Phone ph = new Phone(singleCn.PHONE_CNTRYCODE, singleCn.PHONE_NUMBER, singleCn.PHONE_EXT);
		this.setPhonenumber(ph);
		ph = new Phone(singleCn.FAX_CNTRYCODE,singleCn.FAX_NUMBER);
		this.setFax(ph);
		ph = new Phone(singleCn.MOBILE_CNTRYCODE,singleCn.MOBILE_NUMBER);
		this.setMobile(ph);
		this.setEmail(singleCn.EMAL);
		this.setFirstname(singleCn.FRST_NAME);
		this.setFunctionName(singleCn.FUNC_NAME);
		this.setLastname(singleCn.LST_NAME);
		this.setAdmin(singleCn.ADMIN);
	}
	
}

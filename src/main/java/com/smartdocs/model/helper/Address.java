package com.smartdocs.model.helper;

import com.smartdocs.socr.xml.ADDRESS;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class Address {

	private String name;
	private String address1;
	private String address2;
	private String address3;
	private String city;
	private String country;
	private String zip;
	private String location;
	private String state;
	private String district;
	
    public Address(String name,String address1, String address2, String address3,
			String city,String state, String country, String zip,String location) {
		super();
		this.name=name;
		this.address1 = address1;
		this.address2 = address2;
		this.address3 = address3;
		this.city = city;
		this.zip = zip;
		this.country = country;
		this.location = location;
		this.state=state;
	}
    
    public Address(ADDRESS address) {
		super();
    	this.name=address.NAME;
		this.address1 = address.ADDRESS1;
		this.address2 = address.ADDRESS2;
		this.address3 = address.ADDRESS3;
		this.city = address.CITY;
		this.zip = address.ZIP;
		this.country = address.CNTRY;
		this.location = address.LOCATION;
		this.state=address.STATE;
	}
}

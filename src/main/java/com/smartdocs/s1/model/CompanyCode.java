package com.smartdocs.s1.model;

import java.util.List;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import com.smartdocs.model.helper.Address;

@Document(collection = "companycode")
public class CompanyCode {

	@Id
	private String id;
	private String companycode;
	private String name;
	private boolean isMain;
	private Address primaryAddress;
	private List<Address> address;
	private Long createddatetime;
	private Long modifieddatetime;
	
	public CompanyCode() {
		super();
	}

	public CompanyCode(String id, String companycode, String name,List<Address> address) {
		super();
		this.id = id;
		this.companycode = companycode;
		this.name = name;
		this.address = address;
	}
	public CompanyCode(  String companycode, String name,List<Address> address) {
		super();
		this.companycode = companycode;
		this.name = name;
		this.address = address;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getCompanycode() {
		return companycode;
	}

	public void setCompanycode(String companycode) {
		this.companycode = companycode;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}


	public List<Address> getAddress() {
		return address;
	}

	public void setAddress(List<Address> address) {
		this.address = address;
	}

 
	public Long getCreateddatetime() {
		return createddatetime;
	}

	public void setCreateddatetime(Long createddatetime) {
		this.createddatetime = createddatetime;
	}

	public Long getModifieddatetime() {
		return modifieddatetime;
	}

	public void setModifieddatetime(Long modifieddatetime) {
		this.modifieddatetime = modifieddatetime;
	}

	@Override
	public String toString() {
		return "CompanyCode [id=" + id + ", companycode=" + companycode
				+ ", name=" + name + ", address="
				+ address  
				+ ", createddatetime=" + createddatetime
				+ ", modifieddatetime=" + modifieddatetime + "]";
	}

	public void copy(CompanyCode cc){
		this.companycode = cc.getCompanycode();
		this.name = cc.getName();
		this.address = cc.getAddress();
	}

	public Address getPrimaryAddress() {
		return primaryAddress;
	}

	public void setPrimaryAddress(Address primaryAddress) {
		this.primaryAddress = primaryAddress;
	}

	public boolean isMain() {
		return isMain;
	}

	public void setMain(boolean isMain) {
		this.isMain = isMain;
	}

 
	
}

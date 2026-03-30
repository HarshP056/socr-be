package com.smartdocs.s1.dto;

import java.util.List;

public class CustomRoles {

	private String systemId;
	private String supplierId;
	private List<String> roles;
	
	public CustomRoles() {
		super();
	}
	
	public CustomRoles(String systemId,String supplierId, List<String> roles) {
		super();
		this.systemId=systemId;
		this.supplierId = supplierId;
		this.roles = roles;
	}
	public String getSupplierId() {
		return supplierId;
	}
	public void setSupplierId(String supplierId) {
		this.supplierId = supplierId;
	}
	public List<String> getRoles() {
		return roles;
	}
	public void setRoles(List<String> roles) {
		this.roles = roles;
	}
	public String getSystemId() {
		return systemId;
	}
	public void setSystemId(String systemId) {
		this.systemId = systemId;
	}

}
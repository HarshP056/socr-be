package com.smartdocs.s1.dto;

public class BusinessRulesConfiguration {
	
	private boolean editable;
	private String tab;
	private boolean stl;
	private boolean sendEmail;

	public boolean isEditable() {
		return editable;
	}

	public void setEditable(boolean editable) {
		this.editable = editable;
	}
	public void setIsEditable(boolean editable) {
		this.editable = editable;
	}

	public String getTab() {
		return tab;
	}

	public void setTab(String tab) {
		this.tab = tab;
	}

	public boolean isStl() {
		return stl;
	}

	public boolean isSendEmail() {
		return sendEmail;
	}

	public void setStl(boolean stl) {
		this.stl = stl;
	}

	public void setSendEmail(boolean sendEmail) {
		this.sendEmail = sendEmail;
	}
	 	
}

package com.smartdocs.socr.preview.dto;

public class FormField {

	private String fieldId;
	private String fieldTitle;
	private Boolean isRequired;
	private String type;
	private Boolean isEnabled;
	private Boolean isConfigurable;

	public FormField() {
		
	}
	
	public FormField(String fieldId, String fieldTitle, Boolean isEnabled,boolean isConfigurable, String type) {
		super();
		this.fieldId = fieldId;
		this.fieldTitle = fieldTitle;
		this.isEnabled = isEnabled;
		this.type = type;
		this.isConfigurable=isConfigurable;
	}
	public FormField(String fieldId, String fieldTitle, Boolean isEnabled, String type) {
		super();
		this.fieldId = fieldId;
		this.fieldTitle = fieldTitle;
		this.isEnabled = isEnabled;
		this.type = type;
		 
	}
	public String getFieldId() {
		return fieldId;
	}
	public void setFieldId(String fieldId) {
		this.fieldId = fieldId;
	}
	public String getFieldTitle() {
		return fieldTitle;
	}
	public void setFieldTitle(String fieldTitle) {
		this.fieldTitle = fieldTitle;
	}
	 
	public Boolean getIsEnabled() {
		return isEnabled;
	}
	public void setIsEnabled(Boolean isEnabled) {
		this.isEnabled = isEnabled;
	}
	public String getType() {
		return type;
	}
	public void setType(String type) {
		this.type = type;
	}
	public Boolean getIsConfigurable() {
		return isConfigurable;
	}
	public void setIsConfigurable(Boolean isConfigurable) {
		this.isConfigurable = isConfigurable;
	}
	public Boolean getIsRequired() {
		return isRequired;
	}
	public void setIsRequired(Boolean isRequired) {
		this.isRequired = isRequired;
	}
 
}
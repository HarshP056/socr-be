package com.smartdocs.s1.dto;

import java.time.ZonedDateTime;

public class BusinessRule {
	
	public static final String RULE_TYPE_STANDARD = "Standard";
	public static final String RULE_TYPE_CUSTOM = "Custom";
	public static final String RULE_TYPE_RESTAPI = "Restapi";
	public static final String RULE_TYPE_CONDITIONAL = "Conditional";
	
	private String ruleId;
	private String title;
	private String description;
	private String dataObject;
	private String version;
	private String type;
	private String predefinedFunction;
	private boolean ktSynch;
	private Boolean erpOnly;
	private String code;
	private ZonedDateTime lastUpdated;
	private String lastUpdatedBy;
	private Boolean passed;
	private String conditionalObject;
	private String conditionalExpression;
	private String category;
	private boolean clearableException;

	public BusinessRule(BusinessRule br) {
		this.ruleId = br.getRuleId();
		this.title = br.getTitle();
		this.description = br.getDescription();
		this.dataObject = br.getDataObject();
		this.type = br.getType();
		this.predefinedFunction = br.getPredefinedFunction();
	}

	public BusinessRule() {
		super();
	}

	public String getRuleId() {
		return ruleId;
	}

	public void setRuleId(String ruleId) {
		this.ruleId = ruleId;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getDataObject() {
		return dataObject;
	}

	public void setDataObject(String dataObject) {
		this.dataObject = dataObject;
	}

	public String getVersion() {
		return version;
	}

	public void setVersion(String version) {
		this.version = version;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getPredefinedFunction() {
		return predefinedFunction;
	}

	public void setPredefinedFunction(String predefinedFunction) {
		this.predefinedFunction = predefinedFunction;
	}

	public boolean isKtSynch() {
		return ktSynch;
	}

	public void setKtSynch(boolean ktSynch) {
		this.ktSynch = ktSynch;
	}

	public Boolean getErpOnly() {
		return erpOnly;
	}

	public void setErpOnly(Boolean erpOnly) {
		this.erpOnly = erpOnly;
	}

	public String getCode() {
		return code;
	}

	public void setCode(String code) {
		this.code = code;
	}

	public ZonedDateTime getLastUpdated() {
		return lastUpdated;
	}

	public void setLastUpdated(ZonedDateTime lastUpdated) {
		this.lastUpdated = lastUpdated;
	}

	public String getLastUpdatedBy() {
		return lastUpdatedBy;
	}

	public void setLastUpdatedBy(String lastUpdatedBy) {
		this.lastUpdatedBy = lastUpdatedBy;
	}

	public Boolean getPassed() {
		return passed;
	}

	public void setPassed(Boolean passed) {
		this.passed = passed;
	}

	public String getConditionalObject() {
		return conditionalObject;
	}

	public void setConditionalObject(String conditionalObject) {
		this.conditionalObject = conditionalObject;
	}

	public String getConditionalExpression() {
		return conditionalExpression;
	}

	public void setConditionalExpression(String conditionalExpression) {
		this.conditionalExpression = conditionalExpression;
	}
	
	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	public boolean isClearableException() {
		return clearableException;
	}

	public void setClearableException(boolean clearableException) {
		this.clearableException = clearableException;
	}
	
	
}

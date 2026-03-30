package com.smartdocs.s1.dto;

import java.util.List;

public class BusinessRules {

	private String ruleId;
	private String exception;
	private String index;
	private String agentId;
	private boolean enabled;
	private String errorMessage;
	private boolean clearableException;
	private List<BusinessRulesActivities> activities;
	private BusinessRulesConfiguration config;
	
	public BusinessRules() {
		super();
	}
	public BusinessRules(BusinessRules br) {
		super();
		this.ruleId = br.getRuleId();
		 
		this.exception = br.getException();
		this.index = br.getIndex();
		this.agentId = br.getAgentId();
		this.enabled = br.isEnabled();
	}
	public boolean isEnabled() {
		return enabled;
	}
	public void setEnabled(boolean enabled) {
		this.enabled = enabled;
	}
	public String getRuleId() {
		return ruleId;
	}
	public void setRuleId(String ruleId) {
		this.ruleId = ruleId;
	}
	 
	public String getException() {
		return exception;
	}
	public void setException(String exception) {
		this.exception = exception;
	}
	public String getIndex() {
		return index;
	}
	public void setIndex(String index) {
		this.index = index;
	}
	public String getAgentId() {
		return agentId;
	}
	public void setAgentId(String agentId) {
		this.agentId = agentId;
	}
	public List<BusinessRulesActivities> getActivities() {
		return activities;
	}
	public void setActivities(List<BusinessRulesActivities> activities) {
		this.activities = activities;
	}
	public BusinessRulesConfiguration getConfig() {
		return config;
	}
	public void setConfig(BusinessRulesConfiguration config) {
		this.config = config;
	}
	public String getErrorMessage() {
		return errorMessage;
	}
	public void setErrorMessage(String errorMessage) {
		this.errorMessage = errorMessage;
	}
	public boolean isClearableException() {
		return clearableException;
	}
	public void setClearableException(boolean clearableException) {
		this.clearableException = clearableException;
	}
  
}

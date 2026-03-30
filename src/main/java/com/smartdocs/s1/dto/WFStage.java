package com.smartdocs.s1.dto;

import java.util.List;

public class WFStage {

	public static final String SCOPE_ERP = "erp";
	public static final String SCOPE_PORTAL = "portal";
	public static final String SCOPE_BOTH = "both";

	public static final String STAGE_TYPE_ACTIVITY = "Activity";
	public static final String STAGE_TYPE_RULE = "Rule based";
	public static final String STAGE_TYPE_BACKGROUND = "Background";
	public static final String STAGE_TYPE_APPROVAL = "Approval";
	public static final String STAGE_TYPE_CONDITIONAL = "Conditional";

	private String stageName;
	private int sequence;
	private int stageNumber;
	private String internalStatus;
	private String externalStatus;
	private String stageType;
	private String comment;
	private String scope;
	private List<StageActivities> activities;
	private List<BusinessRule> businessRules;
	private String agent;
	private boolean erpStl;
	private boolean portalStl;
	private String exception;
	private String errorMessage;
	private boolean clearableStage;
	private boolean sendEmail;
	private String stlTab;
	private String ruleId;
	private boolean stageCleared;
	private boolean editable;
	private boolean conditional;
	private String conditionalObject;
	private String conditionalExpression;
	private String formTab;
	
	public WFStage() {
		super();
	}

	public String getStageName() {
		return stageName;
	}

	public void setStageName(String stageName) {
		this.stageName = stageName;
	}

	public int getSequence() {
		return sequence;
	}

	public void setSequence(int sequence) {
		this.sequence = sequence;
	}

	public int getStageNumber() {
		return stageNumber;
	}

	public void setStageNumber(int stageNumber) {
		this.stageNumber = stageNumber;
	}

	public String getInternalStatus() {
		return internalStatus;
	}

	public void setInternalStatus(String internalStatus) {
		this.internalStatus = internalStatus;
	}

	public String getExternalStatus() {
		return externalStatus;
	}

	public void setExternalStatus(String externalStatus) {
		this.externalStatus = externalStatus;
	}

	public String getStageType() {
		return stageType;
	}

	public void setStageType(String stageType) {
		this.stageType = stageType;
	}

	public String getComment() {
		return comment;
	}

	public void setComment(String comment) {
		this.comment = comment;
	}

	public String getScope() {
		return scope;
	}

	public void setScope(String scope) {
		this.scope = scope;
	}

	public List<StageActivities> getActivities() {
		return activities;
	}

	public void setActivities(List<StageActivities> activities) {
		this.activities = activities;
	}

	public List<BusinessRule> getBusinessRules() {
		return businessRules;
	}

	public void setBusinessRules(List<BusinessRule> businessRules) {
		this.businessRules = businessRules;
	}

	public String getAgent() {
		return agent;
	}

	public void setAgent(String agent) {
		this.agent = agent;
	}

	public boolean isErpStl() {
		return erpStl;
	}

	public void setErpStl(boolean erpStl) {
		this.erpStl = erpStl;
	}

	public boolean isPortalStl() {
		return portalStl;
	}

	public void setPortalStl(boolean portalStl) {
		this.portalStl = portalStl;
	}

	public String getException() {
		return exception;
	}

	public void setException(String exception) {
		this.exception = exception;
	}

	public String getErrorMessage() {
		return errorMessage;
	}

	public void setErrorMessage(String errorMessage) {
		this.errorMessage = errorMessage;
	}

	public boolean isClearableStage() {
		return clearableStage;
	}

	public void setClearableStage(boolean clearableStage) {
		this.clearableStage = clearableStage;
	}

	public boolean isSendEmail() {
		return sendEmail;
	}

	public void setSendEmail(boolean sendEmail) {
		this.sendEmail = sendEmail;
	}

	public String getStlTab() {
		return stlTab;
	}

	public void setStlTab(String stlTab) {
		this.stlTab = stlTab;
	}

	public String getRuleId() {
		return ruleId;
	}

	public void setRuleId(String ruleId) {
		this.ruleId = ruleId;
	}

	public boolean isStageCleared() {
		return stageCleared;
	}

	public void setStageCleared(boolean stageCleared) {
		this.stageCleared = stageCleared;
	}

	public boolean isEditable() {
		return editable;
	}

	public void setEditable(boolean editable) {
		this.editable = editable;
	}

	public boolean isConditional() {
		return conditional;
	}

	public void setConditional(boolean conditional) {
		this.conditional = conditional;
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

	public String getFormTab() {
		return formTab;
	}

	public void setFormTab(String formTab) {
		this.formTab = formTab;
	}
	
	

}

package com.smartdocs.model.helper;



public class WorkFlowState {
	
	public static final String STATUS_INPROCESS = "INPROCESS";
	public static final String STATUS_COMPLETED = "COMPLETED";
	public static final String STATUS_COLLABORATED = "COLLABORATED";
	public static final String STATUS_HOLD = "HOLD";
	
	private String stage;
	private String stageType;
	private String ruleId;
	private String agent;
	private String forwardedFromAgent;
	private int step;
	private String status;
	private boolean isEditable ;
	private boolean stl ;
	private boolean portalStl ;
	
	public WorkFlowState() {
		super();
	}

	public WorkFlowState(String ruleId, String agent, int step, String status,boolean isEditable,boolean stl,boolean portalStl) {
		super();
		this.ruleId = ruleId;
		this.agent = agent;
		this.step = step;
		this.status = status;
		this.isEditable=isEditable;
		this.stl=stl;
		this.portalStl=portalStl;
	}
	
	public WorkFlowState(String ruleId, String agent, int step, String status,boolean isEditable,boolean stl) {
		super();
		this.ruleId = ruleId;
		this.agent = agent;
		this.step = step;
		this.status = status;
		this.isEditable=isEditable;
		this.stl=stl;
	}
	

	
	public String getRuleId() {
		return ruleId;
	}
	public void setRuleId(String ruleId) {
		this.ruleId = ruleId;
	}
	public String getAgent() {
		return agent;
	}
	public void setAgent(String agent) {
		this.agent = agent;
	}
	public int getStep() {
		return step;
	}
	public void setStep(int step) {
		this.step = step;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public boolean isEditable() {
		return isEditable;
	}
	public void setEditable(boolean isEditable) {
		this.isEditable = isEditable;
	}

	public boolean isStl() {
		return this.stl;
	}

	public void setStl(boolean stl) {
		this.stl = stl;
	}

	public String getForwardedFromAgent() {
		return forwardedFromAgent;
	}

	public void setForwardedFromAgent(String forwardedFromAgent) {
		this.forwardedFromAgent = forwardedFromAgent;
	}

	public boolean isPortalStl() {
		return portalStl;
	}

	public void setPortalStl(boolean portalStl) {
		this.portalStl = portalStl;
	}

	public String getStage() {
		return stage;
	}

	public void setStage(String stage) {
		this.stage = stage;
	}

	public String getStageType() {
		return stageType;
	}

	public void setStageType(String stageType) {
		this.stageType = stageType;
	}
	
}

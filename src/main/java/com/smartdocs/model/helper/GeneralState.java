package com.smartdocs.model.helper;



public class GeneralState {
	
	public static final String STAGE_NEW = "NEW";
	public static final String STAGE_INPROGRESS = "inProgress";
	public static final String STAGE_APPROVED = "Approved";
	public static final String STAGE_PARKED = "Parked";
	public static final String STAGE_POSTED = "Posted";
	public static final String STAGE_PAID = "Paid";
	
	private String status;
	private String stlStatus;
	private	WorkFlowState wfState;
	private String stage;
	public GeneralState() {
		super();
	}
	public GeneralState(String status, String stlStatus, WorkFlowState wfState) {
		super();
		this.status = status;
		this.stlStatus = stlStatus;
		this.wfState = wfState;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public String getStlStatus() {
		return stlStatus;
	}
	public void setStlStatus(String stlStatus) {
		this.stlStatus = stlStatus;
	}
	public WorkFlowState getWfState() {
		return wfState;
	}
	public void setWfState(WorkFlowState wfState) {
		this.wfState = wfState;
	}
	public String getStage() {
		return stage;
	}
	public void setStage(String stage) {
		this.stage = stage;
	}
	
	
}

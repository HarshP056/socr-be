package com.smartdocs.model.helper;

import java.util.List;



public class InvoieValidationResult {
	
	public static final String EXCEPTION_GRN_MISSING = "GRN_MISSING";
	public static final String EXCEPTION_WITHGRN_QUANTITY_VARIANCE = "WITHGRN_QUANTITY_VARIANCE";
	public static final String EXCEPTION_WITHOUTGRN_QUANTITY_VARIANCE = "WITH_OUT_GRN_QUANTITY_VARIANCE";
	public static final String EXCEPTION_WITHFRIGHTAMOUNT_SHIPMENTTYPE = "WITH_FRIGHTAMOUNT_SHIPMENTTYPE";
      
	
	public static final String GRN_MISSING="GRN_MISSING";
	public static final String DUPLICATECHECK= "duplicateCheck";
	public static final String VALIDATEVENDOR= "ValidateVendor";
	public static final String WBSELEMENTCHECK= "wbsElementCheck";
	
	public static final String INVALID_APPROVAL_WORKFLOW= "InvalidApprovalWorkflow";

	private boolean success;
	private String type;
	private String message;
	private String description;
	private List<String> messages;
	private List<InvoiceDuplicateRuleResult> result;
	private String stage;
	private Object gstReturns;
	private List<Object> vendorBlockCheck;
	
	public InvoieValidationResult() {
		super();
	}
	
	public InvoieValidationResult(boolean success, String type, String message,String description, String stage) {
		super();
		this.success = success;
		this.type = type;
		this.message = message;
		this.description=description;
		this.stage = stage;
	}
	public InvoieValidationResult(boolean success, String type, String message,String description) {
		super();
		this.success = success;
		this.type = type;
		this.message = message;
		this.description=description;
	}
	public InvoieValidationResult(boolean success, String type,List<String> messages,String decription) {
		super();
		this.success = success;
		this.type = type;
		this.messages = messages;
		this.description=decription;
	}
	public boolean isSuccess() {
		return success;
	}
	public String getType() {
		return type;
	}
	
	public String getStage() {
		return stage;
	}

	public void setStage(String stage) {
		this.stage = stage;
	}

	public void setSuccess(boolean success) {
		this.success = success;
	}
	public void setType(String type) {
		this.type = type;
	}
	public String getMessage() {
		return message;
	}
	
	public List<InvoiceDuplicateRuleResult> getResult() {
		return result;
	}
	public void setResult(List<InvoiceDuplicateRuleResult> result) {
		this.result = result;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	public List<String> getMessages() {
		return messages;
	}
	public void setMessages(List<String> messages) {
		this.messages = messages;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}

	public Object getGstReturns() {
		return gstReturns;
	}

	public void setGstReturns(Object gstReturns) {
		this.gstReturns = gstReturns;
	}

	public List<Object> getVendorBlockCheck() {
		return vendorBlockCheck;
	}

	public void setVendorBlockCheck(List<Object> vendorBlockCheck) {
		this.vendorBlockCheck = vendorBlockCheck;
	}
	
	
}

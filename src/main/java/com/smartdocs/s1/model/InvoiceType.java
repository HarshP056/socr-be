package com.smartdocs.s1.model;

import java.util.List;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import com.smartdocs.s1.dto.BusinessRules;
import com.smartdocs.s1.dto.WFStage;
import com.smartdocs.socr.dto.FormField;

@Document(collection = "invoiceType")
public class InvoiceType {

	public static final String WORKFLOW_TYPE_SEQ = "Sequential";
	public static final String WORKFLOW_TYPE_RULE = "Rule";
	public static final String WORKFLOW_TYPE_STAGE = "Stage";
	public static final String TYPE_FIRE = "FIRE";
	
	@Id
	private String id;
	private String name;
	private String desc;
	private List<String> tags; 
	private boolean defaultSelected;
	private boolean isSupplier;
	
	private boolean isRemitToAddress;
	private boolean isShipToAddress;

	private String[] requiredDocTypes;
	private String dynamicHeaderFields;
	private String dynamicLineFields;

	private List<FormField> headerFields;
	private List<FormField> lineFields;
	private boolean oneTime;
	private List<BusinessRules> businessRules;
	private String category;

	private String workflowEngine;
	private boolean addressEditable;
	private boolean portalApproval;
	private boolean pdfCreate;
	private boolean adhoc;
	private String pdfCreateDocType;
 
	private boolean retention;
	private int retentionPeriod;
	private String apAgent;
	private String workflowType;
	private String version;
	private List<WFStage> wfStages;

	private String complianceDocType;
	private String digitalSigDocType;

	private Double lineItemsAcceptableProbability;
	private boolean attachPoDocument;
	private boolean digitalSigCheck;
	
	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDesc() {
		return desc;
	}

	public void setDesc(String desc) {
		this.desc = desc;
	}

	public boolean isSupplier() {
		return isSupplier;
	}

	public void setSupplier(boolean isSupplier) {
		this.isSupplier = isSupplier;
	}

	public String[] getRequiredDocTypes() {
		return requiredDocTypes;
	}

	public void setRequiredDocTypes(String[] requiredDocTypes) {
		this.requiredDocTypes = requiredDocTypes;
	}

	 

	public List<BusinessRules> getBusinessRules() {
		return businessRules;
	}

	public void setBusinessRules(List<BusinessRules> businessRules) {
		this.businessRules = businessRules;
	}

	public List<FormField> getHeaderFields() {
		return headerFields;
	}

	public void setHeaderFields(List<FormField> headerFields) {
		this.headerFields = headerFields;
	}

	public List<FormField> getLineFields() {
		return lineFields;
	}

	public void setLineFields(List<FormField> lineFields) {
		this.lineFields = lineFields;
	}

	public String getDynamicHeaderFields() {
		return dynamicHeaderFields;
	}

	public void setDynamicHeaderFields(String dynamicHeaderFields) {
		this.dynamicHeaderFields = dynamicHeaderFields;
	}

	public String getDynamicLineFields() {
		return dynamicLineFields;
	}

	public void setDynamicLineFields(String dynamicLineFields) {
		this.dynamicLineFields = dynamicLineFields;
	}

	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	public boolean isRemitToAddress() {
		return isRemitToAddress;
	}

	public void setRemitToAddress(boolean isRemitToAddress) {
		this.isRemitToAddress = isRemitToAddress;
	}

	public boolean isShipToAddress() {
		return isShipToAddress;
	}

	public void setShipToAddress(boolean isShipToAddress) {
		this.isShipToAddress = isShipToAddress;
	}

	public boolean isDefaultSelected() {
		return defaultSelected;
	}

	public void setDefaultSelected(boolean defaultSelected) {
		this.defaultSelected = defaultSelected;
	}

	public List<String> getTags() {
		return tags;
	}

	public void setTags(List<String> tags) {
		this.tags = tags;
	}

	public boolean isPortalApproval() {
		return portalApproval;
	}

	public void setPortalApproval(boolean portalApproval) {
		this.portalApproval = portalApproval;
	}

	public boolean isPdfCreate() {
		return pdfCreate;
	}

	public void setPdfCreate(boolean pdfCreate) {
		this.pdfCreate = pdfCreate;
	}

	public boolean isAdhoc() {
		return adhoc;
	}

	public void setAdhoc(boolean adhoc) {
		this.adhoc = adhoc;
	}

	public String getPdfCreateDocType() {
		return pdfCreateDocType;
	}

	public void setPdfCreateDocType(String pdfCreateDocType) {
		this.pdfCreateDocType = pdfCreateDocType;
	}

	public String getWorkflowEngine() {
		return workflowEngine;
	}

	public void setWorkflowEngine(String workflowEngine) {
		this.workflowEngine = workflowEngine;
	}

	public boolean isAddressEditable() {
		return addressEditable;
	}

	public void setAddressEditable(boolean addressEditable) {
		this.addressEditable = addressEditable;
	}

	public boolean isRetention() {
		return retention;
	}

	public void setRetention(boolean retention) {
		this.retention = retention;
	}

	public int getRetentionPeriod() {
		return retentionPeriod;
	}

	public void setRetentionPeriod(int retentionPeriod) {
		this.retentionPeriod = retentionPeriod;
	}

	public String getApAgent() {
		return apAgent;
	}

	public void setApAgent(String apAgent) {
		this.apAgent = apAgent;
	}

	public boolean isOneTime() {
		return oneTime;
	}

	public void setOneTime(boolean oneTime) {
		this.oneTime = oneTime;
	}
	
	public String getWorkflowType() {
		return workflowType;
	}

	public void setWorkflowType(String workflowType) {
		this.workflowType = workflowType;
	}

	public String getVersion() {
		return version;
	}

	public void setVersion(String version) {
		this.version = version;
	}
	
	public List<WFStage> getWfStages() {
		return wfStages;
	}

	public void setWfStages(List<WFStage> wfStages) {
		this.wfStages = wfStages;
	}


	public String getComplianceDocType() {
		return complianceDocType;
	}

	public void setComplianceDocType(String complianceDocType) {
		this.complianceDocType = complianceDocType;
	}
	

	public Double getLineItemsAcceptableProbability() {
		return lineItemsAcceptableProbability;
	}

	public void setLineItemsAcceptableProbability(Double lineItemsAcceptableProbability) {
		this.lineItemsAcceptableProbability = lineItemsAcceptableProbability;
	}

	public boolean isAttachPoDocument() {
		return attachPoDocument;
	}

	public void setAttachPoDocument(boolean attachPoDocument) {
		this.attachPoDocument = attachPoDocument;
	}

	public String getDigitalSigDocType() {
		return digitalSigDocType;
	}

	public void setDigitalSigDocType(String digitalSigDocType) {
		this.digitalSigDocType = digitalSigDocType;
	}

	public boolean isDigitalSigCheck() {
		return digitalSigCheck;
	}

	public void setDigitalSigCheck(boolean digitalSigCheck) {
		this.digitalSigCheck = digitalSigCheck;
	}
	
	
}


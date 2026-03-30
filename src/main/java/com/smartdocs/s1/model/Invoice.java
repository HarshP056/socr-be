package com.smartdocs.s1.model;

import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.apache.commons.lang.StringUtils;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import com.smartdocs.model.helper.ActivityLog;
import com.smartdocs.model.helper.Address;
import com.smartdocs.model.helper.AdhocApprover;
import com.smartdocs.model.helper.BankDetail;
import com.smartdocs.model.helper.CommentLog;
import com.smartdocs.model.helper.ConfirmationCheckList;
import com.smartdocs.model.helper.CustomUser;
import com.smartdocs.model.helper.DocumentHelper;
import com.smartdocs.model.helper.GeneralState;
import com.smartdocs.model.helper.InvoiceGSTDetails;
import com.smartdocs.model.helper.InvoieValidationResult;
import com.smartdocs.model.helper.LineItems;
import com.smartdocs.model.helper.UtilityInvoiceData;



@Document(collection = "invoice")
public class Invoice {

	public static final String CHANNAL_SCANNER = "SCANNER";
	public static final String CHANNAL_SSP = "PORTAL";
	// public static final String CHANNAL_OCR = "OCR";
	public static final String CHANNAL_EMAIL = "EMAIL";
	public static final String CHANNAL_LAWTRACK = "LAWTRACK";

	public static final String STATUS_PARKED = "Parked";
	public static final String STATUS_POSTED = "Posted";

	public static final String CATEGORY_NPO = "NPO";

	public static final String CATEGORY_PO = "PO";
	public static final String STATUS_COMPLETED = "Completed";
	public static final String STATUS_NONE = "none";

	public static final String POST_STATUS_NONE = "None";
	public static final String POST_STATUS_PENDING = "Pending";
	public static final String POST_STATUS_COMPLETED = "Completed";
	public static final String POST_STATUS_ERROR = "Error";
	
	@Id
	private String id;
	private long sspInvoiceReferenceNo;

	private String logicalSystem;
	private String clientId;

	private String invoiceNumber;
	private String sapInvoiceNo;
	private String fiInvoiceNo;
	private String fiInvoiceYear;
	private String companyCode;
	private String supplierId;
	private String supplier;
	private BankDetail bankDetails;
	private boolean oneTime;
	// Invoice bufferId;
	private String tempBufferId;
	private ZonedDateTime invoiceDate;
	private String capexNo;
	private ZonedDateTime dueDate;
	private ZonedDateTime createdDate;
	private ZonedDateTime supplyDate;
	private ZonedDateTime postedDate;
	private String msmeType;
	private String source;
	private String docheaderText;

	private Address remittoaddress;
	private Address shiptoaddress;

	private String currency;

	// input field.
	private float taxPercent;
	// calculated
	private double subTotal;
	// editable.
	private double discount;
	// calculated
	private double netAmount;
	// editable
	private double taxAmount;
	// editable
	private double freightAmount;
	// calculated
	private double totalAmount;
	// input
	private double totalInvoiceAmount;

	private double invoiceTotalAmount;

	private double roundOff;
	private String roundOffComment;
	private String freightComment;
	private String expenseType;
	private String paymentBlock;
	private String houseBank;
	private String paymentRef;
	private double unplannedDeliveryCost;
	private String assignment;
	private String withholdingTaxType;
	private String withholdingTaxCode;
	private double withholdingTaxBaseAmt;

	private String companyGstNumber;
	private String companyPanNumber;

	private String paymentterms;
	private String freightCarrier;
	private String poNumber;
	private String poDescription;
	private UtilityInvoiceData utilityData;
	// PO// NOnPo// Expense
	private String invoiceCategory;

	private String status;
	private String statusDesc;

	private Map<String, String> headerAttributes;
	private String invoiceType;
	private String creator;

	private boolean isCreatedByVendor;

	// Supplier portal or SAP.
	private String channel;

	private String gstNumber;
	private String panNumber;

	private String requestId;
	private String businessSection;

	// private String cadsNo;
	private DocumentHelper email;
	private String invoiceDocId;
	private List<DocumentHelper> attachments;
	private String notes;
	// private String comments;
	private List<LineItems> invoiceitems;

	private String buyer;
	private String requestor;

	private List<CommentLog> commentLogs;

	private String stageType;
	private String exception;

	private boolean synapseSyncStatus;

	private boolean creditMemo;

	private String cadsNumber;
	private String billAccNumber;
	private String billAccName;

	private List<AdhocApprover> adhocApprovers;
	private List<ActivityLog> activityLogs;

//	private Boolean isSAPSynch;
//	private Long SAPSynchDate;
	private boolean isSAPSynchACK;

	// private boolean isSAPSynch;
	private ZonedDateTime SAPSynchDate;
	private boolean syncToSAP;

	private String requestorEmail;
	private String shoppingCartNo;
	private String shipmentType;
	private boolean confidential;
	private boolean asset;
	private boolean afterFactPO;
	private List<InvoieValidationResult> validationResut;
	private String eventNumber;
	private String eventDescription;
	private boolean analyticsSyncStatus;
	private String bankAccountNumber;
	private String creditMemoNumber;
	private List<ConfirmationCheckList> confirmationChkList;

	private String priority;
	private String costCenter;
	private String wbsElement;
	private String glAccount;
	private String accountNumber;
	private String approver;
	private ZonedDateTime invoiceDocumentDate;
	private String datesOfService;
	private String invoiceTypeCategory;
	private ZonedDateTime paidDate;
	private boolean visibleToVendor;

	private String agentName;
	private String sapAgentId;
	private boolean agentonSAPSide;
	private boolean exported;

	private String vatNumber;
	private boolean duplicate;
	private String year;

	private String abaNo;
	private GeneralState state;
	private InvoieValidationResult exceptions;

	private String paymentMethod;
	private ActivityLog recentActivity;
	private List<String> approvers;
	private boolean hardCopyReceived;
	private ZonedDateTime holdDate;

	private ZonedDateTime hardCopyReceivedDate;
	private ZonedDateTime parkingDate;
	private ZonedDateTime postingDate;

	private String parkedBy;
	private String postedBy;

	private String businessPlace;
	private String businessArea;

	private ZonedDateTime lastUpdated;

	private ZonedDateTime submittedDate;

	private ZonedDateTime completedDate;

	private ZonedDateTime slaDate;

	private String specialGL;

	private boolean archive;

	private String expenseCategory;

	private CustomUser personResponsible;

	private String dprInvoiceNo;
	private String dprInvoiceYear;

	private boolean resubmitted;
	private boolean isSpecailExpenseInvoice;
//	private List<DocumentHelper> poDocuments;
	private String erpDocType;
	private boolean msme;

	private ZonedDateTime lastAssignedDate;

	private String supplierName;

	private ZonedDateTime receivedDate;

	private InvoiceGSTDetails validateGstDetails;
	private String stage;
	private boolean slaBreached;
	private String irnNumber;
	private boolean utility;
	private boolean autoDebit;
	private String cinNumber;
	private String qrCode;
	private String supplyPlace;
	private String customerAddress;
	private String customerName;
	private Double cgst;
	private Double igst;
	private Double ugst;
	private Double sgst;
	private Double cess;
	private String emlHtmlData;
	private String approverFromSubject;
	private String purchaseVoucherNumber;
	private ZonedDateTime purchaseVoucherDate;
	private Boolean reconciled;
	private String purchasingOrg;
	private String plant;

	private String logoUrl;
	private String taxCode;
	private String taxCodeDesc;
	private boolean historicalInvoice;
	private String trainingStatus;
	private String postStatus;
	
	public Invoice() {
		super();
		this.state = new GeneralState();
		this.postStatus=POST_STATUS_NONE;
	}

	
	
	public String getId() {
		return id;
	}

	public long getSspInvoiceReferenceNo() {
		return sspInvoiceReferenceNo;
	}

	public String getInvoiceNumber() {
		return invoiceNumber;
	}

	public String getIrnNumber() {
		return irnNumber;
	}

	public void setIrnNumber(String irnNumber) {
		this.irnNumber = irnNumber;
	}

	public boolean isUtility() {
		return utility;
	}

	public void setUtility(boolean utility) {
		this.utility = utility;
	}

	public boolean isAutoDebit() {
		return autoDebit;
	}

	public void setAutoDebit(boolean autoDebit) {
		this.autoDebit = autoDebit;
	}

	public ZonedDateTime getInvoiceDate() {
		return invoiceDate;
	}

	public ZonedDateTime getDueDate() {
		return dueDate;
	}

	public String getStage() {
		return stage;
	}

	public void setStage(String stage) {
		this.stage = stage;
	}

	public ZonedDateTime getCreatedDate() {
		return createdDate;
	}

	public ZonedDateTime getSupplyDate() {
		return supplyDate;
	}

	public String getBusinessSection() {
		return businessSection;
	}

	public void setBusinessSection(String businessSection) {
		this.businessSection = businessSection;
	}

	public Address getRemittoaddress() {
		return remittoaddress;
	}

	public Address getShiptoaddress() {
		return shiptoaddress;
	}

	public String getPaymentterms() {
		return paymentterms;
	}

	public String getFreightCarrier() {
		return freightCarrier;
	}

	public String getPoNumber() {
		return poNumber;
	}

	public String getInvoiceCategory() {
		return invoiceCategory;
	}

	public String getSupplierId() {
		return supplierId;
	}

	public String getStatus() {
		return status;
	}

	public Map<String, String> getHeaderAttributes() {
		return headerAttributes;
	}

	public String getInvoiceType() {
		return invoiceType;
	}

	public String getCreator() {
		return creator;
	}

	public String getChannel() {
		return channel;
	}

	public String getRequestId() {
		return requestId;
	}

	public List<DocumentHelper> getAttachments() {
		return attachments;
	}

	public String getNotes() {
		return notes;
	}
	//
	// public String getComments() {
	// return comments;
	// }

	public List<LineItems> getInvoiceitems() {
		return invoiceitems;
	}

	/*
	 * public String getRequestorEmailAddress() { return requestorEmailAddress; }
	 */

	public List<CommentLog> getCommentLogs() {
		return commentLogs;
	}

//	public Boolean getIsSAPSynch() {
//		return isSAPSynch;
//	}

	public boolean getIsSAPSynchACK() {
		return isSAPSynchACK;
	}

	public void setId(String id) {
		this.id = id;
	}

	public void setSspInvoiceReferenceNo(long sspInvoiceReferenceNo) {
		this.sspInvoiceReferenceNo = sspInvoiceReferenceNo;
	}

	public void setInvoiceNumber(String invoiceNumber) {
		this.invoiceNumber = invoiceNumber;
	}

	public void setInvoiceDate(ZonedDateTime invoiceDate) {
		this.invoiceDate = invoiceDate;
	}

	public void setDueDate(ZonedDateTime dueDate) {
		this.dueDate = dueDate;
	}

	public void setCreatedDate(ZonedDateTime createdDate) {
		this.createdDate = createdDate;
	}

	public void setSupplyDate(ZonedDateTime supplyDate) {
		this.supplyDate = supplyDate;
	}

	public void setRemittoaddress(Address remittoaddress) {
		this.remittoaddress = remittoaddress;
	}

	public void setShiptoaddress(Address shiptoaddress) {
		this.shiptoaddress = shiptoaddress;
	}

	public void setPaymentterms(String paymentterms) {
		this.paymentterms = paymentterms;
	}

	public void setFreightCarrier(String freightCarrier) {
		this.freightCarrier = freightCarrier;
	}

	public void setPoNumber(String poNumber) {
		this.poNumber = poNumber;
	}

	public void setInvoiceCategory(String invoiceCategory) {
		this.invoiceCategory = invoiceCategory;
	}

	public void setSupplierId(String supplierId) {
		this.supplierId = supplierId;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public void setHeaderAttributes(Map<String, String> headerAttributes) {
		this.headerAttributes = headerAttributes;
	}

	public void setInvoiceType(String invoiceType) {
		this.invoiceType = invoiceType;
	}

	public void setCreator(String creator) {
		this.creator = creator;
	}

	public void setChannel(String channel) {
		this.channel = channel;
	}

	public void setRequestId(String requestId) {
		this.requestId = requestId;
	}

	public void setAttachments(List<DocumentHelper> attachments) {
		this.attachments = attachments;
	}

	public void setNotes(String notes) {
		this.notes = notes;
	}

	// public void setComments(String comments) {
	// this.comments = comments;
	// }

	/*
	 * public String getCadsNo() { return cadsNo; }
	 * 
	 * public void setCadsNo(String cadsNo) { this.cadsNo = cadsNo; }
	 */

	public void setInvoiceitems(List<LineItems> invoiceitems) {
		this.invoiceitems = invoiceitems;
	}

	/*
	 * public void setRequestorEmailAddress(String requestorEmailAddress) {
	 * this.requestorEmailAddress = requestorEmailAddress; }
	 */

	public void setCommentLogs(List<CommentLog> commentLogs) {
		this.commentLogs = commentLogs;
	}

//	public void setIsSAPSynch(Boolean isSAPSynch) {
//		this.isSAPSynch = isSAPSynch;
//	}

	public void setIsSAPSynchACK(boolean isSAPSynchACK) {
		this.isSAPSynchACK = isSAPSynchACK;
	}

	public String getCurrency() {
		return currency;
	}

	public Double getFreightAmount() {
		return freightAmount;
	}

	public Float getTaxPercent() {
		return taxPercent;
	}

	public void setTaxPercent(Float taxPercent) {
		this.taxPercent = taxPercent;
	}

	public void setCurrency(String currency) {
		this.currency = currency;
	}

//	public Double getTotalDiscount() {
//		return totalDiscount;
//	}
//	public void setTotalDiscount(Double totalDiscount) {
//		this.totalDiscount = totalDiscount;
//	}
//	public Double getAdditionalDiscount() {
//		return additionalDiscount;
//	}
//	public void setAdditionalDiscount(Double additionalDiscount) {
//		this.additionalDiscount = additionalDiscount;
//	}

	public void setFreightAmount(Double freightAmount) {
		this.freightAmount = freightAmount;
	}

	public String getSapInvoiceNo() {
		return sapInvoiceNo;
	}

	public void setSapInvoiceNo(String sapInvoiceNo) {
		this.sapInvoiceNo = sapInvoiceNo;
	}

	public boolean isCreditMemo() {
		return creditMemo;
	}

	public String getRequestor() {
		return requestor;
	}

	public String getCadsNumber() {
		return cadsNumber;
	}

	public String getBillAccNumber() {
		return billAccNumber;
	}

	public String getBillAccName() {
		return billAccName;
	}

	public void setCreditMemo(boolean creditMemo) {
		this.creditMemo = creditMemo;
	}

	public void setRequestor(String requestor) {
		this.requestor = requestor;
	}

	public void setCadsNumber(String cadsNumber) {
		this.cadsNumber = cadsNumber;
	}

	public void setBillAccNumber(String billAccNumber) {
		this.billAccNumber = billAccNumber;
	}

	public void setBillAccName(String billAccName) {
		this.billAccName = billAccName;
	}

//	public Double getTotalNetAmount() {
//		return (this.getSubTotal() == null ? 0 : this.getSubTotal())
//				- (this.getAdditionalDiscount() == null ? 0 : this.getAdditionalDiscount());
//	}
//
//	public Double getTotalAmount() {
//		return (getTotalNetAmount()) + (this.getFreightAmount() == null ? 0 : this.getFreightAmount());
//	}
//
//	public Double getTotalTaxAmount() {
//		
//		 if(this.getTaxAmount()!=null && this.getTaxAmount()>0) {
//			return this.getTaxAmount();
//		}
//		else return 0.0;
//	}
//
//	public Double getTotalGrossAmount() {
//		return this.getTotalTaxAmount() + this.getTotalAmount();
//	}

	public void addCommentLogs(String commentLogs, String userId) {
		if ((commentLogs != null && !commentLogs.trim().equals(""))) {
			if (this.getCommentLogs() == null) {
				this.setCommentLogs(new ArrayList<>());
			}
			this.getCommentLogs().add(new CommentLog(false, commentLogs, userId));
		}

	}

	public void addCommentLogs(boolean workFlow, String commentLogs, String userId, String oldStatus,
			String newStatus) {
		if (workFlow || (commentLogs != null && !commentLogs.trim().equals(""))) {
			if (this.getCommentLogs() == null) {
				this.setCommentLogs(new ArrayList<>());
			}
			this.getCommentLogs().add(new CommentLog(workFlow, commentLogs, userId, oldStatus, newStatus));
		}
	}

	public List<ActivityLog> getActivityLogs() {
		return activityLogs;
	}

	public void setActivityLogs(List<ActivityLog> activityLogs) {
		this.activityLogs = activityLogs;
	}

	public void addActivityLogs(ActivityLog activityLog) {
		if (this.getActivityLogs() == null) {
			this.setActivityLogs(new ArrayList<>());
		}
		if (this.getActivityLogs().size() > 1) {
			ActivityLog activityLog2 = this.activityLogs.get(this.getActivityLogs().size() - 1);
			if (activityLog.getStep() == activityLog2.getStep()) {
				activityLog.setSeq(activityLog2.getSeq() + 1);
			}
		}

		this.getActivityLogs().add(activityLog);
	}

	public String getBuyer() {
		return buyer;
	}

	public void setBuyer(String buyer) {
		this.buyer = buyer;
	}

	public List<AdhocApprover> getAdhocApprovers() {
		return adhocApprovers;
	}

	public void setAdhocApprovers(List<AdhocApprover> adhocApprovers) {
		this.adhocApprovers = adhocApprovers;
	}

	public String getShoppingCartNo() {
		return shoppingCartNo;
	}

	public void setShoppingCartNo(String shoppingCartNo) {
		this.shoppingCartNo = shoppingCartNo;
	}

	public String getShipmentType() {
		return shipmentType;
	}

	public Double getCgst() {
		return cgst;
	}

	public void setCgst(Double cgst) {
		this.cgst = cgst;
	}

	public Double getIgst() {
		return igst;
	}

	public void setIgst(Double igst) {
		this.igst = igst;
	}

	public Double getUgst() {
		return ugst;
	}

	public void setUgst(Double ugst) {
		this.ugst = ugst;
	}

	public Double getSgst() {
		return sgst;
	}

	public void setSgst(Double sgst) {
		this.sgst = sgst;
	}

	public void setShipmentType(String shipmentType) {
		this.shipmentType = shipmentType;
	}

	public boolean isConfidential() {
		return confidential;
	}

	public void setConfidential(boolean confidential) {
		this.confidential = confidential;
	}

	public String getPoDescription() {
		return poDescription;
	}

	public void setPoDescription(String poDescription) {
		this.poDescription = poDescription;
	}

	public boolean isAfterFactPO() {
		return afterFactPO;
	}

	public void setAfterFactPO(boolean afterFactPO) {
		this.afterFactPO = afterFactPO;
	}

	public List<InvoieValidationResult> getValidationResut() {
		return validationResut;
	}

	public void setValidationResut(List<InvoieValidationResult> validationResut) {
		this.validationResut = validationResut;
	}

	public String getEventNumber() {
		return eventNumber;
	}

	public void setEventNumber(String eventNumber) {
		this.eventNumber = eventNumber;
	}

	public String getEventDescription() {
		return eventDescription;
	}

	public void setEventDescription(String eventDescription) {
		this.eventDescription = eventDescription;
	}

	public boolean isAnalyticsSyncStatus() {
		return analyticsSyncStatus;
	}

	public void setAnalyticsSyncStatus(boolean analyticsSyncStatus) {
		this.analyticsSyncStatus = analyticsSyncStatus;
	}

	public String getBankAccountNumber() {
		return bankAccountNumber;
	}

	public void setBankAccountNumber(String bankAccountNumber) {
		this.bankAccountNumber = bankAccountNumber;
	}

	public String getStatusDesc() {
		return statusDesc;
	}

	public void setStatusDesc(String statusDesc) {
		this.statusDesc = statusDesc;
	}

	public String getRequestorEmail() {
		return requestorEmail;
	}

	public void setRequestorEmail(String requestorEmail) {
		this.requestorEmail = requestorEmail;
	}

	public String getAbaNo() {
		return abaNo;
	}

	public void setAbaNo(String abaNo) {
		this.abaNo = abaNo;
	}

	public String getCostCenter() {
		return costCenter;
	}

	public String getWbsElement() {
		return wbsElement;
	}

	public String getGlAccount() {
		return glAccount;
	}

	public String getAccountNumber() {
		return accountNumber;
	}

	public String getApprover() {
		return approver;
	}

	public ZonedDateTime getInvoiceDocumentDate() {
		return invoiceDocumentDate;
	}

	public ZonedDateTime getPaidDate() {
		return paidDate;
	}

	public void setCostCenter(String costCenter) {
		this.costCenter = costCenter;
	}

	public void setWbsElement(String wbsElement) {
		this.wbsElement = wbsElement;
	}

	public void setGlAccount(String glAccount) {
		this.glAccount = glAccount;
	}

	public void setAccountNumber(String accountNumber) {
		this.accountNumber = accountNumber;
	}

	public void setApprover(String approver) {
		this.approver = approver;
	}

	public void setInvoiceDocumentDate(ZonedDateTime invoiceDocumentDate) {
		this.invoiceDocumentDate = invoiceDocumentDate;
	}

	public void setPaidDate(ZonedDateTime paidDate) {
		this.paidDate = paidDate;
	}

	public String getDatesOfService() {
		return datesOfService;
	}

	public void setDatesOfService(String datesOfService) {
		this.datesOfService = datesOfService;
	}

	public boolean isCreatedByVendor() {
		return isCreatedByVendor;
	}

	public void setCreatedByVendor(boolean isCreatedByVendor) {
		this.isCreatedByVendor = isCreatedByVendor;
	}

	public String getInvoiceTypeCategory() {
		return invoiceTypeCategory;
	}

	public void setInvoiceTypeCategory(String invoiceTypeCategory) {
		this.invoiceTypeCategory = invoiceTypeCategory;
	}

	public boolean isVisibleToVendor() {
		return visibleToVendor;
	}

	public void setVisibleToVendor(boolean visibleToVendor) {
		this.visibleToVendor = visibleToVendor;
	}

	public String getCompanyCode() {
		return companyCode;
	}

	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}

	public void resetAttachmentUploadeByInfo(String uploadedBy, int usrUploaded, Map<String, String> docTypes) {

		if (this.attachments != null && this.attachments.size() > 0) {

			for (DocumentHelper attachment : this.attachments) {
				if (docTypes != null && docTypes.get(attachment.getDocumentType()) != null) {
					attachment.setDocumentTypeDesc(docTypes.get(attachment.getDocumentType()));
				}

				if (attachment.getUploadedDate() == null) {
					attachment.setUploadedDate(ZonedDateTime.now());
				}
				if (attachment.getUploadedBy() == null || StringUtils.isBlank(uploadedBy)) {
					attachment.setUploadedBy(uploadedBy);
//					attachment.setUsrUploaded(usrUploaded);
				}
			}
		}
	}

	public Double getTaxAmount() {
		return taxAmount;
	}

	public void setTaxAmount(Double taxAmount) {
		this.taxAmount = taxAmount;
	}

//	public void updateAgent(Agent agent) {
//		if (agent != null) {
//			this.agentName = agent.getAgentName();
//			this.sapAgentId = agent.getSapAgentId();
//			this.agentonSAPSide = agent.isAgentonSAPSide();
//		} else {
//			this.agentName = null;
//			this.sapAgentId = null;
//			this.agentonSAPSide = false;
//		}
//	}

	public String getAgentName() {
		return agentName;
	}

	public void setAgentName(String agentName) {
		this.agentName = agentName;
	}

	public String getSapAgentId() {
		return sapAgentId;
	}

	public void setSapAgentId(String sapAgentId) {
		this.sapAgentId = sapAgentId;
	}

	public boolean isAgentonSAPSide() {
		return agentonSAPSide;
	}

	public void setAgentonSAPSide(boolean agentonSAPSide) {
		this.agentonSAPSide = agentonSAPSide;
	}

	public boolean isDuplicate() {
		return duplicate;
	}

	public void setDuplicate(boolean duplicate) {
		this.duplicate = duplicate;
	}

	public DocumentHelper getEmail() {
		return email;
	}

	public void setEmail(DocumentHelper email) {
		this.email = email;
	}

	public String getInvoiceDocId() {
		return invoiceDocId;
	}

	public void setInvoiceDocId(String invoiceDocId) {
		this.invoiceDocId = invoiceDocId;
	}

	public String getLogicalSystem() {
		return logicalSystem;
	}

	public void setLogicalSystem(String logicalSystem) {
		this.logicalSystem = logicalSystem;
	}

	public String getYear() {
		return year;
	}

	public void setYear(String year) {
		this.year = year;
	}

	public ZonedDateTime getPostedDate() {
		return postedDate;
	}

	public void setPostedDate(ZonedDateTime postedDate) {
		this.postedDate = postedDate;
	}

	public boolean isExported() {
		return exported;
	}

	public void setExported(boolean exported) {
		this.exported = exported;
	}

	public String getTempBufferId() {
		return tempBufferId;
	}

	public void setTempBufferId(String tempBufferId) {
		this.tempBufferId = tempBufferId;
	}

	public GeneralState getState() {
		return state;
	}

	public void setState(GeneralState state) {
		this.state = state;
	}
////////////////////////////////////////////////////////////////////////////////////////////////////////
////////////////////////////////////////////////////////////////////////////////////////////////////////

//	public void recalculateAmount() {
//		if (this.getInvoiceitems() == null || this.getInvoiceitems().size() == 0) {
//			 
//		} else {
//			double subTotal=0.0d;
//			double totalDiscount=0.0d;
//			for (LineItems lineItem : this.getInvoiceitems()) {
//				try {
//					double qty = (lineItem.getQuantity() == null) ? 1 : lineItem.getQuantity();
//					double unitPrice = (lineItem.getUnitPrice() == null) ? 0 : lineItem.getUnitPrice();
//					double disc = ((lineItem.getDiscountamount() == null) ? 0 : lineItem.getDiscountamount());
//					double netAmount = qty * unitPrice - disc;
//					lineItem.setNetAmount(netAmount);
//					subTotal = subTotal + netAmount;
//					System.out.println("qty:" + qty + ", unit price:" + unitPrice + ", discount:" + disc
//							+ ", subtotal :" + subTotal);
//
//					totalDiscount = totalDiscount + disc;
//				} catch (Exception numbe) {
//					numbe.printStackTrace();
//				}
//
//			}
//			System.out.println("subTotal:" + subTotal);
//			this.setSubTotal(subTotal);
//			//this.setTotalDiscount(totalDiscount);
//		}
//	}

	public double getDiscount() {
		return discount;
	}

	public double getSubTotal() {
		return subTotal;
	}

	public void setSubTotal(double subTotal) {
		this.subTotal = subTotal;
	}

	public void setDiscount(double discount) {
		this.discount = discount;
	}

	public double getNetAmount() {
		return netAmount;
	}

	public double getTotalAmount() {
		return totalAmount;
	}

	public double getTotalInvoiceAmount() {
		return totalInvoiceAmount;
	}

	public void setTotalInvoiceAmount(double totalInvoiceAmount) {
		this.totalInvoiceAmount = totalInvoiceAmount;
	}

	public void setNetAmount(double netAmount) {
		this.netAmount = netAmount;
	}

	public void setTotalAmount(double totalAmount) {
		this.totalAmount = totalAmount;
	}

	public void setTaxAmount(double taxAmount) {
		this.taxAmount = taxAmount;
	}

	public void setFreightAmount(double freightAmount) {
		this.freightAmount = freightAmount;
	}

	public String getVatNumber() {
		return vatNumber;
	}

	public void setVatNumber(String vatNumber) {
		this.vatNumber = vatNumber;
	}

	public void setTaxPercent(float taxPercent) {
		this.taxPercent = taxPercent;
	}

	public ZonedDateTime getSAPSynchDate() {
		return SAPSynchDate;
	}

	public void setSAPSynchDate(ZonedDateTime sAPSynchDate) {
		SAPSynchDate = sAPSynchDate;
	}

	public boolean isSyncToSAP() {
		return syncToSAP;
	}

	public void setSyncToSAP(boolean syncToSAP) {
		this.syncToSAP = syncToSAP;
	}

	public InvoieValidationResult getExceptions() {
		return exceptions;
	}

	public void setExceptions(InvoieValidationResult exceptions) {
		this.exceptions = exceptions;
	}

	public void reCalculate() {
		double subtotal = 0;
		if (invoiceitems != null) {
			for (LineItems lineItem : invoiceitems) {
				if (!creditMemo && !"dpr".equalsIgnoreCase(this.getSource())) {
//					lineItem.reCalculate("PO".equalsIgnoreCase(this.getInvoiceCategory()));
				}
				if (creditMemo) {

					subtotal = subtotal + lineItem.getSubTotal();
				} else {
					if (lineItem.getDebitOrCreditIndicator() != null
							&& lineItem.getDebitOrCreditIndicator().equalsIgnoreCase("C")) {
						subtotal = subtotal - lineItem.getSubTotal();
					} else {
						subtotal = subtotal + lineItem.getSubTotal();
					}
				}
				// subtotal=subtotal+lineItem.getSubTotal();
			}
		}
		this.subTotal = subtotal;
		this.netAmount = subtotal - discount;
		this.totalAmount = this.getNetAmount() + this.getTaxAmount() + this.getFreightAmount() + this.roundOff;
		// this.netAmount=this.getTotal()+this.getTax();
	}

	public String getDocheaderText() {
		return docheaderText;
	}

	public void setDocheaderText(String docheaderText) {
		this.docheaderText = docheaderText;
	}

	public String getPaymentMethod() {
		return paymentMethod;
	}

	public void setPaymentMethod(String paymentMethod) {
		this.paymentMethod = paymentMethod;
	}

	public List<String> getApprovers() {
		return approvers;
	}

	public void setApprovers(List<String> approvers) {
		this.approvers = approvers;
	}

	public void setApproversSet(Set<String> approvers) {
		if (approvers != null) {
			this.approvers = new ArrayList<>(approvers);
		} else
			this.approvers = null;
	}

	public ActivityLog getRecentActivity() {
		return recentActivity;
	}

	public void setRecentActivity(ActivityLog recentActivity) {
		this.recentActivity = recentActivity;
	}

	public boolean isAsset() {
		return asset;
	}

	public void setAsset(boolean asset) {
		this.asset = asset;
	}

	public BankDetail getBankDetails() {
		return bankDetails;
	}

	public void setBankDetails(BankDetail bankDetails) {
		this.bankDetails = bankDetails;
	}

	public boolean isOneTime() {
		return oneTime;
	}

	public void setOneTime(boolean oneTime) {
		this.oneTime = oneTime;
	}

	public ZonedDateTime getHoldDate() {
		return holdDate;
	}

	public void setHoldDate(ZonedDateTime holdDate) {
		this.holdDate = holdDate;
	}

	public String getClientId() {
		return clientId;
	}

	public void setClientId(String clientId) {
		this.clientId = clientId;
	}

	public String getSource() {
		return source;
	}

	public void setSource(String source) {
		this.source = source;
	}

	public String getGstNumber() {
		return gstNumber;
	}

	public void setGstNumber(String gstNumber) {
		this.gstNumber = gstNumber;
	}

	public String getCreditMemoNumber() {
		return creditMemoNumber;
	}

	public void setCreditMemoNumber(String creditMemoNumber) {
		this.creditMemoNumber = creditMemoNumber;
	}

	public List<ConfirmationCheckList> getConfirmationChkList() {
		return confirmationChkList;
	}

	public void setConfirmationChkList(List<ConfirmationCheckList> confirmationChkList) {
		this.confirmationChkList = confirmationChkList;
	}

	public boolean isHardCopyReceived() {
		return hardCopyReceived;
	}

	public void setHardCopyReceived(boolean hardCopyReceived) {
		this.hardCopyReceived = hardCopyReceived;
	}

	public String getMsmeType() {
		return msmeType;
	}

	public void setMsmeType(String msmeType) {
		this.msmeType = msmeType;
	}

	public String getPanNumber() {
		return panNumber;
	}

	public void setPanNumber(String panNumber) {
		this.panNumber = panNumber;
	}

	public String getPaymentBlock() {
		return paymentBlock;
	}

	public void setPaymentBlock(String paymentBlock) {
		this.paymentBlock = paymentBlock;
	}

	public String getHouseBank() {
		return houseBank;
	}

	public void setHouseBank(String houseBank) {
		this.houseBank = houseBank;
	}

	public String getPaymentRef() {
		return paymentRef;
	}

	public void setPaymentRef(String paymentRef) {
		this.paymentRef = paymentRef;
	}

	public double getUnplannedDeliveryCost() {
		return unplannedDeliveryCost;
	}

	public void setUnplannedDeliveryCost(double unplannedDeliveryCost) {
		this.unplannedDeliveryCost = unplannedDeliveryCost;
	}

	public String getAssignment() {
		return assignment;
	}

	public void setAssignment(String assignment) {
		this.assignment = assignment;
	}

	public String getWithholdingTaxType() {
		return withholdingTaxType;
	}

	public void setWithholdingTaxType(String withholdingTaxType) {
		this.withholdingTaxType = withholdingTaxType;
	}

	public String getWithholdingTaxCode() {
		return withholdingTaxCode;
	}

	public void setWithholdingTaxCode(String withholdingTaxCode) {
		this.withholdingTaxCode = withholdingTaxCode;
	}

	public double getWithholdingTaxBaseAmt() {
		return withholdingTaxBaseAmt;
	}

	public void setWithholdingTaxBaseAmt(double withholdingTaxBaseAmt) {
		this.withholdingTaxBaseAmt = withholdingTaxBaseAmt;
	}

	public void setSAPSynchACK(boolean isSAPSynchACK) {
		this.isSAPSynchACK = isSAPSynchACK;
	}

	public ZonedDateTime getHardCopyReceivedDate() {
		return hardCopyReceivedDate;
	}

	public void setHardCopyReceivedDate(ZonedDateTime hardCopyReceivedDate) {
		this.hardCopyReceivedDate = hardCopyReceivedDate;
	}

	public ZonedDateTime getParkingDate() {
		return parkingDate;
	}

	public void setParkingDate(ZonedDateTime parkingDate) {
		this.parkingDate = parkingDate;
	}

	public ZonedDateTime getPostingDate() {
		return postingDate;
	}

	public void setPostingDate(ZonedDateTime postingDate) {
		this.postingDate = postingDate;
	}

	public String getParkedBy() {
		return parkedBy;
	}

	public void setParkedBy(String parkedBy) {
		this.parkedBy = parkedBy;
	}

	public String getPostedBy() {
		return postedBy;
	}

	public void setPostedBy(String postedBy) {
		this.postedBy = postedBy;
	}

	public String getExpenseType() {
		return expenseType;
	}

	public void setExpenseType(String expenseType) {
		this.expenseType = expenseType;
	}

	public String getBusinessPlace() {
		return businessPlace;
	}

	public void setBusinessPlace(String businessPlace) {
		this.businessPlace = businessPlace;
	}

	public String getBusinessArea() {
		return businessArea;
	}

	public void setBusinessArea(String businessArea) {
		this.businessArea = businessArea;
	}

	public String getPriority() {
		return priority;
	}

	public void setPriority(String priority) {
		this.priority = priority;
	}

	public ZonedDateTime getLastUpdated() {
		return lastUpdated;
	}

	public void setLastUpdated(ZonedDateTime lastUpdated) {
		this.lastUpdated = lastUpdated;
	}

	public String getCompanyGstNumber() {
		return companyGstNumber;
	}

	public void setCompanyGstNumber(String companyGstNumber) {
		this.companyGstNumber = companyGstNumber;
	}

	public String getCompanyPanNumber() {
		return companyPanNumber;
	}

	public void setCompanyPanNumber(String companyPanNumber) {
		this.companyPanNumber = companyPanNumber;
	}

	public ZonedDateTime getSubmittedDate() {
		return submittedDate;
	}

	public void setSubmittedDate(ZonedDateTime submittedDate) {
		this.submittedDate = submittedDate;
	}

	public ZonedDateTime getSlaDate() {
		return slaDate;
	}

	public void setSlaDate(ZonedDateTime slaDate) {
		this.slaDate = slaDate;
	}

	public ZonedDateTime getCompletedDate() {
		return completedDate;
	}

	public void setCompletedDate(ZonedDateTime completedDate) {
		this.completedDate = completedDate;
	}

	public double getRoundOff() {
		return roundOff;
	}

	public void setRoundOff(double roundOff) {
		this.roundOff = roundOff;
	}

	public String getSpecialGL() {
		return specialGL;
	}

	public void setSpecialGL(String specialGL) {
		this.specialGL = specialGL;
	}

	public String getRoundOffComment() {
		return roundOffComment;
	}

	public void setRoundOffComment(String roundOffComment) {
		this.roundOffComment = roundOffComment;
	}

	public String getFreightComment() {
		return freightComment;
	}

	public void setFreightComment(String freightComment) {
		this.freightComment = freightComment;
	}

	public String getFiInvoiceNo() {
		return fiInvoiceNo;
	}

	public void setFiInvoiceNo(String fiInvoiceNo) {
		this.fiInvoiceNo = fiInvoiceNo;
	}

	public String getFiInvoiceYear() {
		return fiInvoiceYear;
	}

	public void setFiInvoiceYear(String fiInvoiceYear) {
		this.fiInvoiceYear = fiInvoiceYear;
	}

	public boolean isArchive() {
		return archive;
	}

	public void setArchive(boolean archive) {
		this.archive = archive;
	}

	public double getInvoiceTotalAmount() {
		return invoiceTotalAmount;
	}

	public void setInvoiceTotalAmount(double invoiceTotalAmount) {
		this.invoiceTotalAmount = invoiceTotalAmount;
	}

	public String getExpenseCategory() {
		return expenseCategory;
	}

	public void setExpenseCategory(String expenseCategory) {
		this.expenseCategory = expenseCategory;
	}

	public CustomUser getPersonResponsible() {
		return personResponsible;
	}

	public void setPersonResponsible(CustomUser personResponsible) {
		this.personResponsible = personResponsible;
	}

	public String getDprInvoiceNo() {
		return dprInvoiceNo;
	}

	public void setDprInvoiceNo(String dprInvoiceNo) {
		this.dprInvoiceNo = dprInvoiceNo;
	}

	public String getDprInvoiceYear() {
		return dprInvoiceYear;
	}

	public void setDprInvoiceYear(String dprInvoiceYear) {
		this.dprInvoiceYear = dprInvoiceYear;
	}

	public boolean isResubmitted() {
		return resubmitted;
	}

	public void setResubmitted(boolean resubmitted) {
		this.resubmitted = resubmitted;
	}

	public boolean isSpecailExpenseInvoice() {
		return isSpecailExpenseInvoice;
	}

	public void setSpecailExpenseInvoice(boolean isSpecailExpenseInvoice) {
		this.isSpecailExpenseInvoice = isSpecailExpenseInvoice;
	}

	public String getErpDocType() {
		return erpDocType;
	}

	public void setErpDocType(String erpDocType) {
		this.erpDocType = erpDocType;
	}

	public boolean isMsme() {
		return msme;
	}

	public void setMsme(boolean msme) {
		this.msme = msme;
	}

	public ZonedDateTime getLastAssignedDate() {
		return lastAssignedDate;
	}

	public void setLastAssignedDate(ZonedDateTime lastAssignedDate) {
		this.lastAssignedDate = lastAssignedDate;
	}

	public String getSupplierName() {
		return supplierName;
	}

	public void setSupplierName(String supplierName) {
		this.supplierName = supplierName;
	}

	public ZonedDateTime getReceivedDate() {
		return receivedDate;
	}

	public void setReceivedDate(ZonedDateTime receivedDate) {
		this.receivedDate = receivedDate;
	}

	public boolean isSynapseSyncStatus() {
		return synapseSyncStatus;
	}

	public void setSynapseSyncStatus(boolean synapseSyncStatus) {
		this.synapseSyncStatus = synapseSyncStatus;
	}

	public InvoiceGSTDetails getValidateGstDetails() {
		return validateGstDetails;
	}

	public void setValidateGstDetails(InvoiceGSTDetails validateGstDetails) {
		this.validateGstDetails = validateGstDetails;
	}

	public boolean isSlaBreached() {
		return slaBreached;
	}

	public void setSlaBreached(boolean slaBreached) {
		this.slaBreached = slaBreached;
	}

	public String getStageType() {
		return stageType;
	}

	public void setStageType(String stageType) {
		this.stageType = stageType;
	}

	public String getException() {
		return exception;
	}

	public void setException(String exception) {
		this.exception = exception;
	}

	public String getCinNumber() {
		return cinNumber;
	}

	public void setCinNumber(String cinNumber) {
		this.cinNumber = cinNumber;
	}

	public String getQrCode() {
		return qrCode;
	}

	public void setQrCode(String qrCode) {
		this.qrCode = qrCode;
	}

	public String getSupplyPlace() {
		return supplyPlace;
	}

	public void setSupplyPlace(String supplyPlace) {
		this.supplyPlace = supplyPlace;
	}

	public String getCustomerAddress() {
		return customerAddress;
	}

	public void setCustomerAddress(String customerAddress) {
		this.customerAddress = customerAddress;
	}

	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	public String getEmlHtmlData() {
		return emlHtmlData;
	}

	public void setEmlHtmlData(String emlHtmlData) {
		this.emlHtmlData = emlHtmlData;
	}

	public String getApproverFromSubject() {
		return approverFromSubject;
	}

	public void setApproverFromSubject(String approverFromSubject) {
		this.approverFromSubject = approverFromSubject;
	}


	public String getLogoUrl() {
		return logoUrl;
	}

	public void setLogoUrl(String logoUrl) {
		this.logoUrl = logoUrl;
	}
	
	public Double getCess() {
		return cess;
	}

	public void setCess(Double cess) {
		this.cess = cess;
	}

	public String getPurchaseVoucherNumber() {
		return purchaseVoucherNumber;
	}

	public void setPurchaseVoucherNumber(String purchaseVoucherNumber) {
		this.purchaseVoucherNumber = purchaseVoucherNumber;
	}

	public ZonedDateTime getPurchaseVoucherDate() {
		return purchaseVoucherDate;
	}

	public void setPurchaseVoucherDate(ZonedDateTime purchaseVoucherDate) {
		this.purchaseVoucherDate = purchaseVoucherDate;
	}

	public Boolean getReconciled() {
		return reconciled;
	}

	public void setReconciled(Boolean reconciled) {
		this.reconciled = reconciled;
	}

	public String getPurchasingOrg() {
		return purchasingOrg;
	}

	public void setPurchasingOrg(String purchasingOrg) {
		this.purchasingOrg = purchasingOrg;
	}

	public String getPlant() {
		return plant;
	}

	public void setPlant(String plant) {
		this.plant = plant;
	}

	public UtilityInvoiceData getUtilityData() {
		return utilityData;
	}

	public void setUtilityData(UtilityInvoiceData utilityData) {
		this.utilityData = utilityData;
	}

	public String getSupplier() {
		return supplier;
	}

	public void setSupplier(String supplier) {
		this.supplier = supplier;
	}

	public String getCapexNo() {
		return capexNo;
	}

	public void setCapexNo(String capexNo) {
		this.capexNo = capexNo;
	}

	public String getTaxCodeDesc() {
		return taxCodeDesc;
	}

	public void setTaxCodeDesc(String taxCodeDesc) {
		this.taxCodeDesc = taxCodeDesc;
	}

	public String getTaxCode() {
		return taxCode;
	}

	public void setTaxCode(String taxCode) {
		this.taxCode = taxCode;
	}

	public String getTrainingStatus() {
		return trainingStatus;
	}



	public void setTrainingStatus(String trainingStatus) {
		this.trainingStatus = trainingStatus;
	}



	public String getPostStatus() {
		return postStatus;
	}



	public void setPostStatus(String postStatus) {
		this.postStatus = postStatus;
	}



	public boolean isHistoricalInvoice() {
		return historicalInvoice;
	}



	public void setHistoricalInvoice(boolean historicalInvoice) {
		this.historicalInvoice = historicalInvoice;
	}
	
	
	
}

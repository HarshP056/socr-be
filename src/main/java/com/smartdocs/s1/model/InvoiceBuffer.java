package com.smartdocs.s1.model;

import java.time.ZonedDateTime;
import java.util.List;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import com.smartdocs.model.helper.Address;
import com.smartdocs.model.helper.DocumentHelper;
import com.smartdocs.model.helper.LineItems;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "InvoiceBuffer")
public class InvoiceBuffer {

	public static final String STATUS_JUNK = "JUNK";
	public static final String STATUS_OCR = "OCR";
	public static final String STATUS_NEW = "NEW";
	public static final String STATUS_PROCEED = "PROCESSED";
	public static final String STATUS_REJECTED = "REJECTED";
	public static final String STATUS_INIT = "INIT";
	public static final String STATUS_ERROR = "ERROR";
	public static final String STATUS_OCR_COMPLETED = "OCR_COMPLETED";
	

	@Id
	private String id;
	private String logicalSystem;
	private String clientId;
	private String source;
	private String fromEmail;
	private String subject;
	private String channelEmail;
	private String status;
	private int totalAttachments;
	private ZonedDateTime receivedDate;
	private DocumentHelper email;
	private String invoiceDocId;
	private String originalInvoiceDocId;
	private List<DocumentHelper> attachments;
	private String title;
	private String jobId;
	private String txDocId;
	private String groupId;
	private String vendorGSTNumber;
	private String ocrMappingProfile;
	private boolean utility;
	private String technicalEmailId;
	private String emlHtmlData;
	private String portalInvoiceType;
	private String abbyAuth;
	private String abbyBatchId;
	private String abbySessionId;
	private String invoiceNumber;
	private String companyCode;
	private String supplierId;
	private String supplier;
	private String gstNumber;
	private ZonedDateTime invoiceDate;
	private double otherAmount;
	private ZonedDateTime dueDate;
	private ZonedDateTime createdDate;
	private ZonedDateTime supplyDate;
	private boolean creditMemo;
	private String currency;
	private String companyPanNumber;
	private float taxPercent;
	private double subTotal;
	private double discount;
	private double taxAmount;
	private double freightAmount;
	private double totalAmount;
	private double totalInvoiceAmount;
	private String paymentterms;
	private String freightCarrier;
	private String poNumber;
	private String poDescription;
	private String invoiceCategory;
	private String invoiceType;
	private String creator;
	private String channel;
	private String requestor;
	private String requestorEmail;
	private String notes;
	private List<LineItems> invoiceitems;
	private String ocrXML;
	private String rejectionReason;
	private Address remitToAddress;
	private Address shipToAddress;
	private boolean editable;
	private String ocrProfile;
	private String projectId;
	private String companyGstNumber;
	private String sspInvoiceReferenceNo;
	private String invBarcode;
	private double roundOff;
	private String invoiceReferenceNumber;
	private String companyIdentityNumber;
	private String vendorPanNumber;
	private String vehicleNumber;
	private String remarks;
	private String deliveryChallanNumb;
	private String plant;
	private int fiscalYear;
	private ZonedDateTime vehicleEntry;
	private ZonedDateTime challanDate;
	private boolean poChecked;
	private boolean vehicleRcChecked;
	private boolean invEwayBillsChecked;
	private boolean vehicleRoadWorthy;
	private boolean safetyInstructionGiven;
	private boolean vehiclePucChecked;
	private boolean vehicleInsuranceChecked;
	private boolean driverLicenseChecked;
	private String workStationName;
	private String thickClientAgent;
	private boolean split;
	private List<DocumentHelper> splitAttachments;
	private Double cgst;
	private Double igst;
	private Double ugst;
	private Double sgst;
	private String engineType;
	private String primaryFileName;
	private String primaryFileType;
	private boolean isScanned;
	private String tagName;
	private boolean isSAPSynchACK;
	private String purchasingOrg;
	private List<String> grns;
	private List<String> pos;
	private String qrCode;
	private String taxFlag;
	private String department;
	private String msmeNo;
	private String irn;
	private String grn;
	private String costCenter;
	private String expenseType;
	private boolean invoiceCreated;
	private boolean training;

	public InvoiceBuffer(com.smartdocs.model.InvoiceBuffer invbuffer) {
		super();
		this.logicalSystem = invbuffer.getLogicalSystem();
		this.source = invbuffer.getSource();
		this.fromEmail = invbuffer.getFromEmail();
		this.subject = invbuffer.getSubject();
		this.channelEmail = invbuffer.getChannelEmail();
		this.status = invbuffer.getStatus();
		this.totalAttachments = invbuffer.getTotalAttachments();
		this.receivedDate = invbuffer.getReceivedDate();
		this.invoiceDocId = invbuffer.getInvoiceDocId();
		this.attachments = invbuffer.getAttachments();
		this.title = invbuffer.getTitle();
		this.jobId = invbuffer.getJobId();
		this.txDocId = invbuffer.getTxDocId();
		this.groupId = invbuffer.getGroupId();
		this.vendorGSTNumber = invbuffer.getGstNumber();
		this.ocrMappingProfile = invbuffer.getOcrFieldMapping();
		this.portalInvoiceType = invbuffer.getInvoiceType();
		this.abbyBatchId = invbuffer.getAbbyBatchId();
		this.abbySessionId = invbuffer.getAbbySessionId();
		this.invoiceNumber = invbuffer.getInvoiceNumber();
		this.companyCode = invbuffer.getCompanyCode();
		this.supplierId = invbuffer.getSupplierId();
		this.supplier = invbuffer.getSupplier();
		this.gstNumber = invbuffer.getGstNumber();
		this.invoiceDate = invbuffer.getInvoiceDate();
		this.dueDate = invbuffer.getDueDate();
		this.createdDate = invbuffer.getCreatedDate();
		this.supplyDate = invbuffer.getSupplyDate();
		this.currency = invbuffer.getCurrency();
		this.taxPercent = invbuffer.getTaxPercent();
		this.subTotal = invbuffer.getSubTotal();
		this.discount = invbuffer.getDiscount();
		this.taxAmount = invbuffer.getTaxAmount();
		this.freightAmount = invbuffer.getFreightAmount();
		this.totalAmount = invbuffer.getTotalAmount();
		this.totalInvoiceAmount =invbuffer.getTotalInvoiceAmount();
		this.paymentterms = invbuffer.getPaymentTerms();
		this.freightCarrier = invbuffer.getFreightCarrier();
		this.poNumber = invbuffer.getPoNumber();
		this.poDescription = invbuffer.getPoDescription();
		this.invoiceCategory = invbuffer.getInvoiceCategory();
		this.invoiceType = invbuffer.getInvoiceType();
		this.creator = invbuffer.getCreator();
		this.channel = invbuffer.getChannel();
		this.requestor = invbuffer.getRequestor();
		this.requestorEmail = invbuffer.getRequestorEmail();
		this.notes = invbuffer.getNotes();
		this.invoiceitems = invbuffer.getInvoiceitems();
		this.ocrXML = invbuffer.getOcrXML();
		this.rejectionReason = invbuffer.getRejectionReason();
		this.ocrProfile = invbuffer.getOcrProfileId();
		if(invbuffer.isTraining()) {
			this.sspInvoiceReferenceNo = String.valueOf(invbuffer.getSspInvoiceReferenceNo());
		}
		else {
			this.sspInvoiceReferenceNo = String.valueOf(invbuffer.getRequestId());
		}
		this.plant = invbuffer.getPlant();
		this.engineType = invbuffer.getEngineType();
		this.tagName = invbuffer.getTagName();
		this.isScanned = invbuffer.isScanned();
		this.primaryFileName = invbuffer.getPrimaryFileName();
		this.primaryFileType = invbuffer.getPrimaryFileType();
		this.purchasingOrg = invbuffer.getPurchasingOrg();
		this.isScanned = invbuffer.isScanned();
		this.tagName = invbuffer.getTagName();
		this.purchasingOrg = invbuffer.getPurchasingOrg();
		this.grns = invbuffer.getGrns();
		this.pos = invbuffer.getPos();
		this.qrCode = invbuffer.getQrCode();
		this.taxFlag = invbuffer.getTaxFlag();
		this.department = invbuffer.getDepartment();
		this.msmeNo = invbuffer.getMsmeNo();
		this.irn = invbuffer.getIrn();
		this.roundOff = invbuffer.getRoundOff();
		this.grn = invbuffer.getGrn();
		this.costCenter = invbuffer.getCostCenter();
		this.expenseType = invbuffer.getExpenseType();
		this.invoiceCreated = invbuffer.isInvoiceCreated();
		this.training = invbuffer.isTraining();
	}

	@Override
	public String toString() {
		return "InvoiceBuffer [id=" + id + ", logicalSystem=" + logicalSystem + ", clientId=" + clientId + ", source="
				+ source + ", fromEmail=" + fromEmail + ", subject=" + subject + ", channelEmail=" + channelEmail
				+ ", status=" + status + ", totalAttachments=" + totalAttachments + ", receivedDate=" + receivedDate
				+ ", email=" + email + ", invoiceDocId=" + invoiceDocId + ", originalInvoiceDocId="
				+ originalInvoiceDocId + ", attachments=" + attachments + ", title=" + title + ", jobId=" + jobId
				+ ", txDocId=" + txDocId + ", groupId=" + groupId + ", vendorGSTNumber=" + vendorGSTNumber
				+ ", ocrMappingProfile=" + ocrMappingProfile + ", utility=" + utility + ", technicalEmailId="
				+ technicalEmailId + ", emlHtmlData=" + emlHtmlData + ", portalInvoiceType=" + portalInvoiceType
				+ ", abbyAuth=" + abbyAuth + ", abbyBatchId=" + abbyBatchId + ", abbySessionId=" + abbySessionId
				+ ", invoiceNumber=" + invoiceNumber + ", companyCode=" + companyCode + ", supplierId=" + supplierId
				+ ", supplier=" + supplier + ", gstNumber=" + gstNumber + ", invoiceDate=" + invoiceDate
				+ ", otherAmount=" + otherAmount + ", dueDate=" + dueDate + ", createdDate=" + createdDate
				+ ", supplyDate=" + supplyDate + ", creditMemo=" + creditMemo + ", currency=" + currency
				+ ", companyPanNumber=" + companyPanNumber + ", taxPercent=" + taxPercent + ", subTotal=" + subTotal
				+ ", discount=" + discount + ", taxAmount=" + taxAmount + ", freightAmount=" + freightAmount
				+ ", totalAmount=" + totalAmount + ", totalInvoiceAmount=" + totalInvoiceAmount + ", paymentterms="
				+ paymentterms + ", freightCarrier=" + freightCarrier + ", poNumber=" + poNumber + ", poDescription="
				+ poDescription + ", invoiceCategory=" + invoiceCategory + ", invoiceType=" + invoiceType + ", creator="
				+ creator + ", channel=" + channel + ", requestor=" + requestor + ", requestorEmail=" + requestorEmail
				+ ", notes=" + notes + ", invoiceitems=" + invoiceitems + ", ocrXML=" + ocrXML + ", rejectionReason="
				+ rejectionReason + ", remitToAddress=" + remitToAddress + ", shipToAddress=" + shipToAddress
				+ ", editable=" + editable + ", ocrProfile=" + ocrProfile + ", projectId=" + projectId
				+ ", companyGstNumber=" + companyGstNumber + ", sspInvoiceReferenceNo=" + sspInvoiceReferenceNo
				+ ", invBarcode=" + invBarcode + ", roundOff=" + roundOff + ", invoiceReferenceNumber="
				+ invoiceReferenceNumber + ", companyIdentityNumber=" + companyIdentityNumber + ", vendorPanNumber="
				+ vendorPanNumber + ", vehicleNumber=" + vehicleNumber + ", remarks=" + remarks
				+ ", deliveryChallanNumb=" + deliveryChallanNumb + ", plant=" + plant + ", fiscalYear=" + fiscalYear
				+ ", vehicleEntry=" + vehicleEntry + ", challanDate=" + challanDate + ", poChecked=" + poChecked
				+ ", vehicleRcChecked=" + vehicleRcChecked + ", invEwayBillsChecked=" + invEwayBillsChecked
				+ ", vehicleRoadWorthy=" + vehicleRoadWorthy + ", safetyInstructionGiven=" + safetyInstructionGiven
				+ ", vehiclePucChecked=" + vehiclePucChecked + ", vehicleInsuranceChecked=" + vehicleInsuranceChecked
				+ ", driverLicenseChecked=" + driverLicenseChecked + ", workStationName=" + workStationName
				+ ", thickClientAgent=" + thickClientAgent + ", split=" + split + ", splitAttachments="
				+ splitAttachments + ", cgst=" + cgst + ", igst=" + igst + ", ugst=" + ugst + ", sgst=" + sgst
				+ ", engineType=" + engineType + ", primaryFileName=" + primaryFileName + ", primaryFileType="
				+ primaryFileType + ", isScanned=" + isScanned + ", tagName=" + tagName + ", isSAPSynchACK="
				+ isSAPSynchACK + ", purchasingOrg=" + purchasingOrg + ", grns=" + grns + ", pos=" + pos + ", qrCode="
				+ qrCode + ", taxFlag=" + taxFlag + ", department=" + department + ", msmeNo=" + msmeNo + ", irn=" + irn
				+ ", grn=" + grn + ", costCenter=" + costCenter + ", expenseType=" + expenseType + ", invoiceCreated="
				+ invoiceCreated + ", training=" + training + "]";
	}
	
}

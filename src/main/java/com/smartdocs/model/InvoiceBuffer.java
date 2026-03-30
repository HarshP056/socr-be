package com.smartdocs.model;

import java.time.ZonedDateTime;
import java.util.List;

import org.springframework.data.mongodb.core.mapping.Document;

import com.smartdocs.model.helper.Address;
import com.smartdocs.model.helper.DocumentHelper;
import com.smartdocs.model.helper.InvoiceBufferDField;
import com.smartdocs.model.helper.InvoiceBufferHField;
import com.smartdocs.model.helper.InvoiceBufferLField;
import com.smartdocs.model.helper.LineItems;
import com.smartdocs.model.helper.MetaData;
import com.smartdocs.model.helper.OCRProcessLog;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;


@Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Document
public class InvoiceBuffer {

	public static final String STATUS_NEW = "NEW";
	public static final String STATUS_JUNK = "JUNK";
	public static final String STATUS_OCR = "OCR";
	public static final String STATUS_INPROCESS = "INPROCESS";
	public static final String STATUS_ERP = "ERP";
	public static final String STATUS_ERROR = "ERROR";
	public static final String STATUS_PROCESSED = "PROCESSED";
	public static final String STATUS_OCR_COMPLETED = "OCR_COMPLETED";
	public static final String STATUS_INIT = "INIT";
	
	public static final String INVOICE = "INVOICE";

	@Id
	private String id;

	private String logicalSystem;

	private String channelId;

	private String fromEmail;
	private String subject;
	private String channelEmail;

	private String status;

	private int totalAttachments;
	private ZonedDateTime receivedDate;

	private OCRProcessLog ocrLog;
	
	private String invoiceDocId;
	private String originalInvoiceDocId;
	 

	private List<DocumentHelper> attachments;

	private String title;
	private String jobId;
	private String txDocId;
	private String groupId;

	private String sspInvoiceReferenceNo;
	private String invoiceNumber;
	private String companyCode;
	private String supplierId;
	private String supplier;
	private ZonedDateTime invoiceDate;
	private ZonedDateTime dueDate;
	private ZonedDateTime createdDate;
	private ZonedDateTime supplyDate;
	private String currency;
	private float taxPercent;
	private double subTotal;
	private double discount;
	private double taxAmount;
	private double freightAmount;
	private double totalAmount;
	private double totalInvoiceAmount;
	private String paymentTerms;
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
	private boolean erpSync;
	private String source;

	private List<LineItems> invoiceitems;

	private String ocrXML;
	private String rejectionReason;

	private String gstNumber;

	private String abbyBatchId;
	private String abbySessionId;
	private String ocrProfileId;
	private Long requestId;
	private Address remitToAddress;
	private Address shipToAddress;
	
	private List<InvoiceBufferDField> derivefields;
	

	private List<InvoiceBufferHField> headerfields;
	
	private List<InvoiceBufferLField> lineItemsFields;
	private String engineType;
	private String ocrFieldMapping;
	private boolean s1Sync;
	private String plant;

	private MetaData metaData;
	
	private String primaryFileName;
	private String primaryFileType;
	private boolean isScanned;
	private String tagName;
	private String purchasingOrg;
	private double roundOff;
	private String poInvoiceType;
	private String npoInvoiceType;
	private String fileName;
	private List<String> grns;
	private List<String> pos;
	private String qrCode;
	private Double cgst;
	private Double igst;
	private Double sgst;
	private String companyGstNumber;
	private String vendorGSTNumber;
	private String taxFlag;
	private String department;
	private String companyPanNumber;
	private String vendorPanNumber;
	private String msmeNo;
	private String irn;
	private String grn;

	private String location;
	private String processMode;
	private String processStation;
	private String sapNamespace;
	private String smtpAddress;
	private String smtpAddress1;
	private String docType;
	private String costCenter;
	private String expenseType;
	private boolean invoiceCreated;
	private boolean training;
	private String emlHtmlData;
	private boolean notifiedToSupport;

	public InvoiceBuffer(String fromEmail, String subject, Channels channel, String status, int totalAttachments,
			List<DocumentHelper> attachments, String title, String jobId, String txDocId, String notes) {
		super();
		this.fromEmail = fromEmail;
		this.subject = subject;
		this.channelEmail = channel.getUsernameId();
		this.status = status;
		this.totalAttachments = totalAttachments;
		this.receivedDate = ZonedDateTime.now();
		this.attachments = attachments;
		this.title = title;
		this.jobId = jobId;
		this.txDocId = txDocId;
		this.channel = channel.getChannels();
		this.notes = notes;
		this.channelId = channel.getId();
		this.logicalSystem = channel.getLogicalSystem();
	}

	public InvoiceBuffer(Channels channel, String status, int totalAttachments, List<DocumentHelper> docs, String txId) {
		super();
		this.status = status;
		this.totalAttachments = totalAttachments;
		this.receivedDate = ZonedDateTime.now();
		this.attachments = docs;
		this.jobId = txId;
		this.channel = channel.getChannels();
		this.channelId = channel.getId();
		this.logicalSystem = channel.getLogicalSystem();
	}

	public InvoiceBuffer(String status, int totalAttachments, List<DocumentHelper> attachment) {
		this.status = status;
		this.totalAttachments = totalAttachments;
		this.receivedDate = ZonedDateTime.now();
		this.attachments = attachment;
	}

	public InvoiceBuffer(Channels channels, String status, int totalAttachments, List<DocumentHelper> attachments) {
		super();
		this.channelEmail = channels.getUsernameId();
		this.status = status;
		this.totalAttachments = totalAttachments;
		this.receivedDate = ZonedDateTime.now();
		this.attachments = attachments;
		this.channel = channels.getChannels();
		this.channelId = channels.getId();
		this.logicalSystem = channels.getLogicalSystem();
	}
}

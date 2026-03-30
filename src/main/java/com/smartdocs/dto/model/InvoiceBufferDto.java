package com.smartdocs.dto.model;

import java.time.ZonedDateTime;
import java.util.List;

import com.smartdocs.model.helper.Address;
import com.smartdocs.model.helper.DocumentHelper;
import com.smartdocs.model.helper.LineItems;
import com.smartdocs.model.helper.OCRProcessLog;

import lombok.Data;

@Data
public class InvoiceBufferDto {

	private long channelId;
	private String logicalSystem;
	private String clientId;
	private String source;
	private String fromEmail;
	private String subject;
	private String channelEmail;
	private String status;
	private int totalAttachments;
	private ZonedDateTime receivedDate;
	private OCRProcessLog ocrLog; 
	private DocumentHelper email;   
	private List<DocumentHelper> attachments;    
	private String title;
	private String jobId;
	private String invoiceDocId;
	private String txDocId;
	private String groupId;
	private String abbyAuth;
	private String abbyBatchId;
	private String abbySessionId;
	private String invoiceNumber;
	private String companyCode;
	private String supplierId;
	private String supplier;
	private String gstNumber;
	private ZonedDateTime invoiceDate;
	private ZonedDateTime dueDate;
	private ZonedDateTime createdDate;
	private ZonedDateTime supplyDate;
	private boolean creditMemo;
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
	private String capturedPONumber;
	private String vehicleNumber;
	private String remarks;
	private String deliveryChallanNumb;
	private String plant;
	private int fiscalYear;
	private ZonedDateTime vehicleEntry;
	private ZonedDateTime challanDate;
	private boolean erpSync;
	

}

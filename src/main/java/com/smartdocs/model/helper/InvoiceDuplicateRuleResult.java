package com.smartdocs.model.helper;

import com.smartdocs.s1.model.Invoice;

public class InvoiceDuplicateRuleResult {

	private Long sspInvoiceReferenceNo;
	private String invoiceNumber;
	private String category;
	private String vendorId;
	private String vendorName;
	private Double amount;
	private String currency;
	
	public InvoiceDuplicateRuleResult() {
		super();
	}
	
	public InvoiceDuplicateRuleResult(Long sspInvoiceReferenceNo, String invoiceNumber, String category) {
		super();
		this.sspInvoiceReferenceNo = sspInvoiceReferenceNo;
		this.invoiceNumber = invoiceNumber;
		this.category = category;
		
		
	}
	public InvoiceDuplicateRuleResult(Invoice inv) {
		super();
		this.sspInvoiceReferenceNo = inv.getSspInvoiceReferenceNo();
		this.invoiceNumber = inv.getInvoiceNumber();
		this.amount = inv.getTotalInvoiceAmount();
		this.currency=inv.getCurrency();
		this.category = inv.getInvoiceCategory();
		this.vendorId=inv.getSupplierId();
	}
	public Long getSspInvoiceReferenceNo() {
		return sspInvoiceReferenceNo;
	}
	public void setSspInvoiceReferenceNo(Long sspInvoiceReferenceNo) {
		this.sspInvoiceReferenceNo = sspInvoiceReferenceNo;
	}
	public String getInvoiceNumber() {
		return invoiceNumber;
	}
	public void setInvoiceNumber(String invoiceNumber) {
		this.invoiceNumber = invoiceNumber;
	}

	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	public String getVendorName() {
		return vendorName;
	}

	public void setVendorName(String vendorName) {
		this.vendorName = vendorName;
	}

	public Double getAmount() {
		return amount;
	}

	public void setAmount(Double amount) {
		this.amount = amount;
	}

	public String getCurrency() {
		return currency;
	}

	public void setCurrency(String currency) {
		this.currency = currency;
	}

	public String getVendorId() {
		return vendorId;
	}

	public void setVendorId(String vendorId) {
		this.vendorId = vendorId;
	}
	
	
}

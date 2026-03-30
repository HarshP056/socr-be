package com.smartdocs.socr.preview.dto;

import java.util.Map;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;
import lombok.NoArgsConstructor;
@NoArgsConstructor
@Data
public class Fields {
	
	@JsonProperty("BillingAddress")
	private BillingAddress billingAddress;
	
	@JsonProperty("BillingAddressRecipient")
	private BillingAddressRecipient billingAddressRecipient;
	
	@JsonProperty("CustomerName")
	private CustomerName customerName;
	
	@JsonProperty("InvoiceDate")
	private InvoiceDate invoiceDate;
	
	@JsonProperty("InvoiceId")
	private InvoiceId invoiceId;
	
	@JsonProperty("InvoiceTotal")
	private InvoiceTotal invoiceTotal;
	
	@JsonProperty("Items")
	private Items items;
	
	@JsonProperty("PaymentTerm")
	private PaymentTerm paymentTerm;
	
	@JsonProperty("ShippingAddress")
	private ShippingAddress shippingAddress;
	
	@JsonProperty("ShippingAddressRecipient")
	private ShippingAddressRecipient shippingAddressRecipient;
	
	@JsonProperty("SubTotal")
	private SubTotal subTotal;
	
	@JsonProperty("TotalTax")
	private TotalTax totalTax;
	
	@JsonProperty("VendorAddress")
	private VendorAddress vendorAddress;
	
	@JsonProperty("VendorAddressRecipient")
	private VendorAddressRecipient vendorAddressRecipient;
	
	@JsonProperty("VendorName")
	private VendorName vendorName;
	
	@JsonProperty("VendorTaxId")
	private VendorTaxId vendorTaxId;
	
	@JsonProperty("CustomerTaxId")
	private CustomerTaxId customerTaxId;
	
	@JsonProperty("CustomerId")
	private CustomerId customerId;
	
	@JsonProperty("PurchaseOrder")
	private PurchaseOrder purchaseOrder;
	
	@JsonProperty("AmountDue")
	private AmountDue amountDue;
	
	@JsonProperty("PreviousUnpaidBalance")
	private PreviousUnpaidBalance previousUnpaidBalance;
	
	@JsonProperty("TotalDiscount")
	private TotalDiscount totalDiscount;
	
	@JsonProperty("LineItemMatchData")
	private Map<String, Object> lineItemMatchDataMap;
	
	@JsonProperty("TaxDetails")
	private TaxDetails taxDetails;
	
	@JsonProperty("CGST")
	private CGST cgst;
	
	@JsonProperty("SGST")
	private SGST sgst;
	
	@JsonProperty("IGST")
	private IGST igst;

	@JsonProperty("DueDate")
	private DueDate dueDate;

	@JsonProperty("CustomerAddress")
	private CustomerAddress customerAddress;

	@JsonProperty("CustomerAddressRecipient")
	private CustomerAddressRecipient customerAddressRecipient;

	@JsonProperty("RemittanceAddress")
	private RemittanceAddress remittanceAddress;

	@JsonProperty("RemittanceAddressRecipient")
	private RemittanceAddressRecipient remittanceAddressRecipient;

	@JsonProperty("ServiceAddress")
	private ServiceAddress serviceAddress;

	@JsonProperty("ServiceStartDate")
	private ServiceStartDate serviceStartDate;

	@JsonProperty("ServiceEndDate")
	private ServiceEndDate serviceEndDate;

	@JsonProperty("CurrencyCode")
	private CurrencyCode currencyCode;

}

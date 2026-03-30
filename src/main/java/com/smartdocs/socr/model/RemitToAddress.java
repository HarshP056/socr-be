package com.smartdocs.socr.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import com.smartdocs.socr.xml.PayeeRemitetance;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Document(collection = "remitToAddress")
public class RemitToAddress {
	
	@Id
	private String id;
	private String supplierId;
	private String logicalSystem;
	private boolean defaultRemitToAddress;
	private String payeeName;
	private String address1;
	private String address2;
	private String address3;
	private String city;
	private String country;
	private String zip;
	private String location;
	private String state;
	
	public RemitToAddress(String supplierId,String logicalSystem,boolean isDefault,PayeeRemitetance paymentRemitance) {
		super();
		this.supplierId = supplierId;
		this.defaultRemitToAddress = isDefault;
		this.payeeName = paymentRemitance.PAYEE_NAME;
		this.address1 = paymentRemitance.ADDRESS1;
		this.address2 = paymentRemitance.ADDRESS2;
		this.address3 = paymentRemitance.ADDRESS3;
		this.city = paymentRemitance.CITY;
		this.country = paymentRemitance.CNTRY;
		this.zip = paymentRemitance.ZIP;
		this.location = paymentRemitance.LOCATION;
		this.state = paymentRemitance.STATE;
		this.logicalSystem=logicalSystem;
	}

}
package com.smartdocs.socr.preview.dto;

import com.smartdocs.model.helper.Address;

import lombok.Data;

@Data
public class VendorDto {

	private String supplierId;
	private String name;
	private String primaryEmail;
	private String phone;
	private String phoneCntryCode;
	private String phoneExtension;
	private Address address;
	private String accountingGroup;
	private String logicalSystem;
	private String gstNo;
	private String panNo;

}

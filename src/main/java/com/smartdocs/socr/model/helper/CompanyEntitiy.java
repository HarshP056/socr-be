package com.smartdocs.socr.model.helper;

import com.smartdocs.socr.xml.VendorCompanyData;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CompanyEntitiy {

	private String companyCode;
	private String  paymentTerm;
	private boolean paymentBlock;
	
	public CompanyEntitiy(VendorCompanyData companyCodes) {
		super();
		this.companyCode = companyCodes.COMPANY_CODE;
		this.paymentTerm = companyCodes.PAYMENT_TERM;
		this.paymentBlock = companyCodes.PAYMENT_BLOCK;
	}

}
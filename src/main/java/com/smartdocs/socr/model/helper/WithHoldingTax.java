package com.smartdocs.socr.model.helper;

import com.smartdocs.socr.xml.WithHoldingTaxXml;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class WithHoldingTax {

	private String companyCode;
	private String withHoldingTaxType;
	private String withHoldingTax;
	private String withHoldingTaxDesc;
	private String withHoldingTaxTypeDesc;
	
	public WithHoldingTax(WithHoldingTaxXml tax, String companyCode) {
		this.companyCode = companyCode;
		this.withHoldingTaxType = tax.WTH_HLDNG_TAX_TYPE;
		this.withHoldingTax = tax.WTH_HLDNG_TAX;
		this.withHoldingTaxDesc = tax.WTH_HLDNG_TAX_DESC;
		this.withHoldingTaxTypeDesc = tax.WTH_HLDNG_TAX_TYPE_DESC;
	}
	
}
package com.smartdocs.socr.model.helper;

import com.smartdocs.socr.xml.POConditionalLines;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class POConditionalLine {

	private String poCond;
	private String poCondDesc;
	private String poCondCalType;
	private Double poCondBaseAmt;
	private Double poCondRate;
	private Double poCondAmt;
	private String poCondVendor;
	
	public POConditionalLine(POConditionalLines line) {
		super();
		this.poCond = line.PO_COND;
		this.poCondDesc = line.PO_COND_DESC;
		this.poCondCalType = line.PO_COND_CALTYPE;
		this.poCondBaseAmt = line.PO_COND_BASEAMT;
		this.poCondRate = line.PO_COND_RATE;
		this.poCondAmt = line.PO_COND_AMT;
		this.poCondVendor = line.PO_FRIEGHT_VENDOR;
	}
}

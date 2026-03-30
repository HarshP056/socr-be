package com.smartdocs.socr.model.helper;

import java.util.List;

import com.smartdocs.dto.openai.MatchedGR;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class SOCRResponseLineItem {
	
	private String lineNo;
	private boolean matched;
	private POitmHelper poItem;
	private List<SOCRResponseField> fields;
	private String identifiedPoNo;
	private String glCode;
	private String costCenter;
	private List<MatchedGR> grData;

	public SOCRResponseLineItem(List<SOCRResponseField> fields) {
		
		this.fields = fields;
	}
	
	public String toString() {
		return "Line No: " + lineNo + " Matched: " + matched + " Fields: " + fields;
	}


}

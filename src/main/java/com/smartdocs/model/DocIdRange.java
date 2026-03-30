package com.smartdocs.model;

import org.springframework.data.mongodb.core.mapping.Document;

import com.smartdocs.dto.model.DocIdRangeDto;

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
public class DocIdRange {

	public static final String OCRINVOICEBATCH = "OCInvoiceBatch";
	public static final String SEQUENCE_DOC_REQUEST = "SOCR_DOCREQUEST";
	public static final String SEQUENCE_PROJECTS = "SOCR_PROJECT";
	public static final String SEQUENCE_RULES = "SOCR_RULES";
	
	public static final String INVOICE="INVOICE";

	
	
	public static final String DOC_ID_LOGIC_COMMON = "Common Logic";
	public static final String DOC_ID_LOGIC_REGION = "Region Based Logic";
	public static final String DOC_ID_LOGIC_PLANT_FISCAL_YR = "Plant and Fiscal Year Based Logic";
	public static final String DOC_ID_LOGIC_PO_NPO = "PO / NPO Based Logic";
	
	@Id
	private String id;
	private Long sequence;
	private Long seqStart;
	private Long seqEnd;

	public DocIdRange(DocIdRangeDto docIdRangeDto) {
		this.id = docIdRangeDto.getId();
		this.sequence = docIdRangeDto.getSequence();
		this.seqStart = docIdRangeDto.getSeqStart();
		this.seqEnd = docIdRangeDto.getSeqEnd();
	}
}

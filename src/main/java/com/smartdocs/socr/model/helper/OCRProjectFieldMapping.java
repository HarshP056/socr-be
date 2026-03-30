package com.smartdocs.socr.model.helper;

import java.util.List;

import com.smartdocs.dto.model.OcrOptionValue;
import com.smartdocs.socr.dto.OCRProjectFieldMappingDto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class OCRProjectFieldMapping {
	
	public static final String NUMBER = "Number";
	public static final String DATE = "Date";

	private String name;
	private String type;
	private String xmlField;
	private String dataField;
	private String dateFormat;
	private String category;
	private String erp;	
	private List<String> rules;
	private String skeyField;
	private int index;
	private boolean enable;
	private String ds;
	private String ts;
	private int maxIntNo;
	private int maxDecimalNo;
	private String dateSeparator;
	private boolean mandatoryField;
	private List<OcrOptionValue> optionValue;
	private String fieldType;
	private String regularExpression;
	private String possibleValues;
	private String script;
	private boolean socrStudioField;


	public OCRProjectFieldMapping(OCRProjectFieldMappingDto dto) {
		this.type = dto.getType();
		this.xmlField = dto.getXmlField();
		this.dataField = dto.getDataField();
		this.dateFormat = dto.getDateFormat();
		this.category = dto.getCategory();
		this.erp = dto.getErp();
		this.name = dto.getName();
		this.rules = dto.getRules();
		this.skeyField = dto.getSkeyField();
		this.index = dto.getIndex();
		this.enable = dto.isEnable();
		this.ds = dto.getDs();
		this.ts = dto.getTs();
		this.maxIntNo = dto.getMaxIntNo();
		this.maxDecimalNo = dto.getMaxDecimalNo();
		this.dateSeparator = dto.getDateSeparator();
		this.mandatoryField = dto.isMandatoryField();
		this.optionValue=dto.getOptionValue();
		this.fieldType=dto.getFieldType();
		this.regularExpression=dto.getRegularExpression();
		this.possibleValues=dto.getPossibleValues();
		this.script=dto.getScript();
		this.socrStudioField = dto.isSocrStudioField();
	}

}
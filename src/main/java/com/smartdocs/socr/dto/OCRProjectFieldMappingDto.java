package com.smartdocs.socr.dto;

import java.util.List;

import com.smartdocs.dto.model.OcrOptionValue;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OCRProjectFieldMappingDto {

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

	
}
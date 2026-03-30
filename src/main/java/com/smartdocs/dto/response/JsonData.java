package com.smartdocs.dto.response;

import com.fasterxml.jackson.annotation.JsonInclude;

import lombok.Data;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class JsonData {

	private String type;
	private String xmlField;
	private String dataField;
	private String ddProcess;
	private String dateFormat;
	private String category;
	private String erp;
	public JsonData(String type, String xmlField, String dataField, String ddProcess, String dateFormat,
			String category, String erp) {
		super();
		this.type = type;
		this.xmlField = xmlField;
		this.dataField = dataField;
		this.ddProcess = ddProcess;
		this.dateFormat = dateFormat;
		this.category = category;
		this.erp = erp;
	}
	public JsonData() {
		super();
		
	}
	public JsonData(String field, String value,   String category) {
		super();
		this.type = getDataType(value);
		this.xmlField = field;
		this.dataField = convertToCamelCase(field);
		this.category = category;
		this.erp = xmlField.replace("_", "").toUpperCase();
	}
	private String convertToCamelCase(String tagName) {
		if (tagName.startsWith("_")) {
			tagName = tagName.substring(1);
		}
		tagName = tagName.substring(0, 1).toLowerCase() + tagName.substring(1);

		return tagName;
	}
	private String getDataType(String value) {		
		if (value == null) {
			return "Null";
		} else if (value.matches("-?\\d+")) {
			return "Number";
		} else if (value.matches("-?\\d+(\\.\\d+)?")) {
			return "Double";
		} else if (value.equalsIgnoreCase("true") || value.equalsIgnoreCase("false")) {
			return "Boolean";
		} else if (value.matches("\\d{4}-\\d{2}-\\d{2}")) {
			return "Date";
		} else {
			return "String";
		}
	}

}

package com.smartdocs.socr.model.helper;

import java.util.List;


import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class SOCRResponseField {

	private String name;
	private String value;
	private String originalValue;
	private List<String> valueList;
	private String type;
	//private List<BoundingRegion> boundingRegions;
	private String skeyField;
	private double confidence;

	public SOCRResponseField(OCRProjectFieldMapping mapper){
        this.name = mapper.getDataField();
        this.type = mapper.getType();
 
	}
	
	public String toString() {
		return "name: " + name + ", value: " + value + ", originalValue: " + originalValue + ", type: " + type;
	}
	
}

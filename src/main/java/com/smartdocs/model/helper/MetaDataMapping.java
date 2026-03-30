package com.smartdocs.model.helper;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class MetaDataMapping {

	private String type;
	private String xmlField;
	private String dataField;
	private String tableField;
	private String dateFormat;
	private boolean enable;

}

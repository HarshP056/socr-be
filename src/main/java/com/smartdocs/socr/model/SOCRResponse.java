package com.smartdocs.socr.model;

import java.time.ZonedDateTime;
import java.util.List;
import java.util.Map;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import com.smartdocs.socr.model.helper.SOCRResponseField;
import com.smartdocs.socr.model.helper.SOCRResponseLineItem;

import lombok.Data;

@Document(collection = "socrResponse")
@Data
public class SOCRResponse {
	
	@Id
	private String requestId;
	private String logicalSystem;
	private ZonedDateTime analysisDate;
	private List<SOCRResponseField> headerFields;
	private List<SOCRResponseField> customFields;
	private List<SOCRResponseLineItem> lineFields;
    private Map<String, Object> signaturesAndStamps;
    private String fraudDetection;
}

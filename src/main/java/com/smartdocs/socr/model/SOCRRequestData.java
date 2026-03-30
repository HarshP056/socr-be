package com.smartdocs.socr.model;

import java.time.ZonedDateTime;
import java.util.List;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import com.smartdocs.model.helper.DocumentHelper;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@Getter
@Setter
@Document(collection = "socrRequestData")
public class SOCRRequestData {
	
	@Id
	private String id;
	private String projectId;
	private String requestId;
	private String taxId;
	private String fileName;
	private String projectName;
	private String logicalSystem;
	private String stage;
	private int state;
	private String errorStage;
	private String createdBy;
	private ZonedDateTime createdDate;
	private DocumentHelper attachment;
	private int totalPageNo;
	private String channel;
	private String application;
	private Long docId;
	private ZonedDateTime modifiedDate;
	private List<DocumentHelper> images;
	
	public SOCRRequestData(String projectId, String requestId, String taxId, String fileName, String createdBy) {
		super();
		this.projectId = projectId;
		this.requestId = requestId;
		this.taxId = taxId;
		this.fileName = fileName;
		this.createdDate = ZonedDateTime.now();
		this.createdBy = createdBy;
	}
	
}
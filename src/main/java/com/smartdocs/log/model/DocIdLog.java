package com.smartdocs.log.model;

import java.time.ZonedDateTime;

import org.springframework.data.mongodb.core.mapping.Document;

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
public class DocIdLog {

	@Id
	private String id;
	private String region;
	private String processMode;
	private ZonedDateTime createdDateTime;
	private String docId;
	private String status;
	private String type;
	private String logicalSystem;
	
	public DocIdLog(String logicalSystem,String region, String processMode, String docId, String status,
			String type) {
		super();
		this.region = region;
		this.logicalSystem=logicalSystem;
		this.processMode = processMode;
		this.createdDateTime = ZonedDateTime.now();
		this.docId = docId;
		this.status = status;
		this.type = type;
	}
	
}

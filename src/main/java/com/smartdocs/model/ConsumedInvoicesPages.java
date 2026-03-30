package com.smartdocs.model;

import java.time.ZonedDateTime;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Document
public class ConsumedInvoicesPages {
	
	@Id
	private String id;
	private String channel;
	private String ocrProject;
	private int pageCount;
	private ZonedDateTime createdDate;
	
	public ConsumedInvoicesPages(Channels channel, int pageCount) {
		this.channel = channel.getUsernameId();
		this.ocrProject = channel.getOcrProject();
		this.pageCount = pageCount;
		this.createdDate = ZonedDateTime.now();
	}

}

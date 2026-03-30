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
public class OCRStatusLog {

	@Id
	private String id;
	private String message;
	private String invoiceDocId;
	private ZonedDateTime createdDate;
	private String sender;
	private String receiver;
	private String subject;
	
	public OCRStatusLog(String message, String invoiceDocId, String sender, String receiver, String subject) {
		this.message = message;
		this.invoiceDocId = invoiceDocId;
		this.createdDate = ZonedDateTime.now();
		this.sender = sender;
		this.receiver = receiver;
		this.subject = subject;
	}
		
}

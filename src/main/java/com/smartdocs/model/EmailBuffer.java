package com.smartdocs.model;

import java.util.List;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Document
public class EmailBuffer {
	
	@Id
	private String id;
	private String subject;
	private String emailBody;
	private byte[] attachments;
	private List<EmailClassifications> emailClassifications;
	
	public EmailBuffer(String subject, String htmlBody, byte[] bytes,
			List<EmailClassifications> emailClassifications) {
		this.subject = subject;
		this.emailBody = htmlBody;
		this.attachments = bytes;
		this.emailClassifications = emailClassifications;
	}

}

package com.smartdocs.model;

import org.springframework.data.mongodb.core.mapping.Document;

import com.smartdocs.dto.model.EmailTemplatesDto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

import org.springframework.data.annotation.Id;


@Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Document
public class EmailTemplates {

	@Id
	private String id;
	private String title;
	private String type;
	private String body;
	private boolean enabled;
	private Long licensePages;
	private List<String> emails;
	
	public EmailTemplates(EmailTemplatesDto dto) {
		this.title = dto.getTitle();
		this.type = dto.getType();
		this.body = dto.getBody();
		this.enabled = dto.isEnabled();
		this.licensePages = dto.getLicensePages();
		this.emails = dto.getEmails();
	}
}

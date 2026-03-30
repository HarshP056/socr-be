package com.smartdocs.mongo;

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
public class FailedFileLogs {

	@Id
	private String id;
	private String fileName;
	private ZonedDateTime createdDate;
	private String note;
	
	public FailedFileLogs(String file, String note) {
		this.fileName = file;
		this.note = note;
		this.createdDate = ZonedDateTime.now();
	}
}

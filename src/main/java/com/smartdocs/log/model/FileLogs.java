package com.smartdocs.log.model;

import java.time.ZonedDateTime;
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
public class FileLogs {
	
	@Id
	private String id;
	private String folder;
	private String dirName;
	private String path;
	private boolean fileExists;
	private String parentFile;
	private boolean message;
	private List<String> inputFileNames;
	private List<String> metaFileNames;
	private List<String> supportFileNames;
	private ZonedDateTime createdDate;
	private int totalFile;
	private List<String> newInputFileNames;

	public FileLogs(String folder, String dirName, String path, boolean fileExists, String parentFile, boolean message) {
		super();
		this.folder = folder;
		this.dirName = dirName;
		this.path = path;
		this.fileExists = fileExists;
		this.parentFile = parentFile;
		this.message = message;
	}
	
	

}

package com.smartdocs.socr.preview.dto;

import com.smartdocs.socr.model.OcrProject;
import com.smartdocs.socr.model.SOCRRequestData;

import lombok.Data;
import lombok.NoArgsConstructor;
@NoArgsConstructor
@Data
public class AddDocumentDto {

	private OcrProject ocrProject;
	private SOCRRequestData socrRequestData;

	public AddDocumentDto(OcrProject ocrProject, SOCRRequestData socrRequestData) {
		super();
		this.ocrProject = ocrProject;
		this.socrRequestData = socrRequestData;
	}

}
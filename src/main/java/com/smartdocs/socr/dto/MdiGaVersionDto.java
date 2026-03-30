package com.smartdocs.socr.dto;

import com.smartdocs.socr.model.MDIResponse;

import java.io.File;

import com.azure.ai.formrecognizer.documentanalysis.models.AnalyzeResult;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MdiGaVersionDto {
	
	private MDIResponse mdiResponse;
	private AnalyzeResult finalResult;
	private File file;

}

package com.smartdocs.socr.preview.dto;

import java.io.File;

import com.azure.ai.documentintelligence.models.AnalyzeResult;
import com.smartdocs.socr.model.MdiResponsePreview;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MdiPreviewVersionDto {

	private MdiResponsePreview mdiResponse;
	private AnalyzeResult finalResult;
	private File file;

}

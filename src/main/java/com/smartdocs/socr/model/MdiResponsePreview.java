package com.smartdocs.socr.model;

import java.util.List;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import com.smartdocs.socr.dto.Paragraphs;
import com.smartdocs.socr.dto.Barcodes;
import com.smartdocs.socr.preview.dto.DocumentDto;
import com.smartdocs.socr.preview.dto.KeyValuePair;
import com.smartdocs.socr.preview.dto.PageDto;
import com.smartdocs.socr.preview.dto.Table;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Document(collection = "mdiResponsePreview")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class MdiResponsePreview {
	
	
    @Id
	private String id;
    private String requestId;
	private String modelId;
	private String apiVersion;
	private String fileName;
	private String content;
	private List<PageDto> pages;
	private List<Table> tables;
	private List<KeyValuePair> keyValuePairs;
	private List<DocumentDto> documents;
	private String contentFormat;
	private String createdBy;
	private String projectId;
	private List<Paragraphs> paragraphs;
	private Barcodes barcodes;
}

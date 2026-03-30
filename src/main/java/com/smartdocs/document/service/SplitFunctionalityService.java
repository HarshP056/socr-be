package com.smartdocs.document.service;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPageTree;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.smartdocs.rest.service.ExceptionLogService;

@Service
public class SplitFunctionalityService {
	
	@Autowired
	private ExceptionLogService exceptionLogService;

	public byte[] splitPDF(byte[] b, Long pageSplitCount) {
		try(PDDocument document = PDDocument.load(b);
			PDDocument splitedPdfDoc = new PDDocument();
			ByteArrayOutputStream bytesResponse = new ByteArrayOutputStream()) {
			PDPageTree pdPage = document.getDocumentCatalog().getPages();
			int totalPages = document.getNumberOfPages();
			int splitCount = Math.min(pageSplitCount.intValue(), totalPages);

			for (int i = 0; i < splitCount; i++) {
				splitedPdfDoc.addPage(pdPage.get(i));
			}
			if (splitedPdfDoc.getNumberOfPages() > 0) {
				splitedPdfDoc.save(bytesResponse);
				return bytesResponse.toByteArray();
			}
		} catch (IOException e) {
			exceptionLogService.addLog("IOException", e, "splitPDF");
		} catch (IndexOutOfBoundsException e) {
			exceptionLogService.addLog("IndexOutOfBoundsException", e, "splitPDF");
		}
		return null;
	}

}

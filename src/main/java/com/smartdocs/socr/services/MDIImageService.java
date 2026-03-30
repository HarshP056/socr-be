package com.smartdocs.socr.services;

import java.awt.image.BufferedImage;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.nio.file.Path;
import java.util.Optional;

import javax.imageio.ImageIO;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.rendering.PDFRenderer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.smartdocs.constant.SOCRConstants;
import com.smartdocs.document.service.DocumentUploadService;
import com.smartdocs.model.SmartStoreConfiguration;
import com.smartdocs.model.helper.DocumentHelper;
import com.smartdocs.repository.SmartStoreConfigurationRepository;
import com.smartdocs.socr.model.SOCRRequestData;
import com.smartdocs.socr.repository.SocrRequestDataRepository;

@Service
public class MDIImageService {

	@Value("${socrTempFilePath}")
	private String socrTempFilePath;

	@Autowired
	private SocrRequestDataRepository socrRequestDataRepository;
	
	@Autowired
	private SmartStoreConfigurationRepository smartStoreConfigurationRepository;
	
	@Autowired
	private DocumentUploadService documentUploadService;

	public ResponseEntity<Object> showImage(String docId, int pageNo) {
		try {
			String url = "";
			SOCRRequestData document = socrRequestDataRepository.findByTaxId(docId);
			Optional<SmartStoreConfiguration> configuration = smartStoreConfigurationRepository.findById(document.getLogicalSystem());
			if(configuration.isPresent()) {
				DocumentHelper targetImage = null;
	            for (DocumentHelper image : document.getImages()) {
	                if (image.getFilename().equals("file_" + pageNo)) {
	                    targetImage = image;
	                    break;
	                }
	            }
				url = documentUploadService.buildURL(configuration.get(), targetImage.getDocumentid(), "get",null);
			}
//			File file = new File(
//					socrTempFilePath + File.separator + document.getTaxId() + File.separator + "file_" + pageNo + ".png");
//			if (file.exists()) {
			if (url != null) {
				URL imageUrl = new URL(url);
		        try(InputStream inputStream = new BufferedInputStream(imageUrl.openStream())){
					byte[] imageBytes = inputStream.readAllBytes();
					return ResponseEntity.ok().contentType(MediaType.IMAGE_PNG).body(imageBytes);
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return ResponseEntity.ok("Page not found from folder.");
	}

	public String getJsonFile(String docId) {
		try {
			SOCRRequestData document = socrRequestDataRepository.findByTaxId(docId);
			if (document != null) {
				File file = new File(socrTempFilePath + File.separator + document.getTaxId() + File.separator + "file.json");
				if (file.exists()) {
					JsonNode jsonData = readJsonFromFile(file.toPath());
					return jsonData.toPrettyString();
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "Document not found from folder.";
	}
	
	private JsonNode readJsonFromFile(Path path) throws IOException {
		ObjectMapper objectMapper = new ObjectMapper();
		return objectMapper.readTree(new File(path.toString()));
	}

	public void pageSeperationAndImageProcessing(SOCRRequestData socrRequestData) throws Exception {
		socrRequestData.setStage(SOCRConstants.OCR_STAGE_PAGE_SEPERATION);
		socrRequestData.setState(SOCRConstants.OCR_STATE_EXECUTING);
		socrRequestDataRepository.save(socrRequestData);

		String filePath = socrTempFilePath + File.separator + socrRequestData.getTaxId() + File.separator+
				"OriginalFile_"+ socrRequestData.getFileName();
		File file = new File(filePath);
		try (PDDocument document = PDDocument.load(file)) {
			PDFRenderer pdfRenderer = new PDFRenderer(document);
			for (int page = 0; page < document.getNumberOfPages(); ++page) {
				BufferedImage image = pdfRenderer.renderImageWithDPI(page, 300);
				String outputFileNamePathPng = socrTempFilePath + File.separator + socrRequestData.getTaxId() + File.separator
						+ "file" + "_" + (page + 1) + ".png";
				ImageIO.write(image, "png", new File(outputFileNamePathPng));
				socrRequestData.setState(SOCRConstants.OCR_STATE_EX_COMPLETED);
				socrRequestDataRepository.save(socrRequestData);
			}
		} catch (Exception e) {
			socrRequestData.setErrorStage(socrRequestData.getStage());
			socrRequestData.setStage(SOCRConstants.OCR_STAGE_EXCEPTION);
			socrRequestData.setState(SOCRConstants.OCR_STATE_EX_COMPLETED);
			socrRequestDataRepository.save(socrRequestData);
			throw e;
		}
	}
}

package com.smartdocs.socr.services;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.net.URI;
import java.time.ZonedDateTime;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.apache.http.HttpEntity;
import org.apache.http.HttpStatus;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.entity.ContentType;
import org.apache.http.entity.mime.MultipartEntityBuilder;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.util.EntityUtils;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPageTree;
import org.apache.pdfbox.pdmodel.interactive.digitalsignature.PDSignature;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.smartdocs.constant.SOCRConstants;
import com.smartdocs.dao.SequenceDao;
import com.smartdocs.document.service.UploadFilesToSmartStoreService;
import com.smartdocs.dto.response.JsonResponse;
import com.smartdocs.model.helper.DocumentHelper;
import com.smartdocs.rest.service.ExceptionLogService;
import com.smartdocs.security.service.UserPrincipal;
import com.smartdocs.socr.dto.AddDocumentDto;
import com.smartdocs.socr.dto.DigitalSignDto;
import com.smartdocs.socr.dto.StampDto;
import com.smartdocs.socr.model.OCRReqExecutionLog;
import com.smartdocs.socr.model.OcrProject;
import com.smartdocs.socr.model.SOCRRequestData;
import com.smartdocs.socr.repository.OCRReqExecutionLogRepository;
import com.smartdocs.socr.repository.OcrProjectRepository;
import com.smartdocs.socr.repository.SocrRequestDataRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class SOCRStudioService {
	
	@Value("${socrTempFilePath}")
	private String socrTempFilePath;
	
//	@Value("${stamp.and.signature}")
//	private String stampAndSignURL;
	
	private final OcrProjectRepository ocrProjectRepository;
	private final MDIImageService mdiImageService;
	private final SequenceDao sequenceDao;
	private final SocrRequestDataRepository socrRequestDataRepository;
	private final UploadFilesToSmartStoreService uploadFilesToSmartStoreService;
	private final OCRReqExecutionLogRepository ocrReqExecutionLogRepository;
	private final ExceptionLogService exceptionLogService;
	private final SOCRService socrService;
	
	public boolean verifySignature(File file) {
		try (PDDocument pdfDoc = PDDocument.load(file)) {
			Collection<PDSignature> signatures = pdfDoc.getSignatureDictionaries();

			if (signatures.isEmpty()) {
				log.info("No Digital Signature Found.");
				return false;
			}

			for (PDSignature signature : signatures) {
				if (isValidSignature(signature)) {
					log.info("Valid Digital Signature.");
					return true;
				}
			}

			log.info("Invalid Digital Signature");
		} catch (IOException e) {
			log.error("Error processing the PDF file.", e);
		}
		return false;
	}
	
	private boolean isValidSignature(PDSignature signature) {
		try {
			List<String> validFilters = Arrays.asList("Adobe.PPKLite", "Adobe.PPKMS", "Adobe.LLVMDS", "Adobe.PPKLite2",
					"Entrust.PPKEF", "VeriSign.PPKVS", "Adobe.ARSAC", "Adobe.PPKMSHS");
			String filter = signature.getFilter().trim();

			if (!validFilters.contains(filter)) {
				log.info("Cannot process PDF Signature with filter: {}", filter);
				return false;
			}

			return true;
		} catch (Exception e) {
			log.error("Error validating signature.", e);
			return false;
		}
	}

//	public StampDto stampAndPhysicalSign(File file) {
//		try (CloseableHttpClient httpClient = HttpClients.createDefault();) {
//			URI uri = new URI(stampAndSignURL);
//
//			HttpPost httpPost = new HttpPost(uri);
//
//			MultipartEntityBuilder builder = MultipartEntityBuilder.create();
//			builder.addBinaryBody("file", file, ContentType.APPLICATION_OCTET_STREAM, file.getName());
//
//			HttpEntity multipart = builder.build();
//			httpPost.setEntity(multipart);
//
//			CloseableHttpResponse response = httpClient.execute(httpPost);
//			if (response != null && response.getStatusLine().getStatusCode() == HttpStatus.SC_OK) {
//				HttpEntity rawResponse = response.getEntity();
//				String content = EntityUtils.toString(rawResponse);
//				ObjectMapper om = new ObjectMapper();
//				om.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
//				return om.readValue(content, StampDto.class);
//			}
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
//		return null;
//
//	}

	public JsonResponse addDocument(MultipartFile multiPartFile, String projectId, UserPrincipal logedInUser) {
		log.info("Inside add document method");
		Optional<OcrProject> ocrProject = ocrProjectRepository.findById(projectId);
		if (ocrProject.isPresent()) {
			String txId = UUID.randomUUID().toString();
			String requestId = sequenceDao.getNextSequenceIdString(SOCRConstants.SEQUENCE_DOC_REQUEST);
			String dirPath = createDir(txId);
			File file = new File(dirPath, multiPartFile.getOriginalFilename());
			File imageFile = new File(dirPath, "OriginalFile_"+multiPartFile.getOriginalFilename());
			AddDocumentDto addDocumentDto = null;
			try (FileOutputStream fos = new FileOutputStream(file); FileOutputStream imageFos = new FileOutputStream(imageFile)) {
				fos.write(multiPartFile.getBytes());
				imageFos.write(multiPartFile.getBytes());
				int pageSize = ocrProject.get().getPageSize();
				try (PDDocument document = PDDocument.load(file);) {
				String outputPath = socrTempFilePath + File.separator + txId + File.separator + file.getName();
				DocumentHelper attachment = uploadFilesToSmartStoreService.uploadFile(ocrProject.get().getLogicalSystem(),
						multiPartFile);
				SOCRRequestData socrRequestData = new SOCRRequestData(ocrProject.get().getProjectId(), requestId, txId,
						multiPartFile.getOriginalFilename(), logedInUser.getEmail());
				
				if (pageSize < document.getNumberOfPages()) {
					socrRequestData.setTotalPageNo(splitePage(pageSize, outputPath, document));
				} else {
					socrRequestData.setTotalPageNo(document.getNumberOfPages());
				}
				socrRequestData.setLogicalSystem(ocrProject.get().getLogicalSystem());
				socrRequestData.setStage(SOCRConstants.OCR_STAGE_NEW);
				socrRequestData.setState(SOCRConstants.OCR_STATE_EX_COMPLETED);
				socrRequestData.setProjectName(ocrProject.get().getProjectNameOrGuid());
				socrRequestData.setProjectId(ocrProject.get().getId());
				socrRequestData.setAttachment(attachment);
				socrRequestDataRepository.save(socrRequestData);
			    pageSeperation(socrRequestData);
				
				addDocumentDto = new AddDocumentDto(ocrProject.get(), socrRequestData);
			  } 
			 } catch (Exception e) {
				e.printStackTrace();
			}
			finally {
				if (file.exists()) {
					file.delete();
				}
				if (imageFile.exists()) {
					imageFile.delete();
				}
			}
			return new JsonResponse(addDocumentDto, JsonResponse.RESULT_SUCCESS, "Document added successfully.",
					JsonResponse.STATUS_200);

		} else {
			return new JsonResponse(JsonResponse.RESULT_FAILED, "OCR Project not found.", JsonResponse.STATUS_404);
		}

	}

	private void pageSeperation(SOCRRequestData socrRequestData) {
		OCRReqExecutionLog ocrReqJobExecutionDetails =new OCRReqExecutionLog(socrRequestData.getRequestId(), socrRequestData.getProjectId(), SOCRConstants.OCR_STAGE_PAGE_SEPERATION,SOCRConstants.Job_1_MOVE_TO_PAGE_SEPERATION, ZonedDateTime.now(), ZonedDateTime.now());
		ocrReqJobExecutionDetails.setStatus("SUCCESS");
		try {
			mdiImageService.pageSeperationAndImageProcessing(socrRequestData);
			ocrReqJobExecutionDetails.setEndDate(ZonedDateTime.now());
		} catch (Exception e) {
			e.printStackTrace();
			StringWriter sw = new StringWriter();
			PrintWriter pw = new PrintWriter(sw);
			e.printStackTrace(pw);
			String errorLog = sw.toString();
			exceptionLogService.addLog(e.getMessage(), "CRON", null, SOCRConstants.Job_1_MOVE_TO_PAGE_SEPERATION+"EXCEPT", errorLog);
			
			
			socrRequestData.setErrorStage(socrRequestData.getStage());
			socrRequestData.setStage(SOCRConstants.OCR_STAGE_EXCEPTION);
			socrRequestData.setState(SOCRConstants.OCR_STATE_EX_COMPLETED);
			socrRequestDataRepository.save(socrRequestData);
			ocrReqJobExecutionDetails.setStage(SOCRConstants.OCR_STAGE_EXCEPTION);
			ocrReqJobExecutionDetails.setStatus("FAILED");
		}
		ocrReqExecutionLogRepository.save(ocrReqJobExecutionDetails);
		
	}

	public int splitePage(int splitPageNo, String outputPath,PDDocument pDocument) {
		int pageCount = 0;
		try (PDDocument splitedPdfDoc = new PDDocument();) {
			PDPageTree pdPage = pDocument.getDocumentCatalog().getPages();
			pageCount = pdPage.getCount();
			for (int i = 0; i < splitPageNo; i++) {
				log.info("Page number" + ": " + i);
				splitedPdfDoc.addPage(pdPage.get(i));
			}
			splitedPdfDoc.save(outputPath);
		} catch (Exception e) {
			log.error("Error occurred during spliting pdf: {}", e.getMessage());
		}
		return pageCount;
	}

	public JsonResponse executeMDI(String projectId, String txDocId, UserPrincipal loggedInUser) {
		Optional<OcrProject> ocrProjectOpt = ocrProjectRepository.findById(projectId);
		if (ocrProjectOpt.isEmpty()) {
			return new JsonResponse(JsonResponse.RESULT_FAILED, "OCR Project not found.", JsonResponse.STATUS_404);
		}

		OcrProject ocrProject = ocrProjectOpt.get();
		SOCRRequestData ocrRequestData = socrRequestDataRepository.findByTaxId(txDocId);
		if (ocrRequestData == null) {
			return new JsonResponse(JsonResponse.RESULT_FAILED, "OCR Request Data not found.", JsonResponse.STATUS_404);
		}

		String existDir = socrTempFilePath + File.separator + ocrRequestData.getTaxId() + File.separator
				+ "OriginalFile_"+ ocrRequestData.getFileName();
		File file = new File(existDir);
		HashMap<String, Object> result = new HashMap<>();
		DigitalSignDto checkDigitalSignature = checkDigitalSignature(ocrProject,ocrRequestData,file,existDir);
		result.put("Digital Signature", checkDigitalSignature);
//		StampDto stampDto = checkStampAndPhysicalSignature(ocrProject,ocrRequestData,file);
//		result.put("Stamp and Physical Signature", stampDto);
		try {
			socrService.reconizingProcessing(ocrRequestData, ocrProject);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			if (file.exists()) {
				if (!file.delete()) {
					log.warn("Failed to delete file: {}", file.getAbsolutePath());
				}
			}
		}
		return new JsonResponse(result, JsonResponse.RESULT_SUCCESS, "Invoice analyzed successfully.",
				JsonResponse.STATUS_200);
	}
	
	private String createDir(String txId) {
		File dir = new File(socrTempFilePath);
		if (!dir.isDirectory() && !dir.mkdir()) {
			throw new IllegalStateException("Failed to create directory: " + socrTempFilePath);
		}

		File file = new File(dir, txId);
		if (!file.isDirectory() && !file.mkdir()) {
			throw new IllegalStateException("Failed to create directory: " + file.getAbsolutePath());
		}

		return file.getAbsolutePath();

	}
	
	private DigitalSignDto checkDigitalSignature(OcrProject ocrProject,SOCRRequestData socrRequestData,File file, String existDir) {		
		OCRReqExecutionLog ocrReqJobExecutionDetails =new OCRReqExecutionLog(socrRequestData.getRequestId(), socrRequestData.getProjectId(), SOCRConstants.OCR_STAGE_DIGITAL_SIGNATURE,SOCRConstants.Job_2_MOVE_TO_DIGITAL_SIGNATURE, ZonedDateTime.now(), ZonedDateTime.now());
		DigitalSignDto digitalSignDto = new DigitalSignDto();
		if (ocrProject.isDigitalSignature()) {
			boolean signatureVerified = verifySignature(file);
			digitalSignDto.setStatus(signatureVerified ? "SUCCESS" : "FAILED");
			ocrReqJobExecutionDetails.setStatus("SUCCESS");
			ocrReqJobExecutionDetails.setEndDate(ZonedDateTime.now());
		}
		ocrReqExecutionLogRepository.save(ocrReqJobExecutionDetails);
		return digitalSignDto;
	}
	
//	private StampDto checkStampAndPhysicalSignature(OcrProject ocrProject,SOCRRequestData socrRequestData,File file) {
//		OCRReqExecutionLog ocrReqJobExecutionDetails =new OCRReqExecutionLog(socrRequestData.getRequestId(), socrRequestData.getProjectId(), SOCRConstants.OCR_STAGE_STAMP_AND_PYSICAL_SIGNATURE,SOCRConstants.Job_3_MOVE_TO_STAMP_AND_PHYSICAL_SIGNATURE, ZonedDateTime.now(), ZonedDateTime.now());
//		if (ocrProject.isStamp()) {
//			StampDto stampDto = stampAndPhysicalSign(file);
//			if(stampDto != null) {
//				boolean hasValidResponse = stampDto.getFinal_response() != null && (stampDto.getFinal_response().isSignature() || stampDto.getFinal_response().isStamp());
//				stampDto.setStatus(hasValidResponse ? "SUCCESS" : "FAILED");
//			}
//			ocrReqJobExecutionDetails.setStatus("SUCCESS");
//			ocrReqJobExecutionDetails.setEndDate(ZonedDateTime.now());
//			ocrReqExecutionLogRepository.save(ocrReqJobExecutionDetails);
//			return stampDto;
//		}
//		return null;
//	}

}

package com.smartdocs.document.service;

import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import javax.mail.Flags;
import javax.mail.Message;
import javax.mail.MessagingException;
import javax.mail.internet.MimeBodyPart;
import org.apache.commons.lang3.RandomStringUtils;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.nimbusds.oauth2.sdk.http.HTTPResponse;
import com.smartdocs.constant.EmailTemplatesConstants;
import com.smartdocs.model.EmailTemplates;
import com.smartdocs.model.LicenseConfig;
import com.smartdocs.model.SmartStoreConfiguration;
import com.smartdocs.model.helper.DocumentHelper;
import com.smartdocs.mongo.AdminEmailConfig;
import com.smartdocs.repository.AdminEmailConfigRepository;
import com.smartdocs.repository.EmailTemplatesRepository;
import com.smartdocs.repository.LicenseConfigRepository;
import com.smartdocs.repository.SmartStoreConfigurationRepository;
import com.smartdocs.rest.service.ExceptionLogService;
import com.smartdocs.service.SendEmailService;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class UploadFilesToSmartStoreService {

	@Value("${tempFilePath}")
	private String tempFilePath;
	
	@Autowired
	private SmartStoreConfigurationRepository smartStoreConfigurationRepository;

	@Autowired
	private DocumentUploadService documentUploadService;

	@Autowired
	private SendEmailService sendEmailService;
	
	@Autowired
	private LicenseConfigRepository licenseConfigRepository;
	
	@Autowired
	private EmailTemplatesRepository emailTemplatesRepository;
	
	@Autowired
	private ExceptionLogService exceptionLogService;
	
	@Autowired
	private AdminEmailConfigRepository adminEmailConfigRepository;
	
	public byte[] getOutlookMessage(String accessToken, String msgId) {
		HttpURLConnection conn = null;
		byte[] b = null;
		try {
			URL url = new URL("https://graph.microsoft.com/v1.0/me/messages/" + msgId);
			conn = (HttpURLConnection) url.openConnection();
			conn.setRequestMethod("GET");
			conn.setRequestProperty("Authorization", "Bearer " + accessToken);
			conn.setRequestProperty("Accept", "application/json");
			conn.setRequestProperty("Request", "application/json");
			conn.setDoOutput(true);
			conn.setDoOutput(true);
			int httpResponseCode = conn.getResponseCode();
			if (httpResponseCode == HTTPResponse.SC_OK) {
				StringBuilder response = new StringBuilder();
				try (BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream()))) {
					String inputLine;
					while ((inputLine = in.readLine()) != null) {
						response.append(inputLine);
					}
				}
				String responseString = response.toString();
				JSONObject json = new JSONObject(responseString);
				Object res = json.get("body");
				JSONObject json1 = new JSONObject(res.toString());
				Object finalRes = json1.get("content");
				b = finalRes.toString().getBytes(StandardCharsets.UTF_8);
			}
		} catch (Exception e) {
			log.error("Error in getOutlookMessage: {}", e.getMessage(), e);
			exceptionLogService.addLog("UploadFilesToSmartStoreService", e, "getOutlookMessage");
		} finally {
			if (conn != null) {
				conn.disconnect();
			}
		}
		return b;
	}

	public DocumentHelper uploadMimeBodyPartToSmartStore(String systemId,String fileId, String fileName, InputStream inputStream, Message msg) {
		Optional<LicenseConfig> licenseOpt = licenseConfigRepository.findById(LicenseConfig.LICENSE_ID);
		Optional<AdminEmailConfig> adminOpt = adminEmailConfigRepository.findById(AdminEmailConfig.ADMIN_EMAIL);

		DocumentHelper document = null;
		String documentid = RandomStringUtils.randomAlphanumeric(32).toUpperCase();
		SmartStoreConfiguration docConfig = smartStoreConfigurationRepository.findOneById(systemId);
		String url = documentUploadService.buildURL(docConfig, documentid, "create", "data.pdf");
		String fileType = fileName.substring(fileName.lastIndexOf(".") + 1);
		try(InputStream in = inputStream) {
			log.info("===============");
			Map<String, String> responseObject = new HashMap<>();
			responseObject.put("filename", fileName);
			responseObject.put("documentid", documentid);
			responseObject.put("filetype", fileType);
			responseObject.put("createdate", String.valueOf(new Date().getTime()));
			responseObject.put("attid", "");
			responseObject.put("arid", docConfig.getContRep());

			log.info("responseObject {} ", responseObject);
			int respoonceCode = uploadMimeBodyPartFile(url, in, "Application/Pdf", msg);
			if (respoonceCode == 201) {
				document = new DocumentHelper(systemId,documentid, fileName, fileType, "", docConfig.getContRep(), DocumentHelper.CATEGORY_PRIMARY,"P");
			} else {
				log.error("Error writing file to output stream. Filename was '{}'", fileName);
				if (licenseOpt.isPresent() && adminOpt.isPresent()) {
					LicenseConfig licenseConfig = licenseOpt.get();
					AdminEmailConfig adminEmailConfig = adminOpt.get();
					triggerSmartstoreUploadAlert(licenseConfig, adminEmailConfig);
					msg.setFlag(Flags.Flag.SEEN, false);
				}
			}

		} catch (Exception e) {
			log.error("Exception: {}", e.getMessage());
			exceptionLogService.addLog("UploadFilesToSmartStoreService", e, "uploadMimeBodyPartToSmartStore");
		}
		return document;
	}

	public int uploadMimeBodyPartFile(String url, InputStream inputStream, String conenttype, Message msg)
			throws IOException, MessagingException {
		int responceCode = 0;
		HttpURLConnection httpcon = null;
		try {
			httpcon = (HttpURLConnection) ((new URL(url).openConnection()));
			httpcon.setRequestProperty("User-Agent",
					"Mozilla/5.0 (Windows NT 6.1; WOW64) AppleWebKit/537.11 (KHTML, like Gecko) Chrome/23.0.1271.95 Safari/537.11");
			httpcon.setRequestMethod("PUT");
			httpcon.setReadTimeout(100000);
			httpcon.setDoOutput(true);
			httpcon.setRequestProperty("Content-Type", conenttype);
			httpcon.connect();
			try (OutputStream os = httpcon.getOutputStream()) {
				byte[] buffer = new byte[4096];
				int bytesRead;
				while ((bytesRead = inputStream.read(buffer)) != -1) {
					os.write(buffer, 0, bytesRead);
				}
				os.flush();
				msg.setFlag(Flags.Flag.SEEN, false);
			} catch (Exception e) {
				log.error("uploadMimeBodyPartFile ; Error uploading MimeBodyPart to SmartStore: {}", e.getMessage(), e);
				exceptionLogService.addLog("UploadFilesToSmartStoreService", e, "uploadMimeBodyPartFile");
			}
			responceCode = httpcon.getResponseCode();
		} catch (Exception e) {
			log.error("uploadMimeBodyPartFile ; Error uploading MimeBodyPart to SmartStore: {}", e.getMessage(), e);
			exceptionLogService.addLog("UploadFilesToSmartStoreService", e, "uploadMimeBodyPartFile");
		} finally {
			if (httpcon != null) {
				httpcon.disconnect();
			}
			if (inputStream != null) {
				inputStream.close();
			}
		}
		return responceCode;
	}

	public DocumentHelper uploadMimeBodyPartToSmartStore(String systemId,String fileId, String fileName, MimeBodyPart part, Message msg) {
		Optional<LicenseConfig> licenseOpt = licenseConfigRepository.findById(LicenseConfig.LICENSE_ID);
		Optional<AdminEmailConfig> adminOpt = adminEmailConfigRepository.findById(AdminEmailConfig.ADMIN_EMAIL);

		DocumentHelper document = null;
		String documentid = RandomStringUtils.randomAlphanumeric(32).toUpperCase();
		SmartStoreConfiguration docConfig = smartStoreConfigurationRepository.findOneById(systemId);
		String url = documentUploadService.buildURL(docConfig, documentid, "create", "data.pdf");
		
		String newFile = fileName.substring(0, fileName.lastIndexOf('.'));		
		String fileType = fileName.substring(fileName.lastIndexOf(".") + 1).replaceAll("[^a-zA-Z]", "");	
		String files = getFileWithDateTime(systemId,newFile, fileType);
		
		try {
			log.info("===============");
			Map<String, String> responseObject = new HashMap<>();
			responseObject.put("filename", files);
			responseObject.put("documentid", documentid);
			responseObject.put("filetype", fileType);
			responseObject.put("createdate", String.valueOf(new Date().getTime()));
			responseObject.put("attid", "");
			responseObject.put("arid", docConfig.getContRep());

			log.info("responseObject {} ", responseObject);
			int respoonceCode = uploadMimeBodyPartFile(url, part, "Application/Pdf", msg);
			if (respoonceCode == 201) {
				document = new DocumentHelper(systemId,documentid, files, fileType, "", docConfig.getContRep(), DocumentHelper.CATEGORY_PRIMARY,"P");
			} else {
				log.error("Error writing file to output stream. Filename was '{}'", fileName);
				if (licenseOpt.isPresent() && adminOpt.isPresent()) {
					LicenseConfig licenseConfig = licenseOpt.get();
					AdminEmailConfig adminEmailConfig = adminOpt.get();
					triggerSmartstoreUploadAlert(licenseConfig, adminEmailConfig);
					msg.setFlag(Flags.Flag.SEEN, false);
				}
			}

		} catch (Exception e) {
			log.error("Exception: {}", e.getMessage());
			exceptionLogService.addLog("UploadFilesToSmartStoreService", e, "uploadMimeBodyPartToSmartStore");
		}
		return document;
	}
	
	private void triggerSmartstoreUploadAlert(LicenseConfig licenseConfig, AdminEmailConfig adminEmailConfig) {
		EmailTemplates emailTemplates = emailTemplatesRepository
				.findOneByTypeAndEnabled(EmailTemplatesConstants.SMARTSTORE_UPLOAD_FAILED, true);

		if (emailTemplates != null) {
			sendEmailService.sendSmartStoreFailedAlert(licenseConfig, emailTemplates, adminEmailConfig);
		}
		
	}

	public int uploadMimeBodyPartFile(String url, MimeBodyPart part, String conenttype, Message msg)
			throws IOException, MessagingException {
		int responceCode = 0;
		HttpURLConnection httpcon = null;
		try {
			httpcon = (HttpURLConnection) ((new URL(url).openConnection()));
			httpcon.setRequestProperty("User-Agent",
					"Mozilla/5.0 (Windows NT 6.1; WOW64) AppleWebKit/537.11 (KHTML, like Gecko) Chrome/23.0.1271.95 Safari/537.11");
			httpcon.setRequestMethod("PUT");
			httpcon.setReadTimeout(100000);
			httpcon.setDoOutput(true);
			httpcon.setRequestProperty("Content-Type", conenttype);
			httpcon.connect();

			try(InputStream in = part.getInputStream();
				OutputStream os = httpcon.getOutputStream()) {
				byte[] buffer = new byte[4096];
				int bytesRead;
	            while ((bytesRead = in.read(buffer)) != -1) {
					os.write(buffer, 0, bytesRead);
	            }
				os.flush();
				msg.setFlag(Flags.Flag.SEEN, false);
			} catch (Exception e) {
				log.error("uploadMimeBodyPartFile ; Error uploading MimeBodyPart to SmartStore: {}", e.getMessage(), e);
				exceptionLogService.addLog("UploadFilesToSmartStoreService", e, "uploadMimeBodyPartFile");
			}
			responceCode = httpcon.getResponseCode();
		}
		catch (IOException e) {
			log.error("uploadMimeBodyPartFile ; Error uploading MimeBodyPart to SmartStore: {}", e.getMessage(), e);
			exceptionLogService.addLog("UploadFilesToSmartStoreService", e, "uploadMimeBodyPartFile");
			throw e;
		} catch (Exception e) {
			log.error("uploadMimeBodyPartFile ; Error uploading MimeBodyPart to SmartStore: {}", e.getMessage(), e);
			exceptionLogService.addLog("UploadFilesToSmartStoreService", e, "uploadMimeBodyPartFile");
		} finally {
			if (httpcon != null)
				httpcon.disconnect();
		}
		return responceCode;
	}

	public int uploadFile(String url, ByteArrayOutputStream in, String conenttype) {
		int responceCode = 0;
		HttpURLConnection httpcon = null;
		try {
			httpcon = (HttpURLConnection) ((new URL(url).openConnection()));
			httpcon.setRequestProperty("User-Agent",
					"Mozilla/5.0 (Windows NT 6.1; WOW64) AppleWebKit/537.11 (KHTML, like Gecko) Chrome/23.0.1271.95 Safari/537.11");
			httpcon.setRequestMethod("PUT");
			httpcon.setReadTimeout(100000);
			httpcon.setDoOutput(true);
			httpcon.setRequestProperty("Content-Type", conenttype);
			httpcon.connect();
			try (OutputStream os = httpcon.getOutputStream()) {
				os.write(in.toByteArray(), 0, in.size());
				os.flush();
			}
			responceCode = httpcon.getResponseCode();
		} catch (Exception e) {
			log.error("uploadFile ; Error uploading ByteArrayOutputStream to SmartStore: {}", e.getMessage(), e);
			exceptionLogService.addLog("UploadFilesToSmartStoreService", e, "uploadFile");
		} finally {
			if (httpcon != null)
				httpcon.disconnect();
		}
		return responceCode;
	}

	public DocumentHelper uploadFile(String systemId,MultipartFile file) {
		log.info("Inside File Upload");
		DocumentHelper document = null;
		if (file != null) {
			SmartStoreConfiguration smartStoreConfigurator = smartStoreConfigurationRepository.findOneById(systemId);
			String documentId = RandomStringUtils.randomAlphanumeric(32).toUpperCase();
			log.info("document Id:{}", documentId);
			String url = documentUploadService.buildURL(smartStoreConfigurator, documentId, "create", "data.pdf");
			String fileName = file.getOriginalFilename();
			String contentType = file.getContentType();
			String fileType = fileName.substring(fileName.lastIndexOf(".") + 1);

			try (InputStream in = file.getInputStream();
				 ByteArrayOutputStream out = new ByteArrayOutputStream()){
				
				byte[] b = new byte[1024];
				int size = -1;
				while ((size = in.read(b)) != -1) {
					out.write(b, 0, size);
				}
				
				Map<String, String> responseObject=new HashMap<>();
				responseObject.put("filename",file.getOriginalFilename());
				responseObject.put("documentid",documentId);
				responseObject.put("filetype",fileType);
				responseObject.put("createdate",String.valueOf(new Date().getTime()));
				
				responseObject.put("attid","");
				responseObject.put("arid",smartStoreConfigurator.getContRep());
			
				int responseCode = uploadFile(url, out, contentType);
				log.info("File uploaded into smart store successfully. : {} "+responseCode);

				if (responseCode == 201) {
					log.info("Response Code...:" + 201);
					document = new DocumentHelper(systemId,documentId, fileName, fileType, "",
							smartStoreConfigurator.getContRep(), DocumentHelper.CATEGORY_PRIMARY,"P");
				} else {
					log.info("Error writing file to output stream. Filename was '{}'", fileName);
				}
			} catch (Exception e) {
				log.error("Error uploading file: {}", e.getMessage(), e);
				exceptionLogService.addLog("UploadFilesToSmartStoreService", e, "uploadFile");
			} 
		}
		return document;
	}

	private String getFileWithDateTime(String systemId,String newFile, String fileType) {
		LocalDateTime now = LocalDateTime.now();
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMddHHmmssSSS");		
		String formattedDateTime = now.format(formatter);
		return newFile + "_" + formattedDateTime + "." + fileType;
	}
		
	public DocumentHelper uploadHtmlFileBytesToSmartStore(String systemId,String fileId, String fileName, byte[] mimeByte) {
		DocumentHelper document = null;
		String documentid = RandomStringUtils.randomAlphanumeric(32).toUpperCase();
		SmartStoreConfiguration docConfig = smartStoreConfigurationRepository.findOneById(systemId);
		String url = documentUploadService.buildURL(docConfig, documentid, "create",
				fileId + ".eml");
		
		String newFile = fileName.substring(0, fileName.lastIndexOf('.'));		
		String fileType = fileName.substring(fileName.lastIndexOf(".") + 1);		
		String files = getFileWithDateTime(systemId,newFile, fileType);
		
		try(ByteArrayOutputStream baos = new ByteArrayOutputStream()) {
			log.info("===============");
			baos.write(mimeByte, 0, mimeByte.length);

			Map<String, String> responseObject = new HashMap<>();
			responseObject.put("filename", files);
			responseObject.put("documentid", documentid);
			responseObject.put("filetype", fileType);
			responseObject.put("createdate", String.valueOf(new Date().getTime()));

			responseObject.put("attid", "");
			responseObject.put("arid", docConfig.getContRep());

			log.info("responseObject {} ",responseObject);
			int respoonceCode = uploadFile(url, baos, "text/html; charset=UTF-8");
			if (respoonceCode == 201) {
				document = new DocumentHelper(systemId,documentid, files, fileType, "",
						docConfig.getContRep(), DocumentHelper.CATEGORY_SUPPORTING,"");
			} else {
				log.error("Error writing file to output stream. Filename was '{}'", fileName);
			}
		} catch (Exception e) {
			log.error("Exception in uploadHtmlFileBytesToSmartStore: {}", e.getMessage(), e);
			exceptionLogService.addLog("UploadFilesToSmartStoreService", e, "uploadHtmlFileBytesToSmartStore");
		}
		return document;	
	}
	public DocumentHelper uploadMimeBodyPartToSmartStore(String systemId,String fileName, byte[] b) {
		DocumentHelper document = null;
		String documentid = RandomStringUtils.randomAlphanumeric(32).toUpperCase();
		SmartStoreConfiguration docConfig = smartStoreConfigurationRepository.findOneById(systemId);
		String url = documentUploadService.buildURL(docConfig, documentid, "create",
				fileName);
		
		String newFile = fileName.substring(0, fileName.lastIndexOf('.'));		
		String fileType = fileName.substring(fileName.lastIndexOf(".") + 1);		
		String files = newFile + "_" + "split" + "." + fileType;

		
		try(ByteArrayOutputStream baos = new ByteArrayOutputStream()) {
			log.info("===============");
			if(b != null) {
				baos.write(b, 0, b.length);
			}
			else {
			    log.info("Array 'b' is null or empty.");
			}
			Map<String, String> responseObject = new HashMap<>();
			responseObject.put("filename", files);
			responseObject.put("documentid", documentid);
			responseObject.put("filetype", fileType);
			responseObject.put("createdate", String.valueOf(new Date().getTime()));

			responseObject.put("attid", "");
			responseObject.put("arid", docConfig.getContRep());

			log.info("responseObject {} ",responseObject);
			int respoonceCode = uploadFile(url, baos, "Application/Pdf");
			if (respoonceCode == 201) {
				document = new DocumentHelper(systemId,documentid, files, fileType, "",
						docConfig.getContRep(), DocumentHelper.CATGEORY_SECONDARY,"");
			} else {
				log.error("Error writing file to output stream. Filename was '{}'", fileName);
			}
		} catch (Exception e) {
			log.error("Exception in uploadMimeBodyPartToSmartStore: {}", e.getMessage(), e);
			exceptionLogService.addLog("UploadFilesToSmartStoreService", e, "uploadMimeBodyPartToSmartStore");
		}
		return document;
	}
	
	public DocumentHelper uploadEmlToSmartStore(String systemId,String fileId, Message msg, String fileName) {
	    log.info("Uploading eml file to smartstore: started");
		DocumentHelper document = null;

	    try(ByteArrayOutputStream out = new ByteArrayOutputStream()){
	        String documentid = RandomStringUtils.randomAlphanumeric(32).toUpperCase();
	        SmartStoreConfiguration docConfig = smartStoreConfigurationRepository.findOneById(systemId);
	        String url = documentUploadService.buildURL(docConfig, documentid, "create", fileId + ".eml");

	        msg.writeTo(out);

	        String newFile = fileName.substring(0, fileName.lastIndexOf('.'));
	        String fileType = fileName.substring(fileName.lastIndexOf(".") + 1);
	        String files = getFileWithDateTime(systemId,newFile, fileType);

	        Map<String, String> responseObject = new HashMap<>();
	        responseObject.put("filename", files);
	        responseObject.put("documentid", documentid);
	        responseObject.put("filetype", fileType);
	        responseObject.put("createdate", String.valueOf(new Date().getTime()));
	        responseObject.put("attid", "");
	        responseObject.put("arid", docConfig.getContRep());

	        log.info("responseObject {} ", responseObject);

	        int responseCode = uploadFile(url, new ByteArrayInputStream(out.toByteArray()), "message/rfc822");
	        if (responseCode == 201) {
	            document = new DocumentHelper(systemId,documentid, files, fileType, "",
	                    docConfig.getContRep(), DocumentHelper.CATEGORY_SUPPORTING, "");
	            log.info("Uploading eml file to smartstore: completed");
	        } else {
	            log.info("Error uploading file to smartstore. Filename was '{}'", fileName);
	        }
	    } catch (Exception e) {
	        log.error("Error uploading eml file to smartstore", e);
			exceptionLogService.addLog("UploadFilesToSmartStoreService", e, "uploadEmlToSmartStore");
	    }
	    return document;
	}
	
	private int uploadFile(String url, ByteArrayInputStream byteArrayInputStream, String contentType) {
		int responseCode = 0;
		HttpURLConnection httpcon = null;

		try {
			httpcon = (HttpURLConnection) (new URL(url).openConnection());
			httpcon.setRequestProperty("User-Agent",
					"Mozilla/5.0 (Windows NT 6.1; WOW64) AppleWebKit/537.11 (KHTML, like Gecko) Chrome/23.0.1271.95 Safari/537.11");
			httpcon.setRequestMethod("PUT");
			httpcon.setReadTimeout(100000);
			httpcon.setDoOutput(true);
			httpcon.setRequestProperty("Content-Type", contentType);
			httpcon.connect();

			try(OutputStream os = httpcon.getOutputStream();
				ByteArrayInputStream input = byteArrayInputStream) {
				byte[] buffer = new byte[1024];
				int bytesRead;
				while ((bytesRead = input.read(buffer)) != -1) {
					os.write(buffer, 0, bytesRead);
				}
				os.flush();
			}
			catch (Exception ex) {
				exceptionLogService.addLog("UploadFilesToSmartStoreService", ex, "uploadFile");
			}
			responseCode = httpcon.getResponseCode();;
		} catch (Exception e) {
			exceptionLogService.addLog("UploadFilesToSmartStoreService", e, "uploadFile");
		} finally {
			if (httpcon != null)
				httpcon.disconnect();
		}

		return responseCode;
	}

	public DocumentHelper uploadIPtoSS(String systemId,String fileId, String fileName, byte[] bytes) {
		Optional<LicenseConfig> licenseOpt = licenseConfigRepository.findById(LicenseConfig.LICENSE_ID);
		Optional<AdminEmailConfig> adminOpt = adminEmailConfigRepository.findById(AdminEmailConfig.ADMIN_EMAIL);

		DocumentHelper document = null;
		String documentid = RandomStringUtils.randomAlphanumeric(32).toUpperCase();
        SmartStoreConfiguration docConfig = smartStoreConfigurationRepository.findOneById(systemId);
		String url = documentUploadService.buildURL(docConfig, documentid, "create",
				"data.pdf");
		String fileType = fileName.substring(fileName.lastIndexOf(".") + 1).replaceAll("[^a-zA-Z]", "");
		try {
			log.info("===============");
			Map<String, String> responseObject = new HashMap<>();
			responseObject.put("filename", fileName);
			responseObject.put("documentid", documentid);
			responseObject.put("filetype", fileType);
			responseObject.put("createdate", String.valueOf(new Date().getTime()));
			responseObject.put("attid", "");
			responseObject.put("arid", docConfig.getContRep());

			System.out.println(responseObject);
			int respoonceCode = uploadBytesSS(url, bytes, "Application/Pdf");
			if (respoonceCode == 201) {
				document = new DocumentHelper(systemId,documentid, fileName, fileType, "",
						docConfig.getContRep(), DocumentHelper.CATEGORY_PRIMARY, "P");
			} else {
				log.error("Error writing file to output stream. Filename was '{}'", fileName);
				if (licenseOpt.isPresent() && adminOpt.isPresent()) {
					LicenseConfig licenseConfig = licenseOpt.get();
					AdminEmailConfig adminEmailConfig = adminOpt.get();
					triggerSmartstoreUploadAlert(licenseConfig, adminEmailConfig);
				}
			}

		} catch (Exception e) {
			log.error("Exception in uploadIPtoSS: {}", e.getMessage(), e);
			exceptionLogService.addLog("Upload Files to Smartstore", e, "uploadIPtoSS");
		}
		return document;
	
	}
	
	public DocumentHelper uploadSupportingDoctoSS(String systemId,String fileId, String fileName, byte[] bytes) {

		DocumentHelper document = null;
		String documentid = RandomStringUtils.randomAlphanumeric(32).toUpperCase();
        SmartStoreConfiguration docConfig = smartStoreConfigurationRepository.findOneById(systemId);
		String url = documentUploadService.buildURL(docConfig, documentid, "create",
				"data.pdf");
		String fileType = fileName.substring(fileName.lastIndexOf(".") + 1).replaceAll("[^a-zA-Z]", "");
		try {
			log.info("===============");
			Map<String, String> responseObject = new HashMap<>();
			responseObject.put("filename", fileName);
			responseObject.put("documentid", documentid);
			responseObject.put("filetype", fileType);
			responseObject.put("createdate", String.valueOf(new Date().getTime()));
			responseObject.put("attid", "");
			responseObject.put("arid", docConfig.getContRep());

			System.out.println(responseObject);
			int respoonceCode = uploadBytesSS(url, bytes, "Application/Pdf");
			if (respoonceCode == 201) {
				document = new DocumentHelper(systemId,documentid, fileName, fileType, "",
						docConfig.getContRep(), DocumentHelper.CATEGORY_SUPPORTING, "");
			} else {
				log.error("Error writing file to output stream. Filename was '{}'", fileName);
			}

		} catch (Exception e) {
			log.error("Exception in uploadSupportingDoctoSS: {}", e.getMessage(), e);
			exceptionLogService.addLog("Upload Files to Smartstore", e, "uploadSupportingDoctoSS");
		}
		return document;
	
	}
	private int uploadBytesSS(String url, byte[] bytes, String conenttype) {

		int responceCode = 0;
		HttpURLConnection httpcon = null;
		try {
			httpcon = (HttpURLConnection) ((new URL(url).openConnection()));
			httpcon.setRequestProperty("User-Agent",
					"Mozilla/5.0 (Windows NT 6.1; WOW64) AppleWebKit/537.11 (KHTML, like Gecko) Chrome/23.0.1271.95 Safari/537.11");
			httpcon.setRequestMethod("PUT");
			httpcon.setReadTimeout(100000);
			httpcon.setDoOutput(true);
			httpcon.setRequestProperty("Content-Type", conenttype);
			httpcon.connect();
			try (OutputStream os = httpcon.getOutputStream()) {
				os.write(bytes);
				os.flush();
			} catch (Exception e) {
				exceptionLogService.addLog("UploadFilesToSmartStoreService", e, "uploadBytesSS");
			}
			responceCode = httpcon.getResponseCode();
		} catch (Exception e) {
			exceptionLogService.addLog("UploadFilesToSmartStoreService", e, "uploadBytesSS");
		} finally {
			if (httpcon != null)
				httpcon.disconnect();
		}
		return responceCode;
	
	}		
	
	public DocumentHelper uploadSupportingMimeBodyPartToSmartStore(String systemId,String fileId, String fileName, MimeBodyPart part, Message msg) {
		DocumentHelper document = null;
		String documentid = RandomStringUtils.randomAlphanumeric(32).toUpperCase();
		SmartStoreConfiguration docConfig = smartStoreConfigurationRepository.findOneById(systemId);
		String url = documentUploadService.buildURL(docConfig, documentid, "create", "data.pdf");
		
		String fileType = fileName.substring(fileName.lastIndexOf(".") + 1).replaceAll("[^a-zA-Z]", "");	
		String files = fileName +  "_Supporting" + "." + fileType;

		
		try {
			log.info("===============");
			Map<String, String> responseObject = new HashMap<>();
			responseObject.put("filename", files);
			responseObject.put("documentid", documentid);
			responseObject.put("filetype", fileType);
			responseObject.put("createdate", String.valueOf(new Date().getTime()));
			responseObject.put("attid", "");
			responseObject.put("arid", docConfig.getContRep());

			log.info("responseObject {} ", responseObject);
			int respoonceCode = uploadMimeBodyPartFile(url, part, "Application/Pdf", msg);
			if (respoonceCode == 201) {
				document = new DocumentHelper(systemId,documentid, files, fileType, "", docConfig.getContRep(), DocumentHelper.CATEGORY_SUPPORTING, "");
			} else {
				log.error("Error writing file to output stream. Filename was '{}'", fileName);
			}

		} catch (Exception e) {
			log.error("Exception in uploadSupportingMimeBodyPartToSmartStore: {}", e.getMessage(), e);
			exceptionLogService.addLog("UploadFilesToSmartStoreService", e, "uploadSupportingMimeBodyPartToSmartStore");
		}
		return document;
	}
	
	public DocumentHelper uploadFile(String systemId,String fileName, MultipartFile file) {
		log.info("Inside File Upload");
		DocumentHelper document = null;
		if (file != null) {
			SmartStoreConfiguration smartStoreConfigurator = smartStoreConfigurationRepository.findOneById(systemId);
			String documentId = RandomStringUtils.randomAlphanumeric(32).toUpperCase();
			log.info("document Id:{}", documentId);
			String url = documentUploadService.buildURL(smartStoreConfigurator, documentId, "create", "data.pdf");
			String contentType = file.getContentType();
			String fileType = fileName.substring(fileName.lastIndexOf(".") + 1);

			try (InputStream in = file.getInputStream();
				 ByteArrayOutputStream out = new ByteArrayOutputStream()){

				byte[] b = new byte[1024];
				int size = -1;
				while ((size = in.read(b)) != -1) {
					out.write(b, 0, size);
				}
				
				Map<String, String> responseObject=new HashMap<>();
				responseObject.put("filename",file.getOriginalFilename());
				responseObject.put("documentid",documentId);
				responseObject.put("filetype",fileType);
				responseObject.put("createdate",String.valueOf(new Date().getTime()));
				
				responseObject.put("attid","");
				responseObject.put("arid",smartStoreConfigurator.getContRep());
			
				int responseCode = uploadFile(url, out, contentType);
				log.info("File uploaded into smart store successfully. : {} "+responseCode);

				if (responseCode == 201) {
					log.info("Response Code...:" + 201);
					document = new DocumentHelper(systemId,documentId, fileName, fileType, "",
							smartStoreConfigurator.getContRep(), DocumentHelper.CATEGORY_PRIMARY,"P");
				} else {
					log.info("Error writing file to output stream. Filename was '{}'", fileName);
				}
			} catch (Exception e) {
				log.error("Error uploading file: {}", e.getMessage(), e);
				exceptionLogService.addLog("UploadFilesToSmartStoreService", e, "uploadFile");
			} 
		}
		return document;
	}
	
	public DocumentHelper uploadMimeBodyPart(String systemId,String fileName, byte[] b) {
		DocumentHelper document = null;
		String documentid = RandomStringUtils.randomAlphanumeric(32).toUpperCase();
		SmartStoreConfiguration docConfig = smartStoreConfigurationRepository.findOneById(systemId);
		String url = documentUploadService.buildURL(docConfig, documentid, "create",
				fileName);
		
		String newFile = fileName.substring(0, fileName.lastIndexOf('.'));		
		String fileType = fileName.substring(fileName.lastIndexOf(".") + 1);		

		try(ByteArrayOutputStream baos = new ByteArrayOutputStream()) {
			log.info("===============");
			if(b != null) {
				baos.write(b, 0, b.length);
			}
			else {
			    log.info("Array 'b' is null or empty.");
			}
			Map<String, String> responseObject = new HashMap<>();
			responseObject.put("filename", newFile);
			responseObject.put("documentid", documentid);
			responseObject.put("filetype", fileType);
			responseObject.put("createdate", String.valueOf(new Date().getTime()));

			responseObject.put("attid", "");
			responseObject.put("arid", docConfig.getContRep());

			log.info("responseObject {} ",responseObject);
			int respoonceCode = uploadFile(url, baos, "Application/Pdf");
			if (respoonceCode == 201) {
				document = new DocumentHelper(systemId,documentid, newFile, fileType, "",
						docConfig.getContRep(), DocumentHelper.CATGEORY_SECONDARY,"");
			} else {
				log.error("Error writing file to output stream. Filename was '{}'", fileName);
			}
		} catch (Exception e) {
			log.error("Exception in uploadMimeBodyPart: {}", e.getMessage(), e);
			exceptionLogService.addLog("UploadFilesToSmartStoreService", e, "uploadMimeBodyPartToSmartStore");
		}
		return document;
	}
}

package com.smartdocs.service;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Base64;
import java.util.Optional;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.parser.Parser;
import org.jsoup.select.Elements;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.smartdocs.dao.SequenceDao;
import com.smartdocs.model.DocIdRange;
import com.smartdocs.model.InvoiceBuffer;
import com.smartdocs.model.LicenseConfig;
import com.smartdocs.repository.LicenseConfigRepository;
import com.smartdocs.socr.model.OcrProject;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class AbbyService {
	
	@Autowired
	private SequenceDao sequenceDao;
	
	@Autowired
	private LicenseConfigRepository licenseConfigRepository;
	
	public String opensession(OcrProject ocrProject, byte[] bytes, String fileName, InvoiceBuffer invbuffer)
			throws IOException {
		log.info("------opensession----");
		Optional<LicenseConfig> licenseOpt = licenseConfigRepository.findById(LicenseConfig.LICENSE_ID);

		String sendData = "<s:Envelope xmlns:s='http://schemas.xmlsoap.org/soap/envelope/'><s:Body><OpenSession xmlns='urn:http://www.abbyy.com/FlexiCapture'><roleType>"
				+ ocrProject.getRoleType() + "</roleType><stationType>" + ocrProject.getStationType()
				+ "</stationType></OpenSession></s:Body></s:Envelope>";
		byte[] outputInBytes = sendData.getBytes("UTF-8");
		String contentLength = Integer.toString(outputInBytes.length);
		HttpURLConnection conn = null;
		if(licenseOpt.isPresent()) {
			try {
				URL url = new URL(licenseOpt.get().getUrl());
				conn = (HttpURLConnection) url.openConnection();
				conn.setRequestMethod("POST");
				conn.setRequestProperty("SOAPAction", "#OpenSession");
				conn.setRequestProperty("Authorization", licenseOpt.get().getLicenseKey());
				conn.setRequestProperty("Host", ocrProject.getHost());
				conn.setRequestProperty("Content-Type", "text/xml; charset=utf-8");
				conn.setRequestProperty("Content-Length", contentLength);
				conn.setRequestProperty("Expect", "100-continue");
				conn.setRequestProperty("Accept-Encoding", "gzip, deflate");
				conn.setUseCaches(false);
				conn.setDoOutput(true);
				conn.connect();
				try(OutputStream os = conn.getOutputStream()) {
					os.write(outputInBytes);
				}
				int responseCode = conn.getResponseCode();
				log.info("responseCode :: " + responseCode);

				if (responseCode == HttpURLConnection.HTTP_OK) {
					try (BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream()))) {
						String inputLine;
						StringBuffer response = new StringBuffer();

						while ((inputLine = in.readLine()) != null) {
							response.append(inputLine);
						}
						Document doc = Jsoup.parse(response.toString(), "", Parser.xmlParser());
						openproject(ocrProject, bytes, fileName, doc.select("sessionId").text(), invbuffer);
					}
				} else {
					log.warn("GET request not worked");
				}
				return "success";
			} catch (Exception e) {
				log.error("Exception: {}", e.getMessage());
				e.printStackTrace();
			}
			finally {
				if (conn != null) {
					conn.disconnect();
				}
			}
			return "failed";
		}
		return null;
	}

	public String openproject(OcrProject ocrProject, byte[] bytes, String fileName, String sessionId,
			InvoiceBuffer invbuffer) throws IOException {
		log.info("---openproject----");
		Optional<LicenseConfig> licenseOpt = licenseConfigRepository.findById(LicenseConfig.LICENSE_ID);
		String sendData = "<s:Envelope xmlns:s='http://schemas.xmlsoap.org/soap/envelope/'><s:Body><OpenProject xmlns='urn:http://www.abbyy.com/FlexiCapture' xmlns:i='http://www.w3.org/2001/XMLSchema-instance'><sessionId>"
				+ sessionId + "</sessionId><projectNameOrGuid>" + ocrProject.getProjectNameOrGuid()
				+ "</projectNameOrGuid></OpenProject></s:Body></s:Envelope>";
		byte[] outputInBytes = sendData.getBytes("UTF-8");
		String contentLength = Integer.toString(outputInBytes.length);
		HttpURLConnection conn = null;
		if(licenseOpt.isPresent()) {
			try {
				URL url = new URL(licenseOpt.get().getUrl());
				conn = (HttpURLConnection) url.openConnection();
				conn.setRequestMethod("POST");
				conn.setRequestProperty("SOAPAction", "#OpenProject");
				conn.setRequestProperty("Content-Type", "text/xml; charset=utf-8");
				conn.setRequestProperty("Authorization", licenseOpt.get().getLicenseKey());
				conn.setRequestProperty("Host", ocrProject.getHost());
				conn.setRequestProperty("Content-Length", contentLength);
				conn.setRequestProperty("Accept-Encoding", "gzip, deflate");
				conn.setUseCaches(false);
				conn.setDoOutput(true);
				conn.connect();
				try (OutputStream os = conn.getOutputStream()) {
					os.write(outputInBytes);
				}
				int responseCode = conn.getResponseCode();
				log.info("responseCode :: " + responseCode);

				if (responseCode == HttpURLConnection.HTTP_OK) {
					try(BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream()))) {
						String inputLine;
						StringBuffer response = new StringBuffer();

						while ((inputLine = in.readLine()) != null) {
							response.append(inputLine);
						}
						addnewbatch(ocrProject, bytes, fileName, sessionId, invbuffer);
					}
				} else {
					log.warn("GET request not worked");
				}
				return "success";
			} catch (Exception e) {
				log.error("Exception: {}", e.getMessage());
				e.printStackTrace();
			}
			finally {
				if (conn != null) {
					conn.disconnect();
				}
			}
			return "failed";
		}
		return null;
	}

	public String addnewbatch(OcrProject ocrProject, byte[] bytes, String fileName, String sessionId,
			InvoiceBuffer invbuffer) throws Exception {
		log.info("---addnewbatch----");
		Optional<LicenseConfig> licenseOpt = licenseConfigRepository.findById(LicenseConfig.LICENSE_ID);
		long batchStartCount = sequenceDao.getNextSequenceId(DocIdRange.OCRINVOICEBATCH);
		String batchNameVal = ocrProject.getBatchName() + "_" + batchStartCount;
		String sendData = "<s:Envelope xmlns:s='http://schemas.xmlsoap.org/soap/envelope/'><s:Body><AddNewBatch xmlns='urn:http://www.abbyy.com/FlexiCapture' xmlns:i='http://www.w3.org/2001/XMLSchema-instance'><sessionId>"
				+ sessionId + "</sessionId><projectId>" + ocrProject.getProjectId() + "</projectId><batch><Id>"
				+ batchStartCount + "</Id><Name>" + batchNameVal + "</Name><ProjectId>" + ocrProject.getProjectId()
				+ "</ProjectId><BatchTypeId>0</BatchTypeId><Priority>0</Priority><Description i:nil='true'/><HasAttachments>false</HasAttachments><Properties i:nil='true'/><CreationDate>0</CreationDate><DocumentsCount>0</DocumentsCount><PagesCount>0</PagesCount><RecognizedSymbolsCount>0</RecognizedSymbolsCount><VerificationSymbolsCount>0</VerificationSymbolsCount><UncertainSymbolsCount>0</UncertainSymbolsCount><AssembledDocumentsCount>0</AssembledDocumentsCount><RecognizedDocumentsCount>0</RecognizedDocumentsCount><VerifiedDocumentsCount>0</VerifiedDocumentsCount><ExportedDocumentsCount>0</ExportedDocumentsCount><StageExternalId>0</StageExternalId><ErrorText i:nil='true'/><OwnerId>"
				+ ocrProject.getOwnerId()
				+ "</OwnerId><CreatorId>0</CreatorId><SLAStartDate>0</SLAStartDate><SLAExpirationDate>0</SLAExpirationDate><ElapsedProcessingSeconds>0</ElapsedProcessingSeconds></batch><ownerId>"
				+ ocrProject.getOwnerId() + "</ownerId></AddNewBatch></s:Body></s:Envelope>";
		byte[] outputInBytes = sendData.getBytes("UTF-8");
		String contentLength = Integer.toString(outputInBytes.length);
		HttpURLConnection conn = null;
		if(licenseOpt.isPresent()) {
			try {

				URL url = new URL(licenseOpt.get().getUrl());
				conn = (HttpURLConnection) url.openConnection();
				conn.setRequestMethod("POST");
				conn.setRequestProperty("SOAPAction", "#AddNewBatch");
				conn.setRequestProperty("Content-Type", "text/xml; charset=utf-8");
				conn.setRequestProperty("Authorization", licenseOpt.get().getLicenseKey());
				conn.setRequestProperty("Host", ocrProject.getHost());
				conn.setRequestProperty("Content-Length", contentLength);
				conn.setRequestProperty("Accept-Encoding", "gzip, deflate");
				conn.setUseCaches(false);
				conn.setDoOutput(true);
				conn.connect();
				try (OutputStream os = conn.getOutputStream()) {
					os.write(outputInBytes);
				}
				int responseCode = conn.getResponseCode();
				log.info("responseCode :: " + responseCode);

				if (responseCode == HttpURLConnection.HTTP_OK) {
					try(BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream()))) {
						String inputLine;
						StringBuffer response = new StringBuffer();

						while ((inputLine = in.readLine()) != null) {
							response.append(inputLine);
						}
						log.info(response.toString());
						Document doc = Jsoup.parse(response.toString(), "", Parser.xmlParser());
						invbuffer.setAbbyBatchId(doc.select("batchId").text());
						invbuffer.setAbbySessionId(sessionId);
						openbatch(licenseOpt.get().getLicenseKey(), ocrProject.getHost(), licenseOpt.get().getUrl(), bytes, fileName, sessionId,
								doc.select("batchId").text());
					}
				} else {
					log.warn("GET request not worked");
				}
				return "success";
			} catch (Exception e) {
				log.error("Exception: {}", e.getMessage());
				e.printStackTrace();
			}
			finally {
				if (conn != null) {
					conn.disconnect();
				}
			}
			return "failed";
		}
		return null;
	}

	public String openbatch(String auth, String host, String serverUrl, byte[] bytes, String fileName, String sessionId,
			String batchId) throws IOException {
		log.info("---openbatch----" + " :::: " + "sessionId ::" + sessionId + " batchId :: " + batchId);
		String sendData = "<s:Envelope xmlns:s='http://schemas.xmlsoap.org/soap/envelope/'><s:Body><OpenBatch xmlns='urn:http://www.abbyy.com/FlexiCapture'><sessionId>"
				+ sessionId + "</sessionId><batchId>" + batchId + "</batchId></OpenBatch></s:Body></s:Envelope>";
		byte[] outputInBytes = sendData.getBytes("UTF-8");
		String contentLength = Integer.toString(outputInBytes.length);
		HttpURLConnection conn = null;

		try {
			URL url = new URL(serverUrl);
			conn = (HttpURLConnection) url.openConnection();
			conn.setRequestMethod("POST");
			conn.setRequestProperty("SOAPAction", "#AddNewBatch");
			conn.setRequestProperty("Content-Type", "text/xml; charset=utf-8");
			conn.setRequestProperty("Authorization", auth);
			conn.setRequestProperty("Host", host);
			conn.setRequestProperty("Content-Length", contentLength);
			conn.setRequestProperty("Accept-Encoding", "gzip, deflate");
			conn.setUseCaches(false);
			conn.setDoOutput(true);
			conn.connect();
			try (OutputStream os = conn.getOutputStream()) {
				os.write(outputInBytes);
			}
			int responseCode = conn.getResponseCode();
			log.info("responseCode :: " + responseCode);

			if (responseCode == HttpURLConnection.HTTP_OK) { // success
				try(BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream()))) {
					String inputLine;
					StringBuffer response = new StringBuffer();

					while ((inputLine = in.readLine()) != null) {
						response.append(inputLine);
					}
					log.info(response.toString());
					addNewImage(auth, host, serverUrl, bytes, fileName, sessionId, batchId);
				}
			} else {
				log.warn("GET request not worked");
			}
			return "success";
		} catch (Exception e) {
			log.error("Exception: {}", e.getMessage());
			e.printStackTrace();
		}
		finally {
			if (conn != null) {
				conn.disconnect();
			}
		}
		return "failed";
	}

	public String addNewImage(String auth, String host, String serverUrl, byte[] bytes, String fileName,
			String sessionId, String batchId) throws IOException {
		log.info("---addNewImage----");
		fileName = fileName.replace("&", "&amp;");
		String encodedString = Base64.getEncoder().encodeToString(bytes);
		String sendData = "<s:Envelope xmlns:s='http://schemas.xmlsoap.org/soap/envelope/'><s:Body><AddNewImage xmlns='urn:http://www.abbyy.com/FlexiCapture' xmlns:i='http://www.w3.org/2001/XMLSchema-instance'><sessionId>"
				+ sessionId + "</sessionId><batchId>" + batchId + "</batchId><file><Name>" + fileName + "</Name><Bytes>"
				+ encodedString + "</Bytes></file></AddNewImage></s:Body></s:Envelope>";
		byte[] outputInBytes = sendData.getBytes("UTF-8");
		String contentLength = Integer.toString(outputInBytes.length);
		HttpURLConnection conn = null;

		try {
			URL url = new URL(serverUrl);
			conn = (HttpURLConnection) url.openConnection();
			conn.setRequestMethod("POST");
			conn.setRequestProperty("SOAPAction", "#AddNewImage");
			conn.setRequestProperty("Content-Type", "text/xml; charset=utf-8");
			conn.setRequestProperty("Authorization", auth);
			conn.setRequestProperty("Host", host);
			conn.setRequestProperty("Content-Length", contentLength);
			conn.setRequestProperty("Accept-Encoding", "gzip, deflate");
			conn.setUseCaches(false);
			conn.setDoOutput(true);
			conn.connect();
			try (OutputStream os = conn.getOutputStream()) {
				os.write(outputInBytes);
			}
			int responseCode = conn.getResponseCode();
			log.info("response code :: " + conn.getResponseMessage());

			if (responseCode == HttpURLConnection.HTTP_OK) {
				try(BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream()))) {
					String inputLine;
					StringBuffer response = new StringBuffer();

					while ((inputLine = in.readLine()) != null) {
						response.append(inputLine);
					}
					log.info(response.toString());
					closebatch(auth, host, serverUrl, sessionId, batchId);
				}
				return "success";
			} else {
				log.info("GET request not worked");
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		finally {
			if (conn != null) {
				conn.disconnect();
			}
		}
		return "failed";
	}

	public String closebatch(String auth, String host, String serverUrl, String sessionId, String batchId) throws IOException {
		log.info("---closebatch----");
		String sendData = "<s:Envelope xmlns:s='http://schemas.xmlsoap.org/soap/envelope/'><s:Body><CloseBatch xmlns='urn:http://www.abbyy.com/FlexiCapture'><sessionId>"
				+ sessionId + "</sessionId><batchId>" + batchId + "</batchId></CloseBatch></s:Body></s:Envelope>";
		byte[] outputInBytes = sendData.getBytes("UTF-8");
		String contentLength = Integer.toString(outputInBytes.length);
		HttpURLConnection conn = null;

		try {
			URL url = new URL(serverUrl);
			conn = (HttpURLConnection) url.openConnection();
			conn.setRequestMethod("POST");
			conn.setRequestProperty("SOAPAction", "#CloseBatch");
			conn.setRequestProperty("Content-Type", "text/xml; charset=utf-8");
			conn.setRequestProperty("Authorization", auth);
			conn.setRequestProperty("Host", host);
			conn.setRequestProperty("Content-Length", contentLength);
			conn.setRequestProperty("Accept-Encoding", "gzip, deflate");
			conn.setUseCaches(false);
			conn.setDoOutput(true);
			conn.connect();
			try (OutputStream os = conn.getOutputStream()) {
				os.write(outputInBytes);
			}
			int responseCode = conn.getResponseCode();
			log.info("responseCode :: " + responseCode);

			if (responseCode == HttpURLConnection.HTTP_OK) {
				try(BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream()))) {
					String inputLine;
					StringBuffer response = new StringBuffer();

					while ((inputLine = in.readLine()) != null) {
						response.append(inputLine);
					}
					log.info(response.toString());
					processbatch(auth, host, serverUrl, sessionId, batchId);
				}
			} else {
				log.warn("GET request not worked");
			}

			return "success";
		} catch (Exception e) {
			log.error("Exception: {}", e.getMessage());
			e.printStackTrace();
		}
		finally {
			if (conn != null) {
				conn.disconnect();
			}
		}
		return "failed";
	}

	public String processbatch(String auth, String host, String serverUrl, String sessionId, String batchId) throws IOException {
		log.info("---processbatch----");
		String sendData = "<s:Envelope xmlns:s='http://schemas.xmlsoap.org/soap/envelope/'><s:Body><ProcessBatch xmlns='urn:http://www.abbyy.com/FlexiCapture'><sessionId>"
				+ sessionId + "</sessionId><batchId>" + batchId + "</batchId></ProcessBatch></s:Body></s:Envelope>";
		byte[] outputInBytes = sendData.getBytes("UTF-8");
		String contentLength = Integer.toString(outputInBytes.length);
		HttpURLConnection conn = null;

		try {
			URL url = new URL(serverUrl);
			conn = (HttpURLConnection) url.openConnection();
			conn.setRequestMethod("POST");
			conn.setRequestProperty("SOAPAction", "#ProcessBatch");
			conn.setRequestProperty("Content-Type", "text/xml; charset=utf-8");
			conn.setRequestProperty("Authorization", auth);
			conn.setRequestProperty("Host", host);
			conn.setRequestProperty("Content-Length", contentLength);
			conn.setRequestProperty("Accept-Encoding", "gzip, deflate");
			conn.setUseCaches(false);
			conn.setDoOutput(true);
			conn.connect();
			try (OutputStream os = conn.getOutputStream()) {
				os.write(outputInBytes);
			}
			int responseCode = conn.getResponseCode();
			log.info("responseCode :: " + responseCode);

			if (responseCode == HttpURLConnection.HTTP_OK) {
				try(BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream()))) {
					String inputLine;
					StringBuffer response = new StringBuffer();

					while ((inputLine = in.readLine()) != null) {
						response.append(inputLine);
					}
					// print result
					log.info(response.toString());
					getqueues(auth, host, serverUrl, sessionId, batchId);
				}
			} else {
				log.warn("GET request not worked");
			}
			return "success";
		} catch (Exception e) {
			log.error("Exception: {}", e.getMessage());
			e.printStackTrace();
		}
		finally {
			if (conn != null) {
				conn.disconnect();
			}
		}
		return "failed";
	}

	public String getqueues(String auth, String host, String serverUrl, String sessionId, String batchId) throws IOException {
		log.info("---getqueues----");
		String sendData = "<s:Envelope xmlns:s='http://schemas.xmlsoap.org/soap/envelope/'><s:Body><GetAvailableQueues xmlns='urn:http://www.abbyy.com/FlexiCapture'><sessionId>"
				+ sessionId + "</sessionId><projectId>52</projectId></GetAvailableQueues></s:Body></s:Envelope>";
		byte[] outputInBytes = sendData.getBytes("UTF-8");
		String contentLength = Integer.toString(outputInBytes.length);
		HttpURLConnection conn = null;

		try {
			URL url = new URL(serverUrl);
			conn = (HttpURLConnection) url.openConnection();
			conn.setRequestMethod("POST");
			conn.setRequestProperty("SOAPAction", "#GetAvailableQueues");
			conn.setRequestProperty("Content-Type", "text/xml; charset=utf-8");
			conn.setRequestProperty("Authorization", auth);
			conn.setRequestProperty("Host", host);
			conn.setRequestProperty("Content-Length", contentLength);
			conn.setRequestProperty("Accept-Encoding", "gzip, deflate");
			conn.setUseCaches(false);
			conn.setDoOutput(true);
			conn.connect();
			try (OutputStream os = conn.getOutputStream()) {
				os.write(outputInBytes);
			}
			int responseCode = conn.getResponseCode();
			log.info("responseCode :: " + responseCode);

			if (responseCode == HttpURLConnection.HTTP_OK) {
				try(BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream()))) {
					String inputLine;
					StringBuffer response = new StringBuffer();

					while ((inputLine = in.readLine()) != null) {
						response.append(inputLine);
					}
					log.info(response.toString());
					getbatch(auth, host, serverUrl, batchId);
				}
			} else {
				log.warn("GET request not worked");
			}
			return "success";
		} catch (Exception e) {
			log.error("Exception: {}", e.getMessage());
			e.printStackTrace();
		}
		finally {
			if (conn != null) {
				conn.disconnect();
			}
		}
		return contentLength;
	}

	public String getbatch(String auth, String host, String serverUrl, String batchId) throws IOException {
		log.info("---getbatch----");
		String sendData = "<s:Envelope xmlns:s='http://schemas.xmlsoap.org/soap/envelope/'><s:Body><GetBatch xmlns='urn:http://www.abbyy.com/FlexiCapture'><batchId>"
				+ batchId + "</batchId></GetBatch></s:Body></s:Envelope>";
		byte[] outputInBytes = sendData.getBytes("UTF-8");
		String contentLength = Integer.toString(outputInBytes.length);
		HttpURLConnection conn = null;

		try {
			URL url = new URL(serverUrl);
			conn = (HttpURLConnection) url.openConnection();
			conn.setRequestMethod("POST");
			conn.setRequestProperty("SOAPAction", "#GetBatch");
			conn.setRequestProperty("Content-Type", "text/xml; charset=utf-8");
			conn.setRequestProperty("Authorization", auth);
			conn.setRequestProperty("Host", host);
			conn.setRequestProperty("Content-Length", contentLength);
			conn.setRequestProperty("Accept-Encoding", "gzip, deflate");
			conn.setUseCaches(false);
			conn.setDoOutput(true);
			conn.connect();
			try (OutputStream os = conn.getOutputStream()) {
				os.write(outputInBytes);
			}
			int responseCode = conn.getResponseCode();
			log.info("responseCode :: " + responseCode);

			if (responseCode == HttpURLConnection.HTTP_OK) {
				try(BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream()))) {
					String inputLine;
					StringBuffer response = new StringBuffer();

					while ((inputLine = in.readLine()) != null) {
						response.append(inputLine);
					}
					log.info(response.toString());
				}
			} else {
				log.warn("GET request not worked");
			}
			return "success";
		} catch (Exception e) {
			log.error("Exception: {}", e.getMessage());
			e.printStackTrace();
		}
		finally {
			if (conn != null) {
				conn.disconnect();
			}
		}
		return "failed";
	}

	public String getdocuments(String auth,String host,String serverUrl,String sessionId, String batchId) throws IOException {
		log.info("---getdocuments----"+batchId);
		String sendData = "<s:Envelope xmlns:s='http://schemas.xmlsoap.org/soap/envelope/'><s:Body><GetDocuments xmlns='urn:http://www.abbyy.com/FlexiCapture'><sessionId>"+sessionId+"</sessionId><batchId>"+batchId+"</batchId></GetDocuments></s:Body></s:Envelope>";
		byte[] outputInBytes = sendData.getBytes("UTF-8");
		log.info("outputInBytes");
		String contentLength = Integer.toString(outputInBytes.length);
		HttpURLConnection conn = null;
		try {
				URL url = new URL(serverUrl);
				conn = (HttpURLConnection) url.openConnection();
				conn.setRequestMethod("POST");
				conn.setRequestProperty("SOAPAction", "#GetDocuments");
				conn.setRequestProperty("Content-Type", "text/xml; charset=utf-8");
				conn.setRequestProperty("Authorization", auth);
				conn.setRequestProperty("Host", host);
				conn.setRequestProperty("Content-Length", contentLength);
				conn.setRequestProperty("Accept-Encoding", "gzip, deflate");
				conn.setConnectTimeout(20000);
				conn.setUseCaches(false);
				conn.setDoOutput( true );
				conn.connect();
				try (OutputStream os = conn.getOutputStream()) {
					os.write(outputInBytes);
				}
				int responseCode = conn.getResponseCode();
				log.info("responseCode :: "+responseCode);
				
				if (responseCode == HttpURLConnection.HTTP_OK) {
					try(BufferedReader in = new BufferedReader(new InputStreamReader(
							conn.getInputStream()))) {
						String inputLine;
						StringBuffer response = new StringBuffer();

						while ((inputLine = in.readLine()) != null) {
							response.append(inputLine);
						}
						log.info(response.toString());
						Document doc = Jsoup.parse(response.toString(), "", Parser.xmlParser());

						Elements links = doc.select("document");
						for (int i = 0; i < links.size(); i++) {
							Elements s = links.get(i).select("processingstagetype");
							int pst = Integer.parseInt(s.text());
							String docId = null;
							if (pst == 900) {
								Elements id = links.get(i).select("id");
								for (int k = 0; k < id.size(); k++) {
									docId = id.get(0).text();
								}
								log.info("docId :: " + docId);
								return loaddocumentresult(auth, host, serverUrl, sessionId, batchId, docId);
							}
						}
					}
				} else {
					log.info("GET request not worked");
				}
			}
		catch (Exception e) {
				e.printStackTrace();
			}
		finally {
			if (conn != null) {
				conn.disconnect();
			}
		}
		return null;
	}

	public String loaddocumentresult(String auth,String host,String serverUrl,String sessionId, String batchId,String docId) throws IOException {
		String fileName = "Invoice.xml";
		log.info("---loaddocumentresult----");
		String sendData = "<s:Envelope xmlns:s='http://schemas.xmlsoap.org/soap/envelope/'><s:Body><LoadDocumentResult xmlns='urn:http://www.abbyy.com/FlexiCapture'><sessionId>"+sessionId+"</sessionId><batchId>"+batchId+"</batchId><documentId>"+docId+"</documentId><fileName>"+fileName+"</fileName></LoadDocumentResult></s:Body></s:Envelope>";
		byte[] outputInBytes = sendData.getBytes("UTF-8");
		String contentLength = Integer.toString(outputInBytes.length);
		HttpURLConnection conn = null;
		try {
				URL url = new URL(serverUrl);
				conn = (HttpURLConnection) url.openConnection();
				conn.setRequestMethod("POST");
				conn.setRequestProperty("SOAPAction", "#LoadDocumentResult");
				conn.setRequestProperty("Content-Type", "text/xml; charset=utf-8");
				conn.setRequestProperty("Authorization", auth);
				conn.setRequestProperty("Host", host);
				conn.setRequestProperty("Content-Length", contentLength);
				conn.setRequestProperty("Accept-Encoding", "gzip, deflate");
				conn.setUseCaches(false);
				conn.setDoOutput( true );
				conn.connect();
				try (OutputStream os = conn.getOutputStream()) {
					os.write(outputInBytes);
				}
				int responseCode = conn.getResponseCode();
				log.info("responseCode :: "+responseCode);
				
				if (responseCode == HttpURLConnection.HTTP_OK) { 
					try(BufferedReader in = new BufferedReader(new InputStreamReader(
							conn.getInputStream()))) {
						String inputLine;
						StringBuffer response = new StringBuffer();

						while ((inputLine = in.readLine()) != null) {
							response.append(inputLine);
						}
						log.info(response.toString());

						Document doc = Jsoup.parse(response.toString(), "", Parser.xmlParser());
						Base64.Decoder decoder = Base64.getDecoder();
						String dStr = new String(decoder.decode(doc.getElementsByTag("Bytes").text()));
						return dStr.substring(dStr.indexOf('\n') + 1);
					}
				} else {
					log.info("GET request not worked");
				}
			}
		catch (Exception e) {
			e.printStackTrace();
		}
		finally {
			if (conn != null) {
				conn.disconnect();
			}
		}
		return null;
	}

}

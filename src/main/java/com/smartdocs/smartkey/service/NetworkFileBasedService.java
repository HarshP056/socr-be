package com.smartdocs.smartkey.service;

import java.beans.PropertyDescriptor;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Method;
import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Optional;
import java.util.UUID;

import javax.mail.MessagingException;

import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jcraft.jsch.ChannelSftp;
import com.jcraft.jsch.SftpException;
import com.smartdocs.dao.SequenceDao;
import com.smartdocs.document.service.UploadFilesToSmartStoreService;
import com.smartdocs.dto.response.JsonResponse;
import com.smartdocs.log.model.ChannelExecutionLog;
import com.smartdocs.log.model.ChannelLog;
import com.smartdocs.model.Channels;
import com.smartdocs.model.ConsumedInvoicesPages;
import com.smartdocs.model.InvoiceBuffer;
import com.smartdocs.model.InvoiceBufferLog;
import com.smartdocs.model.MetaDataConfig;
import com.smartdocs.model.helper.ChannelFieldConfig;
import com.smartdocs.model.helper.ChannelFtpConfig;
import com.smartdocs.model.helper.DocumentHelper;
import com.smartdocs.model.helper.MetaDataMapping;
import com.smartdocs.repository.ChannelExecutionLogRepository;
import com.smartdocs.repository.ChannelLogRepository;
import com.smartdocs.repository.ConsumedInvoicePagesRepository;
import com.smartdocs.repository.InvoiceBufferLogRepository;
import com.smartdocs.repository.MetaDataConfigRepository;
import com.smartdocs.rest.service.ExceptionLogService;
import com.smartdocs.rest.service.InvoiceBufferService;
import com.smartdocs.s1.repository.S1InvoiceBufferRepository;
import com.smartdocs.service.util.FileMovingUtil;
import com.smartdocs.service.util.GeneralUtil;
import com.smartdocs.service.util.OCRXmlUtil;

import jcifs.smb.SmbFile;
import jcifs.smb.SmbFileInputStream;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class NetworkFileBasedService {
	
	public static final String FILE_PROCESSED = "Processed";
	public static final String FILE_FAILED = "Failed";
	
	@Autowired
	private ChannelLogRepository channelLogRepository;
	
	@Autowired
	private InvoiceBufferService invoiceBufferService;
	
	@Autowired
	private InvoiceBufferLogRepository invoiceBufferLogRepository;
	
	@Autowired
	private SequenceDao sequenceDao;
	
	@Autowired
	private UploadFilesToSmartStoreService uploadFilesToSmartStoreService;
	
	@Autowired
	private MetaDataConfigRepository metaDataConfigRepository;
	
	@Autowired
	private ExceptionLogService exceptionLogService;
	
	@Autowired
	private FileMovingUtil fileMovingUtil;
	
	@Autowired
	private S1InvoiceBufferRepository invoiceBufferRepository;
	
	@Autowired
	private  ChannelExecutionLogRepository channelExLogRepository;
	
	@Autowired
	private ConsumedInvoicePagesRepository consumedInvoicePagesRepository;

	public JsonResponse processNetworkFileAttachment(String targetFile, Map<String, String> listOfFiles, Channels channels,
													 ChannelFtpConfig ftpConfig, String invoiceStatus, int totalAttachments, boolean isJunk,
													 String getPrimaryDoc, String logTxId, List<String> metadataFiles, boolean isScanned, ChannelExecutionLog exlog) {
		log.info("----processMultipartAttachment---");
		String rejectionReason = "";
		InvoiceBuffer invoiceBuffer = null;
		DocumentHelper document = null;

		try {
			String invoiceDocId = "";
			Long requestId = 0L;
			log.info("processLocalFileAttachment :count of total attachments: {}", totalAttachments);
			if (totalAttachments == 0) {
				log.warn("******* No Attachment found *******");
				ChannelLog logger = new ChannelLog(channels.getChannelFtpConfig().getUsername(), logTxId, null, null, null,
						ChannelLog.RESULT_FAILED, ChannelLog.NO_ATTACHMENT, "No Attachment Found");
				channelLogRepository.save(logger);
			} else {
				boolean isPrimaryDoc = false;
				if (StringUtils.isNotBlank(getPrimaryDoc)) {
					isPrimaryDoc = true;
				}
				InputStream inputStream = null;

				for (Entry<String, String> file : listOfFiles.entrySet()) {
					List<DocumentHelper> attachments = new ArrayList<>();

					String path = file.getValue();

					SmbFile smbFile = new SmbFile(path);
					inputStream = new SmbFileInputStream(smbFile);

					long fileSizeBytes = smbFile.length();
					double fileSizeKB = fileSizeBytes / 1024.0;
					double fileSizeInMB = fileSizeBytes / (1024.0 * 1024.0);
					String fileName = smbFile.getName();
					String newFileName = fileNameWithoutExtension(fileName);
					String extension = getFileExtension(fileName);

					if (channels.getSupportedFileTypes().contains(extension.toUpperCase())) {
						if (isJunk && !isPrimaryDoc) {
							log.warn("******* Attachments only containing support document ******");
							rejectionReason = "File System doesn't contain any primary document";
							InvoiceBuffer invbuffer = new InvoiceBuffer(channels, InvoiceBuffer.STATUS_JUNK, 1, null,
									logTxId);
							invbuffer.setRejectionReason(rejectionReason);
							invbuffer.setLogicalSystem(channels.getLogicalSystem());
							invbuffer.setErpSync(false);
							invoiceBufferService.save(invbuffer);
							if(channels.getS1SyncPath() != null && !channels.getS1SyncPath().isEmpty()
									&& channels.getOutputType().equalsIgnoreCase(Channels.OUTPUT_SONE)) {
								invoiceBufferRepository.save(new com.smartdocs.s1.model.InvoiceBuffer(invbuffer));
							}
							InvoiceBufferLog bufferLog = new InvoiceBufferLog(invbuffer.getId(),
									"Invoice created while ReadEmail ", "NEW", InvoiceBufferLog.TAG_JUNK,
									rejectionReason);
							invoiceBufferLogRepository.save(bufferLog);
							ChannelLog logger = new ChannelLog(channels.getUsernameId(), logTxId, null, null, null,
									ChannelLog.RESULT_FAILED, ChannelLog.SUPPORTING_DOC,
									"Attachments only containing support document");
							channelLogRepository.save(logger);
						} else if (fileSizeInMB > channels.getMaxFileSize() && isPrimaryDoc) {
							handleFileSizeExceed(rejectionReason, channels, invoiceDocId, logTxId, fileName, path,
									null);

							fileMovingUtil.processFailedInputFiles(targetFile, ftpConfig, extension);
							fileMovingUtil.processTargetSupportingFileNotExist(targetFile, ftpConfig);
							if(!metadataFiles.isEmpty()) {
								fileMovingUtil.processFailedMetaFiles(targetFile, ftpConfig);
							}
						} else if (isPrimaryDoc) {
							String fileId = UUID.randomUUID().toString();
							String supportFileId = UUID.randomUUID().toString();
							DocumentHelper supportDocument = null;
							List<DocumentHelper> supportingDocuments = null;
							int pageCount = 0;
							byte[] bytes = IOUtils.toByteArray(inputStream);
							if ("pdf".equalsIgnoreCase(extension)) {
								pageCount = getPdfPageCount(fileName, new ByteArrayInputStream(bytes));
								log.info("PDF Page Count: " + pageCount);

								if (pageCount > channels.getPageSplitCount()) {
									invoiceStatus = InvoiceBuffer.STATUS_NEW;
								} else {
									invoiceStatus = InvoiceBuffer.STATUS_INIT;
								}
							}

							document = uploadFilesToSmartStoreService.uploadIPtoSS(channels.getLogicalSystem(), fileId,
									fileName, bytes);
							if(document != null) {
								supportingDocuments = processLocalSupportingDocuments(supportFileId,
										targetFile, ftpConfig, supportDocument, channels);
							}

							if (document != null) {
								document.setUploadedBy(channels.getUsernameId());
								document.setUploadedDate(ZonedDateTime.now());
								document.setDocumentType("Invoice");
								document.setDocumentTypeDesc("Tax Invoice");
								document.setPrimaryDoc(true);
								invoiceDocId = document.getDocumentid();
								attachments.add(document);
								exlog.setStatus("success");
								channelExLogRepository.save(exlog);
								ChannelLog logger = new ChannelLog(channels.getUsernameId(), logTxId,
										"Files are uploaded to smartstore", ChannelLog.RESULT_SUCCESS,
										ChannelLog.UPLOADING_FILE);
								channelLogRepository.save(logger);
							}
							else {
								exlog.setStatus("failed");
								channelExLogRepository.save(exlog);
								ChannelLog logger = new ChannelLog(channels.getUsernameId(), logTxId,
										"SmartStore Upload Failed", ChannelLog.RESULT_FAILED,
										ChannelLog.SMARTSTORE_UPLOAD_FAILED);
								channelLogRepository.save(logger);
								return new JsonResponse(JsonResponse.RESULT_FAILED, "Smartstore Upload Failed", JsonResponse.STATUS_400);
							}
							if (!supportingDocuments.isEmpty()) {
								attachments.addAll(supportingDocuments);
							}

							if(document != null) {
								inputStream.close();
								boolean movedSucccessfully = fileMovingUtil.processInputFiles(targetFile, ftpConfig, channels);
								if(movedSucccessfully){
									invoiceBuffer = createBuffer(channels, invoiceStatus, attachments, logTxId, invoiceDocId, rejectionReason, isScanned,
											newFileName, metadataFiles, targetFile, ftpConfig, extension, requestId, fileName);
									if(isScanned) {
										fileMovingUtil.processMetadataFiles(targetFile, ftpConfig);
										fileMovingUtil.processTargetSupportingFile(targetFile, ftpConfig);
									}
									invoiceBufferService.save(invoiceBuffer);
									InvoiceBufferLog bufferLog = new InvoiceBufferLog(invoiceBuffer.getId(),
											" Invoice created while ReadEmail ", InvoiceBuffer.STATUS_NEW,
											InvoiceBufferLog.TAG_MAIL, rejectionReason);
									invoiceBufferLogRepository.save(bufferLog);
									if(channels.getS1SyncPath() != null && !channels.getS1SyncPath().isEmpty()
											&& channels.getOutputType().equalsIgnoreCase(Channels.OUTPUT_SONE)) {
										invoiceBufferRepository.save(new com.smartdocs.s1.model.InvoiceBuffer(invoiceBuffer));
									}
									consumedInvoicePagesRepository.save(new ConsumedInvoicesPages(channels,pageCount));
								}
								else{
									log.info("Input File Not Moved to Processed Folder");
								}
							}
						}
					} else if (isPrimaryDoc) {
						handleNonSupportedFileTypes(rejectionReason, channels, invoiceDocId, logTxId, fileName, path,
								null);
						fileMovingUtil.processFailedInputFiles(targetFile, ftpConfig, extension);
						fileMovingUtil.processTargetSupportingFileNotExist(targetFile, ftpConfig);
						if(!metadataFiles.isEmpty()) {
							fileMovingUtil.processFailedMetaFiles(targetFile, ftpConfig);
						}
					}
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
			exceptionLogService.addLog("Process Local File Attachment", e, "ProcessLocalFileAttachment");
		}
		return new JsonResponse(invoiceBuffer, JsonResponse.RESULT_SUCCESS, "Buffer Created", JsonResponse.STATUS_200);
	}

	private InvoiceBuffer createBuffer(Channels channels, String invoiceStatus, List<DocumentHelper> attachments,
									   String logTxId, String invoiceDocId, String rejectionReason, boolean isScanned, String newFileName,
									   List<String> metadataFiles, String targetFile, ChannelFtpConfig ftpConfig, String extension, Long requestId,
									   String fileName) throws IOException, MessagingException {
		InvoiceBuffer invbuffer = new InvoiceBuffer(channels, invoiceStatus, 1, attachments, logTxId);
		invbuffer.setInvoiceDocId(invoiceDocId);
		invbuffer.setOriginalInvoiceDocId(invoiceDocId);
		invbuffer.setRejectionReason(rejectionReason);
		invbuffer.setLogicalSystem(channels.getLogicalSystem());
		invbuffer.setErpSync(false);
		invbuffer.setChannelEmail(channels.getUsernameId());
		invbuffer.setScanned(isScanned);
		invbuffer.setTagName(channels.getTagName());
		invbuffer.setFileName(newFileName);

		if(!metadataFiles.isEmpty()) {
			processLocalMetaFile(metadataFiles, targetFile, ftpConfig, channels, invbuffer);
		}
		else {
			invbuffer.setPrimaryFileName(newFileName);
			invbuffer.setPrimaryFileType(extension);
			dataDerivation(channels, invbuffer);
		}
		if(!attachments.isEmpty()) {
			generateDocId(requestId, isScanned, invbuffer, channels);
		}
		if(invbuffer.getPoNumber() != null && invbuffer.getPoNumber().equals("") && !isScanned) {
			int lastDotIndex = fileName.lastIndexOf('.');
			if (lastDotIndex != -1) {
				fileName = fileName.substring(0, lastDotIndex);
			}
			invbuffer.setPoNumber(fileName);
		}
		invbuffer = invoiceBufferService.save(invbuffer);
		if(channels.getS1SyncPath() != null && !channels.getS1SyncPath().isEmpty()
				&& channels.getOutputType().equalsIgnoreCase(Channels.OUTPUT_SONE)) {
			invoiceBufferRepository.save(new com.smartdocs.s1.model.InvoiceBuffer(invbuffer));
		}
		InvoiceBufferLog bufferLog = new InvoiceBufferLog(invbuffer.getId(),
				" Invoice created while ReadEmail ", InvoiceBuffer.STATUS_NEW,
				InvoiceBufferLog.TAG_MAIL, rejectionReason);
		invoiceBufferLogRepository.save(bufferLog);
		return invbuffer;
	}

	private String fileNameWithoutExtension(String fileName) {
		int dotIndex = fileName.lastIndexOf('.');
		if (dotIndex > 0) {
			fileName = fileName.substring(0, dotIndex);
		}
		return fileName;
	}

	private void dataDerivation(Channels channel, InvoiceBuffer invbuffer)
			throws MessagingException {
		if (channel.getFieldsConfig() != null) {
			for (ChannelFieldConfig field : channel.getFieldsConfig()) {
				String value = null;
				if (field.getType().equals(ChannelFieldConfig.TYPE_FIXED)) {
					value = field.getValue();
				} else if (field.getType().equals(ChannelFieldConfig.TYPE_REGEX)) {
					if (field.getScope() == null || field.getScope().equals(ChannelFieldConfig.SCOPE_PRIMARY_FILENAME)) {
						if (StringUtils.isNotBlank(invbuffer.getPrimaryFileName())) {
							value = GeneralUtil.regexMatchCaseInsencitive(field.getRegex(), invbuffer.getPrimaryFileName());

						}
					}
				}
				if (value != null) {
					try {
						PropertyDescriptor pd = new PropertyDescriptor(field.getField(), invbuffer.getClass());
						Method setter = pd.getWriteMethod();
						setter.invoke(invbuffer, value);

					} catch (Exception e) {
						log.info("Exception: {}", e.getMessage());
						e.printStackTrace();
					}
				}
			}
		} else {
			log.info(">>>");
		}
	}

	private void generateDocId(Long requestId, boolean isScanned, InvoiceBuffer invbuffer, Channels channels) {
		if(isScanned) {
			invbuffer.setRequestId(invbuffer.getRequestId());
		}
		else {

			invbuffer.setRequestId(sequenceDao.getNextSequenceId(channels.getDocRangeType()));
		}

	}

	private static String getFileExtension(String fileName) {
		int lastIndexOfDot = fileName.lastIndexOf('.');
		if (lastIndexOfDot == -1) {
			return "";
		}
		return fileName.substring(lastIndexOfDot + 1);
	}

	private List<DocumentHelper> processLocalSupportingDocuments(String supportFileId, String targetFile,
																 ChannelFtpConfig ftpConfig, DocumentHelper supportDocument, Channels channels)
			throws IOException, SftpException {
		try {
			Map<String, String> supportingList = getLocalSupportingList(targetFile, ftpConfig);
			InputStream inputStream = null;
			String rejectionReason = "";
			List<DocumentHelper> supportDocuments = new ArrayList<>();

			for (Entry<String, String> file : supportingList.entrySet()) {
				String path = file.getValue();

				SmbFile smbFile = new SmbFile(path);
				inputStream = new SmbFileInputStream(smbFile);

				long fileSizeBytes = smbFile.length();
				double fileSizeKB = fileSizeBytes / 1024.0;
				double fileSizeInMB = fileSizeBytes / (1024.0 * 1024.0);
				String fileName = smbFile.getName();
				String extension = getFileExtension(fileName);

				if (channels.getSupportedFileTypes().contains(extension.toUpperCase())) {
					if (fileSizeInMB > channels.getMaxFileSize()) {
						handleFileSizeExceed(rejectionReason, channels, null, supportFileId, fileName, path, null);
					} else {
						byte[] bytes = IOUtils.toByteArray(inputStream);

						supportDocument = uploadFilesToSmartStoreService
								.uploadSupportingDoctoSS(channels.getLogicalSystem(), supportFileId, fileName, bytes);
						if (supportDocument != null) {
							supportDocument.setUploadedBy(channels.getUsernameId());
							supportDocument.setUploadedDate(ZonedDateTime.now());
							supportDocument.setDocumentType("Supporting Doc");
							supportDocument.setDocumentTypeDesc("Supporting Document");
							supportDocument.setPrimaryDoc(true);
						}
						supportDocuments.add(supportDocument);
					}
				} else {
					handleNonSupportedFileTypes(rejectionReason, channels, null, supportFileId, fileName, path, null);
				}
				inputStream.close();
			}
			return supportDocuments;
		} catch (Exception e) {
			exceptionLogService.addLog("Process Supporting Attachment", e, "ProcessSupportingAttachment");
		}
		return null;
	}

	private Map<String, String> getLocalSupportingList(String targetFile, ChannelFtpConfig ftpConfig) {
		String supportingFolder = ftpConfig.getInvoiceSupportingDocFolder() + targetFile + "/";
		Map<String, String> supportingList = new HashMap<>();
		try {
			try (SmbFile smbFolder = new SmbFile(supportingFolder)) {
				if (smbFolder.isDirectory()) {
					SmbFile[] smbFiles = smbFolder.listFiles();
					for (SmbFile file : smbFiles) {
						if (file.isFile()) {
							String filename = file.getName();
							supportingList.put(filename, supportingFolder + filename);
						}
					}
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return supportingList;
	}

	private void processLocalMetaFile(List<String> metadataFiles, String targetFile, ChannelFtpConfig ftpConfig,
									  Channels channels, InvoiceBuffer invoice) throws IOException {
		Map<String, String> metaList = getLocalMetaList(targetFile, ftpConfig);

		InputStream inputStream = null;

		for (Entry<String, String> file : metaList.entrySet()) {
			String path = file.getValue();
			try {
				SmbFile smbFile = new SmbFile(path);
				System.out.println("SMB Linux file name: "+  smbFile.getName());

				inputStream = new SmbFileInputStream(smbFile);

				String xml = convertInputStreamToString(inputStream);

				Map<String, String> xmlField = OCRXmlUtil.getMetaData(xml);

				Optional<MetaDataConfig> metaOptional = metaDataConfigRepository
						.findByName(channels.getMetaDataMapping());

				if (metaOptional.isPresent()) {
					MetaDataConfig metaDataConfig = metaOptional.get();

					if (xmlField != null) {
						for (MetaDataMapping field : metaDataConfig.getItems()) {
							log.info("xmlField :: " + field.getDataField() + "/" + field.getXmlField());
							try {
								String value = xmlField.get(field.getXmlField());
								System.out.println("xmlField data is getting here outside if condion:: " + field.getDataField());

								if (StringUtils.isNotBlank(value)) {
									log.info("xmlField data is not gettin here inside if condition:: " + field.getDataField() + ":" + value);

									PropertyDescriptor pd = new PropertyDescriptor(field.getDataField(),
											invoice.getClass());
									Method setter = pd.getWriteMethod();

									switch (pd.getPropertyType().getName()) {
										case "java.lang.String":
											setter.invoke(invoice, value);
											break;
										case "java.lang.Double":
										case "double":
											if (field.getDataField().equals("totalInvoiceAmount")) {
												double amount = Double.parseDouble(value.replace(",", ""));
												if (amount > 0) {
													setter.invoke(invoice, amount);
												}
											} else {
												setter.invoke(invoice, Double.parseDouble(value.replace(",", "")));
											}
											break;
										case "java.lang.Float":
										case "float":
											setter.invoke(invoice, Float.parseFloat(value));
											break;
										case "java.lang.Long":
										case "long":
											setter.invoke(invoice, Long.parseLong(value));
											break;
										case "java.time.ZonedDateTime":
											try {
												ZonedDateTime zd = GeneralUtil.formatStringDatetoZoneDate(value,
														field.getDateFormat(), channels);
												setter.invoke(invoice, zd);
											} catch (Exception e) {
												e.printStackTrace();
											}
											break;
										default:
											break;
									}
								}
							} catch (Exception e) {
								System.out.println("Error in getMetaData: ");
								e.printStackTrace();
							}
						}
					}
				}
			} finally {
				if (inputStream != null) {
					inputStream.close();
				}
			}
		}
	}

	private Map<String, String> getLocalMetaList(String targetFile, ChannelFtpConfig ftpConfig) {
		String metaFile = ftpConfig.getInvoiceMetadataFolder() + targetFile + ".xml";
		Map<String, String> metaList = new HashMap<>();
		metaList.put(targetFile + ".xml", metaFile);
		return metaList;
	}

	private void handleFileSizeExceed(String rejectionReason, Channels channels, String failedFolder, String txId,
									  String fileName, String path, ChannelSftp channelSftp) throws IOException, SftpException {
		log.warn("******* File Size Exceeded ******");
		ChannelLog logger = new ChannelLog(channels.getUsernameId(), txId, null, null, null,
				ChannelLog.RESULT_FAILED, ChannelLog.SIZE_EXCEEDED, "File Size Exceeded");
		channelLogRepository.save(logger);
	}
	
	public int getPdfPageCount(String fileName, InputStream inputStream) throws IOException {
		File file = File.createTempFile(fileName, "pdf");
		try (FileOutputStream fos = new FileOutputStream(file)) {
			IOUtils.copy(inputStream, fos);
		}
		try (PDDocument document = PDDocument.load(file)) {
			return document.getNumberOfPages();
		} catch (IOException e) {
			e.printStackTrace();
			return -1;
		} finally {
			if (file.exists()) {
				file.delete();
			}
		}
	}

	private void handleNonSupportedFileTypes(String rejectionReason, Channels channels, String failedFolder,
											 String txId, String fileName, String path, ChannelSftp channelSftp) throws IOException, SftpException {
		log.info("********* Non-Supported Attachment found ********");
		ChannelLog logger = new ChannelLog(channels.getUsernameId(), txId, null,null,null,
				ChannelLog.RESULT_FAILED, ChannelLog.NON_SUPPORTED_FILE, "Non-Supported Attachment found");
		channelLogRepository.save(logger);
	}

	public String convertInputStreamToString(InputStream inputStream) throws IOException {
		StringBuilder stringBuilder = new StringBuilder();
		String line;
		BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
		while ((line = bufferedReader.readLine()) != null) {
			stringBuilder.append(line);
		}
		bufferedReader.close();
		return stringBuilder.toString();
	}
	
}

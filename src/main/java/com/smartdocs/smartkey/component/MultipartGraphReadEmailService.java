package com.smartdocs.smartkey.component;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import org.apache.commons.io.FilenameUtils;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.microsoft.graph.models.Attachment;
import com.smartdocs.dao.SequenceDao;
import com.smartdocs.document.service.GraphAPIUrlService;
import com.smartdocs.document.service.UploadFilesToSmartStoreService;
import com.smartdocs.log.model.ChannelLog;
import com.smartdocs.model.Channels;
import com.smartdocs.model.InvoiceBuffer;
import com.smartdocs.model.InvoiceBufferLog;
import com.smartdocs.model.helper.ChannelFieldConfig;
import com.smartdocs.model.helper.DocumentHelper;
import com.smartdocs.model.helper.InvoiceBufferDField;
import com.smartdocs.repository.ChannelLogRepository;
import com.smartdocs.repository.InvoiceBufferLogRepository;
import com.smartdocs.repository.InvoiceBufferRepository;
import com.smartdocs.rest.service.ExceptionLogService;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class MultipartGraphReadEmailService {
	
	@Value("${tempFilePath}")
	private String tempFilePath;
	
	@Autowired
	private GraphAPIUrlService graphAPIUrlService;
	
	@Autowired
	private InvoiceBufferRepository invoiceBufferRepository;

	@Autowired
	private UploadFilesToSmartStoreService uploadFilesToSmartStoreService;
		
	@Autowired
	private ChannelLogRepository channelLogRepository;
	
	@Autowired
	private SequenceDao sequenceDao;
	
	@Autowired
	private InvoiceBufferLogRepository invoiceBufferLogRepository;
	
	@Autowired
	private ExceptionLogService exceptionLogService;
	
	public void processMultipartAttachmentGraph(String txIda,String accessToken, com.microsoft.graph.models.Message message,
			List<Attachment> attachmnet, Channels channel, String invoiceStatus, String emailBody, String from,
			String primaryDoc, boolean isJunk, String subject, DocumentHelper email) throws Exception {
		log.info("----processMultipartAttachment via graph API---");
		String msgId = message.id;
		List<InvoiceBufferDField> derivedFields = new ArrayList<>();
		for(ChannelFieldConfig fieldConfig : channel.getFieldsConfig()) {
			InvoiceBufferDField derivedField = new InvoiceBufferDField(fieldConfig.getField(), fieldConfig.getValue());
			derivedFields.add(derivedField);
		}
		
		String rejectionReason = "";
		try {
			boolean isPrimaryDoc = false;
			if (StringUtils.isNotBlank(primaryDoc)) {
				isPrimaryDoc = true;
			}
			String invoiceDocId = null;
			Long requestId = 0L;
			String txId = UUID.randomUUID().toString();
			String primaryDocFileId = "";
			InputStream inputStream = null;
			boolean isValidEmail = isEmailValid(attachmnet, channel);
			if (isValidEmail) {
				for (Attachment attachment : attachmnet) {
					List<DocumentHelper> attachments = new ArrayList<>();

					String fileName = attachment.name;
					inputStream = graphAPIUrlService.getAttachmentValue(attachment.id, accessToken,msgId);
					long fileSizeInKB = attachment.size / 1024;
					long fileSizeInMB = fileSizeInKB / 1024;
					String fileId = "";
					String extension = FilenameUtils.getExtension(fileName);
					String actualExtension = extension.replaceAll("[^a-zA-Z]", "");
					if (channel.getSupportedFileTypes().contains(actualExtension)) {
						if (isJunk && !isPrimaryDoc) {
							log.warn("******* Attachments only containing support document ******");
							rejectionReason = "Email doesn't contain any primary document";
							InvoiceBuffer invbuffer = new InvoiceBuffer(from, subject, channel, InvoiceBuffer.STATUS_JUNK, 1, attachments,
									subject, txId, fileId, emailBody);
							invbuffer.setRejectionReason(rejectionReason);
							invbuffer.setCreator(from);
							invbuffer.setLogicalSystem(channel.getLogicalSystem());
							invbuffer.setErpSync(false);
							invoiceBufferRepository.save(invbuffer);
							graphAPIUrlService.updateMessageAsRead(accessToken, msgId);
							graphAPIUrlService.moveMessage(accessToken, msgId);
							InvoiceBufferLog bufferLog= new InvoiceBufferLog(invbuffer.getId(), "Invoice created while ReadEmail ", "NEW", InvoiceBufferLog.TAG_JUNK, rejectionReason);
							invoiceBufferLogRepository.save(bufferLog);
							ChannelLog logger = new ChannelLog(channel.getUsernameId(),txIda,  from, subject, null, ChannelLog.RESULT_FAILED,ChannelLog.SUPPORTING_DOC, "Non-Supported Attachment found");
							channelLogRepository.save(logger);
							break;
						} 
						else if ( fileSizeInMB > channel.getMaxFileSize() && isPrimaryDoc) {					
							log.warn("******* File Size Exceeded ******");
							rejectionReason = "Message size is greater than "+ channel.getMaxFileSize() + " MB which is not allowed";
							InvoiceBuffer invbuffer = new InvoiceBuffer(from, subject, channel, InvoiceBuffer.STATUS_JUNK, 1, attachments,
									subject, txId, fileId, emailBody);
							invbuffer.setRejectionReason(rejectionReason);
							invbuffer.setCreator(from);
							invbuffer.setLogicalSystem(channel.getLogicalSystem());
							invbuffer.setErpSync(false);
							invoiceBufferRepository.save(invbuffer);
							graphAPIUrlService.updateMessageAsRead(accessToken, msgId);
							graphAPIUrlService.moveMessage(accessToken, msgId);
							InvoiceBufferLog bufferLog= new InvoiceBufferLog(invbuffer.getId(), "Invoice created while ReadEmail ", "NEW", InvoiceBufferLog.TAG_JUNK, rejectionReason);
							invoiceBufferLogRepository.save(bufferLog);
							ChannelLog logger = new ChannelLog(channel.getUsernameId(),txIda, from, subject, null, ChannelLog.RESULT_FAILED,ChannelLog.SIZE_EXCEEDED, "File Size Exceeded");
							channelLogRepository.save(logger);
							break;
						}
						else if (isPrimaryDoc) {
							fileId = UUID.randomUUID().toString();
							DocumentHelper document = null;

							requestId = sequenceDao.getNextSequenceId(channel.getDocRangeType());
							
							byte[] bytes  = IOUtils.toByteArray(inputStream);
							if ("pdf".equalsIgnoreCase(actualExtension)) {
								int pageCount = getPdfPageCount(fileName,new ByteArrayInputStream(bytes));
								log.info("PDF Page Count: " + pageCount);

								if(pageCount > channel.getPageSplitCount()) {
									invoiceStatus = InvoiceBuffer.STATUS_NEW;
								}
								else {
									invoiceStatus = InvoiceBuffer.STATUS_INIT;
								}
							}

							document = uploadFilesToSmartStoreService.uploadIPtoSS(channel.getLogicalSystem(),fileId, fileName, bytes);
							ChannelLog logger = new ChannelLog(channel.getUsernameId(),txIda,  from, subject, "Files are uploaded to smartstore", ChannelLog.RESULT_SUCCESS, ChannelLog.UPLOADING_FILE,null);
							channelLogRepository.save(logger);						
												
							if (document != null) {
								document.setUploadedBy(from);
								document.setUploadedDate(ZonedDateTime.now());
								primaryDocFileId = fileId;
								document.setDocumentType("Invoice");
									
								invoiceDocId = document.getDocumentid();
								graphAPIUrlService.getAttachmentValue(attachment.id, accessToken, msgId);
									
								attachments.add(document);
							}
							
							if(email != null) {
								DocumentHelper emailDocument = new DocumentHelper();
								BeanUtils.copyProperties(email, emailDocument);							
								attachments.add(emailDocument);
							}
							
							InvoiceBuffer invbuffer = new InvoiceBuffer(from, subject, channel, invoiceStatus, 1, attachments,
									subject, txId, primaryDocFileId, emailBody);
							invbuffer.setCreator(from);
							invbuffer.setInvoiceDocId(invoiceDocId);
							invbuffer.setRejectionReason(rejectionReason);
							invbuffer.setDerivefields(derivedFields);
							invbuffer.setRequestId(requestId);
							invbuffer.setLogicalSystem(channel.getLogicalSystem());
							invbuffer.setErpSync(false);
							invoiceBufferRepository.save(invbuffer);
							InvoiceBufferLog bufferLog= new InvoiceBufferLog(invbuffer.getId(), " Invoice created while ReadEmail ",
								                   InvoiceBuffer.STATUS_NEW, InvoiceBufferLog.TAG_MAIL, rejectionReason);
							invoiceBufferLogRepository.save(bufferLog);
							
							
						}
					}
				
				}
				graphAPIUrlService.updateMessageAsRead(accessToken, msgId);
				graphAPIUrlService.moveMessage(accessToken, msgId);
			}
			
			else {
				log.warn("********* Non-Supported Attachment found ********");
				rejectionReason = "Attachment doc type not supported";
				InvoiceBuffer invbuffer = new InvoiceBuffer(from, subject, channel, InvoiceBuffer.STATUS_JUNK,1, null, subject, txId, null, emailBody);
				invbuffer.setCreator(from);
				invbuffer.setRejectionReason(rejectionReason);
				invbuffer.setLogicalSystem(channel.getLogicalSystem());
				invbuffer.setErpSync(false);
				invbuffer=invoiceBufferRepository.save(invbuffer);
				InvoiceBufferLog bufferLog= new InvoiceBufferLog(invbuffer.getId(), " Invoice created while ReadEmail ",InvoiceBuffer.STATUS_NEW, InvoiceBufferLog.TAG_JUNK, rejectionReason);
				invoiceBufferLogRepository.save(bufferLog);
				ChannelLog logger = new ChannelLog(channel.getUsernameId(),txIda, from, subject, null, ChannelLog.RESULT_FAILED,ChannelLog.NON_SUPPORTED_FILE, "Non-Supported Attachment found");
				channelLogRepository.save(logger);
			}
			
			if (Boolean.FALSE.equals(message.hasAttachments)) {
				log.warn("******* No Attachment found *******");
				rejectionReason = "No Attachment found";
				InvoiceBuffer invbuffer = new InvoiceBuffer(from, subject, channel, InvoiceBuffer.STATUS_JUNK,1, null, subject, txId, null, emailBody);
				invbuffer.setCreator(from);
				invbuffer.setRejectionReason(rejectionReason);
				invbuffer.setLogicalSystem(channel.getLogicalSystem());
				invbuffer.setErpSync(false);
				invbuffer=invoiceBufferRepository.save(invbuffer);
				InvoiceBufferLog bufferLog= new InvoiceBufferLog(invbuffer.getId(), " Invoice created while ReadEmail ",InvoiceBuffer.STATUS_NEW, InvoiceBufferLog.TAG_JUNK, rejectionReason);
				invoiceBufferLogRepository.save(bufferLog);
				ChannelLog logger = new ChannelLog(channel.getUsernameId(),txIda, from, subject, null, ChannelLog.RESULT_FAILED,ChannelLog.NON_SUPPORTED_FILE, "Non-Supported Attachment found");
				channelLogRepository.save(logger);
				graphAPIUrlService.updateMessageAsRead(accessToken, msgId);
				graphAPIUrlService.moveMessage(accessToken, msgId);
			}
		} catch (Exception ex) {
			log.error("Exception occured: {}", ex.getMessage());
			ChannelLog logger = new ChannelLog(channel.getUsernameId(),txIda,  from, subject, null, ChannelLog.RESULT_FAILED,ChannelLog.NO_MULTIPART_FOUND, "No Multipart found");
			channelLogRepository.save(logger);
			exceptionLogService.addLog("MultipartGraphReadEmailService", ex, "processMultipartAttachmentGraph");
		}
	}
	
	private int getPdfPageCount(String fileName, InputStream inputStream) throws IOException {
		File file = File.createTempFile(fileName, "pdf");
		try (FileOutputStream fos = new FileOutputStream(file)) {
            IOUtils.copy(inputStream, fos);
        }
		try (PDDocument document = PDDocument.load(file)) {
			return document.getNumberOfPages();
		} catch (IOException e) {
			e.printStackTrace();
			exceptionLogService.addLog("MultipartGraphReadEmailService", e, "getPdfPageCount");
			return -1;
		} finally {
			if (file.exists()) {
				file.delete();
			}
		}
	}

	private boolean isEmailValid(List<Attachment> attachments, Channels channel) {
		for (Attachment attachment : attachments) {
			String extension = FilenameUtils.getExtension(attachment.name);
			if (!channel.getSupportedFileTypes().contains(extension.toLowerCase())) {
				return false;
			}
		}
		return true;
	}
}

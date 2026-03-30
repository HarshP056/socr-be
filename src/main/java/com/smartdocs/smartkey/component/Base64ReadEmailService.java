package com.smartdocs.smartkey.component;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import javax.mail.Flags;
import javax.mail.Message;
import javax.mail.MessagingException;

import org.apache.commons.io.FilenameUtils;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.smartdocs.dao.SequenceDao;
import com.smartdocs.document.service.UploadFilesToSmartStoreService;
import com.smartdocs.dto.response.JsonResponse;
import com.smartdocs.log.model.ChannelExecutionLog;
import com.smartdocs.log.model.ChannelLog;
import com.smartdocs.model.Channels;
import com.smartdocs.model.ConsumedInvoicesPages;
import com.smartdocs.model.InvoiceBuffer;
import com.smartdocs.model.InvoiceBufferLog;
import com.smartdocs.model.helper.ChannelFieldConfig;
import com.smartdocs.model.helper.DocumentHelper;
import com.smartdocs.model.helper.InvoiceBufferDField;
import com.smartdocs.repository.ChannelExecutionLogRepository;
import com.smartdocs.repository.ChannelLogRepository;
import com.smartdocs.repository.ConsumedInvoicePagesRepository;
import com.smartdocs.repository.InvoiceBufferLogRepository;
import com.smartdocs.rest.service.ExceptionLogService;
import com.smartdocs.rest.service.InvoiceBufferService;
import com.smartdocs.s1.repository.S1InvoiceBufferRepository;
import com.smartdocs.service.SendEmailService;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class Base64ReadEmailService {
	
	@Autowired
	private InvoiceBufferLogRepository invoiceBufferLogRepository;
	
	@Autowired
	private InvoiceBufferService invoiceBufferService;
	
	@Autowired
	private ChannelLogRepository channelLogRepository;
	
	@Autowired
	private SendEmailService sendEmailService;
	
	@Autowired
	private UploadFilesToSmartStoreService uploadFilesToSmartStoreService;
	
	@Autowired
	private SequenceDao sequenceDao;
	
	@Autowired
	private ChannelExecutionLogRepository channelExLogRepository;
	
	@Autowired
	private S1InvoiceBufferRepository invoiceBufferRepository;
	
	@Autowired
	private ExceptionLogService exceptionLogService;
	
	@Autowired
	private ConsumedInvoicePagesRepository consumedInvoicePagesRepository;

	public JsonResponse processBase64EmailAttachment(Message msg, Channels channel, String invoiceStatus, String emailBody,
			String from, String subject, int totalMultipart, String txIda, DocumentHelper email, ChannelLog channelLog, ChannelExecutionLog exlog, String htmlBody) throws MessagingException, IOException {
		log.info("----processBase64EmailAttachment---");
		String[] messageId = msg.getHeader("Message-ID");
		String msgId = messageId != null && messageId.length > 0 ? messageId[0] : null;
		InvoiceBuffer invoiceBuffer = null;

		if (StringUtils.isNotBlank(msg.getFileName())) {
			byte[] bytes = null;
			String rejectionReason = "";
			String txId = UUID.randomUUID().toString();
			List<DocumentHelper> attachments = new ArrayList<>();
			String fileName = msg.getFileName();
			String fileId = "";
			String extension = FilenameUtils.getExtension(fileName);
			String actualExtension = extension.replaceAll("[^a-zA-Z]", "");

			if (channel.getSupportedFileTypes().contains(actualExtension.toLowerCase()) || 
					channel.getSupportedFileTypes().contains(actualExtension.toUpperCase())) {
				try(InputStream inputStream = msg.getInputStream();
					ByteArrayOutputStream os = new ByteArrayOutputStream(512)){
					msg.setFlag(Flags.Flag.SEEN, false);

					if ((inputStream.available() / 1024) / 1024 > channel.getMaxFileSize()) {
						log.info("******* File Size Exceeded ******");
						rejectionReason = "Message size is greater than "+ channel.getMaxFileSize() + " MB which is not allowed";
						InvoiceBuffer invbuffer = new InvoiceBuffer(from, msg.getSubject(),channel, InvoiceBuffer.STATUS_JUNK,
								1, attachments, msg.getSubject(), txId, null, emailBody);
						invbuffer.setRejectionReason(rejectionReason);
						invbuffer.setCreator(from);
						invbuffer.setLogicalSystem(channel.getLogicalSystem());
						invbuffer.setErpSync(false);
						invbuffer = invoiceBufferService.save(invbuffer);
						InvoiceBufferLog bufferLog= new InvoiceBufferLog(invbuffer.getId(), "Invoice created while ReadEmail ", "NEW", InvoiceBufferLog.TAG_JUNK, rejectionReason);
						invoiceBufferLogRepository.save(bufferLog);
						ChannelLog logger = new ChannelLog(channel.getUsernameId(),txIda,  from, subject, null, ChannelLog.RESULT_FAILED,ChannelLog.SIZE_EXCEEDED, "File Size Exceeded");
						channelLogRepository.save(logger);
						sendFileSizeExceededEmail(channel, from, subject, fileName, invbuffer.getId(), msgId);
					}
					else {

						int c = 0;
						while ((c = inputStream.read()) != -1) {
							os.write(c);
						}
						int pageCount = 0;
						bytes = os.toByteArray();
						if ("pdf".equalsIgnoreCase(actualExtension)) {
							pageCount = getPdfPageCount(fileName,new ByteArrayInputStream(bytes));
							log.info("PDF Page Count: " + pageCount);

							if(pageCount > channel.getPageSplitCount()) {
								invoiceStatus = InvoiceBuffer.STATUS_NEW;
							}
							else {
								invoiceStatus = InvoiceBuffer.STATUS_INIT;
							}
						}

						fileId = UUID.randomUUID().toString();
						DocumentHelper document = null;
						String invoiceDocId = null;

						document = uploadFilesToSmartStoreService.uploadMimeBodyPartToSmartStore(channel.getLogicalSystem(),fileId, fileName, inputStream, msg);
						ChannelLog logger = new ChannelLog(channel.getUsernameId(),txIda,  from, subject, "Files are uploaded to smartstore", ChannelLog.RESULT_SUCCESS,ChannelLog.UPLOADING_FILE, null);
						channelLogRepository.save(logger);

						if (document != null) {
							document.setUploadedBy(channel.getUsernameId());
							document.setUploadedDate(ZonedDateTime.now());
							invoiceDocId = document.getDocumentid();
							document.setDocumentType("Invoice");
							attachments.add(document);
							msg.setFlag(Flags.Flag.SEEN, true);
							channelLog.setStatus(ChannelLog.RESULT_SUCCESS);
							channelLog.setCompletionDate(ZonedDateTime.now());
							channelLogRepository.save(channelLog);
							exlog.setStatus("success");
							channelExLogRepository.save(exlog);
						}
						else {
							ChannelLog logger1 = new ChannelLog(channel.getUsernameId(), txIda, from, subject, null,
									ChannelLog.RESULT_FAILED, ChannelLog.SMARTSTORE_UPLOAD_FAILED, "SmartStore Upload Failed");
							channelLogRepository.save(logger1);
							exlog.setStatus("failed");
							channelExLogRepository.save(exlog);
							return new JsonResponse(invoiceBuffer, JsonResponse.RESULT_FAILED, "Smartstore Upload Failed", JsonResponse.STATUS_400);

						}
						if(email != null) {
							DocumentHelper emailDocument = new DocumentHelper();
							BeanUtils.copyProperties(email, emailDocument);
							attachments.add(emailDocument);
						}

						List<InvoiceBufferDField> derivedFields = new ArrayList<>();
						for(ChannelFieldConfig fieldConfig : channel.getFieldsConfig()) {
							InvoiceBufferDField derivedField = new InvoiceBufferDField(fieldConfig.getField(), fieldConfig.getValue());
							derivedFields.add(derivedField);
						}

						if(document != null) {
							invoiceBuffer = createBuffer(from, msg.getSubject(), channel,
									invoiceStatus, 1, attachments, msg.getSubject(), txId, fileId, emailBody, msg, invoiceDocId, rejectionReason, derivedFields, htmlBody);
							consumedInvoicePagesRepository.save(new ConsumedInvoicesPages(channel,pageCount));

							sendSucessEmailToInitiator(channel, from, subject, fileName, invoiceBuffer.getRequestId(), invoiceBuffer.getId(), msgId);
						}
					}
				}
			} else {
				log.info("********* Non-Supported Attachment found ********");
				rejectionReason = "Attachment doc type not supported";				
				InvoiceBuffer invbuffer = new InvoiceBuffer(from, msg.getSubject(), channel, InvoiceBuffer.STATUS_JUNK,1, null, msg.getSubject(), txId, null, emailBody);
				invbuffer.setCreator(from);
				invbuffer.setRejectionReason(rejectionReason);
				invbuffer.setLogicalSystem(channel.getLogicalSystem());
				invbuffer.setErpSync(false);
				invbuffer=invoiceBufferService.save(invbuffer);
				msg.setFlag(Flags.Flag.SEEN, true);
				InvoiceBufferLog bufferLog= new InvoiceBufferLog(invbuffer.getId(), " Invoice created while ReadEmail ",InvoiceBuffer.STATUS_NEW, InvoiceBufferLog.TAG_JUNK, rejectionReason);
				invoiceBufferLogRepository.save(bufferLog);
				ChannelLog logger = new ChannelLog(channel.getUsernameId(),txIda, from, subject, null, ChannelLog.RESULT_FAILED, ChannelLog.NON_SUPPORTED_FILE, "Non-Supported Attachment found");
				channelLogRepository.save(logger);
				sendNonSupportedFileEmail(channel, from, subject, fileName, invbuffer.getId(), msgId);
				}
			}
    	return new JsonResponse(invoiceBuffer, JsonResponse.RESULT_SUCCESS, "Buffer Created", JsonResponse.STATUS_200);
	}

	private InvoiceBuffer createBuffer(String from, String subject, Channels channel, String invoiceStatus, int i, List<DocumentHelper> attachments, String subject2, String txId, 
			String fileId, String emailBody, Message msg, String invoiceDocId, String rejectionReason, List<InvoiceBufferDField> derivedFields, String htmlBody) throws MessagingException {
		Long requestId = sequenceDao.getNextSequenceId(channel.getDocRangeType());
		InvoiceBuffer invbuffer = new InvoiceBuffer(from, msg.getSubject(), channel,
				invoiceStatus, 1, attachments, msg.getSubject(), txId, fileId, emailBody);
		invbuffer.setCreator(from);
		invbuffer.setInvoiceDocId(invoiceDocId);
		invbuffer.setRejectionReason(rejectionReason);
		invbuffer.setDerivefields(derivedFields);
		invbuffer.setRequestId(requestId);
		invbuffer.setLogicalSystem(channel.getLogicalSystem());
		invbuffer.setErpSync(false);	
		invbuffer.setEmlHtmlData(htmlBody);
		invbuffer=invoiceBufferService.save(invbuffer);
		InvoiceBufferLog bufferLog= new InvoiceBufferLog(invbuffer.getId(), " Invoice created while ReadEmail ",
        		    InvoiceBuffer.STATUS_NEW, InvoiceBufferLog.TAG_MAIL, rejectionReason);
		invoiceBufferLogRepository.save(bufferLog);
		if(channel.getS1SyncPath() != null && !channel.getS1SyncPath().isEmpty() 
				&& channel.getOutputType().equalsIgnoreCase(Channels.OUTPUT_SONE)) {
			invoiceBufferRepository.save(new com.smartdocs.s1.model.InvoiceBuffer(invbuffer));
		}
		return invbuffer;
	}

	private void sendFileSizeExceededEmail(Channels channel, String from, String subject, String fileName, String bufferId, String msgId) {
		if (channel.getChannelNotificationConfig() != null && channel.getChannelNotificationConfig().isEnabled() && 
				channel.getChannelNotificationConfig().isIsfileSizeExceeded()) {
			sendEmailService.sendFileSizeExceededEmail(channel,channel.getChannelNotificationConfig().getFileSizeExceededTemplate(), from, subject, fileName, channel.getMaxFileSize(), bufferId, msgId);
		}
	}
	
	public void sendSucessEmailToInitiator(Channels channel, String from, String subject, String fileName, Long requestId, String bufferId,
			String msgId) {
		if (channel.getChannelNotificationConfig() != null && channel.getChannelNotificationConfig().isEnabled() && 
				channel.getChannelNotificationConfig().isIssuccess()) {
			sendEmailService.sendSucessEmailToInitiator(channel,channel.getChannelNotificationConfig().getSuccessTemplate(),
					from, subject, fileName, requestId, bufferId, msgId);
		}
	}
	
	private void sendNonSupportedFileEmail(Channels channel, String from, String subject, String fileName, String bufferId, String msgId) {
		if (channel.getChannelNotificationConfig() != null && channel.getChannelNotificationConfig().isEnabled() && 
				channel.getChannelNotificationConfig().isNonSupportedAttachment()) {
			sendEmailService.sendNonSupportedFileEmail(channel,channel.getChannelNotificationConfig().getNonSupportedAttachmentTemplate(),
					from, subject, fileName, bufferId, msgId);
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
			exceptionLogService.addLog("Base64ReadEmailService", e, "getPdfPageCount");
			return -1;
		} finally {
			if (file.exists()) {
				file.delete();
			}
		}
	}

}

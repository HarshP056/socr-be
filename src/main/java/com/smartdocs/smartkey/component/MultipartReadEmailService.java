package com.smartdocs.smartkey.component;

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
import java.util.Vector;

import javax.mail.Flags;
import javax.mail.Message;
import javax.mail.MessagingException;
import javax.mail.Part;
import javax.mail.internet.MimeBodyPart;
import javax.mail.internet.MimeMultipart;
import javax.mail.internet.MimeUtility;

import com.smartdocs.s1.model.PurchaseOrder;
import com.smartdocs.s1.repository.S1PurchaseOrderRepository;
import org.apache.commons.io.FilenameUtils;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.core.exc.StreamReadException;
import com.fasterxml.jackson.databind.DatabindException;
import com.jcraft.jsch.ChannelSftp;
import com.jcraft.jsch.SftpATTRS;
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
import com.smartdocs.model.helper.DocIdConfigField;
import com.smartdocs.model.helper.DocumentHelper;
import com.smartdocs.model.helper.InvoiceBufferDField;
import com.smartdocs.model.helper.MetaDataMapping;
import com.smartdocs.repository.ChannelExecutionLogRepository;
import com.smartdocs.repository.ChannelLogRepository;
import com.smartdocs.repository.ConsumedInvoicePagesRepository;
import com.smartdocs.repository.InvoiceBufferLogRepository;
import com.smartdocs.repository.MetaDataConfigRepository;
import com.smartdocs.rest.service.ExceptionLogService;
import com.smartdocs.rest.service.InvoiceBufferService;
import com.smartdocs.s1.repository.S1InvoiceBufferRepository;
import com.smartdocs.service.SendEmailService;
import com.smartdocs.service.util.DocIdGenerationLogicUtil;
import com.smartdocs.service.util.GeneralUtil;
import com.smartdocs.service.util.OCRXmlUtil;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class MultipartReadEmailService {

	@Autowired
	private InvoiceBufferService invoiceBufferService;

	@Autowired
	private UploadFilesToSmartStoreService uploadFilesToSmartStoreService;

	@Autowired
	private InvoiceBufferLogRepository invoiceBufferLogRepository;

	@Autowired
	private ChannelLogRepository channelLogRepository;

	@Autowired
	private SequenceDao sequenceDao;

	@Autowired
	private SendEmailService sendEmailService;
	
	@Autowired
	private MetaDataConfigRepository metaDataConfigRepository;
	
	@Autowired
	private DocIdGenerationLogicUtil docIdGenerationLogicUtil;
	
	@Autowired
	private S1InvoiceBufferRepository invoiceBufferRepository;
	
	@Autowired
	private ExceptionLogService exceptionLogService;
	
	@Autowired
	private S1PurchaseOrderRepository purchaseOrderRepository;
	
	@Autowired
	private ChannelExecutionLogRepository channelExLogRepository;
	
	@Autowired
	private ConsumedInvoicePagesRepository consumedInvoicePagesRepository;
	
	public static final String FILE_PROCESSED = "Processed";
	public static final String FILE_FAILED = "Failed";
	public static final String FILE_SYSTEM = "File System";

	public void processMultipartAttachment(String txIda, Message msg, DocumentHelper email, Channels channel,
			String emailBody, String from, String to, int totalAttachments, int totalMultipart, String invoiceStatus,
			String subject, ChannelLog channelLog, ChannelExecutionLog exlog, String htmlBody) throws Exception {
		log.info("Process Multipart Attachment for txId:{} ", txIda);
		String[] messageId = msg.getHeader("Message-ID");
		String msgId = messageId != null && messageId.length > 0 ? messageId[0] : null;
		Integer emailAttachmentCount = 0;
		String rejectionReason = "";

		if (channel.isNoAttachment() && Channels.PROCESSOR_TYPE_ERP.equalsIgnoreCase(channel.getProcessorType())) {
			List<DocumentHelper> attachments = new ArrayList<>();
			if (email != null) {
				DocumentHelper emailDocument = new DocumentHelper();
				BeanUtils.copyProperties(email, emailDocument);
				attachments.add(emailDocument);
			}
			Long requestId = sequenceDao.getNextSequenceId(channel.getDocRangeType());
			InvoiceBuffer invbuffer = new InvoiceBuffer(from, msg.getSubject(), channel, InvoiceBuffer.STATUS_ERP, 1,
					attachments, msg.getSubject(), null, null, emailBody);
			invbuffer.setRejectionReason(rejectionReason);
			invbuffer.setCreator(from);
			invbuffer.setRequestId(requestId);
			invbuffer.setLogicalSystem(channel.getLogicalSystem());
			invbuffer.setErpSync(false);
			List<InvoiceBufferDField> derivedFields = new ArrayList<>();
			for (ChannelFieldConfig fieldConfig : channel.getFieldsConfig()) {
				String value = "";
				if (fieldConfig.getType().equals(ChannelFieldConfig.TYPE_FIXED)) {
					value = fieldConfig.getValue();
				} else if (fieldConfig.getType().equals(ChannelFieldConfig.TYPE_REGEX)) {
					if (fieldConfig.getScope() == null
							|| fieldConfig.getScope().equals(ChannelFieldConfig.SCOPE_SUBJECT)) {
						if (StringUtils.isNotBlank(subject)) {
							value = GeneralUtil.regexMatchCaseInsencitive(fieldConfig.getRegex(), subject);

						}
					} else if (fieldConfig.getScope().equals(ChannelFieldConfig.SCOPE_BODY)) {
						if (StringUtils.isNotBlank(emailBody)) {
							value = GeneralUtil.regexMatch(fieldConfig.getRegex(), emailBody);
						}
					} else if (fieldConfig.getScope().equals(ChannelFieldConfig.SCOPE_FROMEMAIL)
							&& (org.apache.commons.lang3.StringUtils.isNotBlank(from))) {
						value = GeneralUtil.regexMatch(fieldConfig.getRegex(), from);
					}

				}
				InvoiceBufferDField derivedField = new InvoiceBufferDField(fieldConfig.getField(), value);
				derivedFields.add(derivedField);
			}
			invbuffer.setDerivefields(derivedFields);

			invbuffer = invoiceBufferService.save(invbuffer);
			msg.setFlag(Flags.Flag.SEEN, true);
			sendNoAttachmentEmail(channel, from, subject, invbuffer.getId(), msgId);
		} else {

			MimeMultipart mimeMultipart = (MimeMultipart) msg.getContent();
			int numberOfParts = mimeMultipart.getCount();
			log.info("numberOfParts : {} ", numberOfParts);

			for (int partCount = 0; partCount < numberOfParts; partCount++) {
				MimeBodyPart part = (MimeBodyPart) mimeMultipart.getBodyPart(partCount);
				log.info("MimeMultipart Index {1} ::" + partCount);
				log.info("MimeBodyPart ContentType {1} ::" + part.getContentType() + "<<");
				log.info("MimeBodyPart FileName {1} ::" + part.getFileName() + "<<");
				log.info("MimeBodyPart Disposition {1} ::" + part.getDisposition() + "<<");
				log.info("MimeBodyPart Content {1} ::" + part.getContent());
				msg.setFlag(Flags.Flag.SEEN, false);
				
				if (part.getFileName() != null) {
					if (part.getDisposition() != null) {
						if (Part.ATTACHMENT.equalsIgnoreCase(part.getDisposition())
								|| (Part.INLINE.equalsIgnoreCase(part.getDisposition())
								&& part.getContentType() != null
								&& part.getContentType().toLowerCase().contains("application/pdf"))) {
							totalAttachments++;
						} else {
							log.info("Disposition value is empty");
						}
					} else {
						log.info("Disposition value is empty");
						totalAttachments++;
					}
					emailAttachmentCount = totalAttachments;
				} else if (part.getContentType().toLowerCase().contains("multipart/mixed")) {
					emailAttachmentCount = emailAttachmentCount + getSecondLevelMimeBodyPartTotalAttachment(part);
				} else {
					log.info("No Attachment found");
				}
			}
			log.info("processMultipartAttachment 96: count of total attachments : {} ", emailAttachmentCount);
			if (emailAttachmentCount.equals(0)) {
				log.warn("******* No Attachment found *******");
				rejectionReason = "No Attachment found";
				InvoiceBuffer invbuffer = new InvoiceBuffer(from, msg.getSubject(), channel, InvoiceBuffer.STATUS_JUNK,
						emailAttachmentCount, null, msg.getSubject(), null, null, emailBody);
				invbuffer.setRejectionReason(rejectionReason);
				invbuffer.setCreator(from);
				invbuffer.setLogicalSystem(channel.getLogicalSystem());
				invbuffer.setErpSync(false);
				invbuffer.setTagName(channel.getTagName());
				invbuffer = invoiceBufferService.save(invbuffer);
				if(channel.getS1SyncPath() != null && !channel.getS1SyncPath().isEmpty() 
						&& channel.getOutputType().equalsIgnoreCase(Channels.OUTPUT_SONE)) {
					invoiceBufferRepository.save(new com.smartdocs.s1.model.InvoiceBuffer(invbuffer));
				}
				InvoiceBufferLog bufferLog = new InvoiceBufferLog(invbuffer.getId(), "Invoice created while ReadEmail ",
						"NEW", InvoiceBufferLog.TAG_JUNK, rejectionReason);
				invoiceBufferLogRepository.save(bufferLog);
				msg.setFlag(Flags.Flag.SEEN, true);
				ChannelLog logger = new ChannelLog(channel.getUsernameId(), txIda, from, subject, null,
						ChannelLog.RESULT_FAILED, ChannelLog.NO_ATTACHMENT, "No Attachment Found");
				channelLogRepository.save(logger);
				sendNoAttachmentEmail(channel, from, subject, invbuffer.getId(), msgId);
			} else {

				if (msg.isMimeType("multipart/*")) {
					boolean isFirstPart = true;
					JsonResponse response = null;
					InvoiceBuffer invoiceBuffer = null;

					for (int partCount = 0; partCount < numberOfParts; partCount++) {
						String txId = UUID.randomUUID().toString();

						MimeBodyPart part = (MimeBodyPart) mimeMultipart.getBodyPart(partCount);
						if ((part.getFileName() != null)
								&& ((part.getDisposition() == null) || (part.getDisposition() != null
										&& ((Part.ATTACHMENT.equalsIgnoreCase(part.getDisposition()))
												|| (Part.INLINE.equalsIgnoreCase(part.getDisposition()) && part.getContentType() != null
												&& part.getContentType().toLowerCase().contains("application/pdf")))))) {
							totalMultipart++;
							response = processMultipart(msg, part, channel, rejectionReason, invoiceStatus, txId, emailBody, from,
									txIda, subject, msgId, email, isFirstPart, channel.isSingleAttachment() ? null : invoiceBuffer, channelLog, exlog, htmlBody);
							if (response.getStatus().equals(JsonResponse.RESULT_SUCCESS) && channel.isFirstAttachment()) {
								if (response.getResult() instanceof InvoiceBuffer) {
									invoiceBuffer = (InvoiceBuffer) response.getResult();
									isFirstPart = false;
								}
							}
						}

						else if (part.getContentType().toLowerCase().contains("multipart/mixed")) {
							List<MimeBodyPart> mimeMultiparts = getSecondLevelMimeBodyPart(part);
							if (mimeMultiparts != null && !mimeMultiparts.isEmpty()) {
								for (MimeBodyPart mimeMutlipart : mimeMultiparts) {
									totalMultipart++;
									response = processMultipart(msg, mimeMutlipart, channel, rejectionReason, invoiceStatus, txId,
											emailBody, from, txIda, subject, msgId, email, isFirstPart, channel.isSingleAttachment() ? null : invoiceBuffer, channelLog, exlog, htmlBody);
									if (response.getStatus().equals(JsonResponse.RESULT_SUCCESS) && channel.isFirstAttachment()) {
										if (response.getResult() instanceof InvoiceBuffer) {
											invoiceBuffer = (InvoiceBuffer) response.getResult();
											isFirstPart = false;
										}
									}
								}
							}
						}

					}
				} else {
					log.info("No Multipart found");
					ChannelLog logger = new ChannelLog(channel.getUsernameId(), txIda, from, subject,
							null, ChannelLog.RESULT_FAILED, ChannelLog.NO_MULTIPART_FOUND, "No Multipart found");
					channelLogRepository.save(logger);
				}

			}
		}

	}

	private JsonResponse processMultipart(Message msg, MimeBodyPart part, Channels channel, String rejectionReason,
			String invoiceStatus, String txId, String emailBody, String from, String txIda, String subject,
			String msgId, DocumentHelper email, boolean isFirstPart, InvoiceBuffer invoiceBuffer, ChannelLog channelLog, ChannelExecutionLog exlog, String htmlBody) throws MessagingException, IOException {
		List<DocumentHelper> attachments = new ArrayList<>();
		String flName = part.getFileName();
		String fileName = MimeUtility.decodeText(flName);
		msg.setFlag(Flags.Flag.SEEN, false);
		String extension = FilenameUtils.getExtension(fileName);
		String actualExtension = extension.replaceAll("[^a-zA-Z]", "");
		if (channel.getSupportedFileTypes().contains(actualExtension.toLowerCase()) || 
				channel.getSupportedFileTypes().contains(actualExtension.toUpperCase())) {
			try(InputStream inputStream = part.getInputStream()){
				if ((inputStream.available() / 1024) / 1024 > channel.getMaxFileSize()) {
					log.warn(txIda + "******* File Size Exceeded ******");
					rejectionReason = "Message size is greater than " + channel.getMaxFileSize()
							+ " MB which is not allowed";
					InvoiceBuffer invbuffer = new InvoiceBuffer(from, msg.getSubject(), channel, InvoiceBuffer.STATUS_JUNK,
							1, attachments, msg.getSubject(), txId, null, emailBody);
					invbuffer.setRejectionReason(rejectionReason);
					invbuffer.setCreator(from);
					invbuffer.setLogicalSystem(channel.getLogicalSystem());
					invbuffer.setErpSync(false);
					invbuffer.setTagName(channel.getTagName());
					invbuffer = invoiceBufferService.save(invbuffer);
					if(channel.getS1SyncPath() != null && !channel.getS1SyncPath().isEmpty()
							&& channel.getOutputType().equalsIgnoreCase(Channels.OUTPUT_SONE)) {
						invoiceBufferRepository.save(new com.smartdocs.s1.model.InvoiceBuffer(invbuffer));
					}
					InvoiceBufferLog bufferLog = new InvoiceBufferLog(invbuffer.getId(), "Invoice created while ReadEmail ",
							"NEW", InvoiceBufferLog.TAG_JUNK, rejectionReason);
					invoiceBufferLogRepository.save(bufferLog);
					ChannelLog logger = new ChannelLog(channel.getUsernameId(), txIda, from, subject, null,
							ChannelLog.RESULT_FAILED, ChannelLog.SIZE_EXCEEDED, "File Size Exceeded");
					channelLogRepository.save(logger);
					sendFileSizeExceededEmail(channel, from, subject, fileName, invbuffer.getId(), msgId);
				}
				else {
					String fileId = UUID.randomUUID().toString();

					DocumentHelper document = null;
					DocumentHelper supportDocument = null;

					String invoiceDocId = null;
					int pageCount = 0;
					byte[] bytes = IOUtils.toByteArray(inputStream);
					if ("pdf".equalsIgnoreCase(actualExtension) && isFirstPart) {
						pageCount = getPdfPageCount(fileName, new ByteArrayInputStream(bytes));
						log.info("PDF Page Count: " + pageCount);

						if (pageCount > channel.getPageSplitCount()) {
							invoiceStatus = InvoiceBuffer.STATUS_NEW;
						} else {
							invoiceStatus = InvoiceBuffer.STATUS_INIT;
						}
					}


					if (channel.isSingleAttachment() || (channel.isFirstAttachment() && isFirstPart)) {
						document = uploadFilesToSmartStoreService.uploadMimeBodyPartToSmartStore(channel.getLogicalSystem(), fileId, fileName, part, msg);
						if (document != null) {
							document.setUploadedBy(channel.getUsernameId());
							document.setUploadedDate(ZonedDateTime.now());
							document.setDocumentType("Invoice");
							invoiceDocId = document.getDocumentid();
							attachments.add(document);
							channelLog.setStatus(ChannelLog.RESULT_SUCCESS);
							channelLog.setCompletionDate(ZonedDateTime.now());
							channelLogRepository.save(channelLog);
							exlog.setStatus("success");
							channelExLogRepository.save(exlog);
							ChannelLog logger = new ChannelLog(channel.getUsernameId(), txIda, from, subject,
									"Files are uploaded to smartstore", ChannelLog.RESULT_SUCCESS, ChannelLog.UPLOADING_FILE, null);
							channelLogRepository.save(logger);
						}
						else {
							ChannelLog logger = new ChannelLog(channel.getUsernameId(), txIda, from, subject, null,
									ChannelLog.RESULT_FAILED, ChannelLog.SMARTSTORE_UPLOAD_FAILED, "SmartStore Upload Failed");
							channelLogRepository.save(logger);
							exlog.setStatus("failed");
							channelExLogRepository.save(exlog);
							return new JsonResponse(invoiceBuffer, JsonResponse.RESULT_FAILED, "Smartstore Upload Failed", JsonResponse.STATUS_400);
						}
					} else if (channel.isFirstAttachment() && !isFirstPart) {
						supportDocument = uploadFilesToSmartStoreService.uploadSupportingMimeBodyPartToSmartStore(channel.getLogicalSystem(), fileId, fileName, part, msg);
						if (supportDocument != null) {
							supportDocument.setUploadedBy(channel.getUsernameId());
							supportDocument.setUploadedDate(ZonedDateTime.now());
							supportDocument.setDocumentType("Supporting");
							attachments.add(supportDocument);
						}

					}

					if (email != null && isFirstPart) {
						DocumentHelper emailDocument = new DocumentHelper();
						BeanUtils.copyProperties(email, emailDocument);
						attachments.add(emailDocument);
					}
					if (document != null && isFirstPart || channel.isSingleAttachment()) {
						List<InvoiceBufferDField> derivedFields = new ArrayList<>();

						invoiceBuffer = createBuffer(from, msg, channel, invoiceStatus, attachments, txId,
								fileId, emailBody, invoiceDocId, rejectionReason, derivedFields, htmlBody);
						msg.setFlag(Flags.Flag.SEEN, true);
						consumedInvoicePagesRepository.save(new ConsumedInvoicesPages(channel,pageCount));

						sendSucessEmailToInitiator(channel, from, subject, fileName, invoiceBuffer.getRequestId(),
								invoiceBuffer.getId(), msgId);
					}
					else if (channel.isFirstAttachment() && !isFirstPart &&  (invoiceBuffer != null)) {
						invoiceBuffer.getAttachments().addAll(attachments);
						invoiceBufferService.save(invoiceBuffer);
						msg.setFlag(Flags.Flag.SEEN, true);

					}

				}
			}
		} else {
			log.warn("********* Non-Supported Attachment found ********");
			rejectionReason = "Attachment doc type not supported";
			InvoiceBuffer invbuffer = new InvoiceBuffer(from, msg.getSubject(), channel, InvoiceBuffer.STATUS_JUNK, 1,
					null, msg.getSubject(), txId, null, emailBody);
			invbuffer.setCreator(from);
			invbuffer.setRejectionReason(rejectionReason);
			invbuffer.setLogicalSystem(channel.getLogicalSystem());
			invbuffer.setErpSync(false);
			invbuffer.setTagName(channel.getTagName());
			invbuffer = invoiceBufferService.save(invbuffer);
			msg.setFlag(Flags.Flag.SEEN, true);
			if(channel.getS1SyncPath() != null && !channel.getS1SyncPath().isEmpty() 
					&& channel.getOutputType().equalsIgnoreCase(Channels.OUTPUT_SONE)) {
				invoiceBufferRepository.save(new com.smartdocs.s1.model.InvoiceBuffer(invbuffer));
			}
			InvoiceBufferLog bufferLog = new InvoiceBufferLog(invbuffer.getId(), " Invoice created while ReadEmail ",
					InvoiceBuffer.STATUS_NEW, InvoiceBufferLog.TAG_JUNK, rejectionReason);
			invoiceBufferLogRepository.save(bufferLog);
			ChannelLog logger = new ChannelLog(channel.getUsernameId(), txIda, from, subject,
					null, ChannelLog.RESULT_FAILED, ChannelLog.NON_SUPPORTED_FILE, "Non-Supported Attachment found");
			channelLogRepository.save(logger);
			sendNonSupportedFileEmail(channel, from, subject, fileName, invbuffer.getId(), msgId);
		}
    	return new JsonResponse(invoiceBuffer, JsonResponse.RESULT_SUCCESS, "Buffer Created", JsonResponse.STATUS_200);

	}

	private InvoiceBuffer createBuffer(String from, Message msg, Channels channel, String invoiceStatus,
			List<DocumentHelper> attachments, String txId, String fileId, String emailBody, String invoiceDocId,
			String rejectionReason, List<InvoiceBufferDField> derivedFields, String htmlBody) throws MessagingException {
		Long requestId = null;
		InvoiceBuffer invbuffer = new InvoiceBuffer(from, msg.getSubject(), channel, invoiceStatus, 1, attachments,
				msg.getSubject(), txId, fileId, emailBody);
		invbuffer.setCreator(from);
		invbuffer.setInvoiceDocId(invoiceDocId);
		invbuffer.setOriginalInvoiceDocId(invoiceDocId);
		invbuffer.setRejectionReason(rejectionReason);
		invbuffer.setDerivefields(derivedFields);
		invbuffer.setLogicalSystem(channel.getLogicalSystem());
		invbuffer.setErpSync(false);
		invbuffer.setTagName(channel.getTagName());
		invbuffer.setEmlHtmlData(htmlBody);
		dataDerivation(channel, emailBody, msg, from, invbuffer);
		
		if(!attachments.isEmpty()) {
			if(channel.getDocRangeType()!= null && !channel.getDocRangeType().equals("")) {
				requestId = sequenceDao.getNextSequenceId(channel.getDocRangeType());
			}
			else {
				fetchDataFromDocIdConfig(invbuffer, channel, msg.getSubject(), emailBody, from);	
				requestId = docIdGenerationLogicUtil.getDocId(channel, msg.getSubject(), invbuffer.getReceivedDate());
			}
		}
		
	//	poOrgDerivation(invbuffer);
		
		invbuffer.setRequestId(requestId);
		invbuffer = invoiceBufferService.save(invbuffer);

		InvoiceBufferLog bufferLog = new InvoiceBufferLog(invbuffer.getId(),
				" Invoice created while ReadEmail ", InvoiceBuffer.STATUS_NEW, InvoiceBufferLog.TAG_MAIL,
				rejectionReason);
		invoiceBufferLogRepository.save(bufferLog);
		if(channel.getS1SyncPath() != null && !channel.getS1SyncPath().isEmpty() 
				&& channel.getOutputType().equalsIgnoreCase(Channels.OUTPUT_SONE)) {
			invoiceBufferRepository.save(new com.smartdocs.s1.model.InvoiceBuffer(invbuffer));
		}
		return invbuffer;
	}

	private void poOrgDerivation(InvoiceBuffer invbuffer) {
		if(invbuffer.getPoNumber() != null && !invbuffer.getPoNumber().equals("")) {
			Optional<PurchaseOrder> po = purchaseOrderRepository.findByPurchaseOrderNumber(invbuffer.getPoNumber());
			if(po.isPresent()){
				String purchasingOrg = po.get().getPurchasingOrg();
				if(purchasingOrg != null && !purchasingOrg.equals("")) {
					invbuffer.setPurchasingOrg(purchasingOrg);
				}
			}
		}	
	}

	public void dataDerivation(Channels channel, String emailBody, Message msg, String from, InvoiceBuffer invbuffer) throws MessagingException {
		if (channel.getFieldsConfig() != null) {
			for (ChannelFieldConfig field : channel.getFieldsConfig()) {
				String value = null;
				if (field.getType().equals(ChannelFieldConfig.TYPE_FIXED)) {
					value = field.getValue();
				} else if (field.getType().equals(ChannelFieldConfig.TYPE_REGEX)) {
					if (field.getScope() == null
							|| field.getScope().equals(ChannelFieldConfig.SCOPE_SUBJECT)) {
						if (StringUtils.isNotBlank(msg.getSubject())) {
							value = GeneralUtil.regexMatchCaseInsencitive(field.getRegex(), msg.getSubject());

						}
					} else if (field.getScope().equals(ChannelFieldConfig.SCOPE_BODY)) {
						if (StringUtils.isNotBlank(emailBody)) {
							value = GeneralUtil.regexMatch(field.getRegex(), emailBody);
						}
					} else if (field.getScope().equals(ChannelFieldConfig.SCOPE_FROMEMAIL)
							&& (StringUtils.isNotBlank(from))) {
						value = GeneralUtil.regexMatch(field.getRegex(), from);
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

	private void fetchDataFromDocIdConfig(InvoiceBuffer invbuffer, Channels channel, String subject, String emailBody, String from) {
		try {
			if (channel.getDocIdFieldConfig() != null) {
				for (DocIdConfigField field : channel.getDocIdFieldConfig()) {
					String value = null;
					if (field.getType().equals(DocIdConfigField.TYPE_FIXED)) {
						value = field.getValue();
					} else if (field.getType().equals(DocIdConfigField.TYPE_REGEX)) {
						if (field.getScope() == null
								|| field.getScope().equals(DocIdConfigField.SCOPE_SUBJECT)) {
							if (StringUtils.isNotBlank(subject)) {
								value = GeneralUtil.regexMatchCaseInsencitive(field.getRegex(), subject);

							}
						} else if (field.getScope().equals(DocIdConfigField.SCOPE_BODY)) {
							if (StringUtils.isNotBlank(emailBody)) {
								value = GeneralUtil.regexMatch(field.getRegex(), emailBody);
							}
						} else if (field.getScope().equals(DocIdConfigField.SCOPE_FROMEMAIL)
								&& (StringUtils.isNotBlank(from))) {
							value = GeneralUtil.regexMatch(field.getRegex(), from);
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

		} catch (Exception e) {
			e.printStackTrace();
		}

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

	public void sendSucessEmailToInitiator(Channels channel, String from, String subject, String fileName,
			Long requestId, String bufferId, String msgId) {
		if (channel.getChannelNotificationConfig() != null && channel.getChannelNotificationConfig().isEnabled()
				&& channel.getChannelNotificationConfig().isIssuccess()) {
			sendEmailService.sendSucessEmailToInitiator(channel,
					channel.getChannelNotificationConfig().getSuccessTemplate(), from, subject, fileName, requestId,
					bufferId, msgId);
		}
	}

	private void sendNoAttachmentEmail(Channels channel, String from, String subject, String bufferId, String msgId) {
		if (channel.getChannelNotificationConfig() != null && channel.getChannelNotificationConfig().isEnabled()
				&& channel.getChannelNotificationConfig().isNoAttachment()) {
			sendEmailService.sendNoAttachmentEmail(channel,
					channel.getChannelNotificationConfig().getNoAttachmentTemplate(), from, subject, bufferId, msgId);
		}
	}

	private void sendNonSupportedFileEmail(Channels channel, String from, String subject, String fileName,
			String bufferId, String msgId) {
		if (channel.getChannelNotificationConfig() != null && channel.getChannelNotificationConfig().isEnabled()
				&& channel.getChannelNotificationConfig().isNonSupportedAttachment()) {
			sendEmailService.sendNonSupportedFileEmail(channel,
					channel.getChannelNotificationConfig().getNonSupportedAttachmentTemplate(), from, subject, fileName,
					bufferId, msgId);
		}
	}

	private void sendFileSizeExceededEmail(Channels channel, String from, String subject, String fileName,
			String bufferId, String msgId) {
		if (channel.getChannelNotificationConfig() != null && channel.getChannelNotificationConfig().isEnabled()
				&& channel.getChannelNotificationConfig().isIsfileSizeExceeded()) {
			sendEmailService.sendFileSizeExceededEmail(channel,
					channel.getChannelNotificationConfig().getFileSizeExceededTemplate(), from, subject, fileName,
					channel.getMaxFileSize(), bufferId, msgId);
		}
	}

	private List<MimeBodyPart> getSecondLevelMimeBodyPart(MimeBodyPart part) {
		log.info("getSecondLevelMimeBodyPart");
		try {
			MimeMultipart mimeMultipart1 = (MimeMultipart) part.getContent();
			List<MimeBodyPart> parts = new ArrayList<>();
			int numberOfParts1 = mimeMultipart1.getCount();
			log.info("numberOfParts1 :>" + numberOfParts1);

			for (int partCount1 = 0; partCount1 < numberOfParts1; partCount1++) {
				MimeBodyPart part2 = (MimeBodyPart) mimeMultipart1.getBodyPart(partCount1);
				log.info("MimeMultipart Index :>" + partCount1);
				log.info("MimeBodyPart ContentType :>" + part2.getContentType());
				log.info("MimeBodyPart FleName :>" + part2.getFileName());
				log.info("MimeBodyPart Disposition :>" + part2.getDisposition());
				log.info("MimeBodyPart Content :" + part2.getContent());
				if (part2.getFileName() != null) {
					log.info("MimeBodyPart FileName :" + part2.getFileName());
					if (part2.getDisposition() != null) {
						log.info("MimeBodyPart Disposition :" + part2.getDisposition());
						if (Part.ATTACHMENT.equalsIgnoreCase(part2.getDisposition())
							|| (Part.INLINE.equalsIgnoreCase(part.getDisposition())
								&& part.getContentType() != null
								&& part.getContentType().toLowerCase().contains("application/pdf"))) {
							log.info("Part.ATTACHMENT.equalsIgnoreCase(part.getDisposition())");
							parts.add(part2);
						} else {
							log.info("Disposition value is empty at inner level");
						}
					} else {
						log.info("Disposition value is empty at inner level");
					}
				} else {
					log.info("No Attachment found at inner level");
				}
			}
			return parts;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}

	private int getSecondLevelMimeBodyPartTotalAttachment(MimeBodyPart part) {
		log.info("getSecondLevelMimeBodyPartTotalAttachment..");
		try {
			int totalAttachments = 0;
			MimeMultipart mimeMultipart1 = (MimeMultipart) part.getContent();
			List<MimeBodyPart> parts = new ArrayList<>();
			int numberOfParts1 = mimeMultipart1.getCount();
			log.info("numberOfParts1 :>" + numberOfParts1);

			for (int partCount1 = 0; partCount1 < numberOfParts1; partCount1++) {
				MimeBodyPart part2 = (MimeBodyPart) mimeMultipart1.getBodyPart(partCount1);
				log.info("MimeMultipart Index {2} :>" + partCount1);
				log.info("MimeBodyPart ContentType {2} :>" + part2.getContentType());
				log.info("MimeBodyPart FleName {2} :>" + part2.getFileName());
				log.info("MimeBodyPart Disposition {2} :>" + part2.getDisposition());
				log.info("MimeBodyPart Content {2} :" + part2.getContent());
				if (part2.getFileName() != null) {
					log.info("MimeBodyPart FileName :" + part2.getFileName());
					if (part2.getDisposition() != null) {
						log.info("MimeBodyPart Disposition :" + part2.getDisposition());
						if (Part.ATTACHMENT.equalsIgnoreCase(part2.getDisposition())
								|| (Part.INLINE.equalsIgnoreCase(part.getDisposition())
								&& part.getContentType() != null
								&& part.getContentType().toLowerCase().contains("application/pdf"))) {
							log.info("Part.ATTACHMENT.equalsIgnoreCase(part.getDisposition())");
							totalAttachments++;
							parts.add(part2);
						} else {
							log.info("Disposition value is empty at inner level");
						}
					} else {
						log.info("Disposition value is empty at inner level");
						totalAttachments++;
					}
				} else {
					log.info("No Attachment found at inner level");
				}
			}
			;
			log.info("count of total attachments : {}; ", totalAttachments);
			return totalAttachments;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return 0;
	}

	private void handleNonSupportedFileTypes(String rejectionReason, Channels channels, String failedFolder,
			String txId, String fileName, String path, ChannelSftp channelSftp) throws IOException, SftpException {
		log.info("********* Non-Supported Attachment found ********");
		rejectionReason = "Attachment doc type not supported";
		InvoiceBuffer invbuffer = new InvoiceBuffer(channels, InvoiceBuffer.STATUS_JUNK, 1, null, txId);
		invbuffer.setCreator(channels.getUsernameId());
		invbuffer.setRejectionReason(rejectionReason);
		invbuffer.setErpSync(false);
		invoiceBufferService.save(invbuffer);
		if(channels.getS1SyncPath() != null && !channels.getS1SyncPath().isEmpty() 
				&& channels.getOutputType().equalsIgnoreCase(Channels.OUTPUT_SONE)) {
			invoiceBufferRepository.save(new com.smartdocs.s1.model.InvoiceBuffer(invbuffer));
		}
		InvoiceBufferLog bufferLog = new InvoiceBufferLog(invbuffer.getId(), " Invoice created while ReadEmail ",
				InvoiceBuffer.STATUS_NEW, InvoiceBufferLog.TAG_JUNK, rejectionReason);
		invoiceBufferLogRepository.save(bufferLog);
		ChannelLog logger = new ChannelLog(channels.getUsernameId(), txId, null,null,null,
				ChannelLog.RESULT_FAILED, ChannelLog.NON_SUPPORTED_FILE, "Non-Supported Attachment found");
		channelLogRepository.save(logger);
	}

	private void handleFileSizeExceed(String rejectionReason, Channels channels, String failedFolder, String txId,
			String fileName, String path, ChannelSftp channelSftp) throws IOException, SftpException {
		log.warn("******* File Size Exceeded ******");
		rejectionReason = "Message size is greater than " + channels.getMaxFileSize() + " MB which is not allowed";
		InvoiceBuffer invbuffer = new InvoiceBuffer(channels, InvoiceBuffer.STATUS_JUNK, 1, null, txId);
		invbuffer.setRejectionReason(rejectionReason);
		invbuffer.setCreator(channels.getUsernameId());
		invbuffer.setErpSync(false);
		invoiceBufferService.save(invbuffer);
		if(channels.getS1SyncPath() != null && !channels.getS1SyncPath().isEmpty() 
				&& channels.getOutputType().equalsIgnoreCase(Channels.OUTPUT_SONE)) {
			invoiceBufferRepository.save(new com.smartdocs.s1.model.InvoiceBuffer(invbuffer));
		}
		InvoiceBufferLog bufferLog = new InvoiceBufferLog(invbuffer.getId(), "Invoice created while ReadEmail ", "NEW",
				InvoiceBufferLog.TAG_JUNK, rejectionReason);
		invoiceBufferLogRepository.save(bufferLog);
		ChannelLog logger = new ChannelLog(channels.getUsernameId(), txId, null, null, null,
				ChannelLog.RESULT_FAILED, ChannelLog.SIZE_EXCEEDED, "File Size Exceeded");
		channelLogRepository.save(logger);

	}

	public JsonResponse processSftpAttachment(String targetFile, Map<String, String> listOfFiles, Channels channels,
			ChannelFtpConfig ftpConfig, String invoiceStatus, int totalAttachments,
			ChannelSftp channelSftp, boolean isJunk, String primaryDoc,
			String logTxId, List<String> metadataFiles, boolean isScanned, ChannelExecutionLog exlog) {
		log.info("----processMultipartAttachment---");
		String rejectionReason = "";
		InvoiceBuffer invoiceBuffer = null;
		DocumentHelper document = null;
		
		try {
			String invoiceDocId = "";
			Long requestId = 0L;
			log.info("processMultipartAttachment :count of total attachments: {}", totalAttachments);
			if (totalAttachments == 0) {
				log.warn("******* No Attachment found *******");
				ChannelLog logger = new ChannelLog(channels.getChannelFtpConfig().getUsername(), logTxId,
						null, null, null, ChannelLog.RESULT_FAILED, ChannelLog.NO_ATTACHMENT, "No Attachment Found");
				channelLogRepository.save(logger);
			} else {
				boolean isPrimaryDoc = false;
				if (StringUtils.isNotBlank(primaryDoc)) {
					isPrimaryDoc = true;
				}
				InputStream inputStream = null;
				for (Entry<String, String> file : listOfFiles.entrySet()) {
					List<DocumentHelper> attachments = new ArrayList<>();

					String fileName = file.getKey();
					String path = file.getValue();
					String correctedPath = path.replace("\\", "/");
					inputStream = channelSftp.get(correctedPath);

					SftpATTRS sftpATTRS = channelSftp.lstat(correctedPath);
					long fileSize = sftpATTRS.getSize();

					long fileSizeInKB = fileSize / 1024;
					long fileSizeInMB = fileSizeInKB / 1024;
					String extension = FilenameUtils.getExtension(fileName);
	                String newFileName = fileNameWithoutExtension(fileName);

					if (channels.getSupportedFileTypes().contains(extension.toUpperCase())) {
						if (isJunk && !isPrimaryDoc) {
							log.warn("******* Attachments only containing support document ******");
							rejectionReason = "Email doesn't contain any primary document";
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
							ChannelLog logger = new ChannelLog(channels.getUsernameId(), logTxId,
									null,null,null, ChannelLog.RESULT_FAILED,
									ChannelLog.SUPPORTING_DOC, "Attachments only containing support document");
							channelLogRepository.save(logger);
						} else if (fileSizeInMB > channels.getMaxFileSize() && isPrimaryDoc) {
							handleFileSizeExceed(rejectionReason, channels, invoiceDocId, logTxId, fileName, correctedPath,
									channelSftp);
							channelSftp.rename(ftpConfig.getInvoiceInputFolder() + targetFile + ".pdf",ftpConfig.getInvoiceInputFolder() + FILE_FAILED + File.separator + targetFile + ".pdf");
							channelSftp.rename(ftpConfig.getInvoiceSupportingDocFolder() + targetFile,ftpConfig.getInvoiceSupportingDocFolder() + FILE_FAILED + File.separator + targetFile);
							if(!metadataFiles.isEmpty()) {
								channelSftp.rename(ftpConfig.getInvoiceMetadataFolder() + targetFile + ".xml",ftpConfig.getInvoiceMetadataFolder() + FILE_FAILED + File.separator + targetFile + ".xml");
							}
						} else if (isPrimaryDoc) {
							String fileId = UUID.randomUUID().toString();
							String supportFileId = UUID.randomUUID().toString();
							DocumentHelper supportDocument = null;
							List<DocumentHelper> supportingDocuments = null;
							byte[] bytes = IOUtils.toByteArray(inputStream);
							int pageCount = 0;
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
								supportingDocuments = processSupportingDocuments(supportFileId,
									targetFile, channelSftp, ftpConfig, supportDocument, channels);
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
								invoiceBuffer = createBuffer(channels, invoiceStatus, attachments, logTxId, invoiceDocId, rejectionReason, isScanned, newFileName, metadataFiles, targetFile,
										channelSftp, ftpConfig, extension, requestId);
								consumedInvoicePagesRepository.save(new ConsumedInvoicesPages(channels,pageCount));
							}					
						}
					} else if (isPrimaryDoc) {
						handleNonSupportedFileTypes(rejectionReason, channels, invoiceDocId, logTxId, fileName, correctedPath,
								channelSftp);
					}
					inputStream = channelSftp.get(correctedPath);
					if(document != null) {
						processInputFiles(channelSftp, targetFile, ftpConfig, channels);
						log.info("Moved file {} to {}", targetFile, ftpConfig.getInvoiceInputFolder() + FILE_PROCESSED);
						if(isScanned) {
							processMetadataFiles(channelSftp, targetFile, ftpConfig);
						}
						processTargetSupportingFile(channelSftp, targetFile, ftpConfig);

					}
				}
			}
			
		} catch (Exception e) {
			e.printStackTrace();
			exceptionLogService.addLog("MultipartReadEmailService", e, "processSftpAttachment");
		}
    	return new JsonResponse(invoiceBuffer, JsonResponse.RESULT_SUCCESS, "Buffer Created", JsonResponse.STATUS_200);
    	
	}
	
	private InvoiceBuffer createBuffer(Channels channels, String invoiceStatus, List<DocumentHelper> attachments,
			String logTxId, String invoiceDocId, String rejectionReason, boolean isScanned, String newFileName,
			List<String> metadataFiles, String targetFile, ChannelSftp channelSftp, ChannelFtpConfig ftpConfig,
			String extension, Long requestId) throws MessagingException, StreamReadException, DatabindException, SftpException, IOException {
		InvoiceBuffer invbuffer = new InvoiceBuffer(channels, invoiceStatus, 1, attachments, logTxId);
		invbuffer.setCreator(channels.getUsernameId());
		invbuffer.setChannelEmail(channels.getUsernameId());
		invbuffer.setInvoiceDocId(invoiceDocId);
		invbuffer.setOriginalInvoiceDocId(invoiceDocId);
		invbuffer.setRejectionReason(rejectionReason);
		invbuffer.setLogicalSystem(channels.getLogicalSystem());
		invbuffer.setErpSync(false);
		invbuffer.setTagName(channels.getTagName());
		invbuffer.setScanned(isScanned);
		invbuffer.setFileName(newFileName);
		
		
		if(!metadataFiles.isEmpty()) {
			processMetaFile(metadataFiles, targetFile, channelSftp, ftpConfig, channels, invbuffer);
		}
		else {
			invbuffer.setPrimaryFileName(newFileName);
			invbuffer.setPrimaryFileType(extension);
			dataDerivation(channels, invbuffer);
		}
		if(!attachments.isEmpty()) {
			generateDocId(requestId, isScanned, invbuffer, channels);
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

	private void generateDocId(Long requestId, boolean isScanned, InvoiceBuffer invbuffer, Channels channels) {
		if(isScanned) {
    		invbuffer.setRequestId(invbuffer.getRequestId());
		}
		else {	
			invbuffer.setRequestId(sequenceDao.getNextSequenceId(channels.getDocRangeType()));
		}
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
	
	private String fileNameWithoutExtension(String fileName) {
		int dotIndex = fileName.lastIndexOf('.'); 
		if (dotIndex > 0) { 
		    fileName = fileName.substring(0, dotIndex); 
		}
		return fileName;	
	}

	private void processMetaFile(List<String> metadataFiles, String targetFile, ChannelSftp channelSftp,
			ChannelFtpConfig ftpConfig, Channels channels, InvoiceBuffer invoice)
			throws SftpException, StreamReadException, DatabindException, IOException {

		Map<String, String> metaList = getMetaList(targetFile, channelSftp, ftpConfig);

		InputStream inputStream = null;

		for (Entry<String, String> file : metaList.entrySet()) {
			String path = file.getValue();
			String correctedPath = path.replace("\\", "/");
			try {
				inputStream = channelSftp.get(correctedPath);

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

								if (StringUtils.isNotBlank(value)) {
									log.info("xmlField :: " + field.getDataField() + ":" + value);

									PropertyDescriptor pd = new PropertyDescriptor(field.getDataField(),
											invoice.getClass());
									Method setter = pd.getWriteMethod();
									switch (pd.getPropertyType().getName()) {
									case "java.lang.String":
										setter.invoke(invoice, value);
										break;
									case "java.lang.Long":
										setter.invoke(invoice, Long.parseLong(value));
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

	public String convertInputStreamToString(InputStream inputStream) throws IOException {
		StringBuilder stringBuilder = new StringBuilder();
		try(BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream))){
			String line;
			while ((line = bufferedReader.readLine()) != null) {
				stringBuilder.append(line);
			}
		}
		return stringBuilder.toString();
	}

	private Map<String, String> getMetaList(String targetFile, ChannelSftp channelSftp, ChannelFtpConfig ftpConfig) {
		String metaFile = ftpConfig.getInvoiceMetadataFolder() + File.separator + targetFile + ".xml";
		Map<String, String> metaList = new HashMap<>();
		metaList.put(targetFile + ".xml", metaFile);
		return metaList;
	}

	private List<DocumentHelper> processSupportingDocuments(String supportFileId, String targetFile,
			ChannelSftp channelSftp, ChannelFtpConfig ftpConfig, DocumentHelper supportDocument, Channels channels)
			throws SftpException, IOException {
		try {

			Map<String, String> supportingList = getSupportingList(targetFile, channelSftp, ftpConfig);
			InputStream inputStream = null;
			String rejectionReason = "";
			List<DocumentHelper> supportDocuments = new ArrayList<>();
			for (Entry<String, String> file : supportingList.entrySet()) {
				String fileName = file.getKey();
				String path = file.getValue();
				String correctedPath = path.replace("\\", "/");
				inputStream = channelSftp.get(correctedPath);

				SftpATTRS sftpATTRS = channelSftp.lstat(correctedPath);
				long fileSize = sftpATTRS.getSize();

				long fileSizeInKB = fileSize / 1024;
				long fileSizeInMB = fileSizeInKB / 1024;
				String extension = FilenameUtils.getExtension(fileName);

				if (channels.getSupportedFileTypes().contains(extension.toUpperCase())) {
					if (fileSizeInMB > channels.getMaxFileSize()) {
						handleFileSizeExceed(rejectionReason, channels, null, supportFileId, fileName, correctedPath, channelSftp);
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
					handleNonSupportedFileTypes(rejectionReason, channels, null, supportFileId, fileName, correctedPath,
							channelSftp);
				}
				inputStream = channelSftp.get(correctedPath);
			}
			return supportDocuments;
		} catch (Exception e) {
			exceptionLogService.addLog("Process Supporting Attachment", e, "ProcessSupportingAttachment");
		}
		return null;
	}

	private Map<String, String> getSupportingList(String targetFile, ChannelSftp channelSftp,
			ChannelFtpConfig ftpConfig) throws SftpException {
		String supportingFolder = ftpConfig.getInvoiceSupportingDocFolder() + File.separator + targetFile;
		String correctedPath = supportingFolder.replace("\\", "/");

		Map<String, String> supportingList = new HashMap<>();
		Vector<ChannelSftp.LsEntry> files = channelSftp.ls(correctedPath);

		for (ChannelSftp.LsEntry entry : files) {
			if (!entry.getAttrs().isDir()) {
				String filename = entry.getFilename();
				supportingList.put(filename, correctedPath + File.separator + filename);
			}
		}
		return supportingList;

	}
	
	private void processInputFiles(ChannelSftp channelSftp, String targetFile, ChannelFtpConfig ftpConfig, Channels channels) throws SftpException, IOException {
		String sourcePath = ftpConfig.getInvoiceInputFolder() + File.separator + targetFile + ".pdf";
		String destPath = ftpConfig.getInvoiceInputFolder()+ File.separator + FILE_PROCESSED + File.separator + targetFile + ".pdf";
	    String destExportPath = ftpConfig.getInvoiceOutputFolder();
		String sourceCorrectedPath = sourcePath.replace("\\", "/");
		String destCorrectedPath = destPath.replace("\\", "/");

		if (fileExists(channelSftp, sourceCorrectedPath)) {
			if(channels.getOutputType().equalsIgnoreCase(FILE_SYSTEM)) {
				try (InputStream inputStream = channelSftp.get(sourceCorrectedPath)) {
	                channelSftp.put(inputStream, destExportPath);
	                log.info("Copied file {} to export folder: {}", sourceCorrectedPath, destExportPath);
	            } catch (SftpException e) {
	                log.error("Error copying file {} to export folder: {}", sourceCorrectedPath, destExportPath, e);
	    			exceptionLogService.addLog("MultipartReadEmailService", e, "processInputFiles");
	                throw e;
	            }
				log.info("Copied file {} to export folder: {}", sourceCorrectedPath, destExportPath);
			}	
			channelSftp.rename(sourceCorrectedPath, destCorrectedPath);
			log.info("Moved file {} to {}", sourceCorrectedPath, destCorrectedPath);
		} else {
			log.warn("File {} does not exist and cannot be moved", sourceCorrectedPath);
		}
	}

	private void processMetadataFiles(ChannelSftp channelSftp, String targetFile, ChannelFtpConfig ftpConfig)
			throws SftpException {
		String sourcePath = ftpConfig.getInvoiceMetadataFolder() + File.separator + targetFile + ".xml";
		String destPath = ftpConfig.getInvoiceMetadataFolder() + File.separator + FILE_PROCESSED + File.separator + targetFile + ".xml";
		String sourceCorrectedPath = sourcePath.replace("\\", "/");
		String destCorrectedPath = destPath.replace("\\", "/");

		if (fileExists(channelSftp, sourceCorrectedPath)) {
			channelSftp.rename(sourceCorrectedPath, destCorrectedPath);
			log.info("Moved file {} to {}", sourceCorrectedPath, destCorrectedPath);
		} else {
			log.warn("File {} does not exist and cannot be moved", sourceCorrectedPath);
		}
	}
	
	private void processTargetSupportingFile(ChannelSftp channelSftp, String targetFile, ChannelFtpConfig ftpConfig) throws SftpException {
		String sourcePath = ftpConfig.getInvoiceSupportingDocFolder() + File.separator + targetFile;
		String destPath = ftpConfig.getInvoiceSupportingDocFolder() + File.separator + FILE_PROCESSED  + File.separator + targetFile;
		String sourceCorrectedPath = sourcePath.replace("\\", "/");
		String destCorrectedPath = destPath.replace("\\", "/");

		if (fileExists(channelSftp, sourceCorrectedPath)) {
			channelSftp.rename(sourceCorrectedPath, destCorrectedPath);
			log.info("Moved file {} to {}", sourceCorrectedPath, destCorrectedPath);
		} else {
			log.warn("File {} does not exist and cannot be moved", sourceCorrectedPath);
		}
	}
	
	private boolean fileExists(ChannelSftp channelSftp, String sourcePath) {
		 try {
		        channelSftp.ls(sourcePath);
		        return true;
		    } catch (SftpException e) {
		        if (e.id == ChannelSftp.SSH_FX_NO_SUCH_FILE) {
		            return false;
		        }
		        log.error("SFTP error occurred while checking if file exists: {}", e.getMessage(), e);
		        return false;
		    }
	}
	
	
}

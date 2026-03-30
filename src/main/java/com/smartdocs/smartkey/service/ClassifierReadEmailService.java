package com.smartdocs.smartkey.service;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import javax.mail.Flags;
import javax.mail.Message;
import javax.mail.MessagingException;
import javax.mail.Part;
import javax.mail.internet.MimeBodyPart;
import javax.mail.internet.MimeMultipart;
import javax.mail.internet.MimeUtility;

import org.apache.commons.io.FilenameUtils;
import org.apache.commons.io.IOUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.smartdocs.dto.response.JsonResponse;
import com.smartdocs.model.Channels;
import com.smartdocs.model.EmailBuffer;
import com.smartdocs.model.EmailClassifications;
import com.smartdocs.model.InvoiceBuffer;
import com.smartdocs.model.helper.DocumentHelper;
import com.smartdocs.repository.EmailClassificationConfigRepository;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class ClassifierReadEmailService {
	
	@Autowired
	private EmailClassificationConfigRepository emailClassificationConfigRepository;

	public void processMultipartAttachment(String txIda, Message msg, DocumentHelper email, Channels channel,
			String emailBody, String from, String to, int totalAttachments, int totalMultipart, String invoiceStatus,
			String subject, String htmlBody) throws MessagingException, IOException {
		log.info("Process Multipart Attachment for txId:{} ", txIda);
		String[] messageId = msg.getHeader("Message-ID");
		String msgId = messageId != null && messageId.length > 0 ? messageId[0] : null;
		Integer emailAttachmentCount = 0;
		String rejectionReason = "";

		MimeMultipart mimeMultipart = (MimeMultipart) msg.getContent();
		int numberOfParts = mimeMultipart.getCount();
		log.info("numberOfParts : {} ", numberOfParts);

		for (int partCount = 0; partCount < numberOfParts; partCount++) {
			MimeBodyPart part = (MimeBodyPart) mimeMultipart.getBodyPart(partCount);
			log.info("MimeMultipart Index ::" + partCount);
			log.info("MimeBodyPart ContentType ::" + part.getContentType() + "<<");
			log.info("MimeBodyPart FileName ::" + part.getFileName() + "<<");
			log.info("MimeBodyPart Disposition ::" + part.getDisposition() + "<<");
			log.info("MimeBodyPart Content ::" + part.getContent());
			msg.setFlag(Flags.Flag.SEEN, false);

			if (part.getFileName() != null) {
				if (part.getDisposition() != null) {
					if (Part.ATTACHMENT.equalsIgnoreCase(part.getDisposition())
							|| Part.INLINE.equalsIgnoreCase(part.getDisposition())) {
						totalAttachments++;
					} else {
						log.info("Disposition value is empty");
					}
				} else {
					log.info("Disposition value is empty");
					totalAttachments++;
				}
				emailAttachmentCount = totalAttachments;
			} else if (part.getContentType().contains("multipart/mixed")) {
				emailAttachmentCount = emailAttachmentCount + getSecondLevelMimeBodyPartTotalAttachment(part);
			} else {
				log.info("No Attachment found");
			}
		}
		log.info("processMultipartAttachment 96: count of total attachments : {} ", emailAttachmentCount);
		if (emailAttachmentCount.equals(0)) {
			log.warn("******* No Attachment found *******");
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
											|| Part.INLINE.equalsIgnoreCase(part.getDisposition()))))) {
						totalMultipart++;
						response = processMultipart(msg, part, channel, rejectionReason, invoiceStatus, txId, emailBody,
								from, txIda, subject, msgId, email, isFirstPart,
								channel.isSingleAttachment() ? null : invoiceBuffer, htmlBody);
						if (!channel.isSingleAttachment()) {
							isFirstPart = false;
						}
					}

					else if (part.getContentType().contains("multipart/mixed")) {
						List<MimeBodyPart> mimeMultiparts = getSecondLevelMimeBodyPart(part);
						if (mimeMultiparts != null && !mimeMultiparts.isEmpty()) {
							for (MimeBodyPart mimeMutlipart : mimeMultiparts) {
								totalMultipart++;
								response = processMultipart(msg, mimeMutlipart, channel, rejectionReason, invoiceStatus,
										txIda, emailBody, from, txId, subject, msgId, email, isFirstPart,
										channel.isSingleAttachment() ? null : invoiceBuffer, htmlBody);
								if (!channel.isSingleAttachment()) {
									isFirstPart = false;
								}
							}
						}
					}

				}
			} else {
				log.info("No Multipart found");			
			}

		}
		
	}
	
	private JsonResponse processMultipart(Message msg, MimeBodyPart part, Channels channel, String rejectionReason,
			String invoiceStatus, String txId, String emailBody, String from, String txId2, String subject,
			String msgId, DocumentHelper email, boolean isFirstPart, InvoiceBuffer invoiceBuffer, String htmlBody) throws IOException, MessagingException {
		String flName = part.getFileName();
		String fileName = MimeUtility.decodeText(flName);
		InputStream inputStream = part.getInputStream();
		msg.setFlag(Flags.Flag.SEEN, false);
		String extension = FilenameUtils.getExtension(fileName);
		String actualExtension = extension.replaceAll("[^a-zA-Z]", "");
		if (channel.getSupportedFileTypes().contains(actualExtension.toLowerCase()) || 
				channel.getSupportedFileTypes().contains(actualExtension.toUpperCase())) {
			if ((inputStream.available() / 1024) / 1024 > channel.getMaxFileSize()) {
				log.warn(txId + "******* File Size Exceeded ******");				
			} else {
				byte[] bytes = IOUtils.toByteArray(inputStream);
            
	            List<EmailClassifications> emailClassifications = emailClassificationConfigRepository.findAll();
	            EmailBuffer emailBuffer = new EmailBuffer(subject, htmlBody, bytes, emailClassifications);
	            sendToAzureOpenAIService(emailBuffer);
			}
		} else {
			log.warn("********* Non-Supported Attachment found ********");
		}
    	return new JsonResponse(invoiceBuffer, JsonResponse.RESULT_SUCCESS, "Buffer Created", JsonResponse.STATUS_200);
	}
	
	private void sendToAzureOpenAIService(EmailBuffer emailBuffer) {
		// TODO Auto-generated method stub
		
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
						if (Part.ATTACHMENT.equalsIgnoreCase(part2.getDisposition())) {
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
								|| Part.INLINE.equalsIgnoreCase(part2.getDisposition())) {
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

	public void processBase64EmailAttachment(Message msg, Channels channel, String invoiceStatus, String emailBody,
			String from, String subject, int totalMultipart, String txId, DocumentHelper email, String htmlBody) {
		// TODO Auto-generated method stub
		
	}

}

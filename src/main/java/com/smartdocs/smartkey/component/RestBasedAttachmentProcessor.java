package com.smartdocs.smartkey.component;

import java.beans.PropertyDescriptor;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Method;
import java.time.ZonedDateTime;
import java.util.*;

import com.smartdocs.dao.SequenceDao;
import com.smartdocs.model.MetaDataConfig;
import com.smartdocs.model.helper.*;
import com.smartdocs.repository.*;
import com.smartdocs.rest.service.InvoiceBufferService;
import com.smartdocs.s1.repository.S1InvoiceBufferRepository;
import com.smartdocs.service.util.OCRXmlUtil;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.smartdocs.document.service.UploadFilesToSmartStoreService;
import com.smartdocs.dto.CustomDTO;
import com.smartdocs.dto.response.JsonResponse;
import com.smartdocs.log.model.ChannelExecutionLog;
import com.smartdocs.log.model.ChannelLog;
import com.smartdocs.model.Channels;
import com.smartdocs.model.InvoiceBuffer;
import com.smartdocs.model.InvoiceBufferLog;
import com.smartdocs.rest.service.ExceptionLogService;
import com.smartdocs.service.util.GeneralUtil;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class RestBasedAttachmentProcessor {
	
	@Autowired
	private UploadFilesToSmartStoreService uploadFilesToSmartStoreService;
	
	@Autowired
	private ChannelRepository channelRepository;
	
	@Autowired
	private ChannelExecutionLogRepository channelExLogRepository;
	
	@Autowired
	private InvoiceBufferRepository invoiceBufferRepository;
		
	@Autowired
	private InvoiceBufferLogRepository invoiceBufferLogRepository;
	
	@Autowired
	private ChannelLogRepository channelLogRepository;
	
	@Autowired
	private ExceptionLogService exceptionLogService;

	@Autowired
	private MetaDataConfigRepository metaDataConfigRepository;

	@Autowired
	private InvoiceBufferService invoiceBufferService;

	@Autowired
	private S1InvoiceBufferRepository s1InvoiceBufferRepository;

	@Autowired
	private SequenceDao sequenceDao;

	public JsonResponse readFile(Channels channel, int executionMode, MultipartFile invoiceFile, MultipartFile metaFile) {
		Long requestId = 0L;
		if(!channel.isCheckin()) {
			channel.setCheckinDate(ZonedDateTime.now());
			channel.setCheckin(true);
			channelRepository.save(channel);

			String txId=UUID.randomUUID().toString();

			log.info(" {} RestBasedAttachmentProcessor : readFile : {} ",txId, channel.getUsernameId());

			ChannelExecutionLog exlog=new ChannelExecutionLog();
			exlog.setTxId(txId);
			exlog.setChanneld(channel.getId());
			exlog.setStartTime(ZonedDateTime.now());
			exlog.setExType(executionMode);
			long size = invoiceFile.getSize();
			exlog.setCount((int) size);
			channelExLogRepository.save(exlog);

			ChannelLog logger = new ChannelLog(channel.getUsernameId(),txId, "File got readed", ChannelLog.RESULT_SUCCESS, ChannelLog.READ_FILE);
			channelLogRepository.save(logger);
			try {
				DocumentHelper doc= uploadFilesToSmartStoreService.uploadFile(channel.getLogicalSystem(), invoiceFile);
				List<DocumentHelper> docs=new ArrayList<>();
				doc.setDocumentType("Invoice");
				doc.setPrimaryDoc(true);
				docs.add(doc);
				InputStream inputStream = null;
				String logTxId=UUID.randomUUID().toString();
				if(channel.getDocRangeType()!= null && !channel.getDocRangeType().equals("")) {
					requestId = sequenceDao.getNextSequenceId(channel.getDocRangeType());
				}
				InvoiceBuffer invbuffer = new InvoiceBuffer(channel, InvoiceBuffer.STATUS_INIT , 1, docs, logTxId);
				invbuffer.setCreator(channel.getUsernameId());
				invbuffer.setInvoiceDocId(doc.getDocumentid());
				invbuffer.setOriginalInvoiceDocId(doc.getDocumentid());
				invbuffer.setRejectionReason(null);
				invbuffer.setLogicalSystem(channel.getLogicalSystem());
				invbuffer.setErpSync(false);
				invbuffer.setChannelEmail(channel.getUsernameId());
				invbuffer.setScanned(false);
				invbuffer.setTagName(channel.getTagName());
				invbuffer.setFileName(doc.getFilename());
				invbuffer.setRequestId(requestId);
				processMetaFile(metaFile, invbuffer, channel);
				dataDerivation(channel,invbuffer);

				invbuffer = invoiceBufferService.save(invbuffer);
				if(channel.getS1SyncPath() != null && !channel.getS1SyncPath().isEmpty()
						&& channel.getOutputType().equalsIgnoreCase(Channels.OUTPUT_SONE)) {
					s1InvoiceBufferRepository.save(new com.smartdocs.s1.model.InvoiceBuffer(invbuffer));
				}
				InvoiceBufferLog bufferLog = new InvoiceBufferLog(invbuffer.getId(),
						" Invoice created while ReadEmail ", InvoiceBuffer.STATUS_NEW,
						InvoiceBufferLog.TAG_MAIL, null);
				invoiceBufferLogRepository.save(bufferLog);
			}
			catch (Exception e) {
				exlog.setStatus("error-1");
				log.error("Exception: {}", e.getMessage());
				e.printStackTrace();
				ChannelLog logger1 = new ChannelLog(channel.getUsernameId(),txId,  "File Read exception", ChannelLog.RESULT_FAILED);
				channelLogRepository.save(logger1);
				exceptionLogService.addLog("Channel:"+channel.getId(), e, "Read File");
			}
			exlog.setStatus("success");
			exlog.setCompletionTime(ZonedDateTime.now());
			channelExLogRepository.save(exlog);
		}
		channel.setCheckin(false);
		channelRepository.save(channel);
		return new JsonResponse(requestId, JsonResponse.RESULT_SUCCESS, JsonResponse.STATUS_200);

	}

	private void dataDerivation(Channels channel, InvoiceBuffer invbuffer) {
		if (channel.getFieldsConfig() != null) {
			for (ChannelFieldConfig field : channel.getFieldsConfig()) {
				String value = null;
				if (field.getType().equals(ChannelFieldConfig.TYPE_FIXED)) {
					value = field.getValue();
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

	private void processMetaFile(MultipartFile metaFile, InvoiceBuffer invbuffer, Channels channel) throws IOException {
		InputStream inputStream = null;
		try{
			inputStream = metaFile.getInputStream();

			String xml = convertInputStreamToString(inputStream);
			Map<String, String> xmlField = OCRXmlUtil.getMetaData(xml);

			Optional<MetaDataConfig> metaOptional = metaDataConfigRepository
					.findByName(channel.getMetaDataMapping());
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
										invbuffer.getClass());
								Method setter = pd.getWriteMethod();

								switch (pd.getPropertyType().getName()) {
									case "java.lang.String":
										setter.invoke(invbuffer, value);
										break;
									case "java.lang.Double":
									case "double":
										if (field.getDataField().equals("totalInvoiceAmount")) {
											double amount = Double.parseDouble(value.replace(",", ""));
											if (amount > 0) {
												setter.invoke(invbuffer, amount);
											}
										} else {
											setter.invoke(invbuffer, Double.parseDouble(value.replace(",", "")));
										}
										break;
									case "java.lang.Float":
									case "float":
										setter.invoke(invbuffer, Float.parseFloat(value));
										break;
									case "java.lang.Long":
									case "long":
										setter.invoke(invbuffer, Long.parseLong(value));
										break;
									case "java.time.ZonedDateTime":
										try {
											ZonedDateTime zd = GeneralUtil.formatStringDatetoZoneDate(value,
													field.getDateFormat(), channel);
											setter.invoke(invbuffer, zd);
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
		}
		finally {
			if (inputStream != null) {
				inputStream.close();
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

	public JsonResponse readFile(Channels channel, int executionMode, CustomDTO data) {
		Long id = 0L;
		if(!channel.isCheckin()) {
			channel.setCheckinDate(ZonedDateTime.now());
			channel.setCheckin(true);
			channelRepository.save(channel);
			
			String txId=UUID.randomUUID().toString();
			
			log.info(" {} RestBasedAttachmentProcessor : readFile : {} ",txId, channel.getUsernameId());
			
			ChannelExecutionLog exlog=new ChannelExecutionLog();
			exlog.setTxId(txId);
			exlog.setChanneld(channel.getId());
			exlog.setStartTime(ZonedDateTime.now());
			exlog.setExType(executionMode);
			long size = data.getFile().getSize();
			exlog.setCount((int) size);
			channelExLogRepository.save(exlog);
			
			ChannelLog logger = new ChannelLog(channel.getUsernameId(),txId, "File got readed", ChannelLog.RESULT_SUCCESS, ChannelLog.READ_FILE);
			channelLogRepository.save(logger);
			try {

				DocumentHelper doc= uploadFilesToSmartStoreService.uploadFile(channel.getLogicalSystem(), data.getFile());
				List<DocumentHelper> docs=new ArrayList<>();
				doc.setDocumentType("Tax Invoice");
				doc.setPrimaryDoc(true);
				docs.add(doc);
				if(data.getSupportingDoc()!=null) {
					for(MultipartFile file:data.getSupportingDoc()) {
						DocumentHelper sdoc= uploadFilesToSmartStoreService.uploadFile(channel.getLogicalSystem(), file);
						sdoc.setDocumentType("Supporting Doc");
						sdoc.setPrimaryDoc(false);
						docs.add(sdoc);
					}
				}
				
				ChannelLog uploadLog = new ChannelLog(channel.getUsernameId(),txId, "Files are uploaded to smartstore", ChannelLog.RESULT_SUCCESS,ChannelLog.UPLOADING_FILE);
				channelLogRepository.save(uploadLog);

				List<InvoiceBufferDField> derivedFields = new ArrayList<>();
				for(ChannelFieldConfig fieldConfig : channel.getFieldsConfig()) {
					InvoiceBufferDField derivedField = new InvoiceBufferDField(fieldConfig.getField(), fieldConfig.getValue());
					derivedFields.add(derivedField);
				}
						
				InvoiceBuffer invbuffer = new InvoiceBuffer(channel,
						InvoiceBuffer.STATUS_INIT, 1, docs, txId);
				
				if(data.getDocId() != null) {
					Optional<InvoiceBuffer> buffer = invoiceBufferRepository.findByRequestId(data.getDocId());
					if(buffer.isPresent()) {
						return new JsonResponse(JsonResponse.RESULT_FAILED, "Doc Id: "+data.getDocId()+" Already exist.", JsonResponse.STATUS_500);
					}else {
						id = Long.valueOf(data.getDocId());
					}
				}else {
//					 id = sequenceDao.getNextSequenceId(DocIdRange.INVOICE_SCANNER);
				}
				invbuffer.setInvoiceDocId(doc.getDocumentid());
				invbuffer.setDerivefields(derivedFields);
				invbuffer.setSspInvoiceReferenceNo(String.valueOf(id));
				invbuffer.setRequestId(id);
				invbuffer.setLogicalSystem(channel.getLogicalSystem());
				invbuffer.setErpSync(false);
				invbuffer.setChannelEmail(channel.getUsernameId());
				MetaData metaData = new MetaData();
				
				metaData.setPlant(data.getPlant());
				metaData.setPoNumber(data.getPONumber());
				metaData.setInvoiceNumber(data.getInvoiceNumber());
				metaData.setVehicleNumber(data.getVehicleNumber());
				metaData.setRemarks(data.getRemarks());
				metaData.setFiscalYear(Integer.parseInt(data.getFiscalYear()));
				metaData.setChallanDate(GeneralUtil.scannerStringtoZonedDateTime(data.getChallanDate().replaceAll("[^a-zA-Z0-9]", "")));
				metaData.setPoChecked(Boolean.parseBoolean(data.getPoChecked()));
				metaData.setInvoiceCategory(data.getInvoiceCategory());
				metaData.setCompanyCode(data.getCompanyCode());
				metaData.setDeliveryChallanNumb(data.getDeliveryChallanNumb());
				if(StringUtils.isNotEmpty(data.getVehicleEntryDate())  && StringUtils.isNotEmpty(data.getVehicleEntryTime())) {
					metaData.setVehicleEntryDate(GeneralUtil.scannerStringtoZonedDateTime(data.getVehicleEntryDate().replaceAll("[^a-zA-Z0-9]", ""), data.getVehicleEntryTime()));
				}
				metaData.setVehicleRcChecked(Boolean.parseBoolean(data.getVehicleRcChecked()));
				metaData.setInvEwayBillsChecked(Boolean.parseBoolean(data.getInvEwayBillsChecked()));
				metaData.setVehicleRoadWorthy(Boolean.parseBoolean(data.getVehicleRoadWorthy()));
				metaData.setSafetyInstructionGiven(Boolean.parseBoolean(data.getSafetyInstructionGiven()));
				metaData.setVehiclePucChecked(Boolean.parseBoolean(data.getVehiclePucChecked()));
				metaData.setVehicleInsuranceChecked(Boolean.parseBoolean(data.getVehicleInsuranceChecked()));
				metaData.setDriverLicenseChecked(Boolean.parseBoolean(data.getDriverLicenseChecked()));
				metaData.setWorkStationName(data.getWorkStationName());
				invbuffer.setMetaData(metaData);
				invoiceBufferRepository.save(invbuffer);
				InvoiceBufferLog bufferLog= new InvoiceBufferLog(invbuffer.getId(), " Invoice created while scanning file ",
	        		    InvoiceBuffer.STATUS_NEW, InvoiceBufferLog.TAG_SCANNER, null);
				invoiceBufferLogRepository.save(bufferLog);
				
				logger.setStatus(ChannelLog.RESULT_SUCCESS);
				logger.setCompletionDate(ZonedDateTime.now());
				channelLogRepository.save(logger);					
			} catch (Exception e) {
				exlog.setStatus("error-1");
				log.error("Exception: {}", e.getMessage());
				e.printStackTrace();
				ChannelLog logger1 = new ChannelLog(channel.getUsernameId(),txId,  "File Read exception", ChannelLog.RESULT_FAILED);
				channelLogRepository.save(logger1);
				exceptionLogService.addLog("Channel:"+channel.getId(), e, "Read File");
			}
			exlog.setStatus("success");
			exlog.setCompletionTime(ZonedDateTime.now());
			channelExLogRepository.save(exlog);	
		}
		channel.setCheckin(false);
		channelRepository.save(channel);
		return new JsonResponse(id, JsonResponse.RESULT_SUCCESS, JsonResponse.STATUS_200);
	}

}

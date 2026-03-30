package com.smartdocs.smartkey.service;

import java.beans.PropertyDescriptor;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.reflect.Method;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.TimeZone;
import java.util.UUID;
import java.util.stream.Collectors;

import com.smartdocs.model.helper.*;
import com.smartdocs.s1.model.*;
import com.smartdocs.s1.repository.*;
import org.apache.commons.lang3.StringUtils;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPageTree;
import org.json.JSONArray;
import org.json.JSONObject;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.jcraft.jsch.Channel;
import com.jcraft.jsch.ChannelSftp;
import com.jcraft.jsch.JSch;
import com.jcraft.jsch.Session;
import com.smartdocs.constant.SOCRConstants;
import com.smartdocs.dao.SequenceDao;
import com.smartdocs.document.service.DocumentUploadService;
import com.smartdocs.document.service.SplitFunctionalityService;
import com.smartdocs.document.service.UploadFilesToSmartStoreService;
import com.smartdocs.log.model.InitToOCRCronLog;
import com.smartdocs.model.Channels;
import com.smartdocs.model.InvoiceBuffer;
import com.smartdocs.model.InvoiceBufferLog;
import com.smartdocs.model.LicenseConfig;
import com.smartdocs.model.SmartStoreConfiguration;
import com.smartdocs.repository.ChannelRepository;
import com.smartdocs.repository.InitToOCRCronLogRepository;
import com.smartdocs.repository.InvoiceBufferLogRepository;
import com.smartdocs.repository.InvoiceBufferRepository;
import com.smartdocs.repository.LicenseConfigRepository;
import com.smartdocs.repository.SmartStoreConfigurationRepository;
import com.smartdocs.service.AbbyService;
import com.smartdocs.service.util.GeneralUtil;
import com.smartdocs.service.util.OCRXmlUtil;
import com.smartdocs.socr.model.OcrProject;
import com.smartdocs.socr.model.RemitToAddress;
import com.smartdocs.socr.model.SOCRRequestData;
import com.smartdocs.socr.model.SOCRResponse;
import com.smartdocs.socr.model.helper.OCRProjectFieldMapping;
import com.smartdocs.socr.model.helper.POitmHelper;
import com.smartdocs.socr.repository.OcrProjectRepository;
import com.smartdocs.socr.repository.SOCRResponseRepository;
import com.smartdocs.socr.repository.SocrRequestDataRepository;
import com.smartdocs.socr.services.FormRecognizerService;

import jcifs.smb.SmbFile;
import jcifs.smb.SmbFileOutputStream;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class ProcessDocumentService {
	 
	@Value("${tempFilePath}")
	private String tempFilePath;
	
	@Value("${socrTempFilePath}")
	private  String socrTempFilePath;
	
	public static final String FILE_SYSTEM = "File System";
	
	@Autowired
	private InvoiceBufferRepository invoiceBufferRepository;

	@Autowired
	private AbbyService abbyService;

	@Autowired
	private InitToOCRCronLogRepository initToOCRCronLogRepository;

	@Autowired
	private ChannelRepository channelRepository;

	@Autowired
	private InvoiceBufferLogRepository invoiceBufferLogRepository;
		
	@Autowired
	private UploadFilesToSmartStoreService uploadFilesToSmartStoreService;
	
	@Autowired
	private DocumentUploadService documentUploadService;
	
	@Autowired
	private SmartStoreConfigurationRepository smartStoreConfigurationRepository;
	
	@Autowired
	private SplitFunctionalityService splitFunctionalityService;
	
	@Autowired
    private  RestTemplate restTemplate;
	
	@Autowired
	private SequenceDao sequenceDao;
	
	@Autowired
	private OcrProjectRepository ocrProjectRepository;
	
	@Autowired
	private SocrRequestDataRepository socrRequestDataRepository;
		
	@Autowired
	private SOCRResponseRepository socrResponseRepository;
	
	@Autowired
	private S1InvoiceBufferRepository s1invoiceBufferRepository;
	
	@Autowired
	private S1PurchaseOrderRepository s1purchaseOrderRepository;
	
	@Autowired
	private S1InvoiceTypeRepository s1InvoiceTypeRepository;
	
	@Autowired
	private FormRecognizerService formRecognizerService;
	
	@Autowired
	private S1CompanyCodeRepository s1CompanyCodeRepository;
	
	@Autowired
	private S1RemitToAddressRepository s1RemitToAddressRepository;
	
	@Autowired
	private LicenseConfigRepository licenseConfigRepository;
	
	@Autowired
	private S1CostCenterRepository s1CostCenterRepository;
	
	@Autowired
	private S1GlAccountRepository s1GlAccountRepository;
	
	@Autowired
	private S1ExpenseTypeRepository s1ExpenseTypeRepository;

	@Autowired
	private S1UserRepository s1UserRepository;

	public String updateOCRInvoices() {
		log.info("ProcessDocumentService : updateOCRInvoices {}");
		int count = 0;
		ZonedDateTime startTime = ZonedDateTime.now();
		ZonedDateTime endTime = null;
		String jobExecution = "";

		try {
			List<InvoiceBuffer> invoiceBufferList = invoiceBufferRepository.findByStatus(InvoiceBuffer.STATUS_OCR);
			count = invoiceBufferList.size();
			List<String> batchIds = invoiceBufferList.stream()
                    .map(InvoiceBuffer::getAbbyBatchId)
                    .collect(Collectors.toList());
			log.info("batchIds" + batchIds);

			for (InvoiceBuffer invoice : invoiceBufferList) {
				log.info("requestId" + invoice.getRequestId() + "batchid: " + invoice.getAbbyBatchId());
				Optional<Channels> channels = channelRepository.findByUsernameId(invoice.getChannelEmail());
				if(channels.isPresent()) {
					log.info("channel is present");
					Channels channel = channels.get(); 
					
					if (invoice.getEngineType().equalsIgnoreCase(OcrProject.ENGINE_TYPE_SOCR)) {
						processSOCRInvoice(invoice, channel);
					} else {
						processFCIInvoice(invoice, channel);
					}
				}				
			}
			log.info("ocr read xml completed");
			jobExecution = "SUCCESS";
			endTime = ZonedDateTime.now();
		} catch (Exception e) {
			e.printStackTrace();
			jobExecution = "FAILED";
			endTime = ZonedDateTime.now();
		}
		InitToOCRCronLog log = new InitToOCRCronLog(startTime, endTime, count, jobExecution);
		initToOCRCronLogRepository.save(log);
		return "OCR read xml completed";
	}

	private void processFCIInvoice(InvoiceBuffer invoice, Channels channel) throws IOException {
		String body ="";
		Optional<LicenseConfig> licenseOpt = licenseConfigRepository.findById(LicenseConfig.LICENSE_ID);
		if (invoice.getAbbyBatchId() != null) {
			log.info("batch Id:" + invoice.getAbbyBatchId());
			String ocrXml = null;
	        Optional<OcrProject> ocrProjectOpt= ocrProjectRepository.findById(channel.getOcrProject());

			if (ocrProjectOpt.isPresent() && OcrProject.ENGINE_TYPE_FCI.equalsIgnoreCase(ocrProjectOpt.get().getEngineType())
					&& invoice.getAbbySessionId() != null && licenseOpt.isPresent()) {
				log.info("condition satisfied");
				ocrXml = abbyService.getdocuments(licenseOpt.get().getLicenseKey(), ocrProjectOpt.get().getHost(),
						licenseOpt.get().getUrl(), invoice.getAbbySessionId(), invoice.getAbbyBatchId());
				log.info("ocrXml" + ocrXml);
				if (StringUtils.isNotEmpty(ocrXml)) {
					log.info("ocrXml Present: " + ocrXml);
					invoice.setLogicalSystem(channel.getLogicalSystem());
					invoice.setOcrXML(ocrXml);
					
					Map<String,String> headerField=OCRXmlUtil.getOcrMappedDataForHeaderItem(ocrXml);
					log.info("headerField {}", headerField);
		            	OcrProject ocrProject = ocrProjectOpt.get();
						if(headerField!=null) {
							boolean isPonumber = false;
							String poNumber="";
							if(StringUtils.isBlank(invoice.getPoNumber())) {
							     isPonumber = headerField.containsKey("_OrderNumber");
								if (isPonumber) {
									poNumber = headerField.get("_OrderNumber");
								}
							}
							for(OCRProjectFieldMapping field:ocrProject.getHeaderMappings()) {
								log.info("OCRField :: "+field.getSkeyField()+"/"+field.getDataField());
								try {
									String value=headerField.get(field.getDataField());
									if(StringUtils.isNotBlank(value)) {
										log.info("OCRField :: "+field.getSkeyField()+":"+value);
										PropertyDescriptor pd = new PropertyDescriptor(field.getSkeyField(), invoice.getClass());
										Method setter = pd.getWriteMethod();
										if(pd.getPropertyType().getName().equalsIgnoreCase("java.lang.String")) {
												setter.invoke(invoice,value);
										}
										else if(pd.getPropertyType().getName().equalsIgnoreCase("java.lang.Double") || pd.getPropertyType().getName().equalsIgnoreCase("double")) {
											if(field.getSkeyField().equals("totalInvoiceAmount")) {
												if(Double.valueOf(value)>0) {
													setter.invoke(invoice,Double.valueOf(value));
												}
											}
											else {
												setter.invoke(invoice,Double.valueOf(value.replace(",", "")));
											}
										}
										else if(pd.getPropertyType().getName().equalsIgnoreCase("java.lang.Float")  || pd.getPropertyType().getName().equalsIgnoreCase("float")) {
											setter.invoke(invoice,Float.valueOf(value));
										}
										else if(pd.getPropertyType().getName().equalsIgnoreCase("java.time.ZonedDateTime")) {
											try {	
												ZonedDateTime zd=GeneralUtil.formatStringDatetoZoneDate(value, field.getDateFormat(), channel);
												setter.invoke(invoice,zd);
												}
												catch (Exception e) {
													e.printStackTrace();
												}
										}
									}																 
								} catch (Exception e) {
									e.printStackTrace();					
								}
							}
							if((StringUtils.isNotBlank(poNumber)) ) {
								List<Map<String, String>> lineField = OCRXmlUtil.getOcrMappedDataForLineItem(ocrXml);
								List<LineItems> items = new ArrayList<>();
								for(Map<String, String> lineItem : lineField) {	
								LineItems item = new LineItems();	
								for(OCRProjectFieldMapping field:ocrProject.getLineMappings()) {
									log.info("OCR LineItem Field :: "+field.getSkeyField());
									try {										
										String value=lineItem.get(field.getDataField());
										if(value!=null && StringUtils.isNotBlank(value)) {
											PropertyDescriptor pd = new PropertyDescriptor(field.getSkeyField(), item.getClass());
											Method setter = pd.getWriteMethod();											
											if(pd.getPropertyType().getName().equalsIgnoreCase("java.lang.String")) {
												setter.invoke(item,value);												
											}
											else if(pd.getPropertyType().getName().equalsIgnoreCase("java.lang.Double") || pd.getPropertyType().getName().equalsIgnoreCase("double")) {
												if(field.getSkeyField().equals("totalInvoiceAmount")) {
													if(Double.valueOf(value)>0) {
														setter.invoke(item,Double.valueOf(value));
													}
												}
												else {
													setter.invoke(item,Double.valueOf(value));
												}
											}
											else if(pd.getPropertyType().getName().equalsIgnoreCase("java.lang.Float")  || pd.getPropertyType().getName().equalsIgnoreCase("float")) {
												setter.invoke(item,Float.valueOf(value));
											}
											else if(pd.getPropertyType().getName().equalsIgnoreCase("java.time.ZonedDateTime")) {
												try {	
													ZonedDateTime zd=GeneralUtil.formatStringDatetoZoneDate(value, field.getDateFormat(), channel);
													setter.invoke(item,zd);
													}
													catch (Exception e) {
													}
											}
										}																			 
									} catch (Exception e) {
										e.printStackTrace();									 
									}
								  }								
								  items.add(item);
								}
								invoice.setInvoiceitems(items);
							}
							if(StringUtils.isNotBlank(poNumber)) {
								if(StringUtils.isBlank(invoice.getInvoiceType())) {
									if(StringUtils.isNotBlank(channel.getPoInvoiceType())) {
										invoice.setInvoiceType(channel.getPoInvoiceType());
										invoice.setInvoiceCategory("PO");	
										invoice.setSource("po");
									}
								}
							}
							else {	
								log.info("Non Po Invoice...");
								invoice.setPoNumber(null);
								invoice.setSource("npo");
								if(StringUtils.isBlank(invoice.getInvoiceType())) {										
									if(StringUtils.isNotBlank(channel.getNpoInvoiceType())) {
										invoice.setInvoiceType(channel.getNpoInvoiceType());
										invoice.setInvoiceCategory("NPO");										
									}
								}											 
							}
						}	            
						invoice.setStatus(InvoiceBuffer.STATUS_OCR_COMPLETED);
						invoice.setErpSync(false);
						invoice = invoiceBufferRepository.save(invoice);
						if(channel.getS1SyncPath() != null && !channel.getS1SyncPath().isEmpty()) {
							InvoiceBufferLog bufferLog = new InvoiceBufferLog(invoice.getId(), "Sent to s1", "Sent",
									InvoiceBufferLog.TAG_SENT_TO_S1, "Invoice Sent to s1");
							invoiceBufferLogRepository.save(bufferLog);				
							String apiUrl = channel.getS1SyncPath() + "/common/save/invoiceBuffer";
							HttpHeaders headers = new HttpHeaders();
							headers.setContentType(MediaType.APPLICATION_JSON);
							
							HttpEntity<InvoiceBuffer> requestEntity = new HttpEntity<>(invoice, headers);
		
							ResponseEntity<String> response = restTemplate.postForEntity(apiUrl, requestEntity, String.class);
							body = response.getBody();
							log.info("body {}",body);
							if(body != null) {
								JSONObject jsonObject = new JSONObject(body);
							    String status = jsonObject.getString("status");
							    if(status.equalsIgnoreCase("success")) {
							    	invoice.setS1Sync(true);
							    	InvoiceBufferLog bufferLog1 = new InvoiceBufferLog(invoice.getId(), "Successfully Synced to s1", "Synced",
											InvoiceBufferLog.TAG_SENT_TO_S1, "Invoice Successfully Synced to s1");
									invoiceBufferLogRepository.save(bufferLog1);		
							    }
								invoice = invoiceBufferRepository.save(invoice);
							}									
						}					
						InvoiceBufferLog bufferLog = new InvoiceBufferLog(invoice.getId(), "Sent to OCR", "Sent",
								InvoiceBufferLog.TAG_SENT_TO_OCR, "Invoice sent to OCR");
						invoiceBufferLogRepository.save(bufferLog);					
		            
				}
			}
		}		
	}

	private void processSOCRInvoice(InvoiceBuffer invoice, Channels channel) {
		String body = "";
		String socrResponse = "";
		String glCode = "";
		ObjectMapper ob= new ObjectMapper();
		ob.registerModule(new JavaTimeModule());
		String ocrProjectId = channel.getOcrProject();
		OcrProject ocrProject = null;

		if (ocrProjectId != null) {
			ocrProject = ocrProjectRepository.findById(ocrProjectId).orElse(null);
		} else {
			log.warn("OCR Project ID is null for channel: {}", channel.getId());
		}


		if (invoice.getAbbyBatchId() != null) {
			log.info("batch Id:" + invoice.getAbbyBatchId());

			if(ocrProject != null && OcrProject.ENGINE_TYPE_SOCR.equalsIgnoreCase(ocrProject.getEngineType())) {
				log.info("socr engine");									
					try {
						Optional<SOCRRequestData> requestData = socrRequestDataRepository.findByRequestId(invoice.getAbbyBatchId());
						if(requestData.isPresent() && requestData.get().getStage().equalsIgnoreCase("Processed")) {
							Optional<SOCRResponse> socrResponseOpt = socrResponseRepository.findById(requestData.get().getRequestId());
							if (socrResponseOpt.isPresent()) {
							    String resultJsonString = ob.writeValueAsString(socrResponseOpt.get());
					            
				            	invoice.setLogicalSystem(channel.getLogicalSystem());
					            invoice.setOcrXML(resultJsonString);
					            
					            Map<String, String> headerField = getOcrMappedDataForHeaderItem(resultJsonString);	
					            
					            log.info("headerField {}", headerField);							
									if(headerField!=null) {
										boolean isPonumber = false;
										String poNumber="";
										if(StringUtils.isBlank(invoice.getPoNumber())) {
										     isPonumber = headerField.containsKey("PurchaseOrder");
											if (isPonumber) {
												poNumber = headerField.get("PurchaseOrder");
											}
										}
										List<String> barcodeList = new ArrayList<String>();
										List<String> poList = new ArrayList<String>();

										for(OCRProjectFieldMapping field:ocrProject.getHeaderMappings()) {
											System.out.println("OCRField :: "+field.getSkeyField()+"/"+field.getDataField());
											try {
												String value=headerField.get(field.getDataField());
												if(StringUtils.isNotBlank(value) && field.getSkeyField() != null) {
		 
													System.out.println("OCRField :: "+field.getSkeyField()+":"+value);
													boolean fieldExists = Arrays.stream(invoice.getClass().getDeclaredFields())
					                                        .anyMatch(f -> f.getName().equals(field.getSkeyField()));
													if(fieldExists) {
														PropertyDescriptor pd = new PropertyDescriptor(field.getSkeyField(), invoice.getClass());
														Method setter = pd.getWriteMethod();
														if (field.getDataField().equals("Barcodes")) {
									                         barcodeList = Arrays.stream(value.split(","))
				                                                       .map(String::trim)  
				                                                       .collect(Collectors.toList());
									                    }
														if (field.getDataField().equals("PurchaseOrders")) {
									                         poList = Arrays.stream(value.split(","))
				                                                       .map(String::trim)  
				                                                       .collect(Collectors.toList());
									                    }
														else if(pd.getPropertyType().getName().equalsIgnoreCase("java.lang.String")) {
															setter.invoke(invoice,value);
														}
														else if(pd.getPropertyType().getName().equalsIgnoreCase("java.lang.Double") || pd.getPropertyType().getName().equalsIgnoreCase("double")) {
															String numericValue = value.replaceAll("[^\\d.]", "");
															if(!numericValue.isEmpty()) {
																if(field.getSkeyField().equals("totalInvoiceAmount")) {
																	if(Double.valueOf(numericValue) > 0.00) {
																		setter.invoke(invoice,Double.valueOf(numericValue.replace(",", "")));
																	}
																}
																else {
																	setter.invoke(invoice,Double.valueOf(value.replace(",", "")));
																}
															}											
														}
														else if(pd.getPropertyType().getName().equalsIgnoreCase("java.lang.Float")  || pd.getPropertyType().getName().equalsIgnoreCase("float")) {
															setter.invoke(invoice,Float.valueOf(value));
														}
														else if(pd.getPropertyType().getName().equalsIgnoreCase("java.time.ZonedDateTime")) {
															try {	
																ZonedDateTime zd=GeneralUtil.formatStringDatetoZoneDate(value, field.getDateFormat(), channel);
																setter.invoke(invoice,zd);
																}
																catch (Exception e) {
																	e.printStackTrace();
																}
														}
													}
													else {
											            log.info("skeyfield not exists");							
													}
												}
																								 
											} catch (Exception e) {
												e.printStackTrace();
												 
											}
										}
										
										InvoiceType invType =null;
										if(StringUtils.isNotEmpty(invoice.getInvoiceType())) {
											invType = s1InvoiceTypeRepository.findByName(invoice.getInvoiceType());
											
										}
										if((StringUtils.isNotBlank(poNumber)) || poNumber.equals("") || poNumber == null) {
											List<Map<String, String>> lineField=getOcrMappedDataForLineItem(resultJsonString);
											log.info("lineField {}", lineField);
											List<LineItems> items = new ArrayList<>();
											for(Map<String, String> lineItem : lineField) {
												LineItems item = new LineItems();
												List<GRLines> grLinesList = new ArrayList<>();

												String lineNumber = lineItem.get("lineNo");
										        String identifiedPoNo = lineItem.get("identifiedPoNo");

//										        if(ocrProject.isGlAccountAutoCodingEnable()) {
//											        glCode = lineItem.get("glCode");
//										        }
												for(OCRProjectFieldMapping field:ocrProject.getLineMappings()) {
													System.out.println("OCR LineItem Field :: "+field.getSkeyField());
													try {
														String value=lineItem.get(field.getDataField());
														if(value!=null && field.getSkeyField() != null) {
//															boolean fieldExists = Arrays.stream(invoice.getClass().getDeclaredFields())
//							                                        .anyMatch(f -> f.getName().equals(field.getSkeyField()));
//															if(fieldExists) {
																PropertyDescriptor pd = new PropertyDescriptor(field.getSkeyField(), item.getClass());
																Method setter = pd.getWriteMethod();
																if(pd.getPropertyType().getName().equalsIgnoreCase("java.lang.String")) {
																	setter.invoke(item,value);
																	
																}
																else if(pd.getPropertyType().getName().equalsIgnoreCase("java.lang.Double") || pd.getPropertyType().getName().equalsIgnoreCase("double")) {
																	String numericValue = value.replaceAll("[^\\d.]", "");
																	if(!numericValue.isEmpty()) {
																		if(field.getSkeyField().equals("total") || field.getSkeyField().equals("subTotal")) {
																			if(Double.valueOf(numericValue) > 0.00) {
																				setter.invoke(item,Double.valueOf(numericValue.replace(",", "")));
																			}
																		}
																		else {
																			setter.invoke(item,Double.valueOf(numericValue.replace(",", "")));
																		}
																	}	
																}
																else if(pd.getPropertyType().getName().equalsIgnoreCase("java.lang.Float")  || pd.getPropertyType().getName().equalsIgnoreCase("float")) {
																	setter.invoke(item,Float.valueOf(value));
																}
																else if(pd.getPropertyType().getName().equalsIgnoreCase("java.time.ZonedDateTime")) {
																	try {	
																		ZonedDateTime zd=GeneralUtil.formatStringDatetoZoneDate(value, field.getDateFormat(), channel);
																		setter.invoke(item,zd);
																	}catch (Exception e) {
																		e.printStackTrace();
																	}
																}
//															}
//															else {
//													            log.info("skeyfield not exists");							
//															}															
													}
												} catch (Exception e) {
													e.printStackTrace();											 
												}
											}
											item.setPoLineNumber(lineNumber);
											item.setPoNumber(identifiedPoNo);
							                item.setInvUnitPrice(item.getUnitPrice());
							                item.setItemText(item.getMaterialDescription());
											if (item.getGrnNo() != null && !item.getGrnNo().isEmpty() && item.getGrsesLineNo() != null && !item.getGrsesLineNo().isEmpty()) {
													item.setGrMatched(true);
											}
											item.setGrLines(grLinesList);
							                if(ocrProject.isGlAccountAutoCodingEnable()) {
							                	GLAccount glAccount = s1GlAccountRepository.findByAccountNoAndStatus(item.getGlAccountCode(),"Active");
								                if(glAccount != null) {
								                	item.setGlAccountDesc(glAccount.getDescription());
								                }
								                else {
								                	item.setGlAccountCode(null);
								                }
							                }
							                if(ocrProject.isCostCenterAutoCodingEnable()) {
											   CostCenter costCenter = s1CostCenterRepository.findByCenterCodeAndStatus(item.getCostCenter(),"Active");
											   if (costCenter != null) {
											      item.setCostCenterDesc(costCenter.getDescription());
											   }
											   else {
												   item.setCostCenter(null);
											   }
											}
											if(item.getPoLineNumber() != null && !item.getPoLineNumber().equals("")) {
												item.setMatched(true);
												Optional<PurchaseOrder> po = s1purchaseOrderRepository.findByPurchaseOrderNumberAndLogicalSystem(invoice.getPoNumber(), invoice.getLogicalSystem());
												if(po.isPresent()) {
													List<POitmHelper> poitms = po.get().getPoitms();
													for(POitmHelper poitm : poitms) {
											            if(String.valueOf(poitm.getPO_LNE()).equals(item.getPoLineNumber())) {
											                Long perValue = poitm.getPer();
											                item.setPer(perValue);
															item.setUnitPrice(poitm.getPO_UNT_PRCE());
															if(ocrProject.isPoUom()) {
																String originalUOM  = item.getUnitofmeasure();
																item.setOriginalUOM(originalUOM);
											                	item.setUnitofmeasure(poitm.getPO_UOM());
											                }
											                break; 
											            }											           
											        }
												}
											}
											else {
												item.setPer(1L);
											}
											
											if(StringUtils.isNotBlank(invoice.getPoNumber()) && s1purchaseOrderRepository
													.findByPurchaseOrderNumberAndLogicalSystem(invoice.getPoNumber(), invoice.getLogicalSystem()).isPresent()) {
												items.add(item);
											}
											else {
												item.setUnitPrice(item.getSubTotal());
												items.add(item);
											}											
										}
										invoice.setGrns(barcodeList);
										invoice.setPos(poList);

									   	if(!items.isEmpty()) {
											invoice.setInvoiceitems(items);
											invoice.setCostCenter(items.get(0).getCostCenter());
									   	}
									}
										
							        Map<String, String> customFields = getOcrMappedDataForCustomItems(resultJsonString);	
									for(OCRProjectFieldMapping field:ocrProject.getCustomMappings()) {
										System.out.println("OCRField :: "+field.getSkeyField()+"/"+field.getDataField());
										try {
											String value=customFields.get(field.getDataField());
											if(StringUtils.isNotBlank(value)) {
	 
												System.out.println("OCRField :: "+field.getSkeyField()+":"+value);
												PropertyDescriptor pd = new PropertyDescriptor(field.getSkeyField(), invoice.getClass());
												Method setter = pd.getWriteMethod();
												if(pd.getPropertyType().getName().equalsIgnoreCase("java.lang.String")) {
													setter.invoke(invoice,value);
												}
												else if(pd.getPropertyType().getName().equalsIgnoreCase("java.lang.Double") || pd.getPropertyType().getName().equalsIgnoreCase("double")) {
													String numericValue = value.replaceAll("[^\\d.]", "");
													if(!numericValue.isEmpty()) {
														if(field.getSkeyField().equals("totalInvoiceAmount")) {
															if(Double.valueOf(numericValue) > 0.00) {
																setter.invoke(invoice,Double.valueOf(numericValue.replace(",", "")));
															}
														}
														else {
															setter.invoke(invoice,Double.valueOf(value.replace(",", "")));
														}
													}											
												}
												else if(pd.getPropertyType().getName().equalsIgnoreCase("java.lang.Float")  || pd.getPropertyType().getName().equalsIgnoreCase("float")) {
													setter.invoke(invoice,Float.valueOf(value));
												}
												else if(pd.getPropertyType().getName().equalsIgnoreCase("java.time.ZonedDateTime")) {
													try {	
														ZonedDateTime zd=GeneralUtil.formatStringDatetoZoneDate(value, field.getDateFormat(), channel);
														setter.invoke(invoice,zd);
														}
														catch (Exception e) {
															e.printStackTrace();
														}
												}
											}
											
											 
										} catch (Exception e) {
											e.printStackTrace();
											 
										}
									}
									if(poNumber != null) {
										poAndNpoType(invoice.getPoNumber(), invoice, channel, invType, ocrProject);
									}
								}
									
								if(invoice.getInvoiceDate()!=null)
								{
									invoice.setInvoiceDate( invoice.getInvoiceDate().withHour(8).withMinute(0));
								}
								
								invoice.setStatus(InvoiceBuffer.STATUS_OCR_COMPLETED);
								invoice.setErpSync(false);
								if ("NPO".equalsIgnoreCase(invoice.getInvoiceCategory()))
								{
									if(invoice.getInvoiceitems()!=null)
									{
										for(LineItems item:invoice.getInvoiceitems())
										{
											if(item.getDebitOrCreditIndicator()==null){
												item.setDebitOrCreditIndicator("D");
											}
											item.setPer(1L);
											item.setQuantity(1.0);
										}
									}
								}
								Optional<User> user = s1UserRepository.findFirstByEmail(invoice.getRequestorEmail());
								if(user.isPresent()) {
									invoice.setRequestor(user.get().getName());
								}
								invoice = invoiceBufferRepository.save(invoice);
								if(channel.getS1SyncPath() != null && !channel.getS1SyncPath().isEmpty() 
											&& channel.getOutputType().equalsIgnoreCase(Channels.OUTPUT_SONE)) {
									com.smartdocs.s1.model.InvoiceBuffer s1Invoice = null;
																		
									if (invoice.isTraining()) {
										s1Invoice = s1invoiceBufferRepository
												.findOneBySspInvoiceReferenceNo(invoice.getSspInvoiceReferenceNo());
									} else {
										s1Invoice = s1invoiceBufferRepository
												.findOneBySspInvoiceReferenceNo(String.valueOf(invoice.getRequestId()));
									}
									if(s1Invoice != null) {
										BeanUtils.copyProperties(invoice, s1Invoice, "id");
										s1Invoice.setPaymentterms(invoice.getPaymentTerms());
										s1Invoice.setInvoiceitems(invoice.getInvoiceitems());
										if(invoice.isTraining()) {
											s1Invoice.setSspInvoiceReferenceNo(invoice.getSspInvoiceReferenceNo());
										}
										else {
											s1Invoice.setSspInvoiceReferenceNo(String.valueOf(invoice.getRequestId()));
										}
									}
									s1invoiceBufferRepository.save(s1Invoice);		
								}
								exportSocrResponse(channel,invoice);
								InvoiceBufferLog bufferLog = new InvoiceBufferLog(invoice.getId(), "Sent to OCR", "Sent",
												InvoiceBufferLog.TAG_SENT_TO_OCR, "Invoice sent to OCR");
								invoiceBufferLogRepository.save(bufferLog);
								
							}
						}
						else {
							log.info("Invoice is not processed from Socr");
							InvoiceBufferLog bufferLog = new InvoiceBufferLog(invoice.getId(), "Not Processed", "Sent",
									"Not Processed from SOCR engine", "Not Processed from SOCR engine");
							invoiceBufferLogRepository.save(bufferLog);			
						}
					}
					catch (Exception e) {
						e.printStackTrace();
					}			
			}
		}		
	}


	
	public Map<String, String> getOcrMappedDataForCustomItems(String resultJsonString) {
		try {
            Map<String, String> map = new HashMap<>();
            JSONObject jsonResponse = new JSONObject(resultJsonString);

            JSONArray headerFields = jsonResponse.getJSONArray("customFields");
            for (int i = 0; i < headerFields.length(); i++) {
                JSONObject field = headerFields.getJSONObject(i);
                String name = field.getString("name");
                String value = field.optString("value");
                
                map.put(name, value);                            
            }
            return map;
        }
        catch (Exception e) {
			// TODO: handle exception
		}
		return null;
	}

	private void exportSocrResponse(Channels channel, InvoiceBuffer invoice) throws MalformedURLException {
		String syncData = "";
		ChannelFtpConfig channelFtpConfig = channel.getChannelFtpConfig();
		if (channelFtpConfig != null && channel.getOutputType().equalsIgnoreCase(FILE_SYSTEM)) {
			syncData = formRecognizerService.getSyncData(invoice.getAbbyBatchId(), null);
			if (channel.getType().equals(Channels.CHANNEL_TYPE_NETWORK_FILE)) {
				SmbFile smbFile = new SmbFile(
						channelFtpConfig.getDataFolder()+ invoice.getFileName() + ".xml");
				try (OutputStream os = new SmbFileOutputStream(smbFile)) {
					os.write(syncData.getBytes());
				}				
				catch (Exception e) {
					log.error("Error saving file to network location", e);
				}
			}
			else if (channel.getType().equals(Channels.CHANNEL_TYPE_FTP)) {
				ChannelFtpConfig ftpConfig = channel.getChannelFtpConfig(); 
				Session session = null;
				ChannelSftp channelSftp = null;

				try {
					JSch jsch = new JSch();
					session = jsch.getSession(ftpConfig.getUsername(), ftpConfig.getHost(), ftpConfig.getPort());
					session.setPassword(ftpConfig.getPassword());

					java.util.Properties config = new java.util.Properties();
					config.put("StrictHostKeyChecking", "no");
					session.setConfig(config);
					session.connect();
					log.info("Host connected.");

					Channel ch = session.openChannel("sftp");
					ch.connect();
					channelSftp = (ChannelSftp) ch;
					log.info("SFTP channel opened and connected.");

					String remoteFilePath = ftpConfig.getInvoiceMetadataOutputFolder() + invoice.getPrimaryFileName()
							+ ".xml";

					try (InputStream is = new ByteArrayInputStream(syncData.getBytes())) {
						channelSftp.put(is, remoteFilePath);
						log.info("File successfully uploaded to: " + remoteFilePath);
					} catch (Exception e) {
						log.error("Error saving file to FTP location", e);
					}
				} catch (Exception e) {
					e.printStackTrace();
					log.error("Error in SFTP file operation", e);
				} finally {
					if (channelSftp != null) {
						channelSftp.exit();
					}
					if (session != null) {
						session.disconnect();
					}
				}
			}
		}
		
	}

	private void poAndNpoType(String poNumber, InvoiceBuffer invoice, Channels channel, InvoiceType invType, OcrProject ocrProject) {
		if (StringUtils.isNotBlank(poNumber) && s1purchaseOrderRepository
				.findByPurchaseOrderNumberAndLogicalSystem(poNumber, invoice.getLogicalSystem()).isPresent()) {
			Optional<PurchaseOrder> po = s1purchaseOrderRepository.findByPurchaseOrderNumberAndLogicalSystem(poNumber, invoice.getLogicalSystem());
			if(po.isPresent()){
				if(po.get().getShipToAddress()!=null) {
					invoice.setShipToAddress(po.get().getShipToAddress().get(0));
				}
				if(po.get().getRemitToAddress()!=null) {
					invoice.setRemitToAddress(po.get().getRemitToAddress().get(0));
					invoice.setSupplier(po.get().getRemitToAddress().get(0).getName());
				}
				
				if(po.get().getSupplierId()!=null) {
					invoice.setSupplierId(po.get().getSupplierId());
				}
				if (po.get().getPrimaryPlant() != null) {
					invoice.setPlant(po.get().getPrimaryPlant());
				}
				invoice.setPoDescription(po.get().getPoDesc());
				invoice.setPaymentTerms(po.get().getPaymentTerms());
				if(po.get().getCompanyCode()!=null) {
					invoice.setCompanyCode(po.get().getCompanyCode());
				}
				if(channel.isMetadata() && invoice.getInvoiceType() != null) {
					invoice.setInvoiceType(invoice.getInvoiceType());
				}
				else {
					invoice.setInvoiceType(invoice.getPoInvoiceType());
				}			
			}
			if(StringUtils.isNotBlank(invoice.getInvoiceType())) {
				InvoiceType getPoInvoices = s1InvoiceTypeRepository.findByName(invoice.getInvoiceType());
				if (getPoInvoices != null) {
					invoice.setInvoiceType(getPoInvoices.getName());
					invoice.setInvoiceCategory(getPoInvoices.getCategory());
					invoice.setSource("po");	
				}
			}			 
		}
		
		
		else if((invType !=null) && invType.getCategory().equals("PO")) {
			invoice.setInvoiceType(invType.getName());
			invoice.setInvoiceCategory(invType.getCategory());
		}
		
		else {
			log.info("Non Po Invoice...");
			invoice.setPoNumber(null);
			invoice.setSource("npo");
			invoice.setPaymentTerms("");
			if(channel.isMetadata() && invoice.getInvoiceType() != null) {
				invoice.setInvoiceType(invoice.getInvoiceType());
			}
			else {
				invoice.setInvoiceType(invoice.getNpoInvoiceType());
			}	
			if (StringUtils.isNotBlank(invoice.getInvoiceType())) {
				InvoiceType npoInvoices = s1InvoiceTypeRepository.findByName(invoice.getInvoiceType());
				if (npoInvoices != null) {
					invoice.setInvoiceType(npoInvoices.getName());
					invoice.setInvoiceCategory(npoInvoices.getCategory());
				}
			}
			CompanyCode code = s1CompanyCodeRepository.findOneByCompanycode(invoice.getCompanyCode());
			if(code!=null) {
				invoice.setCompanyCode(code.getCompanycode());
				if(code.getAddress()!=null) {
					invoice.setShipToAddress(code.getAddress().get(0));
				}
				List<RemitToAddress> remitToAddress = s1RemitToAddressRepository.findBySupplierId(invoice.getSupplierId());
				if(remitToAddress!=null && !remitToAddress.isEmpty()) {
					Address address = new Address();
					address.setAddress1(remitToAddress.get(0).getAddress1());
					address.setAddress2(remitToAddress.get(0).getAddress2());
					address.setAddress3(remitToAddress.get(0).getAddress3());
					address.setCity(remitToAddress.get(0).getCity());
					address.setCountry(remitToAddress.get(0).getCountry());
					address.setName(remitToAddress.get(0).getPayeeName());
					address.setState(remitToAddress.get(0).getState());
					address.setZip(remitToAddress.get(0).getZip());
					invoice.setRemitToAddress(address);
				  }
			}
			
			if(ocrProject.isGlAccountAutoCodingEnable()) {
				LineItems lineItems = getLineItemWithHighestAmount(invoice.getInvoiceitems());
				String glAccountCode = "";
				if(lineItems != null) {
					glAccountCode = lineItems.getGlAccountCode();
				}
				if(StringUtils.isNotEmpty(glAccountCode)) {
					try{ExpenseType expense = s1ExpenseTypeRepository.findByGlCode(glAccountCode);
					if(expense != null) {
						invoice.setExpenseType(expense.getName());
					}}catch(Exception ex) {
						
					}
				}
				
			}
		}

	}
	
	
	public LineItems getLineItemWithHighestAmount(List<LineItems> invoiceItems) {
		if (invoiceItems == null || invoiceItems.isEmpty()) {
			return null;
		}
		LineItems highestAmountItem = invoiceItems.get(0);
		for (LineItems item : invoiceItems) {
			if (item.getSubTotal() > highestAmountItem.getSubTotal()) {
				highestAmountItem = item;
			}
		}
		return highestAmountItem;
	}

	public List<Map<String, String>> getOcrMappedDataForLineItem(String resultJsonString) {
	    try {
	        List<Map<String, String>> lineItemList = new ArrayList<>();
	        JSONObject jsonResponse = new JSONObject(resultJsonString);

	        JSONArray lineFields = jsonResponse.optJSONArray("lineFields");
	        if(lineFields != null) {
	        	   for (int i = 0; i < lineFields.length(); i++) {
	   	            JSONObject line = lineFields.getJSONObject(i);
	   	            String lineNo = line.optString("lineNo", ""); 
	   	            String identifiedPoNo = line.optString("identifiedPoNo", "");
	   	            Map<String, String> lineMap = new HashMap<>();
	   	            lineMap.put("lineNo", lineNo); 
	   	            lineMap.put("identifiedPoNo", identifiedPoNo);

					JSONArray fields = line.getJSONArray("fields");
					for (int j = 0; j < fields.length(); j++) {
	   	                JSONObject field = fields.getJSONObject(j);
	   	                String name = field.getString("name");
	   	                String value = field.optString("value");
	   	                lineMap.put(name, value);
	   	            }
	   	            lineItemList.add(lineMap);
	   	        }
	        }

	        return lineItemList;

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return null;
	}

	public Map<String, String> getOcrMappedDataForHeaderItem(String resultJsonString) {
		try {
            Map<String, String> map = new HashMap<>();
            JSONObject jsonResponse = new JSONObject(resultJsonString);
            
            JSONArray headerFields = jsonResponse.getJSONArray("headerFields");
            for (int i = 0; i < headerFields.length(); i++) {
                JSONObject field = headerFields.getJSONObject(i);
                String name = field.getString("name");
                String value = field.optString("value");
                JSONArray barcodeArray = null;
                JSONArray poArray = null;
                if ("Barcode".equals(name)) {
                	String valueList = field.optString("valueList");
                    if(valueList != null && !valueList.isEmpty()) {
                    	barcodeArray = new JSONArray(valueList);
                    	 StringBuilder barcodeStringBuilder = new StringBuilder();
                         for (int j = 0; j < barcodeArray.length(); j++) {
                        	 
                             String barcode1 = barcodeArray.getString(j);
                             if (barcodeStringBuilder.length() > 0) {
                                 barcodeStringBuilder.append(", "); 
                             }
                             barcodeStringBuilder.append(barcode1);
                             map.put("Barcodes", barcodeStringBuilder.toString());
                         }              
                    }

                    map.put(name, value);
                    
                }    
                else if ("PurchaseOrder".equals(name)) {
                	String valueList = field.optString("valueList");
                    if(valueList != null && !valueList.isEmpty()) {
                    	poArray = new JSONArray(valueList);
                    	 StringBuilder poStringBuilder = new StringBuilder();
                         for (int j = 0; j < poArray.length(); j++) {
                        	 
                             String po = poArray.getString(j);
                             if (poStringBuilder.length() > 0) {
                            	 poStringBuilder.append(", "); 
                             }
                             poStringBuilder.append(po);
                             map.put("PurchaseOrders", poStringBuilder.toString());
                         }              
                    }

                    map.put(name, value);
                    
                }
                else {
                	map.put(name, value);
                }  
                
            }
            return map;
        }
        catch (Exception e) {
			// TODO: handle exception
		}
		return null;
	}

	public void mappingXMLTagsTOInvoiceFields(String invBuffId) {
		Optional<InvoiceBuffer> invoiceBuff = invoiceBufferRepository.findById(invBuffId);
		if (invoiceBuff.isPresent()) {
			if (StringUtils.isNotBlank(invoiceBuff.get().getOcrXML())) {
				Map<String, String> headerItems = OCRXmlUtil
						.getOcrMappedDataForHeaderItem(invoiceBuff.get().getOcrXML());
				List<Map<String, String>> linesItemsList = OCRXmlUtil
						.getOcrMappedDataForLineItem(invoiceBuff.get().getOcrXML());
				Optional<Channels> channel = channelRepository.findById(invoiceBuff.get().getChannelId());
				if (channel.isPresent()) {
					Optional<OcrProject> ocrProjectOpt = ocrProjectRepository
							.findByProjectNameOrGuid(channel.get().getOcrProject());
					if (ocrProjectOpt.isPresent()) {
						List<InvoiceBufferHField> headerFields = new ArrayList<>();
						List<InvoiceBufferLField> fields = new ArrayList<>();
						for (OCRProjectFieldMapping ocrField : ocrProjectOpt.get().getItems()) {
							if ("H".equalsIgnoreCase(ocrField.getCategory())) {
								String headerValue = headerItems.get(ocrField.getXmlField());
								if (StringUtils.isNotBlank(headerValue)) {
									InvoiceBufferHField headerField = new InvoiceBufferHField(ocrField.getDataField(),
											headerValue);
									headerFields.add(headerField);
								}
							} else if ("L".equalsIgnoreCase(ocrField.getCategory())) {
								
								for (Map<String, String> lines : linesItemsList) {
									String lineItemValue = lines.get(ocrField.getXmlField());
									if (StringUtils.isNotBlank(lineItemValue)) {
										InvoiceBufferLField field = new InvoiceBufferLField(ocrField.getDataField(),
												lineItemValue);
										fields.add(field);
									}
								}
								if(!fields.isEmpty()) {
								}
							} else {
								log.info("ocr field level category is not configured.");
							}
						}
						invoiceBuff.get().getHeaderfields().clear();
						invoiceBuff.get().getHeaderfields().addAll(headerFields);
						invoiceBuff.get().getLineItemsFields().clear();
						invoiceBuff.get().getLineItemsFields().addAll(fields);
						invoiceBuff.get().setErpSync(false);
						invoiceBufferRepository.save(invoiceBuff.get());
					} else {
						log.info("ocr field not configured");
					}
				} else {
					log.info("channel not found");
				}
			} else {
				log.info("xml not found");
			}
		} else {
			log.info("Invoice not found");
		}

	}

	public void updateInitInvoices() {
		log.info("ProcessDocumentService : updateInitInvoices {}");

		try {
			List<InvoiceBuffer> invoiceBufferList = invoiceBufferRepository.findByStatus(InvoiceBuffer.STATUS_INIT);
			InvoiceBufferLog bufferLog= new InvoiceBufferLog(null, "enters :: updateInitInvoices ", "NEW", null, "enters :: updateInitInvoices ", invoiceBufferList);
			invoiceBufferLogRepository.save(bufferLog);
			for (InvoiceBuffer invoice : invoiceBufferList) {			
				processInitInvoice(invoice);
			}
			log.info("NEW invoice read completed");

		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}

	private void processInitInvoice(InvoiceBuffer invoice) throws IOException {
		InvoiceBufferLog bufferLog = null;
		String url = "";
		bufferLog= new InvoiceBufferLog(invoice.getId(), "enters :: processInitInvoice " + invoice.getRequestId(), "NEW", null, "enters :: processInitInvoice ");
		invoiceBufferLogRepository.save(bufferLog);
		DocumentHelper document;
		Channels channel = channelRepository.findById(invoice.getChannelId()).get();
		List<DocumentHelper> documentHelpers = invoice.getAttachments();

		Optional<SmartStoreConfiguration> configuration = smartStoreConfigurationRepository.findById(invoice.getLogicalSystem());
		String ocrProjectId = channel.getOcrProject();
		OcrProject ocrProject = null;

		if (ocrProjectId != null) {
			ocrProject = ocrProjectRepository.findById(ocrProjectId).orElse(null);
		} else {
			log.warn("OCR Project ID is null for channel: {}", channel.getId());
		}

		DocumentHelper secondaryDocument = documentHelpers.stream()
				.filter(helper -> "Secondary Doc".equalsIgnoreCase(helper.getCategory())).findFirst().orElse(null);

		if(secondaryDocument != null) {
			document = secondaryDocument;
			log.info("Sending Secondary doc to OCR");
		}
		else {
			document = documentHelpers.stream().filter(helper -> "Primary Doc".equalsIgnoreCase(helper.getCategory()))
					.findFirst().orElse(null);
			log.info("Sending Primary doc to OCR");
		}
		if(document != null){
			url = documentUploadService.buildURL(configuration.get(), document.getDocumentid(), "get",null);
			log.info(url);
			URL fileUrl = new URL(url);
			try (InputStream in = fileUrl.openStream()) {
				byte[] b = readBytes(in);
				if (Channels.PROCESSOR_TYPE_OCR.equalsIgnoreCase(channel.getProcessorType()) && ocrProject != null && OcrProject.ENGINE_TYPE_FCI.equalsIgnoreCase(ocrProject.getEngineType())) {
					log.info("ocr is enabled and status is also new");
					bufferLog= new InvoiceBufferLog(invoice.getId(), "processInitInvoice :: OCR Engine type is FCI " + invoice.getRequestId(), "NEW", null, "OCR Engine type is SOCR");
					invoiceBufferLogRepository.save(bufferLog);
					abbyService.opensession(ocrProject, b, document.getFilename(), invoice);
					invoice.setStatus(InvoiceBuffer.STATUS_OCR);
					invoice.setEngineType(ocrProject.getEngineType());
					invoice.setOcrProfileId(channel.getOcrProject());

				}
				else if (Channels.PROCESSOR_TYPE_OCR.equalsIgnoreCase(channel.getProcessorType()) && ocrProject != null && OcrProject.ENGINE_TYPE_SOCR.equalsIgnoreCase(ocrProject.getEngineType())) {
					bufferLog= new InvoiceBufferLog(invoice.getId(), "processInitInvoice :: OCR Engine type is SOCR " + invoice.getRequestId(), "NEW", null, "OCR Engine type is SOCR");
					invoiceBufferLogRepository.save(bufferLog);

					if(ocrProject != null) {
						String txId = UUID.randomUUID().toString();
						String requestId = "";
						Optional<SOCRRequestData> existingRequest = socrRequestDataRepository.findByDocId(invoice.getRequestId());

						if (!existingRequest.isPresent()) {
							requestId = sequenceDao.getNextSequenceIdString(SOCRConstants.SEQUENCE_DOC_REQUEST);
						}
						else {
							log.info("not exists");
							requestId = existingRequest.get().getRequestId();
							socrRequestDataRepository.delete(existingRequest.get());
						}
//					String dirPath = createDir(txId);
//					File file = new File(dirPath, document.getFilename());
//					File originalFile = new File(dirPath, "OriginalFile_"+document.getFilename());
//
//					try(FileOutputStream fos = new FileOutputStream(file); FileOutputStream originalFos = new FileOutputStream(originalFile)) {
//
//						fos.write(b);
//						originalFos.write(b);
						try {
							int pageSize = ocrProject.getPageSize();

//						try(PDDocument doc = PDDocument.load(file);) {
//							String outputPath = socrTempFilePath + File.separator + txId + File.separator + document.getFilename();

							url = documentUploadService.buildURL(configuration.get(), document.getDocumentid(), "get",null);
							log.info(url);

							byte[] downloadUrl = downloadUrl(url);
							try(PDDocument pdDocument = PDDocument.load(downloadUrl)){

								SOCRRequestData socrRequestData = new SOCRRequestData(ocrProject.getProjectId(), requestId, txId,
										document.getFilename(), invoice.getFromEmail());

								if (pageSize == 0 || pageSize > pdDocument.getNumberOfPages()) {
									socrRequestData.setTotalPageNo(pdDocument.getNumberOfPages());
								} else {
									socrRequestData.setTotalPageNo(pageSize);
								}
								socrRequestData.setLogicalSystem(ocrProject.getLogicalSystem());
								socrRequestData.setStage(SOCRConstants.OCR_STAGE_NEW);
								socrRequestData.setProjectName(ocrProject.getProjectNameOrGuid());
								socrRequestData.setProjectId(ocrProject.getId());
								socrRequestData.setAttachment(document);
								socrRequestData.setDocId(invoice.getRequestId());
								socrRequestData.setModifiedDate(ZonedDateTime.now());
								socrRequestDataRepository.save(socrRequestData);

								invoice.setAbbyBatchId(requestId);
								invoice.setStatus(InvoiceBuffer.STATUS_OCR);
								invoice.setOcrProfileId(channel.getOcrProject());
								invoice.setEngineType(ocrProject.getEngineType());

							}
						} catch (Exception e) {
							e.printStackTrace();
						}
					}
				}
				else if(Channels.PROCESSOR_TYPE_ERP.equalsIgnoreCase(channel.getProcessorType())) {
					invoice.setStatus(InvoiceBuffer.STATUS_ERP);
				}
				else if(Channels.PROCESSOR_TYPE_MANUAL.equalsIgnoreCase(channel.getProcessorType())) {
					invoice.setStatus(InvoiceBuffer.STATUS_INPROCESS);
				}
//				else {
//					invoice.setStatus(InvoiceBuffer.STATUS_NEW);
//				}
				invoice.setErpSync(false);
				invoiceBufferRepository.save(invoice);
				if(channel.getS1SyncPath() != null && !channel.getS1SyncPath().isEmpty()
						&& channel.getOutputType().equalsIgnoreCase(Channels.OUTPUT_SONE)) {
					com.smartdocs.s1.model.InvoiceBuffer s1Invoice = null;
					if(invoice.isTraining()) {
						s1Invoice = s1invoiceBufferRepository.findOneBySspInvoiceReferenceNo(invoice.getSspInvoiceReferenceNo());
					}
					else {
						s1Invoice = s1invoiceBufferRepository.findOneBySspInvoiceReferenceNo(String.valueOf(invoice.getRequestId()));
					}
					if(s1Invoice != null) {
						s1Invoice.setAbbyBatchId(invoice.getAbbyBatchId());
						s1Invoice.setStatus(InvoiceBuffer.STATUS_OCR);
						s1Invoice.setOcrProfile(channel.getOcrProject());
						s1Invoice.setEngineType(ocrProject.getEngineType());
					}

					s1invoiceBufferRepository.save(s1Invoice);
				}
			}
			catch (Exception e) {
				e.printStackTrace();
			}
		}



	}

	private int splitPage(int splitPageNo, String outputPath, PDDocument pDocument) {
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

	private byte[] readBytes(InputStream in) throws IOException {
		try(ByteArrayOutputStream baos = new ByteArrayOutputStream()){
			byte[] buffer = new byte[1024];
			int length;
			while ((length = in.read(buffer)) != -1) {
				baos.write(buffer, 0, length);
			}
			return baos.toByteArray();
		}
	}

	public void updateInvoicesLineLevel(Long id) {
		log.info("ProcessDocumentService : updateInvoicesLineLevel {}");
		try {
			InvoiceBuffer invoiceBuffer = invoiceBufferRepository.findByRequestId(id).get();
			processInitInvoice(invoiceBuffer);
			
			log.info("Invoice read completed at line level");

		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}

	public void updateNewInvoices() {
		log.info("ProcessDocumentService : updateNewInvoices {}");
		try {
			List<InvoiceBuffer> invoiceBufferList = invoiceBufferRepository.findByStatus(InvoiceBuffer.STATUS_NEW);
			for (InvoiceBuffer invoice : invoiceBufferList) {
				processNewInvoice(invoice);
			}
			log.info("NEW invoice read completed");

		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}

	private void processNewInvoice(InvoiceBuffer invoice) throws IOException {
		Channels channel = channelRepository.findById(invoice.getChannelId()).get();
		List<DocumentHelper> documentHelpers = invoice.getAttachments();
		Optional<SmartStoreConfiguration> configuration = smartStoreConfigurationRepository.findById(invoice.getLogicalSystem());
		String url= "";
		List<DocumentHelper> attachments = new ArrayList<>();
		String invoiceDocId = null;

		for(DocumentHelper documentHelper: documentHelpers) {
			if(documentHelper.getDocumentid().equals(invoice.getInvoiceDocId())) {
				url = documentUploadService.buildURL(configuration.get(), documentHelper.getDocumentid(), "get",null);
				byte[] downloadUrl = downloadUrl(url);
				
				attachments.addAll(invoice.getAttachments());
		        try  {

					byte[] result = splitFunctionalityService.splitPDF(downloadUrl,channel.getPageSplitCount());

					documentHelper = uploadFilesToSmartStoreService.uploadMimeBodyPartToSmartStore(invoice.getLogicalSystem(), documentHelper.getFilename(),result);
					if (documentHelper != null) {
						documentHelper.setUploadedBy(channel.getUsernameId());
						documentHelper.setUploadedDate(ZonedDateTime.now());
						invoiceDocId = documentHelper.getDocumentid();
						documentHelper.setDocumentType("Invoice");
						attachments.add(documentHelper);
					}
		        }catch (Exception e) {
					e.printStackTrace();
				}
			}
		}
		invoice.setInvoiceDocId(invoiceDocId);
		invoice.getAttachments().clear();
		invoice.getAttachments().addAll(attachments);
		invoice.setStatus(InvoiceBuffer.STATUS_INIT);
		invoiceBufferRepository.save(invoice);
		
		if(channel.getS1SyncPath() != null && !channel.getS1SyncPath().isEmpty() 
				&& channel.getOutputType().equalsIgnoreCase(Channels.OUTPUT_SONE)) {
			com.smartdocs.s1.model.InvoiceBuffer s1Invoice = s1invoiceBufferRepository.findOneBySspInvoiceReferenceNo(String.valueOf(invoice.getRequestId()));
			if(s1Invoice != null) {
				s1Invoice.setInvoiceDocId(invoiceDocId);
				s1Invoice.getAttachments().clear();
				s1Invoice.getAttachments().addAll(attachments);
				s1Invoice.setStatus(InvoiceBuffer.STATUS_INIT);
			}
			
			s1invoiceBufferRepository.save(s1Invoice);
		}
	}
		        

	
	private byte[] downloadUrl(String url) throws IOException {
		URL toDownload = new URL(url);
		try (InputStream stream = toDownload.openStream();
			 ByteArrayOutputStream outputStream = new ByteArrayOutputStream()) {

			byte[] chunk = new byte[4096];
			int bytesRead;
			while ((bytesRead = stream.read(chunk)) > 0) {
				outputStream.write(chunk, 0, bytesRead);
			}
			return outputStream.toByteArray();
		} catch (IOException e) {
			e.printStackTrace();
			return new byte[0];
		}
	}
	
}

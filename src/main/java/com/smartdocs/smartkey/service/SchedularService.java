package com.smartdocs.smartkey.service;

import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.smartdocs.model.helper.Address;
import org.json.JSONObject;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.smartdocs.azureopenai.service.AzureOpenAiService;
import com.smartdocs.dto.response.JsonResponse;
import com.smartdocs.log.model.SpringJobLog;
import com.smartdocs.model.Channels;
import com.smartdocs.model.SpringJobDetail;
import com.smartdocs.model.helper.DocumentHelper;
import com.smartdocs.repository.ChannelRepository;
import com.smartdocs.repository.SpringJobLogRepository;
import com.smartdocs.repository.SpringJobRepository;
import com.smartdocs.rest.service.ExceptionLogService;
import com.smartdocs.rest.service.InvoiceBufferService;
import com.smartdocs.s1.dao.S1CommonDao;
import com.smartdocs.s1.model.Invoice;
import com.smartdocs.s1.model.InvoiceBuffer;
import com.smartdocs.s1.model.PurchaseOrder;
import com.smartdocs.s1.model.Supplier;
import com.smartdocs.s1.repository.S1InvoiceBufferRepository;
import com.smartdocs.s1.repository.S1InvoiceRepository;
import com.smartdocs.s1.repository.S1PurchaseOrderRepository;
import com.smartdocs.s1.repository.S1SupplierRepository;
import com.smartdocs.smartkey.component.MultipartReadEmailService;
import com.smartdocs.socr.model.VectorDocuments;
import com.smartdocs.socr.model.Vendor;
import com.smartdocs.socr.repository.VectorDocumentsRepository;
import com.smartdocs.socr.repository.VendorRepository;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class SchedularService {
	
	public static final String INVOICE_TRAINING = "Invoice Training";

	@Autowired
	private ExceptionLogService exceptionLogService;
	
	@Autowired
	private S1InvoiceBufferRepository s1InvoiceBufferRepository;
	
	@Autowired
	private S1PurchaseOrderRepository s1PurchaseOrderRepository;

	@Autowired
	private S1SupplierRepository s1SupplierRepository;
	
	@Autowired
	private VendorRepository vendorRepository;
	
	@Autowired
    private RestTemplate restTemplate;
	
	@Autowired
	private VectorDocumentsRepository vectorDocumentsRepository;
	
	@Value("${s1SyncPath}")
    private String s1SyncPath;
	
	@Value("${s1Sync}")
    private boolean s1Sync;
	
	@Autowired
	private AzureOpenAiService azureOpenAiService;
	
	@Autowired
	private SpringJobRepository springJobRepository;
	
	@Autowired
	private SpringJobLogRepository springJobLogRepository;
	
	@Autowired
	private S1CommonDao commonDao;
	
	@Autowired
	private S1InvoiceRepository s1InvoiceRepository;
	
	@Autowired
	private ChannelRepository channelRepository;
	
	@Autowired
	private MultipartReadEmailService multipartReadEmailService;
	
	@Autowired
	private InvoiceBufferService invoiceBufferService;
	
	@Scheduled(fixedDelay = 60000)
	public String updateOCRCompletedInvoices() {
		if(s1Sync) {	
			String st = "";
			SpringJobDetail springJobDetail = springJobRepository.findByJob(SpringJobDetail.INVOICE_CREATION);
			ZonedDateTime startTime = ZonedDateTime.now();
			log.info("JOB: updateOCRCompletedInvoices ----");
	        StringBuilder resultMessage = new StringBuilder();
			try { 
				List<InvoiceBuffer> nonProcessedInvoices=s1InvoiceBufferRepository.findByStatusAndInvoiceCreatedAndTraining();
				log.info("nonProcessedInvoices size {}",nonProcessedInvoices.size());
				for(InvoiceBuffer buffer:nonProcessedInvoices) {
					try {
						if(!buffer.isTraining()) {
							log.info("invBuffer {}",buffer);
							log.info("isTraining {} ", buffer.isTraining());
							String apiUrl1 = s1SyncPath + "/common/create/invoice/" + buffer.getId();
							HttpHeaders headers1 = new HttpHeaders();
							headers1.setContentType(MediaType.APPLICATION_JSON);
							ResponseEntity<String> response1 = restTemplate.getForEntity(apiUrl1,String.class);
							String body = response1.getBody();
							JSONObject jsonObject = new JSONObject(body);
						    String status = jsonObject.getString("status");
						    if(status.equalsIgnoreCase("success")) {
								log.info("update OCR Completed Invoices to Processed {}", buffer.getId());
						    }else {
		                        log.warn("Invoice creation failed for buffer id: {} with status: {}", buffer.getId(), status);
		                    }	
						    st = "SUCCESS";
						    SpringJobLog springJobLog = new SpringJobLog();
						    if ("SUCCESS".equals(st)) {
								springJobLog.setStatus(st);
							}
						    springJobLog.setStartTime(startTime);
							springJobLog.setEndTime(ZonedDateTime.now());
							if (springJobDetail != null) {
								springJobLog.setCronExpr(springJobDetail.getCronExpession());
								springJobLog.setType(springJobDetail.getCronType());
								springJobLog.setJobId(springJobDetail.getJobName());
							}
							springJobLog.setDateTime(ZonedDateTime.now());
							springJobLogRepository.save(springJobLog);
//							return status;
						}
					} catch (Exception ex) {
						log.error("Exception while processing invoice buffer ID {}: {}", buffer.getId(), ex.getMessage());
	                    exceptionLogService.addLog("Process OCR Completed Invoice " + buffer.getId(), ex, "updateOCRCompletedInvoices()");
	                    st = "FAILED";
//						return st;
					}
				}	
			}catch(Exception ex) {
				log.error("Exception: {}", ex.getMessage());
				ex.printStackTrace();
				exceptionLogService.addLog("Process OCR Completed Invoices", ex, "updateOCRCompletedInvoices()");
			}
	        return resultMessage.length() == 0 ? "Invoices created successfully" : resultMessage.toString();
		}
		return "";
	}

//	@Scheduled(fixedDelay = 60000)
//	public JsonResponse getPoSync() {
//		if(s1Sync) {
//			log.debug("In SchedularService(), /poSync");
//			int newPOCount = 0;
//			try {
//				List<PurchaseOrder> poList = s1PurchaseOrderRepository
//						.findPurchaseOrdersWithSyncToSOCRNullOrFalse();
//				for (PurchaseOrder s1Po : poList) {
//					com.smartdocs.socr.model.PurchaseOrder po = new com.smartdocs.socr.model.PurchaseOrder();
//					BeanUtils.copyProperties(s1Po, po);
//					purchaseOrderRepository.save(po);
//					commonDao.updatePoSyncToSocrStatus(s1Po);
//					newPOCount++;
//				}
//			} catch (Exception e) {
//				exceptionLogService.addLog("Po Data Sync", e, "Po Data Sync Error");
//			}
//			if (newPOCount == 0) {
//		        return new JsonResponse(0, JsonResponse.RESULT_SUCCESS, "PO Data already synced", JsonResponse.STATUS_200);
//		    } else {
//		    	return new JsonResponse(newPOCount, JsonResponse.RESULT_SUCCESS, "PO Data Sync Successfully",
//						JsonResponse.STATUS_200);
//		    }
//		}
//		return null;
//	}

	@Scheduled(fixedDelay = 60000)
	public JsonResponse getVendorSync() {
		if(s1Sync) {
			log.debug("In SchedularService(), /vendorSync");
			int newVendorCount = 0;
			try {
				List<Supplier> supplierList = s1SupplierRepository.findSupplierWithSyncToSOCRNullOrFalse();
				for (Supplier s1Supplier : supplierList) {
					Vendor vendor;
					Optional<Vendor> existingVendorOpt = vendorRepository.findById(s1Supplier.getId());
					Address existingAddress = null;
					String existingName2 = "";
					if (existingVendorOpt.isPresent()) {
						vendor = existingVendorOpt.get();
						existingAddress = vendor.getAddress();
						existingName2 = vendor.getName2();
					} else {
						vendor = new Vendor();
					}
					BeanUtils.copyProperties(s1Supplier, vendor,"address","name2");
					if (existingName2 != null) {
						vendor.setName2(existingName2);
					}
					Address newAddress = s1Supplier.getAddress();
					if (newAddress != null) {
						Address vendorAddress = new Address();
						BeanUtils.copyProperties(newAddress, vendorAddress);

						if (existingAddress != null && existingAddress.getAddress3() != null) {
							vendorAddress.setAddress3(existingAddress.getAddress3());
						}

						vendor.setAddress(vendorAddress);
					}
					vendorRepository.save(vendor);
					commonDao.updateVendorSyncToSocrStatus(s1Supplier);
					migrateData(vendor);
					newVendorCount++;
				}

			} catch (Exception e) {
				exceptionLogService.addLog("Vendor Data Sync", e, "Vendor Data Sync Error");
			}
			if (newVendorCount == 0) {
		        return new JsonResponse(0, JsonResponse.RESULT_SUCCESS, "Vendor Data already synced", JsonResponse.STATUS_200);
		    } else {
		    	return new JsonResponse(newVendorCount, JsonResponse.RESULT_SUCCESS, "Vendor Data Sync Successfully",
						JsonResponse.STATUS_200);
		    }
		}
		return null;
		
	}
	
	public void migrateData(Vendor vendor) {	
		try {
			String documentContent = createDocumentContent(vendor);
			VectorDocuments vectorDocument = new VectorDocuments();
			List<Double> embedding= azureOpenAiService.generateEmbedding("text-embedding-3-small", documentContent)
					.getData().get(0).getEmbedding();
			vectorDocument.setId(vendor.getId());
			vectorDocument.setDocumentName(vendor.getSupplierId());
			vectorDocument.setDocumentContent(documentContent);
			vectorDocument.setSiteId("vendor");
			vectorDocument.setDocumentId("vendor");
			vectorDocument.setPage(1); 
			vectorDocument.setEmbeddings(embedding);
			vectorDocumentsRepository.save(vectorDocument);
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		
	}
	
	private String createDocumentContent(Vendor vendor) {
		StringBuilder content = new StringBuilder();
		content.append("VendorId: ").append(vendor.getSupplierId()).append("\n");
		content.append("Vendor Name: ").append(vendor.getName()).append("\n");
		content.append("Vendor Name 2: ").append(vendor.getName2()).append("\n");
		content.append("Address: ").append(vendor.getAddress()).append("\n");
		content.append("GST: ").append(vendor.getGstNo()).append("\n");
		content.append("email: ").append(vendor.getPrimaryEmail()).append("\n");
		content.append("Phone: ").append(vendor.getPhone()).append("\n");
		if (vendor.getBankaccounts() != null) {
			content.append("BankAccounts details : ").append(vendor.getBankaccounts().toString()).append("\n");
		}

		return content.toString();
	}

	@Scheduled(fixedDelay = 120000)
	public String trainInvoices() {
		if(s1Sync) {
			log.info("JOB: trainInvoices ----");
	        StringBuilder resultMessage = new StringBuilder();
			Optional<Channels> channel = channelRepository.findByUsernameId(INVOICE_TRAINING);
			if(channel.isPresent() ) {
				try { 
					List<Invoice> trainInvoices=s1InvoiceRepository.findTop300ByHistoricalInvoiceAndTrainingStatus(true,Invoice.STATUS_NONE);
					for(Invoice invoice:trainInvoices) {
						List<DocumentHelper> attachments = new ArrayList<>();
						DocumentHelper attachment = null;

						if(invoice.getAttachments() != null && !invoice.getAttachments().isEmpty()) {
							attachment = invoice.getAttachments().get(0);
							attachment.setCategory(DocumentHelper.CATEGORY_PRIMARY);
							attachments.add(attachment);
						}
						com.smartdocs.model.InvoiceBuffer invbuffer = new com.smartdocs.model.InvoiceBuffer(channel.get(), InvoiceBuffer.STATUS_INIT, 1, attachments);
						invbuffer.setCreator(invoice.getCreator());
						invbuffer.setSupplierId(invoice.getSupplierId());
						invbuffer.setSupplier(invoice.getSupplierName());
						invbuffer.setSspInvoiceReferenceNo(String.valueOf(invoice.getSspInvoiceReferenceNo()));
						if(attachment != null) {
							invbuffer.setInvoiceDocId(attachment.getDocumentid());
							invbuffer.setOriginalInvoiceDocId(attachment.getDocumentid());
						}
						invbuffer.setLogicalSystem(channel.get().getLogicalSystem());
						invbuffer.setErpSync(false);
						invbuffer.setTagName(channel.get().getTagName());
						invbuffer.setTraining(true);
						multipartReadEmailService.dataDerivation(channel.get(), null, null, null, invbuffer);
										
						invbuffer.setRequestId(invoice.getSspInvoiceReferenceNo());
						invbuffer = invoiceBufferService.save(invbuffer);
						
						if(channel.get().getS1SyncPath() != null && !channel.get().getS1SyncPath().isEmpty() 
								&& channel.get().getOutputType().equalsIgnoreCase(Channels.OUTPUT_SONE)) {
							s1InvoiceBufferRepository.save(new InvoiceBuffer(invbuffer));
						}
						invoice.setTrainingStatus(Invoice.STATUS_COMPLETED);
						s1InvoiceRepository.save(invoice);
					}	
				}catch(Exception ex) {
					log.error("Exception: {}", ex.getMessage());
					ex.printStackTrace();
					exceptionLogService.addLog("Train Invoices", ex, "trainInvoices()");
				}
			}
	        return resultMessage.length() == 0 ? "Train Invoices successfully" : resultMessage.toString();
		}
		return "";
		
	}

}

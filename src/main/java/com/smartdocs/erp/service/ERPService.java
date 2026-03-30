package com.smartdocs.erp.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.smartdocs.dao.InvoiceBufferDao;
import com.smartdocs.dao.SequenceDao;
import com.smartdocs.erp.xml.Attachment;
import com.smartdocs.erp.xml.DataDynamicLinesContrainer;
import com.smartdocs.erp.xml.DocIdGenerationRequest;
import com.smartdocs.erp.xml.DocumentContainer;
import com.smartdocs.erp.xml.DocumentRecv;
import com.smartdocs.log.model.DocIdLog;
import com.smartdocs.log.model.ERPSyncStatus;
import com.smartdocs.model.Channels;
import com.smartdocs.model.DocIdRange;
import com.smartdocs.model.InvoiceBuffer;
import com.smartdocs.model.Region;
import com.smartdocs.model.helper.DocumentHelper;
import com.smartdocs.model.helper.InvoiceBufferDField;
import com.smartdocs.repository.ChannelRepository;
import com.smartdocs.repository.DocIdLogRepository;
import com.smartdocs.repository.DocIdRangeRepository;
import com.smartdocs.repository.InvoiceBufferRepository;
import com.smartdocs.repository.RegionRepository;
import com.smartdocs.service.util.OCRXmlUtil;
import com.smartdocs.smartkey.service.ProcessDocumentService;
import com.smartdocs.socr.model.OcrProject;
import com.smartdocs.socr.model.helper.OCRProjectFieldMapping;
import com.smartdocs.socr.repository.OcrProjectRepository;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class ERPService {
	
	@Autowired
	private InvoiceBufferRepository invoiceBufferRepository;
	
	@Autowired
	private ChannelRepository channelRepository;
	
	@Autowired
	private DocIdLogRepository docIdLogRepository;
	
	@Autowired
	private RegionRepository regionRepository;
	
	@Autowired
	private InvoiceBufferDao invoiceBufferDao;
	
	@Autowired
	private SequenceDao sequenceDao;
	
	@Autowired
	private ProcessDocumentService processDocumentService;
	
	@Autowired
	private DocIdRangeRepository docIdRangeRepository;
	
	@Autowired
	private OcrProjectRepository ocrProjectRepository;
	
	public DocumentRecv getAllDocumentsByLogicalSystem(String logicalSystem) {
		List<InvoiceBuffer> invoiceBuffer = invoiceBufferRepository.findAllByLogicalSystemAndErpSyncFalseAndStatus(logicalSystem, 
				InvoiceBuffer.STATUS_OCR_COMPLETED);
		List<DocumentContainer> docContainer = new ArrayList<>();
		for (InvoiceBuffer unsyncedDoc : invoiceBuffer) {
			Optional<Channels> channel = channelRepository.findByUsernameId(unsyncedDoc.getChannelEmail());
			Optional<OcrProject> ocrProjectOpt= Optional.empty();
			if(channel.isPresent()) {
				ocrProjectOpt= ocrProjectRepository.findById(channel.get().getOcrProject());
				
			}
			docContainer.add(convertInvoiceBufferToXML(unsyncedDoc,ocrProjectOpt));
		}
		return new DocumentRecv(docContainer);
	}
	
	private DocumentContainer convertInvoiceBufferToXML(InvoiceBuffer invoiceBuffer,Optional<OcrProject> ocrProjectOpt) {
		String refId=""+invoiceBuffer.getRequestId();
		List<Attachment> attachments = new ArrayList<>();
				
		if (invoiceBuffer.getAttachments() != null && !invoiceBuffer.getAttachments().isEmpty()) {
			for (DocumentHelper document : invoiceBuffer.getAttachments()) {
				if(document.getCategory() != null && !document.getCategory().equals(DocumentHelper.CATGEORY_SECONDARY)) {
					attachments.add(new Attachment(invoiceBuffer.getRequestId().toString(), document));
				}
			}
		}
		DocumentContainer docs=	new DocumentContainer(invoiceBuffer, attachments);
		if(ocrProjectOpt.isPresent()) {
			
			docs.HEADER_DATA=getHeaderData( refId,invoiceBuffer, ocrProjectOpt.get().getHeaderMappings());
			docs.LINE_DATA=getLineData(refId,invoiceBuffer, ocrProjectOpt.get().getLineMappings());
			docs.CUSTOM_DATA = getCustomData(refId, invoiceBuffer, ocrProjectOpt.get().getCustomMappings());
		}
		if(invoiceBuffer.getDerivefields()!=null) {
			docs.DATA=getDData(refId, invoiceBuffer.getDerivefields());
		}
		return 	docs;
	}
	
	private Map<String, String> getCustomData(String refId, InvoiceBuffer invoiceBuffer,
			List<OCRProjectFieldMapping> mapping) {
		Map<String,String> response=new HashMap<String, String>();
		Map<String, String> customField = new HashMap<>();
		response.put("REF_ID",refId);
		if(invoiceBuffer.getEngineType().equalsIgnoreCase(OcrProject.ENGINE_TYPE_SOCR)) {
			customField = processDocumentService.getOcrMappedDataForCustomItems(invoiceBuffer.getOcrXML());
		}
		if(customField!=null) {
			for (OCRProjectFieldMapping field : mapping) {
				String value = customField.get(field.getDataField());
				if (StringUtils.isNotBlank(value)) {
					if (field.getType().equalsIgnoreCase("Date")) {
						String valueWithoutHaphen = value.replace("-", "");
						response.put(field.getErp(), valueWithoutHaphen);
					} else {
						response.put(field.getErp(), value);
					}	
				}
			}
		}
		
		return response;
	}



	private Map<String,String> getDData(String refId,List<InvoiceBufferDField> derivefields){
			Map<String,String> response=new HashMap<String, String>();
			response.put("REF_ID",refId);
			for (InvoiceBufferDField field : derivefields) {
				response.put(field.getKey(), field.getValue());
			}
		
		return response;
	}
	private Map<String,String> getHeaderData(String refId,InvoiceBuffer invoiceBuffer, List<OCRProjectFieldMapping> mapping){
		Map<String,String> response=new HashMap<String, String>();
		Map<String, String> headerField = new HashMap<>();
		response.put("REF_ID",refId);
		if(invoiceBuffer.getEngineType().equalsIgnoreCase(OcrProject.ENGINE_TYPE_SOCR)) {
			headerField = processDocumentService.getOcrMappedDataForHeaderItem(invoiceBuffer.getOcrXML());
		}	
		else {
			headerField = OCRXmlUtil.getOcrMappedDataForHeaderItem(invoiceBuffer.getOcrXML());
		}
		if(headerField!=null) {
			for (OCRProjectFieldMapping field : mapping) {
				String value = headerField.get(field.getDataField());
				if (StringUtils.isNotBlank(value)) {
					if (field.getType().equalsIgnoreCase("Date")) {
						String valueWithoutHaphen = value.replace("-", "");
						response.put(field.getErp(), valueWithoutHaphen);
					} else {
						response.put(field.getErp(), value);
					}	
				}
			}
		}
		
		return response;
	}
	private List<DataDynamicLinesContrainer>  getLineData(String refId,InvoiceBuffer invoiceBuffer, List<OCRProjectFieldMapping> mapping){
		List<DataDynamicLinesContrainer>  items = new ArrayList<DataDynamicLinesContrainer>();
		List<Map<String, String>> lineField = new ArrayList<>();
		try {
			if(invoiceBuffer.getEngineType().equalsIgnoreCase(OcrProject.ENGINE_TYPE_SOCR)) {
				lineField = processDocumentService.getOcrMappedDataForLineItem(invoiceBuffer.getOcrXML());
			}	
			else {
				lineField = OCRXmlUtil.getOcrMappedDataForLineItem(invoiceBuffer.getOcrXML());
			}
			for (Map<String, String> lineItem : lineField) {
				Map<String,String> response=new HashMap<String, String>();
				response.put("REF_ID",refId);
				for (OCRProjectFieldMapping field : mapping) {
					String value = lineItem.get(field.getDataField());
					if (StringUtils.isNotBlank(value)) {
						if (field.getType().equalsIgnoreCase("Number")) {
							String valueWithoutCommas = value.replace(",", "");
							response.put(field.getErp(), valueWithoutCommas);
						} else {
							response.put(field.getErp(), value);
						}
					}
				}
				DataDynamicLinesContrainer dd=new DataDynamicLinesContrainer();
				dd.LINE_DATA=response;
				items.add(dd);
			}
		}
		catch(Exception ex) {
			ex.printStackTrace();
		}
		return items;
	}
 
	public void updateAckStatus(String refNo, String docId) {
		log.debug("refNo----------------------%%%%%%%%%%{}" , refNo);
		invoiceBufferDao.updateInvoiceBufferAck(Long.parseLong(refNo), docId);
	}
	public DocumentRecv getAllDocuments(String status) {
		List<InvoiceBuffer> invoiceBuffer = invoiceBufferRepository.findAllByStatusAndErpSyncFalse(status);
		List<DocumentContainer> docContainer = new ArrayList<>();
		for (InvoiceBuffer unsyncedDoc : invoiceBuffer) {
			
			Optional<Channels> channel = channelRepository.findById(unsyncedDoc.getChannelId());
			Optional<OcrProject> ocrProjectOpt=null;
			if(channel.isPresent()) {
				ocrProjectOpt= ocrProjectRepository.findById(channel.get().getOcrProject());
				
			}
			
			docContainer.add(convertInvoiceBufferToXML(unsyncedDoc,ocrProjectOpt));
		}
		return new DocumentRecv(docContainer);
	}



	public void generateDocId(DocIdGenerationRequest docIdGenerationRequest, String logicalSystem) throws Exception {
		Region region = regionRepository.findByName(docIdGenerationRequest.REGION);
		if (region != null) {
			Long docId = sequenceDao.getNextSequenceId(region.getDocIdRange());
			docIdGenerationRequest.DOC_ID = docId + "";
			docIdGenerationRequest.STATUS = "SUCCESS";
			docIdLogRepository.save(new DocIdLog(logicalSystem, docIdGenerationRequest.REGION, docIdGenerationRequest.PROCESS_MODE, docIdGenerationRequest.DOC_ID, docIdGenerationRequest.STATUS, ERPSyncStatus.STATUS_THICKCLIENT));	
		}	
		
	}



	public void scannerDocIds(DocIdGenerationRequest docIdGenerationRequest, String logicalSystem) {
		Optional<DocIdRange> docRangeOpt = docIdRangeRepository.findById(docIdGenerationRequest.DOCTYPE);
		if (docRangeOpt.isPresent()) {
			DocIdRange docIdRange = docRangeOpt.get();
			Long docId = sequenceDao.getNextSequenceId(docIdRange.getId());
			docIdGenerationRequest.DOC_ID = docId + "";
			docIdGenerationRequest.STATUS = "SUCCESS";
			docIdLogRepository.save(new DocIdLog(logicalSystem, docIdGenerationRequest.REGION, docIdGenerationRequest.PROCESS_MODE, docIdGenerationRequest.DOC_ID, docIdGenerationRequest.STATUS, ERPSyncStatus.STATUS_THICKCLIENT));	
		}	
		
	}

}

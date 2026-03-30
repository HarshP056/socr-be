package com.smartdocs.socr.services;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.smartdocs.model.Channels;
import com.smartdocs.model.InvoiceBuffer;
import com.smartdocs.model.helper.ChannelFieldConfig;
import com.smartdocs.model.helper.InvoiceBufferDField;
import com.smartdocs.repository.ChannelRepository;
import com.smartdocs.repository.InvoiceBufferRepository;
import com.smartdocs.service.util.GeneralUtil;
import com.smartdocs.socr.model.OcrProject;
import com.smartdocs.socr.model.SOCRRequestData;
import com.smartdocs.socr.model.SOCRResponse;
import com.smartdocs.socr.model.helper.OCRProjectFieldMapping;
import com.smartdocs.socr.model.helper.SOCRResponseField;
import com.smartdocs.socr.model.helper.SOCRResponseLineItem;
import com.smartdocs.socr.repository.OcrProjectRepository;
import com.smartdocs.socr.repository.SOCRResponseRepository;
import com.smartdocs.socr.xml.SOCRDocumentContainer;
import com.smartdocs.socr.xml.SOCRDocumentReceive;

@Service
public class XMLDownloadService {

	@Autowired
	private SOCRResponseRepository socrResponseRepository;

	@Autowired
	private OcrProjectRepository ocrProjectRepository;
	
	@Autowired
	private InvoiceBufferRepository invoiceBufferRepository;
	
	@Autowired
	private ChannelRepository channelRepository;

	public SOCRDocumentReceive getDocumentData(SOCRRequestData socrRequestData) {
		try {
			Optional<SOCRResponse> socrResponse = socrResponseRepository.findById(socrRequestData.getRequestId());
			if (socrResponse.isPresent()) {
				SOCRDocumentContainer documentContainer = createDocumentContainer(socrRequestData, socrResponse.get());
				return new SOCRDocumentReceive(Collections.singletonList(documentContainer));
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return new SOCRDocumentReceive(new ArrayList<>());
	}

	private SOCRDocumentContainer createDocumentContainer(SOCRRequestData document, SOCRResponse socrResponse) {
		SOCRDocumentContainer documentContainer = new SOCRDocumentContainer();
		documentContainer.REQUEST_ID = document.getRequestId();
		documentContainer.CREATED_BY = document.getCreatedBy();
		documentContainer.CREATED_DATE = document.getCreatedDate().toString();
		documentContainer.STATUS = document.getStage();
		documentContainer.D_DATA = getHeaderData(socrResponse.getHeaderFields(), document);
		documentContainer.LINE_DATA = getLineItems(socrResponse.getLineFields(), document);
		return documentContainer;
	}
	
	public SOCRDocumentReceive getSyncData(SOCRRequestData socrRequestData) {
		try {
			Optional<SOCRResponse> socrResponse = socrResponseRepository.findById(socrRequestData.getRequestId());
			InvoiceBuffer invoiceBuffer = invoiceBufferRepository.findByAbbyBatchId(socrRequestData.getRequestId());
			if (socrResponse.isPresent()) {
				SOCRDocumentContainer documentContainer = createDocumentContainerSyncData(socrRequestData, socrResponse.get(), invoiceBuffer);
				return new SOCRDocumentReceive(Collections.singletonList(documentContainer));
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return new SOCRDocumentReceive(new ArrayList<>());
	}

	private SOCRDocumentContainer createDocumentContainerSyncData(SOCRRequestData document, SOCRResponse socrResponse, InvoiceBuffer invoiceBuffer) {
		String channelId = invoiceBuffer.getChannelId();
		Optional<Channels> channels = channelRepository.findById(channelId);
		SOCRDocumentContainer documentContainer = new SOCRDocumentContainer();
		documentContainer.REQUEST_ID = String.valueOf(invoiceBuffer.getRequestId());
		documentContainer.CREATED_BY = document.getCreatedBy();
		documentContainer.SENDER_EMAIL = invoiceBuffer.getFromEmail();
		documentContainer.CREATED_DATE = GeneralUtil.dateFormatterWithoutZone(invoiceBuffer.getReceivedDate());
		documentContainer.STATUS = invoiceBuffer.getStatus();
		documentContainer.INVOICE_TYPE = invoiceBuffer.getInvoiceType();
		documentContainer.FILE_NAME = invoiceBuffer.getPrimaryFileName();
		documentContainer.FILE_TYPE = invoiceBuffer.getPrimaryFileType();
		documentContainer.PLANT = invoiceBuffer.getPlant();
		documentContainer.NOTES = invoiceBuffer.getNotes();
		documentContainer.DEPT = invoiceBuffer.getDepartment();
		documentContainer.PROCESS_STATION = invoiceBuffer.getProcessStation();
		documentContainer.PROCESSMODE = invoiceBuffer.getProcessMode();
		documentContainer.SGST_CGST = invoiceBuffer.getTaxFlag();
		documentContainer.COMPANYCODE = invoiceBuffer.getCompanyCode();
		documentContainer.INVOICE_CAT = invoiceBuffer.getInvoiceCategory();
		documentContainer.SMTP_ADDR = invoiceBuffer.getSmtpAddress();
		documentContainer.SMTP_ADDR1 = invoiceBuffer.getSmtpAddress1();
		documentContainer.REQUESTOR = invoiceBuffer.getRequestor();
		documentContainer.LOCATION = invoiceBuffer.getLocation();
		documentContainer.SAP_NAMESPACE = invoiceBuffer.getSapNamespace();
		documentContainer.DOCTYPE = invoiceBuffer.getDocType();
		documentContainer.D_DATA = getHeaderData(socrResponse.getHeaderFields(), document);
		documentContainer.LINE_DATA = getLineItems(socrResponse.getLineFields(), document);
		
		List<InvoiceBufferDField> derivedFields = new ArrayList<>();
		if(channels.isPresent()) {
			for (ChannelFieldConfig fieldConfig : channels.get().getFieldsConfig()) {
				String value = "";
				if (fieldConfig.getType().equals(ChannelFieldConfig.TYPE_FIXED)) {
					value = fieldConfig.getValue();
				}
				String field = fieldConfig.getField().replaceAll("([a-z])([A-Z]+)", "$1_$2").toUpperCase();

				InvoiceBufferDField derivedField = new InvoiceBufferDField(field, value);
				derivedFields.add(derivedField);
			}
			documentContainer.DATA=getDData(derivedFields);
		}
		return documentContainer;
	}

	private Map<String, String> getDData(List<InvoiceBufferDField> derivefields) {
		Map<String,String> response=new HashMap<String, String>();
		for (InvoiceBufferDField field : derivefields) {
			response.put(field.getKey(), field.getValue());
		}
	
	return response;
	}

	private List<Map<String, String>> getHeaderData(List<SOCRResponseField> socrResponseFields,
			SOCRRequestData socrRequestData) {
		List<Map<String, String>> headerData = new ArrayList<>();
		Optional<OcrProject> ocrProjectOpt = ocrProjectRepository.findById(socrRequestData.getProjectId());
		ocrProjectOpt.ifPresent(ocrProject -> {

			Map<String, String> response = new HashMap<>();
			for (OCRProjectFieldMapping ocrFieldMapping : ocrProject.getItems()) {
				String dataField = ocrFieldMapping.getDataField();
				for (SOCRResponseField socrHeaderField : socrResponseFields) {

					String content = getContentForDataField(socrHeaderField, dataField);
					if (content != null) {
						response.put(ocrFieldMapping.getErp(), content);
					}
				}

			}
			headerData.add(response);

		});
		return headerData;
	}

	private String getContentForDataField(SOCRResponseField socrHeaderField, String dataField) {
		if (socrHeaderField.getName().equalsIgnoreCase(dataField)) {
			return socrHeaderField.getValue();
		}
		return null;
	}
	
	private List<Map<String, String>> getLineItems(List<SOCRResponseLineItem> socrResponseLineItems, SOCRRequestData socrRequestData) {
		List<Map<String, String>> lineItems = new ArrayList<>();
		if(socrResponseLineItems != null) {
			ocrProjectRepository.findById(socrRequestData.getProjectId()).ifPresent(ocrProject -> {
				for (SOCRResponseLineItem socrLineItem :socrResponseLineItems) {			
					Map<String, String> dataDynamicLinesContrainer = new HashMap<>();
					for (OCRProjectFieldMapping ocrFieldMapping : ocrProject.getItems()) {	
						
						String erpField = ocrFieldMapping.getErp();
						String dataField = ocrFieldMapping.getDataField();
						setLineData(dataDynamicLinesContrainer, socrLineItem,dataField, erpField);
					}
					lineItems.add(dataDynamicLinesContrainer);
				}			
			});
		}
		return lineItems;
	}

	private void setLineData(Map<String, String> dataDynamicLinesContrainer, SOCRResponseLineItem socrLineItem,
			String dataField, String erpField) {
		if (dataField != null) {
			List<SOCRResponseField> fields = socrLineItem.getFields();
			for (SOCRResponseField socrResponseField : fields) {
				if (socrResponseField.getName().equalsIgnoreCase(dataField)) {
					if(socrResponseField.getValue() != null) {
					 dataDynamicLinesContrainer.put(erpField, socrResponseField.getValue());
					}
				}
			}
		}
	}


}

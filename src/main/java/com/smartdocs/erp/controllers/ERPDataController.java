package com.smartdocs.erp.controllers;

import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringReader;
import java.io.StringWriter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.context.request.ServletWebRequest;

import com.smartdocs.erp.service.ERPService;
import com.smartdocs.erp.service.ERPSyncLogService;
import com.smartdocs.erp.service.TokenProviderService;
import com.smartdocs.erp.xml.DocIdGenerationRequest;
import com.smartdocs.erp.xml.DocumentAck;
import com.smartdocs.erp.xml.DocumentAckDataXml;
import com.smartdocs.erp.xml.DocumentRecv;
import com.smartdocs.log.model.ERPSyncData;
import com.smartdocs.log.model.ERPSyncStatus;
import com.smartdocs.rest.service.ExceptionLogService;
import com.smartdocs.socr.services.PurchaseOrderService;
import com.smartdocs.socr.services.VendorService;
import com.smartdocs.socr.xml.PODataDispatch;
import com.smartdocs.socr.xml.PurchaseOrderData;
import com.smartdocs.socr.xml.SupplierData;
import com.smartdocs.socr.xml.SupplierDispatch;

import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.Marshaller;
import jakarta.xml.bind.Unmarshaller;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Tag(name = "erp-data-rest-api")
@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping(value = "/erp")
public class ERPDataController {

	@Autowired
	private ERPService erpService;
	
	@Autowired
	private ExceptionLogService exceptionLogService;
	
	@Autowired
	private ERPSyncLogService erpSyncLogService;
	
	@Autowired 
	private TokenProviderService tokenProviderService;
	
	@Autowired
	private VendorService vendorService;
	
	@Autowired
	private PurchaseOrderService purchaseOrderService;
	
	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Basic appId:appSecret")
	@GetMapping(value = "/sync-invoice",  produces = MediaType.APPLICATION_XML_VALUE)
	public DocumentRecv getInvoiceBufferDocument(HttpServletRequest request, HttpServletResponse response) {
		log.debug("In getInvoiceBufferDocument(), /acknowledgment/sync");
		boolean tokenflag = tokenProviderService.tokenValidation(request);
		if (tokenflag) {
			DocumentRecv respx= erpService.getAllDocumentsByLogicalSystem(tokenProviderService.getLogicalSystem());
			try {
				JAXBContext jaxbContext = JAXBContext.newInstance(DocumentRecv.class);
				Marshaller jaxbMarshaller = jaxbContext.createMarshaller();
				StringWriter sw = new StringWriter();
				jaxbMarshaller.marshal(respx, sw);
				String xmlResponse = sw.toString();
				erpSyncLogService.saveERPxml(tokenProviderService.getLogicalSystem(),xmlResponse, ERPSyncStatus.INVOICE, ERPSyncStatus.SYNC, ERPSyncData.PORTAL_TO_ERP, ERPSyncData.OK,null);
			} catch (Exception e) {
				addLog("EDCSYNINV", e, request);
				log.error("Ex {}",e);
			}
			return respx;
		}
		return null;
	}
	
	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Basic appId:appSecret")
	@PostMapping(value = "/sync/ack", consumes = MediaType.APPLICATION_XML_VALUE)
	public String ackDocuments(HttpServletRequest request, HttpServletResponse response, @RequestBody String body)
			{
		log.debug("In ackDocuments(), /erp/sync/ack");
		String resp = "";
		String error = "";
		boolean tokenflag = tokenProviderService.tokenValidation(request);
		if (tokenflag) {
			try {
				log.debug("Body: {}", body);
				body = body.replaceAll("[^\\x20-\\x7e]", "");
				body = body.replace("%20", " ");
				body = body.replaceAll(">\\s+<", "><");
				JAXBContext context = JAXBContext.newInstance(DocumentAck.class);
				Unmarshaller un = context.createUnmarshaller();
				StringReader reader = new StringReader(body);
				DocumentAck docAck = (DocumentAck) un.unmarshal(reader);
				if (docAck != null && docAck.DOCUMENT_ACK != null) {
					for (DocumentAckDataXml docAckXml : docAck.DOCUMENT_ACK) {
						log.debug(docAckXml.refno);
						erpService.updateAckStatus(docAckXml.refno, docAckXml.docId);
					}
				}
				resp = ERPSyncData.OK;
				erpSyncLogService.saveERPxml(tokenProviderService.getLogicalSystem(),body, ERPSyncStatus.INVOICE, ERPSyncStatus.ACK, ERPSyncData.ERP_TO_PORTAL, resp,null);			
			} catch (Exception ex) {
				ex.printStackTrace();
				StringWriter sw = new StringWriter();
				PrintWriter pw = new PrintWriter(sw);
				ex.printStackTrace(pw);
				error = sw.toString();
				resp = ERPSyncData.INVALID_XML_FORMAT_ERROR;
				addLog("EADCSWSYQ", ex, request);
				erpSyncLogService.saveERPxml(tokenProviderService.getLogicalSystem(),body, ERPSyncStatus.INVOICE, ERPSyncStatus.ACK, ERPSyncData.ERP_TO_PORTAL, resp,error);
				return resp;
			}
			return resp;
		} else
			return null;
	}
		
	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Basic appId:appSecret")
	@PostMapping(value = "/generate-docId", consumes = MediaType.APPLICATION_XML_VALUE, produces = MediaType.APPLICATION_XML_VALUE)
	public DocIdGenerationRequest generateDocId(HttpServletRequest request, HttpServletResponse response, @RequestBody String body) {
		log.debug("Generate Doc Id ");
		String resp = "";
		String error = "";
		DocIdGenerationRequest docIdGenerationRequest = null;
		boolean tokenflag = tokenProviderService.tokenValidation(request);
		if (tokenflag) {
			try {
				log.debug("Body: {}", body);
				body = body.replaceAll("[^\\x20-\\x7e]", "");
				body = body.replace("%20", " ");
				body = body.replaceAll(">\\s+<", "><");
				JAXBContext context = JAXBContext.newInstance(DocIdGenerationRequest.class);
				Unmarshaller un = context.createUnmarshaller();
				StringReader reader = new StringReader(body);
				
				erpSyncLogService.saveERPxml(tokenProviderService.getLogicalSystem(),body, ERPSyncStatus.DOC_ID_GEN, ERPSyncStatus.SYNC, ERPSyncData.ERP_TO_PORTAL, ERPSyncData.OK,null);
				
				docIdGenerationRequest = (DocIdGenerationRequest) un.unmarshal(reader);
				if (docIdGenerationRequest != null) {
					erpService.generateDocId(docIdGenerationRequest, tokenProviderService.getLogicalSystem());
				}
				erpSyncLogService.saveERPxml(tokenProviderService.getLogicalSystem(),"<DOC_ID>"+docIdGenerationRequest.DOC_ID+"</DOC_ID>", ERPSyncStatus.DOC_ID_GEN, ERPSyncStatus.SYNC, ERPSyncData.PORTAL_TO_ERP, ERPSyncData.OK,null);
				
			} catch (Exception ex) {
				ex.printStackTrace();
				StringWriter sw = new StringWriter();
				PrintWriter pw = new PrintWriter(sw);
				ex.printStackTrace(pw);
				error = sw.toString();
				resp = ERPSyncData.INVALID_XML_FORMAT_ERROR;
				addLog("EFRADCSWS", ex, request);
				erpSyncLogService.saveERPxml(tokenProviderService.getLogicalSystem(),body, ERPSyncStatus.DOC_ID_GEN, ERPSyncStatus.SYNC, ERPSyncData.ERP_TO_PORTAL, resp,
						error);
				docIdGenerationRequest = new DocIdGenerationRequest();
				docIdGenerationRequest.STATUS = "FAILED";
				return docIdGenerationRequest;
			}
			
			return docIdGenerationRequest;
		} else
			return null;
		
	}
	
	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Basic appId:appSecret")
	@PostMapping(value = "/generate/docIds", consumes = MediaType.APPLICATION_XML_VALUE, produces = MediaType.APPLICATION_XML_VALUE)
	public DocIdGenerationRequest scannerDocIds(HttpServletRequest request, HttpServletResponse response, @RequestBody String body) {
		log.debug("Generate Doc Id ");
		String resp = "";
		String error = "";
		DocIdGenerationRequest docIdGenerationRequest = null;
		boolean tokenflag = tokenProviderService.tokenValidation(request);
		if (tokenflag) {
			try {
				log.debug("Body: {}", body);
				body = body.replaceAll("[^\\x20-\\x7e]", "");
				body = body.replace("%20", " ");
				body = body.replaceAll(">\\s+<", "><");
				JAXBContext context = JAXBContext.newInstance(DocIdGenerationRequest.class);
				Unmarshaller un = context.createUnmarshaller();
				StringReader reader = new StringReader(body);
				
				erpSyncLogService.saveERPxml(tokenProviderService.getLogicalSystem(),body, ERPSyncStatus.SCANNER_DOC_ID_GEN, ERPSyncStatus.SYNC, ERPSyncData.ERP_TO_PORTAL, ERPSyncData.OK,null);
				
				docIdGenerationRequest = (DocIdGenerationRequest) un.unmarshal(reader);
				if (docIdGenerationRequest != null) {
					erpService.scannerDocIds(docIdGenerationRequest, tokenProviderService.getLogicalSystem());
				}
				erpSyncLogService.saveERPxml(tokenProviderService.getLogicalSystem(),"<DOC_ID>"+docIdGenerationRequest.DOC_ID+"</DOC_ID>", ERPSyncStatus.SCANNER_DOC_ID_GEN, ERPSyncStatus.SYNC, ERPSyncData.PORTAL_TO_ERP, ERPSyncData.OK,null);
				
			} catch (Exception ex) {
				ex.printStackTrace();
				StringWriter sw = new StringWriter();
				PrintWriter pw = new PrintWriter(sw);
				ex.printStackTrace(pw);
				error = sw.toString();
				resp = ERPSyncData.INVALID_XML_FORMAT_ERROR;
				addLog("EKSFRADCSW", ex, request);
				erpSyncLogService.saveERPxml(tokenProviderService.getLogicalSystem(),body, ERPSyncStatus.SCANNER_DOC_ID_GEN, ERPSyncStatus.SYNC, ERPSyncData.ERP_TO_PORTAL, resp,
						error);
				docIdGenerationRequest = new DocIdGenerationRequest();
				docIdGenerationRequest.STATUS = "FAILED";
				return docIdGenerationRequest;
			}
			
			return docIdGenerationRequest;
		} else
			return null;
		
	}
	
	public String addLog(String errorCode, Exception ex, HttpServletRequest request) {
		ex.printStackTrace();
		StringWriter sw = new StringWriter();
		PrintWriter pw = new PrintWriter(sw);
		ex.printStackTrace(pw);

		String errorLog = sw.toString();

		String uri = ((ServletWebRequest) request).getRequest().getRequestURI();
		log.error(uri , ":{}", ex.getMessage());
		log.error(errorLog);
		return exceptionLogService.addLog(ex.getMessage(), uri, null, errorCode, errorLog);

	}
	
	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Basic appId:appSecret")
	@PostMapping(value = "/syncVendor")
	public String postSuppliers(@RequestBody String body, HttpServletRequest request, HttpServletResponse response)
			throws IOException {
		log.info("/erp/syncVendor..");
		boolean tokenflag = tokenProviderService.tokenValidation(request);
		if (tokenflag) {
			String resp = "";
			String error = "";
			try {
				body = body.replaceAll("[^\\x20-\\x7e]", "");
				body = body.replace("%20", " ");
				body = body.replaceAll(">\\s+<", "><");
				JAXBContext jaxbContext = JAXBContext.newInstance(SupplierDispatch.class);
				Unmarshaller unmarshaller = jaxbContext.createUnmarshaller();
				StringReader reader = new StringReader(body);
				SupplierDispatch sd = (SupplierDispatch) unmarshaller.unmarshal(reader);

		        if (sd != null && sd.SUPPLR_DATA != null) {
					for (SupplierData supplData : sd.SUPPLR_DATA) {
						vendorService.createSupplier(supplData, tokenProviderService.getLogicalSystem());
					}
		        }
		        resp = ERPSyncData.OK;
				erpSyncLogService.saveERPxml(tokenProviderService.getLogicalSystem(),body, ERPSyncStatus.VENDOR, ERPSyncStatus.SYNC, ERPSyncData.ERP_TO_PORTAL, resp,null);			

			} catch (Exception ex) {
				ex.printStackTrace();
				StringWriter sw = new StringWriter();
				PrintWriter pw = new PrintWriter(sw);
				ex.printStackTrace(pw);
				error = sw.toString();
				resp = ERPSyncData.INVALID_XML_FORMAT_ERROR;
				addLog("EISFRADCST", ex, request);
				erpSyncLogService.saveERPxml(tokenProviderService.getLogicalSystem(),body, ERPSyncStatus.VENDOR, ERPSyncStatus.SYNC ,ERPSyncData.ERP_TO_PORTAL, resp, error);
				return resp;
			}
			return resp;
		} else
			return null;
	}
	
	@Parameter(name = "Authorization", description = "Access Token", required = true, allowEmptyValue = false, in = ParameterIn.HEADER,  example = "Basic appId:appSecret")
	@PostMapping(value = "/syncPo")
	public String postPurchaseOrder(@RequestBody String body, HttpServletRequest request, HttpServletResponse response)
			throws IOException {
		log.info("/erp/syncPo");
		String resp = "";
		String error = "";
		boolean tokenflag = tokenProviderService.tokenValidation(request);
		if (tokenflag) {
			try {
				body = body.replaceAll("[^\\x20-\\x7e]", "");
				body = body.replace("%20", " ");
				body = body.replaceAll(">\\s+<", "><");

				JAXBContext jaxbContext = JAXBContext.newInstance(PODataDispatch.class);
				Unmarshaller unmarshaller = jaxbContext.createUnmarshaller();

				StringReader reader = new StringReader(body);
				PODataDispatch xml = (PODataDispatch) unmarshaller.unmarshal(reader);

				if (xml != null && xml.PO_DATA != null) {
					for (PurchaseOrderData po : xml.PO_DATA) {
						purchaseOrderService.createPoUsingPoData(po,tokenProviderService.getLogicalSystem());
					}
				}
				resp = ERPSyncData.OK;
				erpSyncLogService.saveERPxml(tokenProviderService.getLogicalSystem(),body, ERPSyncStatus.PO, ERPSyncStatus.SYNC, ERPSyncData.ERP_TO_PORTAL, resp,null);			
			}catch (Exception ex) {
				ex.printStackTrace();
				StringWriter sw = new StringWriter();
				PrintWriter pw = new PrintWriter(sw);
				ex.printStackTrace(pw);
				error = sw.toString();
				resp = ERPSyncData.INVALID_XML_FORMAT_ERROR;
				addLog("EGBSFRADC", ex, request);
				erpSyncLogService.saveERPxml(tokenProviderService.getLogicalSystem(),body, ERPSyncStatus.PO, ERPSyncStatus.SYNC ,ERPSyncData.ERP_TO_PORTAL, resp, error);
				return resp;
			}
			return resp;
		} else
			return null;
	}

}

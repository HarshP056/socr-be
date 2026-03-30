package com.smartdocs.socr.controllers;

import java.io.IOException;
import java.io.InputStream;
import java.io.StringReader;
import java.nio.charset.StandardCharsets;
import java.util.List;

import com.smartdocs.s1.model.PurchaseOrder;
import org.json.JSONArray;
import org.json.JSONException;
import org.springframework.data.domain.Page;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.smartdocs.dto.response.JsonResponse;
import com.smartdocs.smartkey.service.SchedularService;
import com.smartdocs.socr.dto.PurchaseOrderDto;
import com.smartdocs.socr.dto.VendorDto;
import com.smartdocs.socr.model.ConditionalMapping;
import com.smartdocs.socr.model.Vendor;
import com.smartdocs.socr.services.ConditionalMappingService;
import com.smartdocs.socr.services.PurchaseOrderService;
import com.smartdocs.socr.services.VendorService;
import com.smartdocs.socr.xml.PODataDispatch;
import com.smartdocs.socr.xml.PurchaseOrderData;
import com.smartdocs.socr.xml.SupplierData;
import com.smartdocs.socr.xml.SupplierDispatch;

import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.Unmarshaller;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Tag(name = "DataBrowser-controller")
@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/dataBrowser")
@RequiredArgsConstructor
public class DataBroweserController {
	
	private final VendorService vendorService;
	private final PurchaseOrderService purchaseOrderService;
	private final ConditionalMappingService conditionalMappingService;
	private final SchedularService schedularService;

	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN')")
	@PostMapping(value = "/conditionalmapping")
	public JsonResponse createMapping(@RequestBody ConditionalMapping mapping) {
		return conditionalMappingService.create(mapping);
	}
	
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN')")
	@PutMapping(value = "/conditionalmapping/{id}")
	public JsonResponse updateMapping(@PathVariable("id") String id, @RequestBody ConditionalMapping mapping) {
		return conditionalMappingService.update(mapping, id);
	}
	
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN') or hasRole('COMPANY_USER')")
	@GetMapping(value = "/conditionalmapping/{id}")
	public JsonResponse getMapping(@PathVariable("id") String id) {
		return conditionalMappingService.get(id);
	}
	
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN')")
	@DeleteMapping(value = "/conditionalmapping/{id}")
	public JsonResponse deleteMapping(@PathVariable("id") String id) {
		return conditionalMappingService.remove(id);
	}
	
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN') or hasRole('COMPANY_USER')")
	@GetMapping("/conditionalmapping")
	public Page<ConditionalMapping> getMappings(
			@RequestParam(name = "logicalSystem", required = false) String logicalSystem,
			@RequestParam(name = "order") String orderBy, @RequestParam(name = "page") int page,
			@RequestParam(name = "limit") int size) {

		return conditionalMappingService.getPage(orderBy, page - 1, size, logicalSystem);
	}
	
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN')")
	@PostMapping(value = "/vendor")
	public JsonResponse createVendor(@RequestBody VendorDto vendorDto) {
		return vendorService.createVendor(vendorDto);
	}

	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN')")
	@PutMapping(value = "/vendor/{id}")
	public JsonResponse updateVendor(@PathVariable("id") String id, @RequestBody VendorDto vendorDto) {
		return vendorService.updateVendor(vendorDto, id);
	}

	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN') or hasRole('COMPANY_USER')")
	@GetMapping(value = "/vendor/{id}")
	public JsonResponse getVendor(@PathVariable("id") String id) {
		return vendorService.getVendor(id);
	}

	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN') or hasRole('COMPANY_USER')")
	@GetMapping(value = "/vendorById/{id}")
	public JsonResponse getVendorBySupplierId(@PathVariable("id") String id) {
		return vendorService.getVendorBySupplierId(id);
	}

	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN')")
	@DeleteMapping(value = "/vendor/{id}")
	public JsonResponse deleteVendor(@PathVariable("id") String id) {
		return vendorService.removeVendor(id);
	}

	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN') or hasRole('COMPANY_USER')")
	@GetMapping("/vendor")
	public Page<Vendor> getVendors(@RequestParam(name = "name", required = false) String name,
			@RequestParam(name = "supplierId", required = false) String supplierId,
			@RequestParam(name = "logicalSystem", required = false) String logicalSystem,
			@RequestParam(name = "order") String orderBy, @RequestParam(name = "page") int page,
			@RequestParam(name = "limit") int size) {

		return vendorService.getVendors(orderBy, page - 1, size, supplierId, name,logicalSystem);
	}
	
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN')")
	@PostMapping(value = "/upload/vendor/{logicalSystem}")
	public JsonResponse uploadVendorContactsPages(@RequestPart("file") MultipartFile multipartFile, @PathVariable("logicalSystem") String logicalSystem) throws IOException, JSONException {
		try {
			String fileType = multipartFile.getOriginalFilename().split("[.]")[1];
            log.info("type :" + fileType);
            if (fileType.equalsIgnoreCase("xls") || fileType.equalsIgnoreCase("xlsx")) {
            	InputStream inputStream = multipartFile.getInputStream();
            	List<VendorDto> vendors = vendorService.convertExcelDataToVendor(inputStream, logicalSystem);
            	return new JsonResponse(vendors, JsonResponse.RESULT_SUCCESS,"File uploaded successfully.", JsonResponse.STATUS_200);
            }else if(fileType.equalsIgnoreCase("xml")) {
				try {			        
			        String xmlData = new String(multipartFile.getBytes(), StandardCharsets.UTF_8);
			        xmlData = xmlData.replaceAll("[^\\x20-\\x7e]", "");
			        xmlData = xmlData.replaceAll("%20", " ");
			        xmlData = xmlData.replaceAll(">\\s+<", "><");
			        JAXBContext jaxbContext = JAXBContext.newInstance(SupplierDispatch.class);
			        Unmarshaller unmarshaller = jaxbContext.createUnmarshaller();
			        StringReader reader = new StringReader(xmlData);
			        SupplierDispatch xml = (SupplierDispatch) unmarshaller.unmarshal(reader);
			        
			        if (xml != null && xml.SUPPLR_DATA != null) {
			            for (SupplierData supplData : xml.SUPPLR_DATA) {
			                vendorService.createSupplier(supplData, logicalSystem);
			            }
			        }
					return new JsonResponse(JsonResponse.RESULT_SUCCESS, "File uploaded successfully.",JsonResponse.STATUS_200);
			    } catch (Exception e) {
			        e.printStackTrace();		      
			    }
			}	
            else {
            	return new JsonResponse(JsonResponse.RESULT_FAILED, "Invalid file.",JsonResponse.STATUS_500);
            }
		} catch (Exception e) {
			e.printStackTrace();
		}
		return new JsonResponse(JsonResponse.RESULT_FAILED, JsonResponse.STATUS_500);
	}
	
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN')")
	@PostMapping(value = "/purchaseOrder")
	public JsonResponse createPurchaseOrder(@RequestBody PurchaseOrderDto purchaseOrderDto) {
		return purchaseOrderService.createPurchaseOrder(purchaseOrderDto);
	}

	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN')")
	@PutMapping(value = "/purchaseOrder/{id}")
	public JsonResponse updatePurchaseOrder(@PathVariable("id") String id, @RequestBody PurchaseOrderDto purchaseOrderDto) {
		return purchaseOrderService.updatePurchaseOrder(purchaseOrderDto, id);
	}

	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN') or hasRole('COMPANY_USER')")
	@GetMapping(value = "/purchaseOrder/{id}")
	public JsonResponse getPurchaseOrder(@PathVariable("id") String id) {
		return purchaseOrderService.getPurchaseOrder(id);
	}

	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN')")
	@DeleteMapping(value = "/purchaseOrder/{id}")
	public JsonResponse deletePurchaseOrder(@PathVariable("id") String id) {
		return purchaseOrderService.removePurchaseOrder(id);
	}

	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN') or hasRole('COMPANY_USER')")
	@GetMapping("/purchaseOrder")
	public Page<PurchaseOrder> getPurchaseOrder(
			@RequestParam(name = "purchaseOrderNumber", required = false) String purchaseOrderNumber,
			@RequestParam(name = "logicalSystem", required = false) String logicalSystem,
			@RequestParam(name = "order") String orderBy, @RequestParam(name = "page") int page,
			@RequestParam(name = "limit") int size) {

		return purchaseOrderService.getPurchaseOrders(orderBy, page - 1, size, purchaseOrderNumber,logicalSystem);
	}
	
	@PreAuthorize("hasRole('SUPER_ADMIN') or hasRole('SYSTEM_ADMIN') or hasRole('BUSINESS_ADMIN')")
	@PostMapping(value = "/upload/purchaseOrder/{logicalSystem}")
	public JsonResponse uploadPurchaseOrder(@RequestPart("file") MultipartFile multipartFile, @PathVariable("logicalSystem") String logicalSystem)
			throws IOException, JSONException {
		try {
			String fileName = multipartFile.getOriginalFilename();
			String fileType = fileName.substring(fileName.lastIndexOf(".") + 1);

			log.info("type :" + fileType);
			if (fileType.equalsIgnoreCase("xls") || fileType.equalsIgnoreCase("xlsx")) {
				InputStream inputStream = multipartFile.getInputStream();
				List<PurchaseOrderDto> purchaseOrders = purchaseOrderService.convertExcelDataToPurchaseOrder(inputStream, logicalSystem);
				return new JsonResponse(purchaseOrders, JsonResponse.RESULT_SUCCESS, "File uploaded successfully.",JsonResponse.STATUS_200);
			}
			else if(fileType.equalsIgnoreCase("xml")) {
				try {			        
			        String xmlData = new String(multipartFile.getBytes(), StandardCharsets.UTF_8);
			        xmlData = xmlData.replaceAll("[^\\x20-\\x7e]", "");
			        xmlData = xmlData.replaceAll("%20", " ");
			        xmlData = xmlData.replaceAll(">\\s+<", "><");
			        JAXBContext jaxbContext = JAXBContext.newInstance(PODataDispatch.class);
			        Unmarshaller unmarshaller = jaxbContext.createUnmarshaller();
			        StringReader reader = new StringReader(xmlData);
			        PODataDispatch xml = (PODataDispatch) unmarshaller.unmarshal(reader);
			        if (xml != null && xml.PO_DATA != null) {
			            for (PurchaseOrderData po : xml.PO_DATA) {
			                purchaseOrderService.createPoUsingPoData(po, logicalSystem);
			            }
			        }
					return new JsonResponse(JsonResponse.RESULT_SUCCESS, "File uploaded successfully.",JsonResponse.STATUS_200);
			    } catch (Exception e) {
			        e.printStackTrace();		      
			    }
			}
			else if(fileType.equalsIgnoreCase("json")) {
		        String jsonString = new String(multipartFile.getBytes());
		        jsonString = purchaseOrderService.convertNonStandardTypes(jsonString);		        
	            JSONArray jsonArray = new JSONArray(jsonString);
	            purchaseOrderService.processJSONArray(jsonArray, logicalSystem);
				return new JsonResponse(JsonResponse.RESULT_SUCCESS, "File uploaded successfully.",JsonResponse.STATUS_200);	        
			}
			else {
				return new JsonResponse(JsonResponse.RESULT_FAILED, "Invalid file.", JsonResponse.STATUS_500);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return new JsonResponse(JsonResponse.RESULT_FAILED, JsonResponse.STATUS_500);
	}
	
//	@GetMapping(value = "/poSync")
//	public JsonResponse getPoSync() {
//		return schedularService.getPoSync();
//	}
	
	@GetMapping(value = "/vendorSync")
	public JsonResponse getVendorSync() {
		return schedularService.getVendorSync();
	}
}

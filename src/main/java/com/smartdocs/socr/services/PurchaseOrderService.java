package com.smartdocs.socr.services;

import java.io.IOException;
import java.io.InputStream;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import com.smartdocs.s1.dao.S1PurchaseOrderDao;
import com.smartdocs.s1.repository.S1PurchaseOrderRepository;
import com.smartdocs.socr.model.PurchaseOrder;
import com.smartdocs.socr.repository.PurchaseOrderRepository;
import org.apache.commons.lang3.StringUtils;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Row.MissingCellPolicy;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.bson.Document;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.stereotype.Service;

import com.smartdocs.dto.response.JsonResponse;
import com.smartdocs.service.util.GeneralUtil;
import com.smartdocs.service.util.Mapper;
import com.smartdocs.socr.dao.PurchaseOrderDao;
import com.smartdocs.socr.dto.PurchaseOrderDto;
import com.smartdocs.socr.xml.ErrorResponse;
import com.smartdocs.socr.xml.PurchaseOrderData;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class PurchaseOrderService {

	@Autowired
	private PurchaseOrderRepository purchaseOrderRepository;

	@Autowired
	private S1PurchaseOrderRepository s1PurchaseOrderRepository;

	@Autowired
	private PurchaseOrderDao purchaseOrderDao;

	@Autowired
	private S1PurchaseOrderDao s1PurchaseOrderDao;
	
	@Autowired
	private MongoTemplate mongoTemplate;
		
	public JsonResponse createPurchaseOrder(PurchaseOrderDto purchaseOrderDto) {

		PurchaseOrder purchaseOrder = new PurchaseOrder(purchaseOrderDto);
		purchaseOrderRepository.save(purchaseOrder);
		return new JsonResponse(purchaseOrder, JsonResponse.RESULT_SUCCESS, "PO created successfully.",
				JsonResponse.STATUS_201);
	}

	public JsonResponse getPurchaseOrder(String id) {
		com.smartdocs.s1.model.PurchaseOrder purchaseOrder = s1PurchaseOrderRepository.findById(id).orElse(null);
		if (purchaseOrder == null) {
			return new JsonResponse(JsonResponse.RESULT_FAILED, "PO not found.", JsonResponse.STATUS_404);
		}
		return new JsonResponse(purchaseOrder, JsonResponse.RESULT_SUCCESS, "PO found.", JsonResponse.STATUS_200);
	}

	public JsonResponse removePurchaseOrder(String id) {
		Optional<PurchaseOrder> purchaseOrder = purchaseOrderRepository.findById(id);

		if (purchaseOrder.isPresent()) {
			purchaseOrderRepository.delete(purchaseOrder.get());
			return new JsonResponse(JsonResponse.RESULT_SUCCESS, "PO deleted successfully.", JsonResponse.STATUS_200);
		}
		return new JsonResponse(JsonResponse.RESULT_FAILED, "PO not found.", JsonResponse.STATUS_404);
	}

	public JsonResponse updatePurchaseOrder(PurchaseOrderDto purchaseOrderDto, String id) {
		if (purchaseOrderRepository.existsById(id) && purchaseOrderDto != null) {
			PurchaseOrder purchaseOrder = new PurchaseOrder();
			BeanUtils.copyProperties(purchaseOrderDto, purchaseOrder);
			purchaseOrder.setId(id);
			purchaseOrderRepository.save(purchaseOrder);
			return new JsonResponse(JsonResponse.RESULT_SUCCESS, JsonResponse.STATUS_200);
		}
		return new JsonResponse(JsonResponse.RESULT_FAILED, "PO Id not found.", JsonResponse.STATUS_400);
	}

	public Page<com.smartdocs.s1.model.PurchaseOrder> getPurchaseOrders(String orderBy, int page, int size, String purchaseOrderNumber, String logicalSystem) {

		Map<String, Object> queryParam = new HashMap<>();

		if (!StringUtils.isBlank(purchaseOrderNumber)) {
			queryParam.put("purchaseOrderNumber", purchaseOrderNumber);
		}
		if (!StringUtils.isBlank(logicalSystem)) {
			queryParam.put("logicalSystem", logicalSystem);
		}

		Pageable pageable = GeneralUtil.getSortPageRequest(orderBy, page, size);
		return s1PurchaseOrderDao.findAllPurchase(queryParam, pageable);

	}

	public List<PurchaseOrderDto> convertExcelDataToPurchaseOrder(InputStream inputStream, String logicalSystem) throws IOException {
		
		log.info("--------converting FileToJson-------");
		XSSFWorkbook excelWorkBook = new XSSFWorkbook(inputStream);
		List<PurchaseOrderDto> jsonString = null;
		int totalSheetNumber = excelWorkBook.getNumberOfSheets();
		if (totalSheetNumber > 0) {
			Sheet sheet = excelWorkBook.getSheetAt(0);
			if (sheet != null) {
				String sheetName = sheet.getSheetName();
				if (sheetName != null && sheetName.length() > 0) {
					List<List<String>> sheetDataTable = getSheetDataList(sheet);
					jsonString = getPOJSONStringFromList(sheetDataTable,logicalSystem);
					createPO(jsonString);
				}
			}
		}
		excelWorkBook.close();

		return jsonString;
	}
	
	private List<List<String>> getSheetDataList(Sheet sheet) {
		List<List<String>> ret = new ArrayList<>();
		int firstRowNum = sheet.getFirstRowNum();
		int lastRowNum = sheet.getLastRowNum();
		int firstColNo = sheet.getRow(0).getFirstCellNum();
		int lastColNo = sheet.getRow(0).getLastCellNum();
		if (lastRowNum > 0) {
			for (int i = firstRowNum; i < lastRowNum + 1; i++) {
				Row row = sheet.getRow(i);
				if (checkIfEmptyRow(sheet, i)) {
					log.info("row is empty");
				} else {
					List<String> rowDataList = new ArrayList<>();
					for (int j = firstColNo; j < lastColNo; j++) {
						Cell cell = row.getCell(j, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK);
						CellType type = cell.getCellType();
						switch (type) {
						case NUMERIC:
							double numericCellValue = cell.getNumericCellValue();
                            long integerPart = (long) numericCellValue;
                            rowDataList.add(String.valueOf(integerPart));
							break;
						case STRING:
							String cellValue = cell.getStringCellValue();
							rowDataList.add(cellValue);
							break;
						case BOOLEAN:
							boolean val = cell.getBooleanCellValue();
							String getVal = String.valueOf(val);
							rowDataList.add(getVal);
						case BLANK:
							rowDataList.add("");
							break;
						default:
							throw new RuntimeException("No support for this of cell");
						}
					}
					ret.add(rowDataList);
				}
			}
		}
		return ret;
	}

	private boolean checkIfEmptyRow(Sheet worksheet, int rowIndex) {
		Row worksheetRow = worksheet.getRow(rowIndex);
		boolean isRowEmpty = true;
		for (int columnIndex = worksheetRow.getFirstCellNum(); columnIndex < worksheetRow
				.getLastCellNum(); columnIndex++) {
			Cell cell = worksheetRow.getCell(columnIndex, MissingCellPolicy.RETURN_NULL_AND_BLANK);
			CellType type = cell.getCellType();
			String stringCellValue = "";
			switch (type) {
			case NUMERIC:
				stringCellValue = String.valueOf(cell.getNumericCellValue());
				break;
			case STRING:
				stringCellValue = cell.getStringCellValue();
				break;
			case BOOLEAN:
				boolean val = cell.getBooleanCellValue();
				stringCellValue = String.valueOf(val);
			case BLANK:
				break;
			default:
				throw new RuntimeException("No support for this of cell");
			}
			if (StringUtils.isNotBlank(stringCellValue) && StringUtils.isNotEmpty(stringCellValue)) {
				isRowEmpty = false;
				break;
			}
		}
		return isRowEmpty;
	}

	private List<PurchaseOrderDto> getPOJSONStringFromList(List<List<String>> dataTable, String logicalSystem) throws JSONException {
		List<PurchaseOrderDto> listCcrReq = new ArrayList<>();
		if (dataTable != null) {
			int rowCount = dataTable.size();
			if (rowCount > 1) {
				List<String> headerRow = dataTable.get(0);
				int columnCount = headerRow.size();
				for (int i = 1; i < rowCount; i++) {
					List<String> dataRow = dataTable.get(i);
					JSONObject rowJsonObject = new JSONObject();
					for (int j = 0; j < columnCount; j++) {
						String columnName = headerRow.get(j);
						String columnValue = dataRow.get(j);
						rowJsonObject.put(columnName, columnValue);
					}
					PurchaseOrderDto ccReq = new PurchaseOrderDto();
					ccReq.setPurchaseOrderNumber(rowJsonObject.getString("Purchase Order Number"));
					ccReq.setPODesc(rowJsonObject.getString("PO Desc"));
					ccReq.setCompanyCode(rowJsonObject.getString("Company Code"));
					ccReq.setPurchasingOrg(rowJsonObject.getString("Purchasing Org"));
					ccReq.setPurchasingGroup(rowJsonObject.getString("Purchasing Group"));
					ccReq.setPoType(rowJsonObject.getString("Po Type"));
					ccReq.setPaymentTerms(rowJsonObject.getString("Payment Terms"));
					ccReq.setLogicalSystem(logicalSystem);
					ccReq.setContractNo(rowJsonObject.getString("Contract No"));
					ccReq.setBuyer(rowJsonObject.getString("Buyer"));
					ccReq.setStatus(rowJsonObject.getString("Status"));
					ccReq.setSupplierId(rowJsonObject.getString("SupplierId"));
					ccReq.setSupplierName(rowJsonObject.getString("Supplier Name"));
					ccReq.setNotes(rowJsonObject.getString("Notes"));

					listCcrReq.add(ccReq);
				}

			}
		}
		return listCcrReq;
	}

	private void createPO(List<PurchaseOrderDto> purchaseOrderDto) {
		if (purchaseOrderDto != null && !purchaseOrderDto.isEmpty()) {
			for (PurchaseOrderDto dto : purchaseOrderDto) {
				if (StringUtils.isNotBlank(dto.getPurchaseOrderNumber())) {
					PurchaseOrder purchaseOrder = purchaseOrderRepository.findOneByLogicalSystemAndPurchaseOrderNumber(dto.getLogicalSystem(), dto.getPurchaseOrderNumber());
					if (purchaseOrder == null) {

						PurchaseOrder pOrder = new PurchaseOrder(dto);
						purchaseOrderRepository.save(pOrder);
					}else {
						log.info("PO already exist.");
					}
				}
			}

		}
	}

	public PurchaseOrderData createPoUsingPoData(PurchaseOrderData xml, String logicalSystem) {
		PurchaseOrder order = purchaseOrderRepository.findOneByLogicalSystemAndPurchaseOrderNumber(logicalSystem, xml.HEADER.PO);
		PurchaseOrder purchaseOrder = Mapper.getInstance().convertPODataXMLToPurchaseOrder(xml, logicalSystem);
		if (xml.HEADER == null) {
			xml.RESPONSE = "FAILED";
			xml.ERROR = new ErrorResponse("ERROR", "Header must not be empty");
			return xml;
		} else if (xml.HEADER.PO == null) {
			xml.RESPONSE = "FAILED";
			xml.ERROR = new ErrorResponse("ERROR", "Purchase Order No should not be empty");
			return xml;
		}
		if (order != null) {
			purchaseOrder.setId(order.getId());
			purchaseOrder.setOrderAcknowledged(order.isOrderAcknowledged());				
			purchaseOrderDao.save(purchaseOrder);
			xml.RESPONSE = "UPDATED";
		} else {			
			purchaseOrder.setOrderAcknowledged(purchaseOrder.isSapOrderAcknowledged());
			purchaseOrderDao.save(purchaseOrder);
			xml.RESPONSE = "CREATED";
		}
		purchaseOrderDao.save(purchaseOrder);
		return xml;
	}

	public String convertNonStandardTypes(String jsonString) {
		jsonString = jsonString.replaceAll(":\\s*ISODate\\(\"(.*?)\"\\)", ": \"$1\"");

		jsonString = jsonString.replaceAll(":\\s*Double\\(\"(.*?)\"\\)", ": $1");

		jsonString = jsonString.replaceAll(":\\s*Long\\(\"(.*?)\"\\)", ": $1");
		return jsonString;
	}

	public void processJSONArray(JSONArray jsonArray, String logicalSystem) throws ParseException {
        for (int i = 0; i < jsonArray.length(); i++) {
            JSONObject jsonObject = jsonArray.getJSONObject(i);
            String purchaseOrderNumber = jsonObject.getString("purchaseOrderNumber");
    		
            String id = purchaseOrderNumber + "_" + logicalSystem; 
            jsonObject.put("_id", id);
            jsonObject.put("logicalSystem", logicalSystem);
           
            processDateField(jsonObject, "deliverydate");
            processDateField(jsonObject, "poDate");
         
            if (jsonObject.has("poitms")) {
                JSONArray poitmsArray = jsonObject.getJSONArray("poitms");
                for (int j = 0; j < poitmsArray.length(); j++) {
                    JSONObject poitmObject = poitmsArray.getJSONObject(j);
                    processDateField(poitmObject, "DLVRY_DATE");                
                }
            }
            PurchaseOrder order = purchaseOrderRepository.findOneByLogicalSystemAndPurchaseOrderNumber(logicalSystem,purchaseOrderNumber);
    		if (order != null) {
    			jsonObject.put("_id", order.getId());
    		}
            mongoTemplate.save(jsonObject.toString(), "purchaseorder");
        }
		
	}

	private void processDateField(JSONObject jsonObject, String fieldName) throws ParseException {
	    if (jsonObject.has(fieldName)) {
	        String dateStr = jsonObject.optString(fieldName);
	        if (!dateStr.isEmpty()) {
	            SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSXXX");
	            Date deliveryDate = dateFormat.parse(dateStr);
	            Document isoDateDocument = new Document("$date", deliveryDate.getTime());
	            jsonObject.put(fieldName,isoDateDocument);        
	        }
	    }
	}

}

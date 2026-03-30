package com.smartdocs.socr.services;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.apache.commons.lang3.StringUtils;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Row.MissingCellPolicy;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.json.JSONException;
import org.json.JSONObject;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.smartdocs.dto.response.JsonResponse;
import com.smartdocs.model.helper.Address;
import com.smartdocs.service.util.GeneralUtil;
import com.smartdocs.service.util.Mapper;
import com.smartdocs.smartkey.service.SchedularService;
import com.smartdocs.socr.dao.VendorDao;
import com.smartdocs.socr.dto.VendorDto;
import com.smartdocs.socr.model.RemitToAddress;
import com.smartdocs.socr.model.Vendor;
import com.smartdocs.socr.model.helper.Contact;
import com.smartdocs.socr.repository.VendorRepository;
import com.smartdocs.socr.xml.ErrorResponse;
import com.smartdocs.socr.xml.SupplierData;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class VendorService {

	@Autowired
	private VendorRepository vendorRepository;

	@Autowired
	private VendorDao vendorDao;
	
	@Autowired
	private SchedularService schedularService;

	public JsonResponse createVendor(VendorDto vendorDto) {

		Vendor vendor = new Vendor(vendorDto);
		vendorRepository.save(vendor);
		schedularService.migrateData(vendor);
		return new JsonResponse(vendor, JsonResponse.RESULT_SUCCESS, "Vendor created successfully.",
				JsonResponse.RESULT_SUCCESS);
	}

	public JsonResponse getVendor(String id) {
		Optional<Vendor> vendor = vendorRepository.findById(id);
		if (vendor.isPresent()) {
			return new JsonResponse(vendor.get(), JsonResponse.RESULT_SUCCESS, "Vendor found successfully.",
					JsonResponse.STATUS_200);
		} else {
			return new JsonResponse(JsonResponse.RESULT_FAILED, "Vendor not found.", JsonResponse.STATUS_404);
		}

	}

	public JsonResponse getVendorBySupplierId(String id) {
		Vendor vendor;
		try {
			vendor = vendorRepository.findBySupplierId(id);
		} catch (Exception e) {
			return new JsonResponse(JsonResponse.RESULT_FAILED, "Vendor not found.", JsonResponse.STATUS_404);
		}

		if (vendor == null) {
			return new JsonResponse(null, JsonResponse.RESULT_FAILED, "Vendor not found.", JsonResponse.STATUS_404);
		}
		return new JsonResponse(vendor, JsonResponse.RESULT_SUCCESS, "Vendor found successfully.", JsonResponse.STATUS_200);

	}

	public Page<Vendor> getVendors(String orderBy, int page, int size, String supplierId, String name,
			String logicalSystem) {

		Map<String, Object> queryParam = new HashMap<>();

		if (!StringUtils.isBlank(supplierId)) {
			queryParam.put("supplierId", supplierId);
		}
		if (!StringUtils.isBlank(name)) {
			queryParam.put("name", name);
		}
		if (!StringUtils.isBlank(logicalSystem)) {
			queryParam.put("logicalSystem", logicalSystem);
		}
		Pageable pageable = GeneralUtil.getSortPageRequest(orderBy, page, size);
		return vendorDao.findAllVendor(queryParam, pageable);

	}

	public JsonResponse updateVendor(VendorDto vendorDto, String id) {
		if (vendorRepository.existsById(id) && vendorDto != null) {
			Vendor vendor = new Vendor();
			BeanUtils.copyProperties(vendorDto, vendor);
			vendor.setId(id);
			vendorRepository.save(vendor);
			return new JsonResponse(vendor, JsonResponse.RESULT_SUCCESS, "Vendor updated successfully.",
					JsonResponse.RESULT_SUCCESS);
		}
		return new JsonResponse(JsonResponse.RESULT_FAILED, "Vendor Id not found.", JsonResponse.STATUS_400);
	}

	public JsonResponse removeVendor(String id) {
		try {
			vendorRepository.deleteById(id);
			return new JsonResponse(JsonResponse.RESULT_SUCCESS, "Vendor deleted successfully.",
					JsonResponse.STATUS_200);
		} catch (Exception e) {
			return new JsonResponse(JsonResponse.RESULT_FAILED, JsonResponse.STATUS_400);
		}
	}

	public List<VendorDto> convertExcelDataToVendor(InputStream inputStream, String logicalSystem) throws IOException {

		log.info("--------converting FileToJson-------");
		XSSFWorkbook excelWorkBook = new XSSFWorkbook(inputStream);
		List<VendorDto> jsonString = null;
		int totalSheetNumber = excelWorkBook.getNumberOfSheets();
		if (totalSheetNumber > 0) {
			Sheet sheet = excelWorkBook.getSheetAt(0);
			if (sheet != null) {
				String sheetName = sheet.getSheetName();
				if (sheetName != null && sheetName.length() > 0) {
					List<List<String>> sheetDataTable = getSheetDataList(sheet);
					jsonString = getVendorJSONStringFromList(sheetDataTable, logicalSystem);
					createVendor(jsonString);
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

	private List<VendorDto> getVendorJSONStringFromList(List<List<String>> dataTable, String logicalSystem)
			throws JSONException {
		List<VendorDto> listCcrReq = new ArrayList<>();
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
					VendorDto ccReq = new VendorDto();
					ccReq.setSupplierId(rowJsonObject.getString("SupplierId"));
					ccReq.setName(rowJsonObject.getString("Name"));
					ccReq.setPrimaryEmail(rowJsonObject.getString("Primary Email"));
					ccReq.setPhone(rowJsonObject.getString("Phone"));
					ccReq.setPhoneCntryCode(rowJsonObject.getString("Phone Cntry Code"));
					ccReq.setPhoneExtension(rowJsonObject.getString("Phone Extension"));
					ccReq.setAccountingGroup(rowJsonObject.getString("Accounting Group"));
					ccReq.setLogicalSystem(logicalSystem);
					ccReq.setGstNo(rowJsonObject.getString("Gst No"));
					ccReq.setPanNo(rowJsonObject.getString("Pan No"));
					Address address = new Address();
					address.setAddress1(rowJsonObject.getString("Address1"));
					address.setAddress2(rowJsonObject.getString("Address2"));
					address.setAddress3(rowJsonObject.getString("Address3"));
					address.setCity(rowJsonObject.getString("City"));
					address.setCountry(rowJsonObject.getString("Country"));
					address.setZip(rowJsonObject.getString("Zip"));
					address.setState(rowJsonObject.getString("State"));
					address.setLocation(rowJsonObject.getString("Location"));
					ccReq.setAddress(address);
					listCcrReq.add(ccReq);
				}

			}
		}
		return listCcrReq;
	}

	private void createVendor(List<VendorDto> vendorDto) {
		if (vendorDto != null && !vendorDto.isEmpty()) {
			for (VendorDto dto : vendorDto) {
				if (StringUtils.isNotBlank(dto.getSupplierId())) {
					Vendor supplier = vendorRepository.findBySupplierIdAndLogicalSystem(dto.getSupplierId(),
							dto.getLogicalSystem());
					if (supplier == null) {

						Vendor vendor = new Vendor(dto);
						vendorRepository.save(vendor);
					} else {
						log.info("Vendor already exist.");
					}
				}
			}
		}
	}

	public SupplierData createSupplier(SupplierData supplData, String logicalSystem) {
		if (supplData.SUPPLR_ID == null) {
			supplData.RESPONSE = "FAILED";
			supplData.ERROR = new ErrorResponse("ERROR", "Supplier_Id should not be empty");
			return supplData;
		}
		Vendor supplier = Mapper.getInstance().convertXmlToSupplier(logicalSystem, supplData);
		List<Contact> newContacts = supplier.getContacts();
		List<RemitToAddress> remitanceAddresses = Mapper.getInstance().getRemitToAddressXmlToSupplier(logicalSystem,
				supplData);
		log.info("This is the Supplier ID------------>" + supplData.SUPPLR_ID);

		Vendor existincSupplier = vendorDao.getSupplier(logicalSystem, supplData.SUPPLR_ID);

		if (existincSupplier != null) {
			supplier.setId(existincSupplier.getId());
			supplier.setContacts(existincSupplier.getContacts());
			supplier.setCreateddatetime(existincSupplier.getCreateddatetime());
			supplier.setModifieddatetime(new Date().getTime());
			if (supplier.getContacts() != null && supplier.getContacts().size() > 0 && newContacts != null
					&& newContacts.size() > 0) {
				for (Contact contact : newContacts) {
					boolean isExist = false;
					for (Contact exC : supplier.getContacts()) {
						if (exC.getEmail().equalsIgnoreCase(contact.getEmail())) {
							isExist = true;
							break;
						}
					}
					if (!isExist) {
						supplier.getContacts().add(contact);
					}
				}
			} else if (newContacts != null && newContacts.size() > 0) {
				supplier.setContacts(newContacts);
			}
			vendorDao.createOrUpdateSupplier(supplier);
			schedularService.migrateData(supplier);
			supplData.RESPONSE = "Updated";

			if (remitanceAddresses != null) {
				vendorDao.clearVendorRemitanceAddresses(existincSupplier.getSupplierId());
				vendorDao.save(remitanceAddresses);
			}

		} else {
			vendorDao.createOrUpdateSupplier(supplier);
			schedularService.migrateData(supplier);
			supplData.RESPONSE = "Created";
			if (remitanceAddresses != null) {
				vendorDao.clearVendorRemitanceAddresses(supplier.getSupplierId());
				vendorDao.save(remitanceAddresses);
			}
		}
		return supplData;

	}

}

package com.smartdocs.service.util;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.apache.commons.lang3.StringUtils;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Row.MissingCellPolicy;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.json.JSONArray;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.smartdocs.dao.EmailTemplatesDao;
import com.smartdocs.dao.MetaDataConfigDao;
import com.smartdocs.dao.SequenceDao;
import com.smartdocs.dto.response.JsonResponse;
import com.smartdocs.model.DocIdRange;
import com.smartdocs.model.EmailTemplates;
import com.smartdocs.model.MetaDataConfig;
import com.smartdocs.model.helper.MetaDataMapping;
import com.smartdocs.repository.EmailTemplatesRepository;
import com.smartdocs.socr.dao.OcrProjectDao;
import com.smartdocs.socr.dto.MappedCurrency;
import com.smartdocs.socr.model.OcrProject;
import com.smartdocs.socr.model.helper.OCRProjectFieldMapping;
import com.smartdocs.socr.model.helper.OpenAiLineItemDetermineConfig;
import com.smartdocs.socr.repository.OcrProjectRepository;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class ExcelGeneratorService {

	@Autowired
	private OcrProjectDao ocrProjectDao;
	
	@Autowired
	private EmailTemplatesDao emailTemplatesDao;
	
	@Autowired
	private MetaDataConfigDao metaDataConfigDao;
	
	private static final String tempTrim = "#.000";

	private static final String goalAmtTrim = "#.000";
	
	@Autowired
	private SequenceDao sequenceDao;
	
	@Autowired
	private OcrProjectRepository ocrProjectRepository;
	
	@Autowired
	private EmailTemplatesRepository emailTemplatesRepository;

	public Map<ByteArrayInputStream, String> ocrProjectDataToExcel(String projectNameOrGuid, List<String> ids)
			throws IOException {
		if (ids != null && !ids.isEmpty()) {
			Map<ByteArrayInputStream, String> excelStreams = new HashMap<>();

			String[] headersCol = { "Project ID", "Project Name", "System", "Engine Type", "Default Currency", "Page Size",
					"Auto Verified", "Vendor GST In", "Fraud Detection", "Mandatory Field" };
			String[] headersMappingsCol = { "Data Field", "XML Field", "Skey Field", "ERP Field", "SOCR Studio Field",
					"Category", "Enable", "Mandatory Field", "Type", "Date Format", "Date Separator",
					"Thousand Separator", "Decimal Separator", "Max Int No", "Max Decimal No" };
			String[] lineMappingsCol = { "Data Field", "XML Field", "Skey Field", "ERP Field", "SOCR Studio Field",
					"Category", "Enable", "Mandatory Field", "Type", "Date Format", "Date Separator",
					"Thousand Separator", "Decimal Separator", "Max Int No", "Max Decimal No" };
			String[] customMappingsCol = { "Data Field", "XML Field", "Skey Field", "ERP Field", "SOCR Studio Field",
					"Category", "Enable", "Mandatory Field", "Type", "Date Format", "Date Separator",
					"Thousand Separator", "Decimal Separator", "Max Int No", "Max Decimal No", "Field Type", "Possible Values", "Regular Expression",
					"Script"};			
			String[] grnCol = {"GRN Starts With"};
			String[] mappedCountryCurrencyCol = { "Name", "Value"};	
			String[] poCol = {"PO Starts With"};
			String[] openAiLineItemDetermineConfigCol = { "Model Name", "Response Format", "OpenAI Key", "Temperature",
					"Instruction List", "Content Details", "Response Format Details" };
			
			Pageable pageable = GeneralUtil.getSortPageRequest(null, 0, 2000);

			Page<OcrProject> allProjectsPage = ocrProjectDao.findAllOCRProjects(projectNameOrGuid, ids, pageable);

			List<OcrProject> allProjects = allProjectsPage.getContent();

			for (OcrProject ocrProject : allProjects) {
				ByteArrayOutputStream out = new ByteArrayOutputStream();

				try (Workbook workbook = new XSSFWorkbook()) {
					Sheet sheet = workbook.createSheet("Header");
					Font headerFont = workbook.createFont();
					headerFont.setBold(true);
					CellStyle headerCellStyle = workbook.createCellStyle();
					headerCellStyle.setFont(headerFont);
					Row headerRow = sheet.createRow(0);

					for (int i = 0; i < headersCol.length; i++) {
						Cell cell = headerRow.createCell(i);
						cell.setCellValue(headersCol[i]);
						cell.setCellStyle(headerCellStyle);
					}
					int rowNum = 1;
					int headerMappingNum = 1;
					int lineMappingNum = 1;
					int customMappingNum = 1;
					int grnNum = 1;
					int poNum = 1;
					int mappedCountryCurrencyNum = 1;
					int openAiLineItemDetermineConfigNum = 1;

					Sheet headerMappings = workbook.createSheet("Header Mappings");
					Font headerMappingsFont = workbook.createFont();
					headerMappingsFont.setBold(true);
					CellStyle headerMappingsCellStyle = workbook.createCellStyle();
					headerMappingsCellStyle.setFont(headerMappingsFont);
					Row headerMappingsRow = headerMappings.createRow(0);

					for (int i = 0; i < headersMappingsCol.length; i++) {
						Cell cell1 = headerMappingsRow.createCell(i);
						cell1.setCellValue(headersMappingsCol[i]);
						cell1.setCellStyle(headerMappingsCellStyle);
					}
					
					Sheet lineMappings = workbook.createSheet("Line Mappings");
					Font lineMappingFont = workbook.createFont();
					lineMappingFont.setBold(true);
					CellStyle lineMappingCellStyle = workbook.createCellStyle();
					lineMappingCellStyle.setFont(lineMappingFont);
					Row lineRow = lineMappings.createRow(0);

					for (int i = 0; i < lineMappingsCol.length; i++) {
						Cell cell1 = lineRow.createCell(i);
						cell1.setCellValue(lineMappingsCol[i]);
						cell1.setCellStyle(lineMappingCellStyle);
					}
					
					Sheet customMappings = workbook.createSheet("Custom Mappings");
					Font customMappingFont = workbook.createFont();
					customMappingFont.setBold(true);
					CellStyle customMappingCellStyle = workbook.createCellStyle();
					customMappingCellStyle.setFont(lineMappingFont);
					Row customMappingRow = customMappings.createRow(0);

					for (int i = 0; i < customMappingsCol.length; i++) {
						Cell cell1 = customMappingRow.createCell(i);
						cell1.setCellValue(customMappingsCol[i]);
						cell1.setCellStyle(customMappingCellStyle);
					}
					
					Sheet grn = workbook.createSheet("GRN Starts With");
					Font grnFont = workbook.createFont();
					grnFont.setBold(true);
					CellStyle grnCellStyle = workbook.createCellStyle();
					grnCellStyle.setFont(grnFont);
					Row grnRow = grn.createRow(0);

					for (int i = 0; i < grnCol.length; i++) {
						Cell cell1 = grnRow.createCell(i);
						cell1.setCellValue(grnCol[i]);
						cell1.setCellStyle(grnCellStyle);
					}
					
					Sheet po = workbook.createSheet("PO Starts With");
					Font poFont = workbook.createFont();
					poFont.setBold(true);
					CellStyle poCellStyle = workbook.createCellStyle();
					poCellStyle.setFont(poFont);
					Row poRow = po.createRow(0);

					for (int i = 0; i < poCol.length; i++) {
						Cell cell1 = poRow.createCell(i);
						cell1.setCellValue(poCol[i]);
						cell1.setCellStyle(poCellStyle);
					}
					
					Sheet mappedCountryCurrency = workbook.createSheet("Mapped Country Currency");
					Font mappedCountryCurrencyFont = workbook.createFont();
					mappedCountryCurrencyFont.setBold(true);
					CellStyle mappedCountryCurrencyCellStyle = workbook.createCellStyle();
					mappedCountryCurrencyCellStyle.setFont(mappedCountryCurrencyFont);
					Row mappedCountryCurrencyRow = mappedCountryCurrency.createRow(0);

					for (int i = 0; i < mappedCountryCurrencyCol.length; i++) {
						Cell cell1 = mappedCountryCurrencyRow.createCell(i);
						cell1.setCellValue(mappedCountryCurrencyCol[i]);
						cell1.setCellStyle(mappedCountryCurrencyCellStyle);
					}
					
					Sheet openAiLineItemDetermineConfig = workbook.createSheet("Open AI Line Item Config");
					Font openAiLineItemDetermineConfigFont = workbook.createFont();
					openAiLineItemDetermineConfigFont.setBold(true);
					CellStyle openAiLineItemDetermineConfigStyle = workbook.createCellStyle();
					openAiLineItemDetermineConfigStyle.setFont(openAiLineItemDetermineConfigFont);
					Row openAiLineItemDetermineConfigRow = openAiLineItemDetermineConfig.createRow(0);

					for (int i = 0; i < openAiLineItemDetermineConfigCol.length; i++) {
						Cell cell1 = openAiLineItemDetermineConfigRow.createCell(i);
						cell1.setCellValue(openAiLineItemDetermineConfigCol[i]);
						cell1.setCellStyle(openAiLineItemDetermineConfigStyle);
					}
					
					Row row = sheet.createRow(rowNum++);
					row.createCell(0).setCellValue(ocrProject.getProjectId());
					row.createCell(1).setCellValue(ocrProject.getProjectNameOrGuid());
					row.createCell(2).setCellValue(ocrProject.getLogicalSystem());
					row.createCell(3).setCellValue(ocrProject.getEngineType());
					row.createCell(4).setCellValue(ocrProject.getDefaultCurrency());
					row.createCell(5).setCellValue(ocrProject.getPageSize());
					row.createCell(6).setCellValue(ocrProject.isAuto());
					row.createCell(7).setCellValue(ocrProject.isCheckVendorGSTIn());
					row.createCell(8).setCellValue(ocrProject.isFraudDetectionEnable());
					row.createCell(9).setCellValue(ocrProject.isMandatoryFieldsCheck());
					for (int i = 0; i < headersCol.length; i++) {
					    sheet.autoSizeColumn(i);
					}
					if (ocrProject.getHeaderMappings() != null && !ocrProject.getHeaderMappings().isEmpty()) {
						for (OCRProjectFieldMapping ocrProjectFieldMapping : ocrProject.getHeaderMappings()) {
							Row row1 = headerMappings.createRow(headerMappingNum++);
							row1.createCell(0).setCellValue(ocrProjectFieldMapping.getDataField());
							row1.createCell(1).setCellValue(ocrProjectFieldMapping.getXmlField());
							row1.createCell(2).setCellValue(ocrProjectFieldMapping.getSkeyField());
							row1.createCell(3).setCellValue(ocrProjectFieldMapping.getErp());
							row1.createCell(4).setCellValue(ocrProjectFieldMapping.isSocrStudioField());
							row1.createCell(5).setCellValue(ocrProjectFieldMapping.getCategory());
							row1.createCell(6).setCellValue(ocrProjectFieldMapping.isEnable());
							row1.createCell(7).setCellValue(ocrProjectFieldMapping.isMandatoryField());
							row1.createCell(8).setCellValue(ocrProjectFieldMapping.getType());
							row1.createCell(9).setCellValue(ocrProjectFieldMapping.getDateFormat());
							row1.createCell(10).setCellValue(ocrProjectFieldMapping.getDateSeparator());
							row1.createCell(11).setCellValue(ocrProjectFieldMapping.getTs());
							row1.createCell(12).setCellValue(ocrProjectFieldMapping.getDs());
							row1.createCell(13).setCellValue(ocrProjectFieldMapping.getMaxIntNo());
							row1.createCell(14).setCellValue(ocrProjectFieldMapping.getMaxDecimalNo());
						}
						for (int i = 0; i < headersMappingsCol.length; i++) {
							headerMappings.autoSizeColumn(i);
					    }
					}
					
					if (ocrProject.getLineMappings() != null && !ocrProject.getLineMappings().isEmpty()) {
						for (OCRProjectFieldMapping ocrProjectFieldMapping : ocrProject.getLineMappings()) {
							Row row2 = lineMappings.createRow(lineMappingNum++);
							row2.createCell(0).setCellValue(ocrProjectFieldMapping.getDataField());
							row2.createCell(1).setCellValue(ocrProjectFieldMapping.getXmlField());
							row2.createCell(2).setCellValue(ocrProjectFieldMapping.getSkeyField());
							row2.createCell(3).setCellValue(ocrProjectFieldMapping.getErp());
							row2.createCell(4).setCellValue(ocrProjectFieldMapping.isSocrStudioField());
							row2.createCell(5).setCellValue(ocrProjectFieldMapping.getCategory());
							row2.createCell(6).setCellValue(ocrProjectFieldMapping.isEnable());
							row2.createCell(7).setCellValue(ocrProjectFieldMapping.isMandatoryField());
							row2.createCell(8).setCellValue(ocrProjectFieldMapping.getType());
							row2.createCell(9).setCellValue(ocrProjectFieldMapping.getDateFormat());
							row2.createCell(10).setCellValue(ocrProjectFieldMapping.getDateSeparator());
							row2.createCell(11).setCellValue(ocrProjectFieldMapping.getTs());
							row2.createCell(12).setCellValue(ocrProjectFieldMapping.getDs());
							row2.createCell(13).setCellValue(ocrProjectFieldMapping.getMaxIntNo());
							row2.createCell(14).setCellValue(ocrProjectFieldMapping.getMaxDecimalNo());
						}
						for (int i = 0; i < lineMappingsCol.length; i++) {
							lineMappings.autoSizeColumn(i);
						}
					}
					
					if (ocrProject.getCustomMappings() != null && !ocrProject.getCustomMappings().isEmpty()) {
						for (OCRProjectFieldMapping ocrProjectFieldMapping : ocrProject.getCustomMappings()) {
							Row row3 = customMappings.createRow(customMappingNum++);
							row3.createCell(0).setCellValue(ocrProjectFieldMapping.getDataField());
							row3.createCell(1).setCellValue(ocrProjectFieldMapping.getXmlField());
							row3.createCell(2).setCellValue(ocrProjectFieldMapping.getSkeyField());
							row3.createCell(3).setCellValue(ocrProjectFieldMapping.getErp());
							row3.createCell(4).setCellValue(ocrProjectFieldMapping.isSocrStudioField());
							row3.createCell(5).setCellValue(ocrProjectFieldMapping.getCategory());
							row3.createCell(6).setCellValue(ocrProjectFieldMapping.isEnable());
							row3.createCell(7).setCellValue(ocrProjectFieldMapping.isMandatoryField());
							row3.createCell(8).setCellValue(ocrProjectFieldMapping.getType());
							row3.createCell(9).setCellValue(ocrProjectFieldMapping.getDateFormat());
							row3.createCell(10).setCellValue(ocrProjectFieldMapping.getDateSeparator());
							row3.createCell(11).setCellValue(ocrProjectFieldMapping.getTs());
							row3.createCell(12).setCellValue(ocrProjectFieldMapping.getDs());
							row3.createCell(13).setCellValue(ocrProjectFieldMapping.getMaxIntNo());
							row3.createCell(14).setCellValue(ocrProjectFieldMapping.getMaxDecimalNo());
							row3.createCell(15).setCellValue(ocrProjectFieldMapping.getFieldType());
							row3.createCell(16).setCellValue(ocrProjectFieldMapping.getPossibleValues());
							row3.createCell(17).setCellValue(ocrProjectFieldMapping.getRegularExpression());
							row3.createCell(18).setCellValue(ocrProjectFieldMapping.getScript());
						}
						for (int i = 0; i < customMappingsCol.length; i++) {
							customMappings.autoSizeColumn(i);
						}
					}
					
					if (ocrProject.getGrnStartsWith() != null && !ocrProject.getGrnStartsWith().isEmpty()) {
						for (String grnValue : ocrProject.getGrnStartsWith()) {
							Row row4 = grn.createRow(grnNum++);
					        row4.createCell(0).setCellValue(grnValue);
						}
						for (int i = 0; i < grnCol.length; i++) {
							grn.autoSizeColumn(i);
						}
					}
					
					if (ocrProject.getPoStartsWith() != null && !ocrProject.getPoStartsWith().isEmpty()) {
						for (String poValue : ocrProject.getPoStartsWith()) {
							Row row5 = po.createRow(poNum++);
					        row5.createCell(0).setCellValue(poValue);
						}
						for (int i = 0; i < poCol.length; i++) {
							po.autoSizeColumn(i);
						}
					}
					
					if (ocrProject.getMappedCountryCurrency() != null && !ocrProject.getMappedCountryCurrency().isEmpty()) {
						for (MappedCurrency mappedCurrency : ocrProject.getMappedCountryCurrency()) {
							Row row6 = mappedCountryCurrency.createRow(mappedCountryCurrencyNum++);
							row6.createCell(0).setCellValue(mappedCurrency.getName());
							row6.createCell(1).setCellValue(mappedCurrency.getValue());
						}
						for (int i = 0; i < mappedCountryCurrencyCol.length; i++) {
							mappedCountryCurrency.autoSizeColumn(i);
						}
					}
					
					if (ocrProject.getOpenAiLineItemDetermineConfig() != null) {
					    Row row7 = openAiLineItemDetermineConfig.createRow(openAiLineItemDetermineConfigNum++);
					    
					    row7.createCell(0).setCellValue(ocrProject.getOpenAiLineItemDetermineConfig().getModelName());
					    row7.createCell(1).setCellValue(ocrProject.getOpenAiLineItemDetermineConfig().getResponseFormat());
					    row7.createCell(2).setCellValue(ocrProject.getOpenAiLineItemDetermineConfig().getOpenAiKey());
					    row7.createCell(3).setCellValue(ocrProject.getOpenAiLineItemDetermineConfig().getTemperature());


					    int currentRowIndex = openAiLineItemDetermineConfigNum - 1;
					    int columnIndexForInstruction = 4;
					    int columnIndexForContentDetail = 5; 
					    int columnIndexForResponseFormat = 6; 

					    if (ocrProject.getOpenAiLineItemDetermineConfig().getInstructionList() != null && 
					        !ocrProject.getOpenAiLineItemDetermineConfig().getInstructionList().isEmpty()) {
					        for (String instruction : ocrProject.getOpenAiLineItemDetermineConfig().getInstructionList()) {
					            Row row8 = openAiLineItemDetermineConfig.getRow(currentRowIndex);
					            if (row8 == null) {
					                row8 = openAiLineItemDetermineConfig.createRow(currentRowIndex);
					            }
					            row8.createCell(columnIndexForInstruction).setCellValue(instruction);
					            currentRowIndex++; 
					        }
					    }
					    
					    currentRowIndex = openAiLineItemDetermineConfigNum - 1;

					    if (ocrProject.getOpenAiLineItemDetermineConfig().getContentDetails() != null && 
					        !ocrProject.getOpenAiLineItemDetermineConfig().getContentDetails().isEmpty()) {
					        for (String contentDetail : ocrProject.getOpenAiLineItemDetermineConfig().getContentDetails()) {
					            Row row9 = openAiLineItemDetermineConfig.getRow(currentRowIndex);
					            if (row9 == null) {
					                row9 = openAiLineItemDetermineConfig.createRow(currentRowIndex);
					            }
					            row9.createCell(columnIndexForContentDetail).setCellValue(contentDetail);
					            currentRowIndex++;
					        }
					    }

					    currentRowIndex = openAiLineItemDetermineConfigNum - 1;
					    
					    if (ocrProject.getOpenAiLineItemDetermineConfig().getResponseFormatDetails() != null && 
					        !ocrProject.getOpenAiLineItemDetermineConfig().getResponseFormatDetails().isEmpty()) {
					        for (String responseFormatDetail : ocrProject.getOpenAiLineItemDetermineConfig().getResponseFormatDetails()) {
					            Row row10 = openAiLineItemDetermineConfig.getRow(currentRowIndex);
					            if (row10 == null) {
					                row10 = openAiLineItemDetermineConfig.createRow(currentRowIndex);
					            }
					            row10.createCell(columnIndexForResponseFormat).setCellValue(responseFormatDetail);
					            currentRowIndex++; 
					        }
					    }
					    for (int i = 0; i < openAiLineItemDetermineConfigCol.length; i++) {
					    	openAiLineItemDetermineConfig.autoSizeColumn(i);
						}
					}

					workbook.write(out);
					excelStreams.put(new ByteArrayInputStream(out.toByteArray()),"OCR_Projects");
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
			return excelStreams;
		}
		return null;
	}

	public Map<ByteArrayInputStream, String> emailTemplatesToExcel(List<String> ids) {
		if (ids != null && !ids.isEmpty()) {
			Map<ByteArrayInputStream, String> excelStreams = new HashMap<>();

			String[] headersCol = { "Type", "Title", "Enabled", "Template Body", "Emails", "License Pages"};	
			Pageable pageable = GeneralUtil.getSortPageRequest(null, 0, 2000);

			Page<EmailTemplates> allEmailTemplates = emailTemplatesDao.findAllEmailTemplates(ids, pageable);

			List<EmailTemplates> emailTemplates = allEmailTemplates.getContent();

			for (EmailTemplates emailTemplate : emailTemplates) {
				ByteArrayOutputStream out = new ByteArrayOutputStream();

				try (Workbook workbook = new XSSFWorkbook()) {
					Sheet sheet = workbook.createSheet("Email Template");
					Font headerFont = workbook.createFont();
					headerFont.setBold(true);
					CellStyle headerCellStyle = workbook.createCellStyle();
					headerCellStyle.setFont(headerFont);
					Row headerRow = sheet.createRow(0);

					for (int i = 0; i < headersCol.length; i++) {
						Cell cell = headerRow.createCell(i);
						cell.setCellValue(headersCol[i]);
						cell.setCellStyle(headerCellStyle);
					}
					int rowNum = 1;

					Row row = sheet.createRow(rowNum++);
					row.createCell(0).setCellValue(emailTemplate.getType());
					row.createCell(1).setCellValue(emailTemplate.getTitle());
					row.createCell(2).setCellValue(emailTemplate.isEnabled());
					row.createCell(3).setCellValue(emailTemplate.getBody());
					
				    int currentRowIndex = rowNum - 1;
				    int columnIndexForEmails = 4;
				    if (emailTemplate.getEmails()!= null && !emailTemplate.getEmails().isEmpty()) {
					        for (String instruction : emailTemplate.getEmails()) {
					            Row row1 = sheet.getRow(currentRowIndex);
					            if (row1 == null) {
					            	row1 = sheet.createRow(currentRowIndex);
					            }
					            row1.createCell(columnIndexForEmails).setCellValue(instruction);
					            currentRowIndex++; 
					        }
					}
					row.createCell(5).setCellValue(emailTemplate.getLicensePages() != null ? emailTemplate.getLicensePages() : 0);
									
					for (int i = 0; i < headersCol.length; i++) {
					    sheet.autoSizeColumn(i);
					}

					workbook.write(out);
					excelStreams.put(new ByteArrayInputStream(out.toByteArray()),"Email_Templates");
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
			return excelStreams;
		}
		return null;
	}

	public Map<ByteArrayInputStream, String> metaDataMappingToExcel(String name, List<String> ids) {
		if (ids != null && !ids.isEmpty()) {
			Map<ByteArrayInputStream, String> excelStreams = new HashMap<>();

			String[] headersCol = { "Name"};
			String[] itemsCol = { "Enable", "Type", "XML Field", "Data Field", "Table Field", "Date Format"};

			Pageable pageable = GeneralUtil.getSortPageRequest(null, 0, 2000);

			Page<MetaDataConfig> allMetaDataConfigPage = metaDataConfigDao.findAllMetadataConfig(name, ids, pageable);

			List<MetaDataConfig> metaDataConfigs = allMetaDataConfigPage.getContent();

			for (MetaDataConfig metaDataConfig : metaDataConfigs) {
				ByteArrayOutputStream out = new ByteArrayOutputStream();

				try (Workbook workbook = new XSSFWorkbook()) {
					Sheet sheet = workbook.createSheet("Header");
					Font headerFont = workbook.createFont();
					headerFont.setBold(true);
					CellStyle headerCellStyle = workbook.createCellStyle();
					headerCellStyle.setFont(headerFont);
					Row headerRow = sheet.createRow(0);

					for (int i = 0; i < headersCol.length; i++) {
						Cell cell = headerRow.createCell(i);
						cell.setCellValue(headersCol[i]);
						cell.setCellStyle(headerCellStyle);
					}
					int rowNum = 1;
					int itemNum = 1;
				
					Sheet items = workbook.createSheet("Items");
					Font itemsFont = workbook.createFont();
					itemsFont.setBold(true);
					CellStyle itemsCellStyle = workbook.createCellStyle();
					itemsCellStyle.setFont(itemsFont);
					Row lineRow = items.createRow(0);

					for (int i = 0; i < itemsCol.length; i++) {
						Cell cell1 = lineRow.createCell(i);
						cell1.setCellValue(itemsCol[i]);
						cell1.setCellStyle(itemsCellStyle);
					}
					
					Row row = sheet.createRow(rowNum++);
					row.createCell(0).setCellValue(metaDataConfig.getName());
					for (int i = 0; i < headersCol.length; i++) {
					    sheet.autoSizeColumn(i);
					}
					
					if (metaDataConfig.getItems() != null && !metaDataConfig.getItems().isEmpty()) {
						for (MetaDataMapping metaDataMapping : metaDataConfig.getItems()) {
							Row row2 = items.createRow(itemNum++);
							row2.createCell(0).setCellValue(metaDataMapping.isEnable());
							row2.createCell(1).setCellValue(metaDataMapping.getType());
							row2.createCell(2).setCellValue(metaDataMapping.getXmlField());
							row2.createCell(3).setCellValue(metaDataMapping.getDataField());
							row2.createCell(4).setCellValue(metaDataMapping.getTableField());
							row2.createCell(5).setCellValue(metaDataMapping.getDateFormat());
						}
						for (int i = 0; i < itemsCol.length; i++) {
							items.autoSizeColumn(i);
						}
					}

					workbook.write(out);
					excelStreams.put(new ByteArrayInputStream(out.toByteArray()),"Metadata Mapping Config");
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
			return excelStreams;
		}
		return null;
	}

	public JsonResponse convertExcelDataToOCRProject(InputStream inputStream) throws IOException {
		log.info("--------converting FileToJson-------");
		Workbook excelWorkBook = new XSSFWorkbook(inputStream);
		JsonResponse jsonString = null;
		int totalSheetNumber = excelWorkBook.getNumberOfSheets();
	    OcrProject ocrProject = null; 

		for (int i = 0; i < totalSheetNumber; i++) {
			Sheet sheet = excelWorkBook.getSheetAt(i);
			String sheetName = sheet.getSheetName();
			if (sheetName != null && sheetName.length() > 0) {
				List<List<String>> sheetDataTable = getSheetDataList(sheet);
				ocrProject = getJSONStringFromOCRProjectList(sheetDataTable, ocrProject, sheetName);
			}
		}
		excelWorkBook.close();
		return new JsonResponse(ocrProject, JsonResponse.RESULT_SUCCESS, "Uploaded Successfully", JsonResponse.STATUS_200);
	}

	private List<List<String>> getSheetDataList(Sheet sheet) {
		List<List<String>> ret = new ArrayList<>();
		int firstRowNum = sheet.getFirstRowNum();
		int lastRowNum = sheet.getLastRowNum();
		int firstColNo = sheet.getRow(0).getFirstCellNum();
		int lastColNo = sheet.getRow(0).getLastCellNum();
		int goalAmountIndex = 0 ; 
		boolean isGoalAmout = false ;
		int tempIndex = 0; 
		boolean isAmount = false;
		if (lastRowNum > 0) {
			for (int i = firstRowNum; i < lastRowNum + 1; i++) {
				Row row = sheet.getRow(i);
				if(checkIfEmptyRow(sheet,i)) {
					log.info("row is empty");
				}
				else {
					List<String> rowDataList = new ArrayList<>();
					for (int j = firstColNo; j < lastColNo; j++) {
						Cell cell = row.getCell(j, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK);
						CellType type = cell.getCellType();
						switch (type) {
						case NUMERIC: 
							double numVal = cell.getNumericCellValue();
							String stringCellValue = "";
							if(tempIndex == j && isAmount) {
								DecimalFormat dfZero = new DecimalFormat(tempTrim);
								stringCellValue=dfZero.format(numVal);
							}
							else if(goalAmountIndex == j && isGoalAmout)
							{
								DecimalFormat gllimit = new DecimalFormat(goalAmtTrim);
								stringCellValue=gllimit.format(numVal);
							}
							else {
								stringCellValue = String.format("%.0f", numVal);
							}
							rowDataList.add(stringCellValue);
							break;
						case STRING: 
							if(firstRowNum==0 && cell.getStringCellValue()!=null && cell.getStringCellValue().equals("Temperature")) {
								tempIndex = j;
								isAmount = true;
							}
							if(firstRowNum==0 && cell.getStringCellValue()!=null && cell.getStringCellValue().equals("Mat Quantity"))
							{
								goalAmountIndex = j;
								isGoalAmout = true;
							}
							String cellValue = cell.getStringCellValue();
							rowDataList.add(cellValue);
							break;
						case BOOLEAN: 
							boolean val = cell.getBooleanCellValue();
							String getVal = String.valueOf(val);
							rowDataList.add(getVal);
							break;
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
	
	private boolean checkIfEmptyRow(Sheet sheet, int i) {
		Row worksheetRow = sheet.getRow(i);
	    boolean isRowEmpty = true;
	    for (int columnIndex = worksheetRow.getFirstCellNum(); columnIndex < worksheetRow.getLastCellNum(); columnIndex++)
	    {
	        Cell cell = worksheetRow.getCell(columnIndex, MissingCellPolicy.RETURN_NULL_AND_BLANK);
	        CellType type = cell.getCellType();
	        String stringCellValue = "";
	        switch (type) {
				case NUMERIC:
					double numVal = cell.getNumericCellValue();
					stringCellValue = String.format("%.0f", numVal);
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
	        if (StringUtils.isNotBlank(stringCellValue) && StringUtils.isNotEmpty(stringCellValue))
	        {
	            isRowEmpty = false;
	            break;
	        }
	    }
	    return isRowEmpty;
	}
	
	private OcrProject getJSONStringFromOCRProjectList(List<List<String>> dataTable, OcrProject ocrProject, String sheetType) {
		List<OCRProjectFieldMapping> ocrProjectFieldMappings = new ArrayList<>();
		List<String> grnStartsWith = new ArrayList<>();
		List<String> poStartsWith = new ArrayList<>();
		List<MappedCurrency> mappedCurrencies = new ArrayList<>();
		OpenAiLineItemDetermineConfig openAiLineItemDetermineConfig= new OpenAiLineItemDetermineConfig();

		String[] headersCol = { "Project ID", "Project Name", "System", "Engine Type", "Default Currency", "Page Size",
				"Auto Verified", "Vendor GST In", "Fraud Detection", "Mandatory Field" };
		String[] headersMappingsCol = { "Data Field", "XML Field", "Skey Field", "ERP Field", "SOCR Studio Field",
				"Category", "Enable", "Mandatory Field", "Type", "Date Format", "Date Separator",
				"Thousand Separator", "Decimal Separator", "Max Int No", "Max Decimal No" };
		String[] lineMappingsCol = { "Data Field", "XML Field", "Skey Field", "ERP Field", "SOCR Studio Field",
				"Category", "Enable", "Mandatory Field", "Type", "Date Format", "Date Separator",
				"Thousand Separator", "Decimal Separator", "Max Int No", "Max Decimal No" };
		String[] customMappingsCol = { "Data Field", "XML Field", "Skey Field", "ERP Field", "SOCR Studio Field",
				"Category", "Enable", "Mandatory Field", "Type", "Date Format", "Date Separator",
				"Thousand Separator", "Decimal Separator", "Max Int No", "Max Decimal No", "Field Type", "Possible Values", "Regular Expression",
				"Script"};			
		String[] grnCol = {"GRN Starts With"};
		String[] mappedCountryCurrencyCol = { "Name", "Value"};	
		String[] poCol = {"PO Starts With"};
		String[] openAiLineItemDetermineConfigCol = { "Model Name", "Response Format", "OpenAI Key", "Temperature",
				"Instruction List", "Content Details", "Response Format Details" };
		
		if(dataTable != null && !dataTable.isEmpty()) {
			int rowCount = dataTable.size();
			if (rowCount > 1) {
				List<String> headerRow = dataTable.get(0);
				JSONObject tableJsonObject = new JSONObject();
				int columnCount = headerRow.size();
				
				for (int i = 1; i < rowCount; i++) {
					List<String> dataRow = dataTable.get(i);
					JSONObject rowJsonObject = new JSONObject();
					
					for (int j = 0; j < columnCount; j++) {
						String columnName = headerRow.get(j);
		                List<String> hList = new ArrayList<String>();
		                if(sheetType.equalsIgnoreCase("Header")) {
		                	hList = List.of(headersCol);
		                }
		                else if(sheetType.equalsIgnoreCase("Header Mappings")) {
		                	hList = List.of(headersMappingsCol);
		                }
		                else if(sheetType.equalsIgnoreCase("Line Mappings")) {
		                	hList = List.of(lineMappingsCol);
		                }
		                else if(sheetType.equalsIgnoreCase("Custom Mappings")) {
		                	hList = List.of(customMappingsCol);
		                }
		                else if(sheetType.equalsIgnoreCase("GRN Starts With")) {
		                	hList = List.of(grnCol);
		                }
		                else if(sheetType.equalsIgnoreCase("PO Starts With")) {
		                	hList = List.of(poCol);
		                }
		                else if(sheetType.equalsIgnoreCase("Mapped Country Currency")) {
		                	hList = List.of(mappedCountryCurrencyCol);
		                }
		                else if(sheetType.equalsIgnoreCase("Open AI Line Item Config")) {
		                	hList = List.of(openAiLineItemDetermineConfigCol);
		                }
						String columnValue = dataRow.get(j);
						rowJsonObject.put(columnName, columnValue);
					}

					try {
						if ("Header".equalsIgnoreCase(sheetType)) {
							ocrProject = new OcrProject();
							String projectId = sequenceDao.getNextSequenceIdString(DocIdRange.SEQUENCE_PROJECTS);
							ocrProject.setId(projectId);				
							ocrProject.setProjectId(projectId);
							ocrProject.setProjectNameOrGuid(rowJsonObject.getString("Project Name"));
							ocrProject.setLogicalSystem(rowJsonObject.getString("System"));				
							ocrProject.setEngineType(rowJsonObject.getString("Engine Type"));
							ocrProject.setDefaultCurrency(rowJsonObject.getString("Default Currency"));
							ocrProject.setPageSize(Integer.parseInt(rowJsonObject.getString("Page Size")));				
							ocrProject.setAuto(Boolean.parseBoolean(rowJsonObject.getString("Auto Verified")));
							ocrProject.setCheckVendorGSTIn(Boolean.parseBoolean(rowJsonObject.getString("Vendor GST In")));
							ocrProject.setFraudDetectionEnable(Boolean.parseBoolean(rowJsonObject.getString("Fraud Detection")));				
							ocrProject.setMandatoryFieldsCheck(Boolean.parseBoolean(rowJsonObject.getString("Mandatory Field")));
						}	
						else if ("Header Mappings".equalsIgnoreCase(sheetType) || "Line Mappings".equalsIgnoreCase(sheetType)) {
	                        OCRProjectFieldMapping ocrProjectFieldMapping = new OCRProjectFieldMapping();
							ocrProjectFieldMapping.setDataField(rowJsonObject.getString("Data Field"));
							ocrProjectFieldMapping.setXmlField(rowJsonObject.getString("XML Field"));
							ocrProjectFieldMapping.setSkeyField(rowJsonObject.getString("Skey Field"));
							ocrProjectFieldMapping.setErp(rowJsonObject.getString("ERP Field"));
							ocrProjectFieldMapping.setSocrStudioField(Boolean.parseBoolean(rowJsonObject.getString("SOCR Studio Field")));
							ocrProjectFieldMapping.setCategory(rowJsonObject.getString("Category"));
							ocrProjectFieldMapping.setEnable(Boolean.parseBoolean(rowJsonObject.getString("Enable")));
							ocrProjectFieldMapping.setMandatoryField(Boolean.parseBoolean(rowJsonObject.getString("Mandatory Field")));
							ocrProjectFieldMapping.setType(rowJsonObject.getString("Type"));
							ocrProjectFieldMapping.setDateFormat(rowJsonObject.getString("Date Format"));
							ocrProjectFieldMapping.setDateSeparator(rowJsonObject.getString("Date Separator"));
							ocrProjectFieldMapping.setTs(rowJsonObject.getString("Thousand Separator"));
							ocrProjectFieldMapping.setDs(rowJsonObject.getString("Decimal Separator"));
							ocrProjectFieldMapping.setMaxIntNo(Integer.parseInt(rowJsonObject.getString("Max Int No")));
							ocrProjectFieldMapping.setMaxDecimalNo(Integer.parseInt(rowJsonObject.getString("Max Decimal No")));
							if("Custom Mappings".equalsIgnoreCase(sheetType)) {
								ocrProjectFieldMapping.setFieldType(rowJsonObject.getString("Field Type"));
								ocrProjectFieldMapping.setPossibleValues(rowJsonObject.getString("Possible Values"));
								ocrProjectFieldMapping.setRegularExpression(rowJsonObject.getString("Regular Expression"));
								ocrProjectFieldMapping.setScript(rowJsonObject.getString("Script"));
							}
	                        if (ocrProject.getItems() == null) {
						        ocrProject.setItems(new ArrayList<>());
						    }
	                        ocrProject.getItems().add(ocrProjectFieldMapping);
			            }
						else if ("GRN Starts With".equalsIgnoreCase(sheetType)) {
	                        String grn = rowJsonObject.getString("GRN Starts With");
	                        if (grn != null && !grn.trim().isEmpty()) {
	                            grnStartsWith.add(grn);
	                        }
			            }
						else if ("PO Starts With".equalsIgnoreCase(sheetType)) {
	                        String po = rowJsonObject.getString("PO Starts With");
	                        if (po != null && !po.trim().isEmpty()) {
	                            poStartsWith.add(po);
	                        }
			            }
						else if ("Mapped Country Currency".equalsIgnoreCase(sheetType)) {
	                        MappedCurrency mappedCurrency = new MappedCurrency();
	                        mappedCurrency.setName(rowJsonObject.getString("Name"));
	                        mappedCurrency.setValue(rowJsonObject.getString("value"));
	                        mappedCurrencies.add(mappedCurrency);
			            }
						else if ("Open AI Line Item Config".equalsIgnoreCase(sheetType)) {
						    if (openAiLineItemDetermineConfig == null) {
						        openAiLineItemDetermineConfig = new OpenAiLineItemDetermineConfig();
						    }

						    if (openAiLineItemDetermineConfig.getModelName() == null || openAiLineItemDetermineConfig.getModelName().isEmpty()) {
						        openAiLineItemDetermineConfig.setModelName(rowJsonObject.getString("Model Name"));
						    }

						    if (openAiLineItemDetermineConfig.getResponseFormat() == null || openAiLineItemDetermineConfig.getResponseFormat().isEmpty()) {
						        openAiLineItemDetermineConfig.setResponseFormat(rowJsonObject.getString("Response Format"));
						    }

						    if (openAiLineItemDetermineConfig.getOpenAiKey() == null || openAiLineItemDetermineConfig.getOpenAiKey().isEmpty()) {
						        openAiLineItemDetermineConfig.setOpenAiKey(rowJsonObject.getString("OpenAI Key"));
						    }

						    if (openAiLineItemDetermineConfig.getTemperature() == 0.0) {
						        openAiLineItemDetermineConfig.setTemperature(rowJsonObject.getDouble("Temperature"));
						    }

						    // instruction list
						    List<String> instructionList = openAiLineItemDetermineConfig.getInstructionList();
						    if (instructionList == null) {
						        instructionList = new ArrayList<>();
						    }

						    Object instructionObj = rowJsonObject.get("Instruction List");
						    if (instructionObj instanceof JSONArray) {
						        JSONArray instructions = (JSONArray) instructionObj;
						        for (int k = 0; k < instructions.length(); k++) {
						            String instruction = instructions.optString(k).trim();
						            if (!instruction.isEmpty()) {
						                instructionList.add(instruction);
						            }
						        }
						    } else {
						        String instruction = ((String) instructionObj).trim();
						        if (!instruction.isEmpty()) {
						            instructionList.add(instruction);
						        }
						    } 

						    openAiLineItemDetermineConfig.setInstructionList(instructionList);
						    
						    // content details list
						    List<String> contentDetailsList = openAiLineItemDetermineConfig.getContentDetails();
						    if (contentDetailsList == null) {
						    	contentDetailsList = new ArrayList<>();
						    }

						    Object contentDetailsObj = rowJsonObject.get("Content Details");
						    if (contentDetailsObj instanceof JSONArray) {
						        JSONArray contentDetails = (JSONArray) contentDetailsObj;
						        for (int k = 0; k < contentDetails.length(); k++) {
						            String contentDetail = contentDetails.optString(k).trim();
						            if (!contentDetail.isEmpty()) {
						            	contentDetailsList.add(contentDetail);
						            }
						        }
						    } else {
						        String contentDetail = ((String) contentDetailsObj).trim();
						        if (!contentDetail.isEmpty()) {
						        	contentDetailsList.add(contentDetail);
						        }
						    } 
						    openAiLineItemDetermineConfig.setContentDetails(contentDetailsList);

						    // response format details list
						    List<String> responseFormatDetailsList = openAiLineItemDetermineConfig.getResponseFormatDetails();
						    if (responseFormatDetailsList == null) {
						    	responseFormatDetailsList = new ArrayList<>();
						    }

						    Object responseFormatDetailsObj = rowJsonObject.get("Response Format Details");
						    if (responseFormatDetailsObj instanceof JSONArray) {
						        JSONArray responseFormatDetails = (JSONArray) responseFormatDetailsObj;
						        for (int k = 0; k < responseFormatDetails.length(); k++) {
						            String responseFormatDetail = responseFormatDetails.optString(k).trim();
						            if (!responseFormatDetail.isEmpty()) {
						            	responseFormatDetailsList.add(responseFormatDetail);
						            }
						        }
						    } else {
						        String responseFormatDetail = ((String) responseFormatDetailsObj).trim();
						        if (!responseFormatDetail.isEmpty()) {
						        	responseFormatDetailsList.add(responseFormatDetail);
						        }
						    } 
						    openAiLineItemDetermineConfig.setResponseFormatDetails(responseFormatDetailsList);

						}

						if (ocrProject != null) {
	                        ocrProject.setGrnStartsWith(grnStartsWith);
	                        ocrProject.setPoStartsWith(poStartsWith);
	                        ocrProject.setMappedCountryCurrency(mappedCurrencies);
	                        ocrProject.setOpenAiLineItemDetermineConfig(openAiLineItemDetermineConfig);
	                    }
						tableJsonObject.put("OCR Project", rowJsonObject);

					}
					catch (Exception e) {
						
					}
					if (ocrProject != null) {
						ocrProjectRepository.save(ocrProject);
					}
				}

			}
		}
		return ocrProject;		
	}

	public JsonResponse convertExcelDataToEmailTemplates(InputStream inputStream) throws IOException {
		log.info("--------converting FileToJson-------");
		Workbook excelWorkBook = new XSSFWorkbook(inputStream);
		JsonResponse jsonString = null;
		int totalSheetNumber = excelWorkBook.getNumberOfSheets();
		EmailTemplates emailTemplates = null;

		for (int i = 0; i < totalSheetNumber; i++) {
			Sheet sheet = excelWorkBook.getSheetAt(i);
			String sheetName = sheet.getSheetName();
			if (sheetName != null && sheetName.length() > 0) {
				List<List<String>> sheetDataTable = getSheetDataList(sheet);
				emailTemplates = getJSONStringFromEmailTemplateList(sheetDataTable, emailTemplates, sheetName);
			}
		}
		excelWorkBook.close();
		return new JsonResponse(emailTemplates, JsonResponse.RESULT_SUCCESS, "Uploaded Successfully",
				JsonResponse.STATUS_200);

	}

	private EmailTemplates getJSONStringFromEmailTemplateList(List<List<String>> dataTable,
			EmailTemplates emailTemplates, String sheetType) {

		String[] headersCol = { "Type", "Title", "Enabled", "Template Body", "Emails", "License Pages" };

		if (dataTable != null && !dataTable.isEmpty()) {
			int rowCount = dataTable.size();
			if (rowCount > 1) {
				List<String> headerRow = dataTable.get(0);
				JSONObject tableJsonObject = new JSONObject();
				int columnCount = headerRow.size();

				for (int i = 1; i < rowCount; i++) {
					List<String> dataRow = dataTable.get(i);
					JSONObject rowJsonObject = new JSONObject();

					for (int j = 0; j < columnCount; j++) {
						String columnName = headerRow.get(j);
						List<String> hList = new ArrayList<String>();
						if (sheetType.equalsIgnoreCase("Email Template")) {
							hList = List.of(headersCol);
						}
						String columnValue = dataRow.get(j);
						rowJsonObject.put(columnName, columnValue);
					}

					try {
						if ("Email Template".equalsIgnoreCase(sheetType)) {
							emailTemplates = new EmailTemplates();
						    if (emailTemplates.getType() == null || emailTemplates.getType().isEmpty()) {
						    	emailTemplates.setType(rowJsonObject.getString("Type"));
						    }
						    if (emailTemplates.getTitle() == null || emailTemplates.getTitle().isEmpty()) {
						    	emailTemplates.setTitle(rowJsonObject.getString("Title"));
						    }
						    if (emailTemplates.getType() == null || emailTemplates.getType().isEmpty()) {
						    	emailTemplates.setEnabled(Boolean.valueOf(rowJsonObject.getString("Enabled")));
						    }
						    if (emailTemplates.getType() == null || emailTemplates.getType().isEmpty()) {
						    	emailTemplates.setBody(rowJsonObject.getString("Template Body"));
						    }
						    if (emailTemplates.getType() == null || emailTemplates.getType().isEmpty()) {
						    	emailTemplates.setLicensePages(Long.valueOf(rowJsonObject.getString("License Pages")));
						    }
							List<String> emailsList = emailTemplates.getEmails();
							if (emailsList == null) {
								emailsList = new ArrayList<>();
							}

							Object emailsObj = rowJsonObject.get("Emails");
							if (emailsObj instanceof JSONArray) {
								JSONArray emails = (JSONArray) emailsObj;
								for (int k = 0; k < emails.length(); k++) {
									String email = emails.optString(k).trim();
									if (!email.isEmpty()) {
										emailsList.add(email);
									}
								}
							} else {
								String email = ((String) emailsObj).trim();
								if (!email.isEmpty()) {
									emailsList.add(email);
								}
							}

							emailTemplates.setEmails(emailsList);
						}
						tableJsonObject.put("Email Templates", rowJsonObject);

					} catch (Exception e) {

					}
					if (emailTemplates != null) {
						emailTemplatesRepository.save(emailTemplates);
					}
				}

			}
		}
		return emailTemplates;
	}


}

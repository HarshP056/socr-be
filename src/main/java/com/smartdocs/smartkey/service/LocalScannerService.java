package com.smartdocs.smartkey.service;

import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

import com.smartdocs.log.model.ChannelExecutionLog;
import org.apache.commons.collections4.map.HashedMap;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.smartdocs.model.Channels;
import com.smartdocs.model.helper.ChannelFtpConfig;
import com.smartdocs.rest.service.ExceptionLogService;
import com.smartdocs.service.util.LocalFileMovingUtil;

@Service
public class LocalScannerService {
	
	@Autowired
	private LocalFileBasedService localFileBasedService;
	
	@Autowired
	private ExceptionLogService exceptionLogService;
	
	@Autowired
	private LocalFileMovingUtil localFileMovingUtil;
	
	public static final String FILE_PROCESSED = "Processed";
	public static final String FILE_FAILED = "Failed";

	public void scannedInvoices(List<String> metadataFiles, String targetFile, Map<String, String> listOfFiles, ChannelFtpConfig ftpConfig, int totalAttachments, String logTxId, Channels channels, String invoiceStatus, List<String> targetSupportingFiles,
								ChannelExecutionLog exLog, String extension) {
		try {
			if (metadataFiles.contains(targetFile)) {
				boolean isScanned = true;
				listOfFiles.put(targetFile + "." + extension, ftpConfig.getInvoiceInputFolder() + targetFile + "." + extension);
				boolean isJunk = false;
				String getPrimaryDoc = "";
				Map<String, Object> getMap = getPrimaryDocumentFile(listOfFiles, totalAttachments);
				if (getMap != null && !getMap.isEmpty()) {
					isJunk = (boolean) getMap.get("isJunk");
					getPrimaryDoc = getMap.get("primaryDocName") != null ? getMap.get("primaryDocName").toString() : null;
				}
				localFileBasedService.processLocalFileAttachment(targetFile, listOfFiles, channels, ftpConfig,
						invoiceStatus, totalAttachments, isJunk, getPrimaryDoc,
						targetSupportingFiles, logTxId, metadataFiles, isScanned, exLog);
			} else {
				localFileMovingUtil.processFailedInputFiles(targetFile, ftpConfig, extension);
				localFileMovingUtil.processTargetSupportingFileNotExist(targetFile, ftpConfig);
			}
		} catch (Exception e) {
			exceptionLogService.addLog("Scanned Invoices", e, "scannedInvoices");

		}
	}

	private Map<String, Object> getPrimaryDocumentFile(Map<String, String> listOfFiles, int totalAttachments) {
		Map<String, Object> mapVal = new HashedMap<>();
		try {
			if (totalAttachments > 0) {
				for (Entry<String, String> file : listOfFiles.entrySet()) {
					String fileName = file.getKey();
					if (fileName != null) {
						if (fileName.contains("Support") || fileName.contains("support")) {
							mapVal.put("isJunk", true);
							mapVal.put("primaryDocName", null);
						} else {
							mapVal.put("isJunk", false);
							mapVal.put("primaryDocName", fileName);
							return mapVal;
						}
					}
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return mapVal;
	}
	
}
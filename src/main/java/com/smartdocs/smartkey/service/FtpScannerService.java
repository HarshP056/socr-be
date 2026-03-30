package com.smartdocs.smartkey.service;

import java.io.File;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

import org.apache.commons.collections4.map.HashedMap;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jcraft.jsch.ChannelSftp;
import com.jcraft.jsch.SftpException;
import com.smartdocs.log.model.ChannelExecutionLog;
import com.smartdocs.model.Channels;
import com.smartdocs.model.helper.ChannelFtpConfig;
import com.smartdocs.rest.service.ExceptionLogService;
import com.smartdocs.smartkey.component.MultipartReadEmailService;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class FtpScannerService {
	
	@Autowired
	private MultipartReadEmailService multipartReadEmailService;
	
	@Autowired
	private ExceptionLogService exceptionLogService;
	
	public static final String FILE_PROCESSED = "Processed";
	public static final String FILE_FAILED = "Failed";
	public static final String FILE_SYSTEM = "File System";

	public void scannedInvoices(List<String> metadataFiles, String targetFile, Map<String, String> listOfFiles,
			ChannelFtpConfig ftpConfig, int totalAttachments, String logTxId, Channels channels, String invoiceStatus, ChannelSftp channelSftp, List<String> targetSupportingFiles, ChannelExecutionLog exlog) {
		try {
			if (metadataFiles.contains(targetFile)) {
				boolean isScanned = true;
		        listOfFiles.put(targetFile + ".pdf", ftpConfig.getInvoiceInputFolder() + File.separator + targetFile + ".pdf");
		        boolean isJunk = false;
				String getPrimaryDoc = "";
				Map<String, Object> getMap = getPrimaryDocumentFile(listOfFiles, totalAttachments);
				if (getMap != null && !getMap.isEmpty()) {
					isJunk = (boolean) getMap.get("isJunk");
					getPrimaryDoc = getMap.get("primaryDocName") != null ? getMap.get("primaryDocName").toString() : null;
				}
				multipartReadEmailService.processSftpAttachment(targetFile, listOfFiles, channels, ftpConfig,
						invoiceStatus, totalAttachments, channelSftp, isJunk, getPrimaryDoc,
						logTxId, metadataFiles, isScanned, exlog);				
			} else {
				channelSftp.rename(ftpConfig.getInvoiceInputFolder() + targetFile + ".pdf",ftpConfig.getInvoiceInputFolder()+ FILE_FAILED + File.separator + targetFile + ".pdf");
				log.info("Moved file {} to {}", targetFile, ftpConfig.getInvoiceInputFolder()+ File.separator + FILE_FAILED);
				processTargetSupportingFileNotExist(channelSftp, targetFile,targetSupportingFiles, ftpConfig);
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
		
	private void processTargetSupportingFileNotExist(ChannelSftp channelSftp, String targetFile,
			List<String> targetSupportingFiles, ChannelFtpConfig ftpConfig) throws SftpException {
		if (targetSupportingFiles.contains(targetFile)) {
			channelSftp.rename(ftpConfig.getInvoiceSupportingDocFolder() + File.separator + targetFile,
					ftpConfig.getInvoiceSupportingDocFolder() + File.separator + FILE_FAILED + File.separator + targetFile);
			log.info("Moved file {} to {}", targetFile, ftpConfig.getInvoiceSupportingDocFolder() + File.separator + FILE_FAILED);
		}
		
	}
	
}

package com.smartdocs.smartkey.component;

import java.io.File;
import java.io.IOException;
import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;

import com.smartdocs.mongo.FailedFileLogs;
import com.smartdocs.repository.FailedFileRepo;
import com.smartdocs.service.util.LocalFileMovingUtil;
import org.apache.commons.io.FilenameUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.smartdocs.log.model.ChannelExecutionLog;
import com.smartdocs.log.model.FileLogs;
import com.smartdocs.model.Channels;
import com.smartdocs.model.helper.ChannelFtpConfig;
import com.smartdocs.repository.ChannelExecutionLogRepository;
import com.smartdocs.repository.FileLogsRepository;
import com.smartdocs.rest.service.ExceptionLogService;
import com.smartdocs.smartkey.service.LocalNonScannerService;
import com.smartdocs.smartkey.service.LocalScannerService;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class LocalFileAttachmentProcessor {
	
	public static final String FILE_PROCESSED = "Processed";
	public static final String FILE_FAILED = "Failed";

	@Autowired
	private ChannelExecutionLogRepository channelExecutionLogRepository;

	@Autowired
	private LocalScannerService localScannerService;
	
	@Autowired
	private LocalNonScannerService localNonScannerService;
	
	@Autowired
	private FileLogsRepository fileLogsRepository;
	
	@Autowired
	private ExceptionLogService exceptionLogService;

	@Autowired
	private FailedFileRepo failedFileRepo;

	@Autowired
	private LocalFileMovingUtil localFileMovingUtil;

	public void readFile(Channels channel, int executionMode) throws IOException {
		ChannelFtpConfig ftpConfig = channel.getChannelFtpConfig();
		FailedFileLogs failedFileLogs;
		FileLogs fileLogs = new FileLogs();
		Map<String, String> inputFiles = getInputFiles(ftpConfig.getInvoiceInputFolder(),fileLogs);
		log.info("inputFiles {}", inputFiles);
		List<String> metadataFiles = getMetadataFiles(ftpConfig.getInvoiceMetadataFolder(), fileLogs);

		Map<String, String> newInputFiles = new HashMap<>();
		if(channel.isMetadata()) {
			for (Map.Entry<String, String> entry : inputFiles.entrySet()) {
				String file = entry.getKey();
				String extension = entry.getValue();
				if (metadataFiles.contains(file)) {
					newInputFiles.put(file, extension);
				}
				else {
					failedFileLogs = failedFileRepo.findByFileName(file);
					if(failedFileLogs != null) {
						localFileMovingUtil.processFailedInputFiles(file, ftpConfig, extension);
						localFileMovingUtil.processTargetSupportingFileNotExist(file, ftpConfig);
					}
					else {
						failedFileLogs = new FailedFileLogs(file,"File is skipped as MetaData File not present corresponding to it.");
						failedFileRepo.save(failedFileLogs);
					}
				}
			}
		}
		else {
			for (Map.Entry<String, String> entry : inputFiles.entrySet()) {
				String file = entry.getKey();
				String extension = entry.getValue();
				newInputFiles.put(file, extension);
			}
		}
		fileLogs.setNewInputFileNames(new ArrayList<>(newInputFiles.keySet()));
		fileLogsRepository.save(fileLogs);
		List<String> targetSupportingFiles = getTargetSupportingFiles(ftpConfig.getInvoiceSupportingDocFolder(), fileLogs);
		int totalAttachments = inputFiles.size();
		processInputFiles(inputFiles, metadataFiles, targetSupportingFiles, executionMode, ftpConfig, channel, totalAttachments, newInputFiles);
	}

	private Map<String, String> getInputFiles(String invoiceInputFolder, FileLogs fileLogs) {
		Map<String, String> files = new HashMap<>();
		fileLogs.setFolder(invoiceInputFolder);

		if (invoiceInputFolder != null && !invoiceInputFolder.equals("")) {
			try {
				File ocrInputDir = new File(invoiceInputFolder);
				fileLogs.setDirName(ocrInputDir.toString());

				if (ocrInputDir.exists() && ocrInputDir.isDirectory()) {
					fileLogs.setFileExists(true);
					File[] invoiceFiles = ocrInputDir.listFiles();
					fileLogs.setTotalFile(invoiceFiles.length);
					for (File invoiceFile : invoiceFiles) {
						if (invoiceFile.isFile()) {
							String filename = invoiceFile.getName();
							log.info("file name {}", invoiceFile.getName());
							String fileName = FilenameUtils.removeExtension(filename);
							String extension = FilenameUtils.getExtension(filename);
							files.put(fileName, extension);
						}
					}
					fileLogs.setCreatedDate(ZonedDateTime.now());
					fileLogs.setInputFileNames(files.keySet().stream().collect(Collectors.toList()));
					fileLogsRepository.save(fileLogs);
				}
				else {
					log.info("invoiceInputFolder not exists");
				}
			} catch (Exception e) {
				log.error("Error while listing Target files from directory {}:", e.getMessage(), e);
				exceptionLogService.addLog("Input Files", e, "InputFiles");
			}
		}
		return files;
	}

	private List<String> getMetadataFiles(String invoiceMetadataFolder, FileLogs fileLogs) {
		List<String> files = new ArrayList<>();
		fileLogs.setFolder(invoiceMetadataFolder);
		if(invoiceMetadataFolder != null && !invoiceMetadataFolder.equals("")){
			try {
				File ocrMetaDir = new File(invoiceMetadataFolder);
				fileLogs.setDirName(ocrMetaDir.toString());
				if (ocrMetaDir.exists() && ocrMetaDir.isDirectory()) {
					fileLogs.setFileExists(true);
					File[] invoiceFiles = ocrMetaDir.listFiles();
					fileLogs.setTotalFile(invoiceFiles.length);
					for (File invoiceFile : invoiceFiles) {
						if (invoiceFile.isFile()) {
							String filename = invoiceFile.getName();
							log.info("file name {}", invoiceFile.getName());
							String fileNameWithOutExt = FilenameUtils.removeExtension(filename);
							files.add(fileNameWithOutExt);
						}
					}
					fileLogs.setCreatedDate(ZonedDateTime.now());
					fileLogs.setMetaFileNames(files);
					fileLogsRepository.save(fileLogs);
				}
				else {
					log.info("invoiceMetadataFolder not exists");
					fileLogs.setFileExists(false);
				}
			} catch (Exception e) {
				log.error("Error while listing Meta files from directory {}:", e.getMessage(), e);
				exceptionLogService.addLog("Meta Files", e, "MetaFiles");
			}
		}
		return files;
	}

	private List<String> getTargetSupportingFiles(String invoiceSupportingDocFolder, FileLogs fileLogs) {
		List<String> files = new ArrayList<>();
		fileLogs.setFolder(invoiceSupportingDocFolder);

		if(invoiceSupportingDocFolder != null && !invoiceSupportingDocFolder.equals("")) {
			try {
				File ocrSupportDir = new File(invoiceSupportingDocFolder);
				fileLogs.setDirName(ocrSupportDir.toString());
				if (ocrSupportDir.exists() && ocrSupportDir.isDirectory()) {
					File[] invoiceFiles = ocrSupportDir.listFiles();
					fileLogs.setTotalFile(invoiceFiles.length);
					for (File invoiceFile : invoiceFiles) {
						if (invoiceFile.isDirectory()) {
							String filename = invoiceFile.getName();
							files.add(filename);
						}
					}
					fileLogs.setCreatedDate(ZonedDateTime.now());
					fileLogs.setSupportFileNames(files);
					fileLogsRepository.save(fileLogs);
				}
				else {
					log.info("invoiceSupportingDocFolder not exists");
				}
			} catch (Exception e) {
				log.error("Error while listing Target Supporting files from directory {}:", e.getMessage(), e);
				exceptionLogService.addLog("Supporting Files", e, "SupportingFiles");
			}
		}
		return files;
	}

	private void processInputFiles(Map<String, String> inputFiles, List<String> metadataFiles,
								   List<String> targetSupportingFiles, int executionMode, ChannelFtpConfig ftpConfig, Channels channels,
								   int totalAttachments, Map<String, String> newInputFiles) {
		try {
			log.info("processInputFiles() method");
			String logTxId=UUID.randomUUID().toString();

			ChannelExecutionLog exlog=new ChannelExecutionLog();
			exlog.setTxId(logTxId);
			exlog.setChanneld(channels.getId());
			exlog.setStartTime(ZonedDateTime.now());
			exlog.setExType(executionMode);
			exlog.setCount(totalAttachments);
			channelExecutionLogRepository.save(exlog);

			String invoiceStatus = "";
			for (Map.Entry<String, String> entry : newInputFiles.entrySet()) {
				String targetFile = entry.getKey();
				String extension = entry.getValue();
				Map<String, String> listOfFiles = new HashMap<>();
				try {
					if (channels.isMetadata()) {
						localScannerService.scannedInvoices(metadataFiles, targetFile, listOfFiles, ftpConfig, totalAttachments,
								logTxId, channels, invoiceStatus, targetSupportingFiles, exlog, extension);
					}
					else if (channels.isNoMetadata()) {
						localNonScannerService.nonScannedInvoices(metadataFiles, targetFile, listOfFiles, ftpConfig, totalAttachments,
								logTxId, channels, invoiceStatus, targetSupportingFiles, exlog, extension);
					}
				} catch (Exception e) {
					e.printStackTrace();
					exceptionLogService.addLog("Process Input Files", e, "processInputFiles");
				}
			}
			exlog.setStatus("success");
			exlog.setCompletionTime(ZonedDateTime.now());
			channelExecutionLogRepository.save(exlog);
		} catch (Exception e) {
			exceptionLogService.addLog("Process Input Files", e, "ProcessInputFiles");
		}

	}

}
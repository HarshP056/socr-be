package com.smartdocs.smartkey.component;

import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import org.apache.commons.io.FilenameUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jcraft.jsch.Channel;
import com.jcraft.jsch.ChannelSftp;
import com.jcraft.jsch.JSch;
import com.jcraft.jsch.Session;
import com.jcraft.jsch.SftpException;
import com.smartdocs.log.model.ChannelExecutionLog;
import com.smartdocs.model.Channels;
import com.smartdocs.model.helper.ChannelFtpConfig;
import com.smartdocs.repository.ChannelExecutionLogRepository;
import com.smartdocs.rest.service.ExceptionLogService;
import com.smartdocs.smartkey.service.FtpNonScannerService;
import com.smartdocs.smartkey.service.FtpScannerService;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class FTPReadAttachmentProcessor {

	public static final String FILE_PROCESSED = "Processed";
	public static final String FILE_FAILED = "Failed";
	
	@Autowired
	private ChannelExecutionLogRepository channelExecutionLogRepository;
	
	@Autowired
	private FtpScannerService ftpScannerService;
	
	@Autowired
	private FtpNonScannerService ftpNonScannerService;
	
	@Autowired
	private ExceptionLogService exceptionLogService;
	
	public void readFile(Channels channels, int executionMode) {
		Session session = null;
		Channel channel = null;
		ChannelSftp channelSftp = null;
		ChannelFtpConfig ftpConfig = channels.getChannelFtpConfig();
		try {
			JSch jsch = new JSch();
			session = jsch.getSession(ftpConfig.getUsername(), ftpConfig.getHost(), ftpConfig.getPort());
			session.setPassword(ftpConfig.getPassword());
			java.util.Properties config = new java.util.Properties();
			config.put("StrictHostKeyChecking", "no");
			session.setConfig(config);
			session.connect();
			log.info("Host connected.");
			channel = session.openChannel("sftp");
			channel.connect();
			log.info("sftp channel opened and connected.");
			channelSftp = (ChannelSftp) channel;

			List<String> inputFiles = getInputFiles(channelSftp, ftpConfig.getInvoiceInputFolder());
			List<String> metadataFiles = getMetadataFiles(channelSftp, ftpConfig.getInvoiceMetadataFolder());
			List<String> targetSupportingFiles = getTargetSupportingFiles(channelSftp, ftpConfig.getInvoiceSupportingDocFolder());
			int totalAttachments = inputFiles.size();
			processInputFiles(inputFiles, channelSftp, metadataFiles, targetSupportingFiles, executionMode, ftpConfig, channels, totalAttachments);

		} catch (Exception e) {
			log.error("An error occurred during SFTP processing", e);
			exceptionLogService.addLog("FTPReadAttachmentProcessor", e, "readFile");
		} finally {
			channelSftp.exit();
			log.info("sftp Channel exited.");
			channel.disconnect();
			log.info("Channel disconnected.");
			session.disconnect();
			log.info("Host Session disconnected.");
		}

	}

	private void processInputFiles(List<String> inputFiles, ChannelSftp channelSftp, List<String> metadataFiles,
			List<String> targetSupportingFiles, int executionMode, ChannelFtpConfig ftpConfig, Channels channels, int totalAttachments) throws SftpException {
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
			for (String targetFile : inputFiles) {
				Map<String, String> listOfFiles = new HashMap<>();
				try {
					if(channels.isMetadata()) {
						ftpScannerService.scannedInvoices(metadataFiles, targetFile, listOfFiles, ftpConfig, totalAttachments,
								logTxId, channels, invoiceStatus, channelSftp, targetSupportingFiles, exlog);
					}
					else if(channels.isNoMetadata()) {
						ftpNonScannerService.nonScannedInvoices(metadataFiles, targetFile, listOfFiles, ftpConfig, totalAttachments,
								logTxId, channels, invoiceStatus, channelSftp, exlog);
					}
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
			exlog.setCompletionTime(ZonedDateTime.now());
		    channelExecutionLogRepository.save(exlog);		
		} catch (Exception e) {
			exceptionLogService.addLog("Process Input Files", e, "ProcessInputFiles");
		}
	}

	private List<String> getInputFiles(ChannelSftp channelSftp, String inputFolder) {
		List<String> files = new ArrayList<>();
		try {
			@SuppressWarnings("unchecked")
			List<ChannelSftp.LsEntry> fileList = channelSftp.ls(inputFolder);

			for (ChannelSftp.LsEntry entry : fileList) {
				String filename = entry.getFilename();
				if (!entry.getAttrs().isDir() && (!filename.equals(".")) && (!filename.equals(".."))) {
					String fileNameWithOutExt = FilenameUtils.removeExtension(filename);
					files.add(fileNameWithOutExt);
				}

			}
		} catch (SftpException e) {
			log.error("Error while listing SFTP Client Target files from directory {}:", e.getMessage(), e);
			exceptionLogService.addLog("FTPReadAttachmentProcessor", e, "getInputFiles");
		}
		return files;
	}
	
	private List<String> getMetadataFiles(ChannelSftp channelSftp, String metaDataFolder) {
		List<String> files = new ArrayList<>();
		try {
			@SuppressWarnings("unchecked")
			List<ChannelSftp.LsEntry> fileList = channelSftp.ls(metaDataFolder);

			for (ChannelSftp.LsEntry entry : fileList) {
				String filename = entry.getFilename();
				if (!entry.getAttrs().isDir() && (!filename.equals(".")) && (!filename.equals(".."))) {
					String fileNameWithOutExt = FilenameUtils.removeExtension(filename);
					files.add(fileNameWithOutExt);
				}

			}
		} catch (SftpException e) {
			log.error("Error while listing SFTP Client Target files from directory {}:", e.getMessage(), e);
			exceptionLogService.addLog("FTPReadAttachmentProcessor", e, "getMetadataFiles");
		}
		return files;
	}
	
	private List<String> getTargetSupportingFiles(ChannelSftp channelSftp, String targetSupporting) {
		List<String> files = new ArrayList<>();
		try {

			@SuppressWarnings("unchecked")
			List<ChannelSftp.LsEntry> fileList = channelSftp.ls(targetSupporting);

			for (ChannelSftp.LsEntry entry : fileList) {
				String filename = entry.getFilename();
				if (entry.getAttrs().isDir() && (!filename.equals(".")) && (!filename.equals(".."))) {
					files.add(filename);
				}

			}
		} catch (SftpException e) {
			log.error("Error while listing SFTP Client Target supporting files from directory {}:", e);
			exceptionLogService.addLog("FTPReadAttachmentProcessor", e, "getTargetSupportingFiles");
		}
		return files;

	}

}

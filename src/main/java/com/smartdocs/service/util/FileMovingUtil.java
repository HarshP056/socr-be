package com.smartdocs.service.util;

import java.io.File;
import java.io.IOException;
import java.net.MalformedURLException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.smartdocs.model.Channels;
import com.smartdocs.model.helper.ChannelFtpConfig;
import com.smartdocs.rest.service.ExceptionLogService;

import jcifs.smb.SmbException;
import jcifs.smb.SmbFile;
import jcifs.smb.SmbFileInputStream;
import jcifs.smb.SmbFileOutputStream;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class FileMovingUtil {
	
	public static final String FILE_PROCESSED = "Processed";
	public static final String FILE_FAILED = "Failed";
	public static final String FILE_SYSTEM = "File System";
	
	@Autowired
	private ExceptionLogService exceptionLogService;

	public void moveFileToFailedFolder(String invoiceInputFolder, String processedFolder, String targetFile, String extension) throws MalformedURLException {
		String sourceUrl = invoiceInputFolder;
		String targetUrl = "";
		String baseName = targetFile;
		if(extension.equalsIgnoreCase("pdf")) {
			targetUrl = processedFolder + File.separator + targetFile + ".pdf";
		}
		else{
			targetUrl = processedFolder + File.separator + targetFile + "." + extension;
		}

		SmbFile sourceFile = new SmbFile(sourceUrl);
		SmbFile targetFiles = new SmbFile(targetUrl);
		int count = 1;
		try {
			while (targetFiles.exists()) {
				String newFileName = baseName + "_" + count + "." + extension;
				targetUrl = processedFolder + File.separator + newFileName;
				targetFiles = new SmbFile(targetUrl);
				count++;
			}
			sourceFile.renameTo(targetFiles);
		}
		catch (SmbException e) {
			e.printStackTrace();
			exceptionLogService.addLog("File Moving Utils", e, "moveFileToFolder");
		}catch (IOException e) {
			e.printStackTrace();
			exceptionLogService.addLog("File Moving Utils", e, "moveFileToFolder");
		}
	}

	public boolean moveFileToFolder(String invoiceInputFolder, String processedFolder, String targetFile, String failedFolder) throws MalformedURLException {
		String sourceUrl = invoiceInputFolder;
		String targetUrl = processedFolder + File.separator + targetFile + ".pdf";
		String failedUrl = failedFolder + File.separator + targetFile + ".pdf";

		SmbFile sourceFile = new SmbFile(sourceUrl);
		SmbFile targetFiles = new SmbFile(targetUrl);
		SmbFile failedFile = new SmbFile(failedUrl);

		int maxRetries = 3;
		int attempt = 0;
		long delayMillis = 2000;
		while (attempt < maxRetries) {
			try {
				if(targetFiles.exists()){
					String baseName = targetFile;
					String name = baseName;
					String extension = ".pdf";
					int count = 1;
					while (failedFile.exists()) {
						String newName = name + "_" + count + extension;
						failedFile = new SmbFile(failedFolder + File.separator + newName);
						count++;
					}
					log.info("File already Exists in Processed Folder....Moving to Failed Folder");
					sourceFile.copyTo(failedFile);
					if(failedFile.exists() && failedFile.length() == sourceFile.length()){
						sourceFile.delete();
					}
					else{
						log.info("Copy failed: failed file does not match source file");
					}
					return false;
				}
				else{
					sourceFile.copyTo(targetFiles);
					if(targetFiles.exists() && targetFiles.length() == sourceFile.length()){
						sourceFile.delete();
					}
					else{
						log.info("Copy failed: target file does not match source file");
					}
					return true;
				}
			} catch (IOException e) {
				attempt++;
				log.info("Attempt " + attempt + "failed to move file: " + e.getMessage());
				if(attempt >= maxRetries){
					exceptionLogService.addLog("File Moving Utils", e, "moveFileToFolder");
					return false;
				}
				try {
					Thread.sleep(delayMillis);
				}
				catch (InterruptedException ex) {
					Thread.currentThread().interrupt();
					return false;
				}

			}
		}
		return false;
	}

	public void moveMetaFileToFolder(String invoiceInputFolder, String processedFolder, String targetFile) throws MalformedURLException {
		String sourceUrl = invoiceInputFolder;
		String targetUrl = processedFolder + File.separator + targetFile + ".xml";

		SmbFile sourceFile = new SmbFile(sourceUrl);
		SmbFile targetFiles = new SmbFile(targetUrl);
		try {
			sourceFile.copyTo(targetFiles);
			if(targetFiles.exists() && targetFiles.length() == sourceFile.length()){
				sourceFile.delete();
			}
			else{
				log.info("Copy failed: target file does not match source file");
			}
		} catch (IOException e) {
			e.printStackTrace();
			exceptionLogService.addLog("File Moving Utils", e, "moveMetaFileToFolder");
		}
	}

	public void moveSupportingFileToFolder(String source, String dest, String targetFile) throws MalformedURLException {
		String sourceUrl = source;
		String targetUrl = dest + File.separator + targetFile;

		SmbFile sourceFile = new SmbFile(sourceUrl);
		SmbFile targetFiles = new SmbFile(targetUrl);
		try {
			sourceFile.copyTo(targetFiles);
			if(targetFiles.exists() && targetFiles.length() == sourceFile.length()){
				sourceFile.delete();
			}
			else{
				log.info("Copy failed: target file does not match source file");
			}
		} catch (IOException e) {
			e.printStackTrace();
			exceptionLogService.addLog("File Moving Utils", e, "moveSupportingFileToFolder");
		}
	}

	public boolean fileExists(String sourcePath) {
		try {
			SmbFile smbFile = new SmbFile(sourcePath);
			return smbFile.exists();
		} catch (SmbException | MalformedURLException e) {
			e.printStackTrace();
			exceptionLogService.addLog("File Moving Utils", e, "fileExists");
			return false;
		}
	}

	public boolean processInputFiles(String targetFile, ChannelFtpConfig ftpConfig, Channels channels) throws MalformedURLException {
		String sourcePath = ftpConfig.getInvoiceInputFolder() + targetFile + ".pdf";
		String destPath = ftpConfig.getInvoiceInputFolder() + FILE_PROCESSED;
		String destExportPath = ftpConfig.getInvoiceOutputFolder();
		String failedPath = ftpConfig.getInvoiceInputFolder() + FILE_FAILED;

		try {
			if (fileExists(sourcePath)) {
				if(channels.getOutputType().equalsIgnoreCase(FILE_SYSTEM)) {
					createFolderIfNotExist(destExportPath);
					copyFileToFolder(sourcePath, destExportPath, targetFile);
					log.info("Copied file {} to export folder: {}", sourcePath, destExportPath);
				}
				createFolderIfNotExist(destPath);
				createFolderIfNotExist(failedPath);
				log.info("Moved file {} to {}", sourcePath, destPath);
				return moveFileToFolder(sourcePath, destPath, targetFile, failedPath);
			} else {
				log.warn("File {} does not exist and cannot be moved", sourcePath);
			}
		} catch (Exception e) {
			exceptionLogService.addLog("File Moving Utils", e, "processInputFiles");
		}
		return false;
	}

	private void copyFileToFolder(String sourcePath, String destExportPath, String targetFile) throws MalformedURLException {
		String sourceUrl = sourcePath;
		String targetUrl = destExportPath + File.separator + targetFile + ".pdf";

		SmbFile sourceFile = new SmbFile(sourceUrl);
		SmbFile targetFiles = new SmbFile(targetUrl);
		SmbFileInputStream in = null;
		SmbFileOutputStream out = null;
		try {
			in = new SmbFileInputStream(sourceFile);
			out = new SmbFileOutputStream(targetFiles);

			byte[] buffer = new byte[8192];
			int bytesRead;
			while ((bytesRead = in.read(buffer)) > 0) {
				out.write(buffer, 0, bytesRead);
			}
		} catch (IOException e) {
			e.printStackTrace();
			exceptionLogService.addLog("File Moving Utils", e, "copyFileToFolder");
		} finally {
			try {
				if (in != null) {
					in.close();
				}
				if (out != null) {
					out.close();
				}
			} catch (IOException e) {
				e.printStackTrace();
			}
		}

	}

	public void createFolderIfNotExist(String destPath) {
		try (SmbFile file = new SmbFile(destPath);) {

			if (!file.isDirectory()) {
				file.mkdir();
			}
		} catch (Exception e) {
			e.printStackTrace();
			exceptionLogService.addLog("File Moving Utils", e, "createFolderIfNotExist");
		}

	}

	public void processMetadataFiles(String targetFile, ChannelFtpConfig ftpConfig) throws MalformedURLException {
		String sourcePath = ftpConfig.getInvoiceMetadataFolder() + targetFile + ".xml";
		String destPath = ftpConfig.getInvoiceMetadataFolder() + FILE_PROCESSED;

		try {
			if (fileExists(sourcePath)) {
				createFolderIfNotExist(destPath);
				moveMetaFileToFolder(sourcePath, destPath, targetFile);
				log.info("Moved file {} to {}", sourcePath, destPath);
			} else {
				log.warn("File {} does not exist and cannot be moved", sourcePath);
			}
		} catch (Exception e) {
			exceptionLogService.addLog("File Moving Utils", e, "processMetadataFiles");
		}
	}

	public void processTargetSupportingFile(String targetFile, ChannelFtpConfig ftpConfig) throws IOException {
		String sourcePath = "";
		String destPath = "";
		if(ftpConfig.getInvoiceSupportingDocFolder() != null && !ftpConfig.getInvoiceSupportingDocFolder().isEmpty()) {
			sourcePath = ftpConfig.getInvoiceSupportingDocFolder() + targetFile;
			destPath = ftpConfig.getInvoiceSupportingDocFolder() + FILE_PROCESSED;
		}
		try {
			if (!sourcePath.isEmpty() && fileExists(sourcePath)) {
				createFolderIfNotExist(destPath);
				moveSupportingFileToFolder(sourcePath, destPath, targetFile);
				log.info("Moved file {} to {}", sourcePath, destPath);
			} else {
				log.warn("File {} does not exist and cannot be moved", sourcePath);
			}
		} catch (Exception e) {
			exceptionLogService.addLog("File Moving Utils", e, "processTargetSupportingFile");
		}
	}

	public void processTargetSupportingFileNotExist(String targetFile,ChannelFtpConfig ftpConfig) throws MalformedURLException {
		String sourcePath = "";
		String destPath = "";
		if(ftpConfig.getInvoiceSupportingDocFolder() != null && !ftpConfig.getInvoiceSupportingDocFolder().isEmpty()) {
			sourcePath = ftpConfig.getInvoiceSupportingDocFolder() + targetFile;
			destPath = ftpConfig.getInvoiceSupportingDocFolder() + FILE_FAILED;
		}

		try {
			if (!sourcePath.isEmpty() &&  fileExists(sourcePath)) {
				createFolderIfNotExist(destPath);
				moveSupportingFileToFolder(sourcePath, destPath, targetFile);
				log.info("Moved file {} to {}", sourcePath, destPath);
			}
			else {
				log.warn("File {} does not exist and cannot be moved", sourcePath);
			}
		} catch (Exception e) {
			exceptionLogService.addLog("File Moving Utils", e, "processTargetSupportingFileNotExist");
		}
	}

	public void processFailedInputFiles(String targetFile, ChannelFtpConfig ftpConfig, String extension) throws MalformedURLException {
		String sourcePath = "";
		if(extension.equalsIgnoreCase("pdf")){
			sourcePath = ftpConfig.getInvoiceInputFolder() + targetFile + ".pdf";
		}
		else{
			sourcePath = ftpConfig.getInvoiceInputFolder() + targetFile + "." + extension;
		}
		String destPath = ftpConfig.getInvoiceInputFolder() + FILE_FAILED;
		try {
			if (fileExists(sourcePath)) {
				createFolderIfNotExist(destPath);
				moveFileToFailedFolder(sourcePath, destPath, targetFile, extension);
				log.info("Moved file {} to {}", sourcePath, destPath);
			} else {
				log.warn("File {} does not exist and cannot be moved", sourcePath);
			}
		} catch (Exception e) {
			exceptionLogService.addLog("File Moving Utils", e, "processFailedInputFiles");
		}

	}

	public void processFailedMetaFiles(String targetFile, ChannelFtpConfig ftpConfig) throws MalformedURLException {
		String sourcePath = ftpConfig.getInvoiceMetadataFolder() + targetFile + ".xml";
		String destPath = ftpConfig.getInvoiceMetadataFolder() + FILE_FAILED;
		try {
			if (fileExists(sourcePath)) {
				createFolderIfNotExist(destPath);
				moveMetaFileToFolder(sourcePath, destPath, targetFile);
				log.info("Moved file {} to {}", sourcePath, destPath);
			} else {
				log.warn("File {} does not exist and cannot be moved", sourcePath);
			}
		} catch (Exception e) {
			exceptionLogService.addLog("File Moving Utils", e, "processFailedMetaFiles");
		}

	}

}

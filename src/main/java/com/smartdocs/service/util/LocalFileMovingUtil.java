package com.smartdocs.service.util;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import com.smartdocs.model.Channels;
import com.smartdocs.rest.service.ExceptionLogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.smartdocs.model.helper.ChannelFtpConfig;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class LocalFileMovingUtil {

	public static final String FILE_PROCESSED = "Processed";
	public static final String FILE_FAILED = "Failed";

	@Autowired
	private ExceptionLogService exceptionLogService;

	public boolean processInputFiles(String targetFile, ChannelFtpConfig ftpConfig, Channels channels) throws IOException {
		String sourcePath = ftpConfig.getInvoiceInputFolder() + targetFile + ".pdf";
		String destPath = ftpConfig.getInvoiceInputFolder() + FILE_PROCESSED;
		String failedPath = ftpConfig.getInvoiceInputFolder() + FILE_FAILED;
		if (fileExists(sourcePath)) {
			createFolderIfNotExist(destPath);
			createFolderIfNotExist(destPath);
			log.info("Moved file {} to {}", sourcePath, destPath);
			return moveFileToFolder(sourcePath, destPath, targetFile, failedPath);
		} else {
			log.warn("File {} does not exist and cannot be moved", sourcePath);
		}
		return false;
	}

	public void createFolderIfNotExist(String destPath) {
		try {
			File directory = new File(destPath);
			if (!directory.exists()) {
				boolean success = directory.mkdirs();
				if (!success) {
					System.out.println("Failed to create directory: " + destPath);
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
			exceptionLogService.addLog("File Moving Utils", e, "createDirectory");
		}
	}

	public void processFailedInputFiles(String targetFile, ChannelFtpConfig ftpConfig, String extension) throws IOException {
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
				moveFailedFileToFolder(sourcePath, destPath, targetFile, extension);
				log.info("Moved file {} to {}", sourcePath, destPath);
			} else {
				log.warn("File {} does not exist and cannot be moved", sourcePath);
			}
		}
		catch (Exception e){
			exceptionLogService.addLog("Local File Moving Utils", e, "processFailedInputFiles");
		}
	}

	public void processMetadataFiles(String targetFile, ChannelFtpConfig ftpConfig) throws IOException {
		String sourcePath = ftpConfig.getInvoiceMetadataFolder() + targetFile + ".xml";
		String destPath = ftpConfig.getInvoiceMetadataFolder() + FILE_PROCESSED;

		if (fileExists(sourcePath)) {
			createFolderIfNotExist(destPath);
			moveMetaFileToFolder(sourcePath, destPath, targetFile);
			log.info("Moved file {} to {}", sourcePath, destPath);
		} else {
			log.warn("File {} does not exist and cannot be moved", sourcePath);
		}
	}

	private void moveMetaFileToFolder(String source, String destPath, String targetFile) {
		Path sourcePath = Paths.get(source);
		Path targetPath = Paths.get(destPath, targetFile + ".xml");
		try {
			Files.move(sourcePath, targetPath);
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	public void processFailedMetaFiles(String targetFile, ChannelFtpConfig ftpConfig) throws IOException {
		String sourcePath = ftpConfig.getInvoiceMetadataFolder() + targetFile + ".xml";
		String destPath = ftpConfig.getInvoiceMetadataFolder() + FILE_FAILED;
		if (fileExists(sourcePath)) {
			createFolderIfNotExist(destPath);
			moveMetaFileToFolder(sourcePath, destPath, targetFile);
			log.info("Moved file {} to {}", sourcePath, destPath);
		} else {
			log.warn("File {} does not exist and cannot be moved", sourcePath);
		}

	}

	private boolean moveFileToFolder(String source, String dest, String targetFile, String failedFile) throws IOException {
		Path sourcePath = Paths.get(source);
		Path targetPath = Paths.get(dest, targetFile + ".pdf");
		Path failedPath = Paths.get(failedFile, targetFile + ".pdf");
		int maxRetries = 3;
		int attempt = 0;
		long delayMillis = 2000;
		while (attempt < maxRetries) {
			try {
				File target = targetPath.toFile();

				if(Files.exists(targetPath)){
					String baseName = target.getName();
					String name = baseName;
					String extension = "";
					int dotIndex = baseName.lastIndexOf(".");
					if (dotIndex != -1) {
						name = baseName.substring(0, dotIndex);
						extension = baseName.substring(dotIndex);
					}
					int count = 1;
					while (Files.exists(failedPath)) {
						String newName = name + "_" + count + extension;
						failedPath = failedPath.getParent().resolve(newName);
						count++;
					}
					Files.move(sourcePath, failedPath);
					return false;
				}
				else{
					Files.move(sourcePath, targetPath);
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

	private void moveFailedFileToFolder(String source, String dest, String targetFile, String extension) throws IOException {
		Path sourcePath = Paths.get(source);
		Path targetPath;
		if(extension.equalsIgnoreCase("pdf")){
			targetPath = Paths.get(dest, targetFile + ".pdf");
		}
		else{
			targetPath = Paths.get(dest, targetFile + "." + extension);
		}

		try {
			File target = targetPath.toFile();

			String baseName = target.getName();
			String name = baseName;
			String extnsn = "";
			int dotIndex = baseName.lastIndexOf(".");
			if (dotIndex != -1) {
				name = baseName.substring(0, dotIndex);
				extnsn = baseName.substring(dotIndex);
			}
			int count = 1;

			while (Files.exists(targetPath)) {
				String newName = name + "_" + count + extnsn;
				targetPath = targetPath.getParent().resolve(newName);
				count++;
			}
			Files.move(sourcePath, targetPath);
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	private boolean fileExists(String sourcePath) {
		Path path = Paths.get(sourcePath);
		return Files.exists(path);
	}

	public void processTargetSupportingFile(String targetFile, ChannelFtpConfig ftpConfig) throws IOException {
		String sourcePath = ftpConfig.getInvoiceSupportingDocFolder() + targetFile;
		String destPath = ftpConfig.getInvoiceSupportingDocFolder() + FILE_PROCESSED;

		if (fileExists(sourcePath)) {
			createFolderIfNotExist(destPath);
			moveSupportingFileToFolder(sourcePath, destPath, targetFile);
			log.info("Moved file {} to {}", sourcePath, destPath);
		} else {
			log.warn("File {} does not exist and cannot be moved", sourcePath);
		}
	}

	public void processTargetSupportingFileNotExist(String targetFile, ChannelFtpConfig ftpConfig) throws IOException {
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
		}
		catch (Exception e) {
			exceptionLogService.addLog("Local File Moving Utils", e, "processTargetSupportingFileNotExist");
		}

	}

	private void moveSupportingFileToFolder(String source, String dest, String targetFile) throws IOException {
		Path sourcePath = Paths.get(source);
		Path targetPath = Paths.get(dest, targetFile);
		try {
			Files.createDirectories(targetPath.getParent());
			Files.move(sourcePath, targetPath);
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

}
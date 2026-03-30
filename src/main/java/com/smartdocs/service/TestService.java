package com.smartdocs.service;

import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Properties;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.smartdocs.rest.service.ExceptionLogService;

import jcifs.CIFSContext;
import jcifs.CIFSException;
import jcifs.Configuration;
import jcifs.config.PropertyConfiguration;
import jcifs.context.BaseContext;
import jcifs.smb.SmbFile;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class TestService {

	@Autowired
	private ExceptionLogService exceptionLogService;
	public String getInputFiles() {

		try {
			String path = "\\\\65.21.76.40\\SmartDocs\\SOCR\\Test_Paths\\OCR-INPUT\\SMS_2610010197.pdf";
			System.out.println("path :"+ path);
			File parentFile = new File(path);

			if (parentFile.exists()) {
				if (parentFile.isFile()) {
					return parentFile.getName();
				}
			} else {
				log.error("File does not exist ");
				return "File does not exist 1";

			}

		} catch (Exception e) {
			log.error("Error while listing Target files from directory {}:", e.getMessage(), e);
			exceptionLogService.addLog("Input Files", e, "InputFiles");

		}
		return "File does not exist 2";
	}
	public String getInputFiles1() {

		try {
			String path = "//\\65.21.76.40\\SmartDocs\\SOCR\\Test_Paths\\OCR-INPUT\\SMS_2610010197.pdf";
			System.out.println("path :"+ path);
			File parentFile = new File(path);

			if (parentFile.exists()) {
				if (parentFile.isFile()) {
					return parentFile.getName();
				}
			} else {
				log.error("File does not exist");
				exceptionLogService.addLog("File does not exist", null, "File does not exist");
				return "File does not exist";

			}

		} catch (Exception e) {
			log.error("Error while listing Target files from directory {}:", e.getMessage(), e);
			exceptionLogService.addLog("Input Files", e, "InputFiles");

		}
		return "File does not exist";
	}

	public String getInputFiles2() throws CIFSException {

		Properties properties = new Properties();
		properties.setProperty("jcifs.smb.client.disablePlainTextPasswords", "false");
		Configuration config = new PropertyConfiguration(properties);
		CIFSContext baseContext = new BaseContext(config);
		try (SmbFile smb = new SmbFile("smb://65.21.76.40/SmartDocs/SOCR/Test_Paths/OCR-INPUT/SMS_2610010197.pdf",
				baseContext);) {
			smb.connect();
			if (smb.exists() && smb.isFile()) {
				return smb.getName();
			} else {
				return "File does not exist";
			}
		} catch (IOException e) {
			e.printStackTrace();
			exceptionLogService.addLog("Input Files", e, "InputFiles");
		}

		return "File does not exist";

	}

	public String getInputFiles21() throws CIFSException {

		String response="1";
		try (SmbFile smb = new SmbFile("smb://65.21.76.40/SmartDocs/SOCR/Test_Paths/OCR-INPUT/SMS_2610010197.pdf");) {
			smb.connect();
			if (smb.exists() && smb.isFile()) {
				  response="2"+smb.getName();
			} else {
				  response="3";
			}
			
		} catch (IOException e) {
			e.printStackTrace();
			exceptionLogService.addLog("Input Files", e, "InputFiles");
			  response="4";
		}
		return response;
		

	}
	public String getInputFiles22() throws CIFSException {

		String response="1";
		   String networkPath = "smb://65.21.76.40/SmartDocs/SOCR/Test_Paths/OCR-INPUT/";

		try (SmbFile smbFolder  = new SmbFile("smb://65.21.76.40/SmartDocs/SOCR/Test_Paths/OCR-INPUT/");) {
			 if (smbFolder.isDirectory()) {
				 response="-";
	                SmbFile[] files = smbFolder.listFiles();
	                for (SmbFile file : files) {
	                    System.out.println("Name: " + file.getName() + (file.isDirectory() ? " [Directory]" : " [File]"));
	                    response=  response+"Name: " + file.getName() + (file.isDirectory() ? " [Directory]" : " [File]");
	                }
	            } else {
	                System.out.println(networkPath + " is not a directory.");
	                response="2"+networkPath + " is not a directory.";
	                
	            }
			 			
		} catch (IOException e) {
			e.printStackTrace();
			exceptionLogService.addLog("Input Files", e, "InputFiles");
			  response="4";
		}
		return response;
		

	}
	public String getInputFiles3() {

		try {
			File parentFile = new File(
					new URI("file://65.21.76.40/SmartDocs/SOCR/Test_Paths/OCR-INPUT/SMS_2610010197.pdf"));

			if (parentFile.exists()) {
				if (parentFile.isFile()) {
					return parentFile.getName();
				}
			} else {
				log.error("File does not exist");
				return "File does not exist";
				
			}
				

		} catch (Exception e) {
			log.error("Error while listing Target files from directory {}:", e.getMessage(), e);
			exceptionLogService.addLog("Input Files", e, "InputFiles");

		}
		return "File does not exist";

	}
	public String getInputFiles31() {

		try {
			File parentFile = new File(
					new URI("file://65.21.76.40/SmartDocs/SOCR/Test_Paths/OCR-INPUT/SMS_2610010197.pdf"));

			if (parentFile.exists()) {
				if (parentFile.isFile()) {
					return parentFile.getName();
				}
			} else {
				log.error("File does not exist");
				return "File does not exist";
				
			}
				

		} catch (Exception e) {
			log.error("Error while listing Target files from directory {}:", e.getMessage(), e);
			exceptionLogService.addLog("Input Files", e, "InputFiles");

		}
		return "File does not exist";

	}
	public String getInputFiles4() {

		String networkPath = "//65.21.76.40/SmartDocs/SOCR/Test_Paths/OCR-INPUT/SMS_2610010197.pdf";

		try (DirectoryStream<Path> stream = Files.newDirectoryStream(Paths.get(networkPath))) {
			for (Path file : stream) {
				if (file.toFile().isFile()) {
					return file.getFileName().toString();
				} else {
					return "File does not exist";

				}
			}
		} catch (IOException e) {
			e.printStackTrace();
			exceptionLogService.addLog("Input Files", e, "InputFiles");
		}
		return "File does not exist";
	}

	public String getInputFiles5() {

		try {
			// Map the network drive (Windows)
			Process p = Runtime.getRuntime().exec("net use Z: \\\\65.21.76.40\\SmartDocs\\SOCR\\Test_Paths\\OCR-INPUT\\SMS_2610010197.pdf");

			// Wait for the process to complete
			p.waitFor();
			// Access the mapped drive
			File networkFolder = new File("Z:\\");
			File[] files = networkFolder.listFiles();
			if (files != null) {
				for (File file : files) {
					if (file.isFile()) {
						return file.getName();
					} else {
						return "File does not exist";
					}
				}
			}
			Runtime.getRuntime().exec("net use Z: /delete").waitFor();

		} catch (IOException | InterruptedException e) {
			e.printStackTrace();
			exceptionLogService.addLog("Input Files", e, "InputFiles");
		}
		return "File does not exist";

	}
}

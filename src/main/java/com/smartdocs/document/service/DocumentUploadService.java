package com.smartdocs.document.service;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.TimeZone;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.smartdocs.model.SmartStoreConfiguration;
import com.smartdocs.rest.service.ExceptionLogService;
import com.smartdocs.service.util.RSAUtil;

@Slf4j
@Service
public class DocumentUploadService {
	
	@Autowired
	private ExceptionLogService exceptionLogService;

	public String buildURL(SmartStoreConfiguration smartStoreConfiguration, String documentId, String method,
			String fileName) {

		if (smartStoreConfiguration.getExpiration() != null) {
			return buildURL(smartStoreConfiguration, documentId, method);
		}
		String expiration = null;
		String secKey = null;
		String url = "";
		String fileextension = "";
		try {
			expiration = convertLocalTimeToUTCPlus(10);
			if (fileName != null) {
				fileextension = getFileExtension(fileName);
			}
			String appendedText = null;
			url = smartStoreConfiguration.getServerURL();
			url = url + "" + smartStoreConfiguration.getSystem() + "?" + method;

			url = url + "&pVersion=" + smartStoreConfiguration.getPVersion();
			url = url + "&contRep=" + smartStoreConfiguration.getContRep();
			url = url + "&docId=" + documentId;

			if (method.equals("create")) {
				url = url + "&compId=" + smartStoreConfiguration.getCompId() + fileextension;
				url = url + "&docProt=rud";
				url = url + "&accessMode=c";
				appendedText = smartStoreConfiguration.getContRep() + documentId + smartStoreConfiguration.getCompId()
						+ fileextension + "rud" + "c" + smartStoreConfiguration.getAuthId().replace("%3D", "=")
						+ expiration;
			} else {
				url = url + "&accessMode=r";
				appendedText = smartStoreConfiguration.getContRep() + documentId + "r"
						+ smartStoreConfiguration.getAuthId().replace("%3D", "=") + expiration;
			}
			url = url + "&authId=" + smartStoreConfiguration.getAuthId();
			url = url + "&expiration=" + expiration;
			url = url + "&ssp=true";

			String publicKey = smartStoreConfiguration.getSecKey();
			secKey = RSAUtil.encryptMessage(appendedText, publicKey);
			url = url + "&secKey=" + secKey;
		} catch (Exception e) {
			log.error("Error in buildURL", e);
			exceptionLogService.addLog("DocumentUploadService", e, "buildURL");
		}

		return url;
	}

	public static String convertLocalTimeToUTCPlus(int minuts) {
		final SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMddHHmmss");

		sdf.setTimeZone(TimeZone.getTimeZone("UTC"));

		return sdf.format(addHoursToJavaUtilDate(new Date(), minuts));

	}
	
	public static Date addHoursToJavaUtilDate(Date date, int minuts) {
		Calendar calendar = Calendar.getInstance();
		calendar.setTime(date);
		calendar.add(Calendar.MINUTE, minuts);
		return calendar.getTime();
	}
	
	public static String getFileExtension(String fileName) {

		if (fileName.lastIndexOf(".") != -1 && fileName.lastIndexOf(".") != 0)
			return "." + fileName.substring(fileName.lastIndexOf(".") + 1).toLowerCase();
		else
			return "";
	}


	public String buildURL(SmartStoreConfiguration smartStoreConfiguration, String documentId, String method) {
		String url = "";
		String expiration = "";
		try {
			expiration = convertLocalTimeToUTCPlus(10);
		} catch (Exception e) {
			e.printStackTrace();
			exceptionLogService.addLog("DocumentUploadService", e, "buildURL");
		}
		url = smartStoreConfiguration.getServerURL();
		url = url + "" + smartStoreConfiguration.getSystem() + "?" + method;

		url = url + "&pVersion=" + smartStoreConfiguration.getPVersion();
		url = url + "&contRep=" + smartStoreConfiguration.getContRep();
		url = url + "&docId=" + documentId;
		url = url + "&compId=" + smartStoreConfiguration.getCompId();
		url = url + "&docProt=rud";
		if (method.equals("create")) {
			url = url + "&accessMode=c";
		} else {
			url = url + "&accessMode=r";
		}

		url = url + "&authId=" + smartStoreConfiguration.getAuthId();
		url = url + "&expiration=" + expiration;
		url = url + "&sp=true";
		url = url + "&secKey=" + smartStoreConfiguration.getSecKey();
		return url;
	}

}

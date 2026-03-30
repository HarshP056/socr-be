package com.smartdocs.socr.services;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.springframework.stereotype.Service;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class GSTIdentifyService {
	
	private static final String GSTIN_PATTERN = "\\d{2}[A-Z]{5}\\d{4}[A-Z]{1}[A-Z\\d]{1}[Z]{1}[A-Z\\d]{1}";
	private static final String PAN_NUMBER_PATTERN = "[A-Z]{5}[0-9]{4}[A-Z]{1}";

	public List<String> findPanNumber(String mdiResponse) {
		Pattern pattern = Pattern.compile(PAN_NUMBER_PATTERN);
		Matcher matcher = pattern.matcher(mdiResponse);
		List<String> gstList = new ArrayList<>();
		Set<String> uniqueGstins = new HashSet<>();
		
		while (matcher.find()) {
			String gstin = matcher.group().replaceAll("\\s", "");
			if (isValidPanNumber(gstin) && uniqueGstins.add(gstin)) {
				gstList.add(gstin);
				log.info("Valid PAN Number found: " + gstin);
			} else {
				log.info("Invalid PAN Number found: " + gstin);
			}
		}
		return gstList;
	}
	
	private boolean isValidPanNumber(String gstin) {
		return gstin.matches(PAN_NUMBER_PATTERN);
	}

	public List<String> findGSTIN(String mdiResponse) {
	    Pattern pattern = Pattern.compile(GSTIN_PATTERN);
	    Matcher matcher = pattern.matcher(mdiResponse);
	    List<String> gstList = new ArrayList<>();
	    Set<String> uniqueGstins = new HashSet<>();

	    while (matcher.find()) {
	        String gstin = matcher.group().replaceAll("\\s", "");
	        if (isValidGSTIN(gstin) && uniqueGstins.add(gstin)) {
	            gstList.add(gstin);
	            log.info("Valid GSTIN found: " + gstin);
	        } else {
	            log.info("Invalid GSTIN found: " + gstin);
	        }
	    }
	    return gstList;
	}
	
	private boolean isValidGSTIN(String gstin) {
	    return gstin.matches(GSTIN_PATTERN);
	}
	
}

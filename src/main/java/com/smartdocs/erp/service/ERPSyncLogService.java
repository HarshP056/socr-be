package com.smartdocs.erp.service;

import java.time.ZonedDateTime;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.smartdocs.log.model.ERPSyncData;
import com.smartdocs.log.model.ERPSyncStatus;
import com.smartdocs.repository.ERPSyncDataRepository;
import com.smartdocs.repository.ERPSyncStatusRepository;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class ERPSyncLogService {
	
	@Autowired
	private ERPSyncStatusRepository erpSyncStatusRepository; 
	
	@Autowired
	private ERPSyncDataRepository erpSyncDataRepository;

	
	
	public String saveERPxml(String logicalSystem,String xmlbody, String type, String subType, String status, String response,String errorLog) {
		log.info("CommonService -> saveSAPxml");
		try {
			log.debug("xmlbody : {}", xmlbody);
			UUID uuid = UUID.randomUUID();
			String uuidStr = uuid.toString();
			ERPSyncStatus sapSynchStatus = new ERPSyncStatus();
			sapSynchStatus.setType(type);
			sapSynchStatus.setStatus(status);
			sapSynchStatus.setResponse(response);
			sapSynchStatus.setSubType(subType);
			sapSynchStatus.setUuid(uuidStr);
			sapSynchStatus.setLogicalSystem(logicalSystem);
			sapSynchStatus.setLastUpdated(ZonedDateTime.now());
			erpSyncStatusRepository.save(sapSynchStatus);

			ERPSyncData sapXMl = new ERPSyncData(logicalSystem,xmlbody, uuidStr, errorLog);
			erpSyncDataRepository.save(sapXMl);
			log.info("Saved ERP XML successfully");
			return uuid.toString();
		} catch (Exception ex) {
			log.error("Exception occur while saving SAP XML data: {}", ex.getMessage());
			log.info(xmlbody);
			return "";
		}
	}
}

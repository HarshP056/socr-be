package com.smartdocs.rest.service;

import java.util.List;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.smartdocs.dto.model.LogicalSystemDto;
import com.smartdocs.dto.response.JsonResponse;
import com.smartdocs.model.LogicalSystem;
import com.smartdocs.repository.LogicalSystemRepository;
import com.smartdocs.service.util.EncryptionDecryption;

@Service
public class LogicalSystemService {
	
	@Autowired
	private LogicalSystemRepository logicalSystemRepository;
	
	public JsonResponse createLogicalSystem(LogicalSystemDto logicalSystemDto) {
		if(logicalSystemDto != null) {
			LogicalSystem logicalSystem = new LogicalSystem();
			BeanUtils.copyProperties(logicalSystemDto, logicalSystem);
			logicalSystem.setPassword(EncryptionDecryption.encrypt(logicalSystemDto.getPassword()));
			logicalSystemRepository.save(logicalSystem);
			return new JsonResponse(JsonResponse.RESULT_SUCCESS, "Logical System Successfully Created", JsonResponse.STATUS_200);
		}
		return new JsonResponse(JsonResponse.RESULT_FAILED, "Provided data is null", JsonResponse.STATUS_400);
	}

	public List<LogicalSystem> findAllLogicalSystem() {
		return logicalSystemRepository.findAll();
	}

	public LogicalSystem findLogicalSystemById(String systemId) {
		return logicalSystemRepository.findById(systemId).map(this::getSystem).orElseThrow();
	}
	
	public LogicalSystem getSystem(LogicalSystem system) {
		system.setPassword(null);
		return system;
	}

	public JsonResponse removeLogicalSystem(String systemId) {
		logicalSystemRepository.deleteById(systemId);
		return new JsonResponse(JsonResponse.RESULT_SUCCESS, "Logical system deleted successfully", JsonResponse.STATUS_200);
	}

	public JsonResponse updateLogicalSystem(String systemId, LogicalSystemDto logicalSystemDto) {
		if(logicalSystemRepository.existsById(systemId) && logicalSystemDto != null) {
			LogicalSystem logicalSystem = new LogicalSystem(logicalSystemDto);
			logicalSystem.setSystemId(systemId);
			logicalSystem.setPassword(EncryptionDecryption.encrypt(logicalSystemDto.getPassword()));
			logicalSystemRepository.save(logicalSystem);
			return new JsonResponse(JsonResponse.RESULT_SUCCESS, "Logical System Successfully updated", JsonResponse.STATUS_200);
		}
		return new JsonResponse(JsonResponse.RESULT_FAILED, "Requested resosurce with %systemId not present", JsonResponse.STATUS_400);
	}

}

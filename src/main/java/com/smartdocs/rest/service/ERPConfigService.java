package com.smartdocs.rest.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.google.common.base.Optional;
import com.smartdocs.dao.ErpSyncStatusDao;
import com.smartdocs.dto.response.JsonResponse;
import com.smartdocs.log.model.ERPSyncData;
import com.smartdocs.log.model.ERPSyncStatus;
import com.smartdocs.repository.ERPSyncDataRepository;
import com.smartdocs.service.util.GeneralUtil;

@Service
public class ERPConfigService {
	
	@Autowired
	private ERPSyncDataRepository erpSyncDataRepository;
	
	@Autowired
	private ErpSyncStatusDao erpSyncStatusDao;
	
	public Page<ERPSyncStatus> getPage(String logicalSystem, String uuId,String type, int pageIndex, int pageSize,
			String orderBy, String fromDate, String toDate, String clientTz, String subType){
		Pageable pageable = GeneralUtil.getSortPageRequest(orderBy, pageIndex, pageSize);
		return erpSyncStatusDao.findAllERPSyncStatus(logicalSystem, uuId, type, pageable, GeneralUtil.getFromDate(fromDate, clientTz),
				GeneralUtil.getToDate(toDate, clientTz), subType);
		
	}
	
	public JsonResponse getERPSyncData(String uuId) {
		Optional<ERPSyncData> existsyncData = erpSyncDataRepository.findByUuid(uuId);
		if(existsyncData.isPresent()) {
			return new JsonResponse(existsyncData.get(),JsonResponse.RESULT_SUCCESS, "find"+uuId,JsonResponse.STATUS_200);
		}
		return new JsonResponse(JsonResponse.NOT_FOUND, "not fount with UUID"+uuId,JsonResponse.STATUS_400);
	}

	public ERPSyncData getERPSyncDataDownload(String uuid) {
		Optional<ERPSyncData> existsyncData = erpSyncDataRepository.findByUuid(uuid);
		if(existsyncData.isPresent()) {
			return existsyncData.get();
		}
		return null;
	}

	public Page<ERPSyncData> getSAPLogs(String logicalSystem, String query, String fromDate, String toDate,
			String orderBy, int pageIndex, int size, String clientTz) {
		Pageable pageable=GeneralUtil.getSortPageRequest(orderBy, pageIndex, size);
		return erpSyncStatusDao.getSAPLogs(logicalSystem, pageable,query, GeneralUtil.getFromDate(fromDate, clientTz), GeneralUtil.getToDate(toDate, clientTz));
	}
}

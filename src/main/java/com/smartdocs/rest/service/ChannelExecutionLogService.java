package com.smartdocs.rest.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.smartdocs.dao.ChannelDao;
import com.smartdocs.log.model.ChannelExecutionLog;
import com.smartdocs.service.util.GeneralUtil;

@Service
public class ChannelExecutionLogService {

	@Autowired
	private ChannelDao channelDao;
		
	public Page<ChannelExecutionLog> getAllChannelExecutionLog(String channelId, int page, int size, String orderBy, String status, String fromDate, String toDate, String clientTz) {
		Pageable pageable = GeneralUtil.getSortPageRequest(orderBy, page, size);
		return channelDao.findAllChannelExecutionLog(GeneralUtil.getFromDate(fromDate, clientTz), GeneralUtil.getToDate(toDate, clientTz), pageable, status, channelId);		
	}

}

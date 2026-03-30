package com.smartdocs.rest.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.smartdocs.log.model.ChannelLog;
import com.smartdocs.repository.ChannelLogRepository;

@Service
public class ChannelLogService {

	@Autowired
	private ChannelLogRepository channelLogRepository;
	
	public List<ChannelLog> getAllChannelLog(String channelExLogId) {
		return channelLogRepository.findByChannelExLogId(channelExLogId);
	}

}

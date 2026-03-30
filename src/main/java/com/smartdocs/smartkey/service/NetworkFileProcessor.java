package com.smartdocs.smartkey.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.smartdocs.model.Channels;
import com.smartdocs.rest.service.ExceptionLogService;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class NetworkFileProcessor {

	@Autowired
	private NetworkFileAttachmentProcessor networkFileAttachmentProcessor;
	
	@Autowired
	private ExceptionLogService exceptionLogService;
	
	public void process(Channels channel, int executionMode) {
		log.info("NetworkFileProcessor : process {}", channel.getType());
		try {
			networkFileAttachmentProcessor.readFile(channel, executionMode);
		} catch (Exception e) {
			e.printStackTrace();
			exceptionLogService.addLog("Channel:"+channel.getId(), e, "ProcessChannel");
		}	
	}
}

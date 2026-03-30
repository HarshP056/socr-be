package com.smartdocs.smartkey.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.smartdocs.model.Channels;
import com.smartdocs.rest.service.ExceptionLogService;
import com.smartdocs.smartkey.component.FTPReadAttachmentProcessor;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class FTPChannelProcessor {

	@Autowired
	private FTPReadAttachmentProcessor fTPReadAttachmentProcessor;
	
	@Autowired
	private ExceptionLogService exceptionLogService;
	
	public void process(Channels channel, int executionMode) {
		log.info("FTPChannelProcessor : process {}", channel.getType());
		try {
			fTPReadAttachmentProcessor.readFile(channel, executionMode);
		} catch (Exception e) {
			e.printStackTrace();
			exceptionLogService.addLog("Channel:"+channel.getId(), e, "ProcessChannel");
		}
	}

}

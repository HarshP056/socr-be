package com.smartdocs.smartkey.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.smartdocs.model.Channels;
import com.smartdocs.rest.service.ExceptionLogService;
import com.smartdocs.smartkey.component.LocalFileAttachmentProcessor;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class LocalFileProcessor {
	
	@Autowired
	private LocalFileAttachmentProcessor localFileAttachmentProcessor;
	
	@Autowired
	private ExceptionLogService exceptionLogService;
	
	public void process(Channels channel, int executionMode) {
		log.info("LocalFileProcessor : process {}", channel.getType());
		try {
			localFileAttachmentProcessor.readFile(channel, executionMode);
		} catch (Exception e) {
			e.printStackTrace();
			exceptionLogService.addLog("Channel:"+channel.getId(), e, "ProcessChannel");
		}	
	}

}

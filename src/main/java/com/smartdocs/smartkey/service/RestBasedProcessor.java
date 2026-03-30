package com.smartdocs.smartkey.service;

import com.smartdocs.dto.response.JsonResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.smartdocs.dto.CustomDTO;
import com.smartdocs.model.Channels;
import com.smartdocs.rest.service.ExceptionLogService;
import com.smartdocs.smartkey.component.RestBasedAttachmentProcessor;

import lombok.extern.slf4j.Slf4j;
import org.springframework.web.multipart.MultipartFile;

@Slf4j
@Service
public class RestBasedProcessor {
	
	@Autowired
	private RestBasedAttachmentProcessor restBasedAttachmentProcessor;
	
	@Autowired
	private ExceptionLogService exceptionLogService;

	public JsonResponse processDocument(Channels channel, int executionMode, MultipartFile invoice, MultipartFile metaFile) {
		log.info("FTPChannelProcessor : process {}", channel.getType());
		try {
			return restBasedAttachmentProcessor.readFile(channel, executionMode, invoice, metaFile);
		} catch (Exception e) {
			e.printStackTrace();
			exceptionLogService.addLog("Channel:"+channel.getId(), e, "ProcessChannel");
		}
        return null;
    }

	public void process(Channels channel, int executionMode, CustomDTO data) {
		log.info("FTPChannelProcessor : process {}", channel.getType());
		try {
			restBasedAttachmentProcessor.readFile(channel, executionMode, data);
		} catch (Exception e) {
			e.printStackTrace();
			exceptionLogService.addLog("Channel:"+channel.getId(), e, "ProcessChannel");
		}
	}

}

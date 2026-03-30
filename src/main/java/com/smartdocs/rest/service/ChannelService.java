package com.smartdocs.rest.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.smartdocs.model.Channels;
import com.smartdocs.repository.ChannelRepository;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class ChannelService {

	@Autowired
	private ChannelRepository channelRepository;
	
	@Transactional(readOnly = true)
	public List<Channels> getChannel(String mode, boolean enabled) {
		List<Channels> channels = channelRepository.findByModeAndEnabled(mode, enabled);
		for (Channels channel : channels) {
			//System.out.println("Inside....");
			channel.getSupportedFileTypes();
			channel.getFieldsConfig();
			log.info(">??>"+channel.getFieldsConfig());
			log.info(">??>"+channel.getSupportedFileTypes());
		}
		return channels;
	}
}

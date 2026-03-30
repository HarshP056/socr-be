package com.smartdocs.rest.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.smartdocs.model.Channels;
import com.smartdocs.repository.ChannelRepository;

@Service
public class DataSyncService {
	
	@Autowired
	private ChannelRepository channelRepository;
	
	@Autowired
	private ChannelConfigService channelConfigService;

	public List<Channels> getAllChannels() {
		try {
			List<Channels> channels = channelRepository.findAll();
			if (channels != null) {
	            for (Channels channel : channels) {
	                channel = channelConfigService.getChannels(channel);
	            }
	        }
			return channels;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}

}

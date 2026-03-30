package com.smartdocs.rest.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Random;
import java.util.UUID;

import com.smartdocs.log.model.ApplicationLog;
import com.smartdocs.repository.ApplicationLogRepository;
import com.smartdocs.security.service.UserPrincipal;
import com.smartdocs.service.util.HttpReqRespUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.smartdocs.dao.ChannelDao;
import com.smartdocs.dto.model.ChannelDto;
import com.smartdocs.dto.model.ChannelHeaderDto;
import com.smartdocs.dto.response.JsonResponse;
import com.smartdocs.model.Channels;
import com.smartdocs.model.OAuthClientConfig;
import com.smartdocs.model.helper.ChannelOauthConfig;
import com.smartdocs.repository.ChannelRepository;
import com.smartdocs.service.util.GeneralUtil;

@Service
public class ChannelConfigService {

	@Autowired
	private ChannelRepository channelRepository;

	@Autowired
	private ChannelDao channelDao;
	
	private Random rand = new Random();
	
	@Autowired
	private ExceptionLogService exceptionLogService;

	@Autowired
	private ApplicationLogRepository applicationLogRepository;
	
	public JsonResponse create(ChannelDto channelDto) {
		Channels channel = new Channels();
		BeanUtils.copyProperties(channelDto, channel);
		if(channelDto.getType().equalsIgnoreCase(Channels.CHANNEL_TYPE_REST_BASED)) {
			channel.getChannelRestAPIConfig().setAppId(UUID.randomUUID().toString());
			channel.getChannelRestAPIConfig().setAppSecret(getRandomHexString(50));
			channel.getChannelRestAPIConfig().setEncodingMethod(channelDto.getChannelRestAPIConfig().getEncodingMethod());
			channel.getChannelRestAPIConfig().setExpiryDate(channelDto.getChannelRestAPIConfig().getExpiryDate());
		}
		Optional<Channels> channelExists = channelRepository.findByUsernameId(channelDto.getUsernameId());
		if(channelExists.isPresent()) {
			return new JsonResponse(JsonResponse.RESULT_FAILED, "Channel already exists with this name",JsonResponse.STATUS_400);
		}
		channelRepository.save(channel);
		return new JsonResponse(JsonResponse.RESULT_SUCCESS, JsonResponse.STATUS_200);
	}

	private String getRandomHexString(int numchars) {
		StringBuffer sb = new StringBuffer();
		while (sb.length() < numchars) {
			sb.append(Integer.toHexString(rand.nextInt()));
		}
		return sb.toString().substring(0, numchars);
	}
	public JsonResponse updateChannelConfig(ChannelDto channelDto, String id, UserPrincipal loggedInUser) {
		
		Optional<Channels> channel =channelRepository.findById(id);
		if (channel.isPresent() && channelDto != null) {
			ChannelOauthConfig oautConfig=channel.get().getChannelOAuthConfig();
			BeanUtils.copyProperties(channelDto, channel.get());
			channel.get().setChannelOAuthConfig(oautConfig);
			channel.get().setId(id);
			channelRepository.save(channel.get());
			applicationLogRepository.save(new ApplicationLog(HttpReqRespUtils.getClientIpAddressIfServletRequestExist(), ApplicationLog.TYPE_UPDATE_CHANNEL, loggedInUser.getEmail(),
					loggedInUser.getName() + " Successfully updated the channel ", "ChannelConfigController:updateChannelConfig()", "/channelConfig/{id}",
					"Channel Updated Successfully"));
			return new JsonResponse(JsonResponse.RESULT_SUCCESS, JsonResponse.STATUS_200);
		}
		return new JsonResponse(JsonResponse.RESULT_FAILED,
				"The requested resource with ID %s was not found in the Channel config or the provided data is null.",
				JsonResponse.STATUS_400);
	}

	public List<Channels> getAllChannels() {
		return channelRepository.findAll();
	}

	public Optional<Channels> getById(String id) {
		Optional<Channels> findById = channelRepository.findById(id);
		return findById.map(this::getChannels);
	}

	public JsonResponse remove(String id) {
		try {
			channelRepository.deleteById(id);
			return new JsonResponse(JsonResponse.RESULT_SUCCESS, JsonResponse.STATUS_200);
		} catch (Exception e) {
			exceptionLogService.addLog("ChannelConfigService", e, "remove");
			return new JsonResponse(JsonResponse.RESULT_FAILED, JsonResponse.STATUS_400);
		}
	}

	public Page<Channels> getChannelPages(String username, String type, String orderBy, int pageIndex, int size) {
		Map<String, Object> queryParam = new HashMap<>();
		if (!StringUtils.isBlank(username)) {
			queryParam.put("usernameId", username);
		}
		if (!StringUtils.isBlank(type)) {
			queryParam.put("type", type);
		}		
		Pageable pageable = GeneralUtil.getSortPageRequest(orderBy, pageIndex, size);
		Page<Channels> findAllChannel = channelDao.findAllChannel(queryParam, pageable);
		return findAllChannel.map(this::getChannels);
	}
	
	public Channels getChannels(Channels channels) {
		if(channels.getChannelOAuthConfig()!=null)
		{	channels.getChannelOAuthConfig().setAccessToken(null);
			channels.getChannelOAuthConfig().setRefreshToken(null);
		}
		return channels;
	}

	public Page<ChannelHeaderDto> getChannelHeaderData(int pageIndex, int pageSize, String orderBy) {
		Pageable pageable = GeneralUtil.getSortPageRequest(orderBy, pageIndex, pageSize);
		return channelRepository.findAll(pageable).map(this::getData);
	}

	public ChannelHeaderDto getData(Channels channel) {
		ChannelHeaderDto channelHeaderDto = new ChannelHeaderDto();
		BeanUtils.copyProperties(channel, channelHeaderDto);
		return channelHeaderDto;
	}
	
	public List<String> getChannel(){
		List<String> channelType= new ArrayList<>();
		channelType.add(Channels.CHANNEL_TYPE_EMAIL);
		channelType.add(Channels.CHANNEL_TYPE_THICK_CLIENT);
		return channelType;
	}
	
	public List<String> getAuthType(){
		List<String> authType= new ArrayList<>();
		authType.add(Channels.AUTH_TYPE_BASIC);
		authType.add(Channels.AUTH_TYPE_OAUTH);
		return authType;
	}
	
	public List<String> getProcessorType(){
		List<String> authType= new ArrayList<>();
		authType.add(Channels.PROCESSOR_TYPE_ERP);
		authType.add(Channels.PROCESSOR_TYPE_MANUAL);
		authType.add(Channels.PROCESSOR_TYPE_OCR);
		authType.add(Channels.PROCESSOR_TYPE_THICK_CLIENT);
		return authType;
	}
	
	public List<String> getAuth2Types(){
		List<String> authType= new ArrayList<>();
		authType.add(OAuthClientConfig.TYPE_GOOGLE);
		authType.add(OAuthClientConfig.TYPE_MICROSOFT_GRAPH);
		authType.add(OAuthClientConfig.TYPE_MICROSOFT_IMAP);
		return authType;
	}
	
	public List<String> getSupportedFileTypes(){
		return List.of("PDF","PNG","JPEG");
	}

	public List<String> getChannelModes(){
		return List.of(Channels.MODE_AUTO,Channels.MODE_MANUAL);
	}

	public List<Channels> getAllChannel() throws JsonProcessingException {
		try {
			List<Channels> channels = channelRepository.findAll();
			if (channels != null) {
	            for (Channels channel : channels) {
	                channel = getChannels(channel);
	            }
	        }
			return channels;
		} catch (Exception e) {
			e.printStackTrace();
			exceptionLogService.addLog("ChannelConfigService", e, "getAllChannel");
		}
		return null;
	}

}

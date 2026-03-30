package com.smartdocs.rest.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import com.smartdocs.dto.model.OAuthClientConfigDetailDto;
import com.smartdocs.dto.model.OAuthClientConfigDto;
import com.smartdocs.dto.response.JsonResponse;
import com.smartdocs.model.OAuthClientConfig;
import com.smartdocs.model.helper.ChannelOauthConfig;
import com.smartdocs.repository.ChannelRepository;
import com.smartdocs.repository.OAuthClientConfigRepository;

@Service
public class OAuthClientConfigService {

	@Autowired
	private OAuthClientConfigRepository oAuthClientConfigRepository;
	
	@Autowired
	private ChannelRepository channelRepository;
	
	@Autowired
	private ExceptionLogService exceptionLogService;

	/**
	 * Creates a new {@link OAuthClientConfig} with the provided information.
	 * 
	 *
	 * @param dto as OAuthClientConfigDto carries {@link OAuthClientConfig} data to
	 *            be processed for creation
	 * @return {@link JsonResponse}
	 * 
	 * @implNote This method always returns immediately, whether or not the create
	 *           OAuthClientConfig
	 */
	public JsonResponse createOAuthClientConfig(OAuthClientConfigDto dto) {
		if (dto != null) {
			OAuthClientConfig oAuthClientConfig = new OAuthClientConfig(dto);
			try {
			oAuthClientConfigRepository.save(oAuthClientConfig);
			}catch(DataIntegrityViolationException e) {
				exceptionLogService.addLog("OAuthClientConfigService", e, "createOAuthClientConfig");
				return new JsonResponse(JsonResponse.RESULT_FAILED, "Duplicate Client ID : " + dto.getClientId(),
						JsonResponse.STATUS_500);
			}
			return new JsonResponse(JsonResponse.RESULT_SUCCESS, "OAuthClientConfig created successfully",
					JsonResponse.STATUS_201);
		}
		return new JsonResponse(JsonResponse.RESULT_FAILED, "The provided data is null", JsonResponse.STATUS_400);
	}

	/**
	 * This method retrieves all data of {@link OAuthClientConfig} and encapsulates
	 * it within a {@link JsonResponse} object data variable
	 * 
	 * @return {@link JsonResponse}
	 */
	public JsonResponse getAllOAuthClientConfig() {
		List<OAuthClientConfig> othAuthClientConfigs = oAuthClientConfigRepository.findAll();
		return new JsonResponse(othAuthClientConfigs, JsonResponse.RESULT_SUCCESS, JsonResponse.STATUS_200);
	}

	/**
	 * First checks if an {@link OAuthClientConfig} is present and then updates it
	 * with the provided information.
	 * 
	 * @param dto as {@link OAuthClientConfigDto} carries {@link OAuthClientConfig}
	 *            data to be processed for updating
	 * @return {@link JsonResponse}
	 * 
	 * @implNote This method always returns immediately, whether or not the update
	 *           activity.
	 */
	public JsonResponse updateOAuthClientConfig(String id, OAuthClientConfigDto dto) {
		if (oAuthClientConfigRepository.existsById(id) && dto != null) {

			OAuthClientConfig oAuthClientConfig = new OAuthClientConfig(dto);
			oAuthClientConfig.setId(id);
			try {
			oAuthClientConfigRepository.save(oAuthClientConfig);
			} catch(DataIntegrityViolationException e) {
				exceptionLogService.addLog("OAuthClientConfigService", e, "updateOAuthClientConfig");
				return new JsonResponse(JsonResponse.RESULT_FAILED, "Duplicate Client ID : " + dto.getClientId(),
						JsonResponse.STATUS_500);
			}
			
			return new JsonResponse(JsonResponse.RESULT_SUCCESS, "OAuthClientConfig updated successfully",
					JsonResponse.STATUS_200);
		
	}
		return new JsonResponse(JsonResponse.RESULT_FAILED,
				"The requested resource with ID %s was not found in the OAuthClientConfig or the provided data is null.",
				JsonResponse.STATUS_400);
	}

	/**
	 * This method retrieves an {@link OAuthClientConfig} and encapsulates it within
	 * a {@link JsonResponse} object data variable
	 * 
	 * @return {@link JsonResponse}
	 */
	public JsonResponse getById(String id) {
		Optional<OAuthClientConfig> existOAuthClientConfig = oAuthClientConfigRepository.findById(id);
		if (existOAuthClientConfig.isPresent()) {
			return new JsonResponse(existOAuthClientConfig.get(), JsonResponse.RESULT_SUCCESS, "Activity Found.",
					JsonResponse.STATUS_200);
		}
		return new JsonResponse(JsonResponse.RESULT_FAILED,
				String.format("The requested resource with ID %s was not found in the existOAuthClientConfig.", id),
				JsonResponse.STATUS_404);

	}

	/**
	 * This method deletes an {@link OAuthClientConfig} from the table.
	 * 
	 * @return {@link JsonResponse}
	 */
	public JsonResponse deleteOAuthClientConfig(String id) {
		Optional<OAuthClientConfig> oAuthClientConfig = oAuthClientConfigRepository.findById(id);
		if(oAuthClientConfig.isPresent()) {
		ChannelOauthConfig config = channelRepository.findChannelsByChannelOAuthConfig_ClientId(oAuthClientConfig.get().getClientId());
		if(config==null) {
			oAuthClientConfigRepository.deleteById(id);
			return new JsonResponse(JsonResponse.RESULT_SUCCESS, "OAuthClientConfig deleted successfully",
					JsonResponse.STATUS_200);
		}
		return new JsonResponse(JsonResponse.RESULT_FAILED,"Given clientId exist in ChannelOauthConfig",JsonResponse.STATUS_400);
		
		}
		return new JsonResponse(JsonResponse.RESULT_FAILED,
				"The requested resource could not be deleted because it was not found.", JsonResponse.STATUS_404);
	}
	
	/**
	 * This method retrieves an {@link OAuthClientConfig} header data
	 * 
	 * @return {@link OAuthClientConfig} header data
	 */

	public List<OAuthClientConfigDetailDto> get() {
		List<OAuthClientConfigDetailDto> ouAuthClientConfigDetailDtos = new ArrayList<>();

		List<OAuthClientConfig> oAuthClientConfigs = oAuthClientConfigRepository.findAll();

		oAuthClientConfigs.forEach(oauthConfig -> {
			ouAuthClientConfigDetailDtos
					.add(new OAuthClientConfigDetailDto(oauthConfig.getName(), oauthConfig.getClientId(),oauthConfig.getType()));
		});
		return ouAuthClientConfigDetailDtos;

	}

}

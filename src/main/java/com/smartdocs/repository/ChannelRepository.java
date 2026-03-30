package com.smartdocs.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.smartdocs.model.Channels;
import com.smartdocs.model.helper.ChannelOauthConfig;

@Repository
public interface ChannelRepository extends MongoRepository<Channels, String>{

	Page<Channels> findByChannelImapConfigUsername(String username, Pageable pageable);
	
	Channels findOneByUsernameId(String username);

	Optional<Channels> findByUsernameId(String channelEmail);
	
	List<Channels> findByModeAndEnabled(String mode, boolean enabled);

	ChannelOauthConfig findChannelsByChannelOAuthConfig_ClientId(String clientId);

    Channels findByChannelRestAPIConfig_AppIdAndChannelRestAPIConfig_AppSecret(String appId, String appSecret);

    List<Channels> findAllByChannelsIgnoreCase(String channel);
}

package com.smartdocs.repository;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.smartdocs.log.model.ChannelLog;

@Repository
public interface ChannelLogRepository extends MongoRepository<ChannelLog, String>{

	List<ChannelLog> findByChannelExLogId(String channelExLogId);

}

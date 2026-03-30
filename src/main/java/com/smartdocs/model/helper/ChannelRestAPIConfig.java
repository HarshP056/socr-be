package com.smartdocs.model.helper;

import java.time.ZonedDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ChannelRestAPIConfig {
	
	private String appId;
	private String appSecret;
	private String encodingMethod;
	private ZonedDateTime expiryDate;
}

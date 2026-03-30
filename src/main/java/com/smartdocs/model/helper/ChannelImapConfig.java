package com.smartdocs.model.helper;

import lombok.Data;


@Data
public class ChannelImapConfig {

	private String host;
	private int port;
	private String username;
	private String mailStoredProtocol;
	private String securedConnection;
	private String smtpHost;
	private String smtpPort;
	private String password;
	private String tlsV;
	private String ssl;
}

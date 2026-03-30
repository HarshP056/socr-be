package com.smartdocs.log.model;

import java.io.Serializable;
import java.time.ZonedDateTime;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@Document
public class ApplicationLog implements Serializable {

	private static final long serialVersionUID = 1L;

	public static final String TYPE_CREATE = "Create";
	public static final String TYPE_AUTH = "auth";
	public static final String TYPE_UPDATE = "Update";
	public static final String TYPE_DELETE = "Delete";
	public static final String TYPE_USER_SIGNIN = "SignIn";
	public static final String TYPE_UPDATE_CHANNEL = "UpdateChannel";

	@Id
	private String id;

	private String ip;

	private ZonedDateTime dateTime;

	private String type;


	private String name;

	private String title;

	private String logSource;

	private String apiPath;
	private String description;

	public ApplicationLog(String ip, String type, String name, String title, String logSource,
			String apiPath,String description) {
		this.ip = ip;
		this.dateTime = ZonedDateTime.now();
		this.type = type;
		this.name = name;
		this.title = title;
		this.logSource = logSource;
		this.apiPath = apiPath;
		this.description=description;
	}

}



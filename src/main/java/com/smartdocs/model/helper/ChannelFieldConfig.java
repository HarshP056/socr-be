package com.smartdocs.model.helper;

import lombok.Data;

@Data
public class ChannelFieldConfig {

	public static final  String TYPE_FIXED="fixed";
	public static final  String TYPE_REGEX="regex";
	
	public static final  String SCOPE_SUBJECT="subject";
	public static final  String SCOPE_BODY="body";
	public static final  String SCOPE_FROMEMAIL="fromEmail";
	public static final  String SCOPE_PRIMARY_FILENAME="primaryFileName";

	private String field;
	private String regex;
	private String scope;
	private String type;
	private String value;
}

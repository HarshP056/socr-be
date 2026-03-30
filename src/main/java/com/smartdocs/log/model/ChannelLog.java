package com.smartdocs.log.model;

import java.time.ZonedDateTime;

import org.springframework.data.mongodb.core.mapping.Document;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;


@Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Document
public class ChannelLog {

	public static final String RESULT_SUCCESS="Success";
	public static final String RESULT_FAILED="Failed";
	
	public static final String READ_MAIL="Read Mail";
	public static final String UPLOADING_EML="Uploading Eml";
	public static final String UPLOADING_FILE="Uploading File";
	public static final String SEND_TO_OCR="Invoice send to OCR";
	public static final String SIZE_EXCEEDED="Size Exceeded";
	public static final String NON_SUPPORTED_FILE="Non Supported File";
	public static final String NO_ATTACHMENT="No Attachment";
	public static final String NO_MULTIPART_FOUND="No Multipart Found";
	public static final String SUPPORTING_DOC="Supporting Doc";
	public static final String READ_FILE = "Read Scanned File";
	public static final String MOVING_FILE = "Moving File";
	public static final String SMARTSTORE_UPLOAD_FAILED="Smartstore Upload Failed";

	
	@Id
	private String id;
	private String username;
	private ZonedDateTime date;
	private ZonedDateTime completionDate;
	private ZonedDateTime emlFileUpload;
	private String latestEmailFrom;
	private String latestEmailSubject;
	private String message;
	private String status;
	private String channelExLogId;
	private String jobName;
	private String failedReason;
	
	public ChannelLog(String username,String txId,  String latestEmailFrom, String latestEmailSubject, String message, String status, String jobName, String failedReason) {
		super();
		this.username = username;
		this.channelExLogId=txId;
		this.date = ZonedDateTime.now();
		this.latestEmailFrom = latestEmailFrom;
		this.latestEmailSubject = latestEmailSubject;
		this.message = message;
		this.status = status;
		this.jobName = jobName;
		this.failedReason = failedReason;
	}

	public ChannelLog(String usernameId,String txId,  String message, String status) {
		this.username = usernameId;
		this.date = ZonedDateTime.now();
		this.channelExLogId=txId;
		this.failedReason = message;
		this.status = status;
	}

	public ChannelLog(String username, String txId, String message, String status, String jobName) {
		this.username = username;
		this.channelExLogId=txId;
		this.message = message;
		this.status = status;
		this.jobName = jobName;
		this.date = ZonedDateTime.now();
	}
	
	
	
}

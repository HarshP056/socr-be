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
public class NotificationLog {
	
	public static final String STATUS_SUCCESS = "SUCCESS";
	public static final String STATUS_FAILED = "FAILED";

	@Id
	private String id;
	private boolean emailSend;
	private String emailTo;
	private String emailFrom;
	private String status;
	private String notificationType;
	private String channelId;
	private String bufferId;
	private ZonedDateTime createdDate;
	
	
	public NotificationLog(boolean emailSend, String emailTo, String emailFrom,
			String notificationType, String channelId, String bufferId) {
		super();
		this.emailSend = emailSend;
		this.emailTo = emailTo;
		this.emailFrom = emailFrom;
		this.notificationType = notificationType;
		this.channelId = channelId;
		this.bufferId = bufferId;
		this.createdDate = ZonedDateTime.now();
	}


	public NotificationLog(boolean emailSend, String notificationType) {
		this.emailSend = emailSend;
		this.notificationType = notificationType;
	}
	
	
}

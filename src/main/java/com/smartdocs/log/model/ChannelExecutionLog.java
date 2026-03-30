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
public class ChannelExecutionLog {

	public static final int EX_TYPE_AUTO=1;
	public static final int EX_TYPE_MANUAL=2;
	
	@Id
	private String id;
	
	private String txId;
	private String channeld;
	private ZonedDateTime startTime;
	private int count;
	private ZonedDateTime completionTime;
	private int exType;
	private String status;
}

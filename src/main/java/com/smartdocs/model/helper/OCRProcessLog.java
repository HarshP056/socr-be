package com.smartdocs.model.helper;

import java.time.ZonedDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OCRProcessLog {
	
	private Long id;
	private String fileName;
	private String status;
	private ZonedDateTime sentToFTP;
	private String ftpServer;
	private ZonedDateTime receivedFromFTP;
}

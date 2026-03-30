package com.smartdocs.model;

import java.time.ZonedDateTime;
import java.util.List;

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
public class InvoiceBufferLog {

	
	public static final String TAG_JUNK="junk";
	public static final String TAG_MAIL="mail";
	public static final String TAG_SCANNER="scanner";
	public static final String TAG_ERP_SYNC="erp-sync";
	public static final String TAG_SRP_ACK="erp-ack";
	public static final String TAG_SENT_TO_OCR="sent-to-ocr";
	public static final String TAG_SENT_TO_S1="sent-to-s1";
	public static final String TAG_SYNCED_TO_S1="synced-to-s1";
	
	@Id
	private String id;
	private String invoiceBufferId;
	private ZonedDateTime dateTime;
	private String title;
	private String status;
	private String tag;
	private String description;
	private List<InvoiceBuffer> list;
	
	public InvoiceBufferLog(String invoiceBufferId, String title, String status,
			String tag, String description) {
		this.invoiceBufferId = invoiceBufferId;
		this.dateTime = ZonedDateTime.now();
		this.title = title;
		this.status = status;
		this.tag = tag;
		this.description = description;
	}
	
	public InvoiceBufferLog(String invoiceBufferId, String title, String status,
			String tag, String description, List<InvoiceBuffer> list) {
		this.invoiceBufferId = invoiceBufferId;
		this.dateTime = ZonedDateTime.now();
		this.title = title;
		this.status = status;
		this.tag = tag;
		this.description = description;
		this.list = list;
	}
	
	
}

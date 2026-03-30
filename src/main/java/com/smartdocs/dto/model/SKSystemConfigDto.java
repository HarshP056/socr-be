package com.smartdocs.dto.model;

import lombok.Data;

@Data
public class SKSystemConfigDto {

	private boolean enable;
	private boolean qrCodeEnable;
	private boolean barcodeEnable;
	private boolean mdiBarcodeRecognitionEnable;
}

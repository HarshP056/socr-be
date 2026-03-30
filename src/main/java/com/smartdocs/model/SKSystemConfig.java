package com.smartdocs.model;

import org.springframework.data.mongodb.core.mapping.Document;

import com.smartdocs.dto.model.SKSystemConfigDto;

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
@Document(collection = "skSystemConfig")
public class SKSystemConfig {
	
	public static final String SYSTEM_CONFIG = "SYSTEM_CONFIG";

	@Id
	private String id;
	private boolean enable;
	private boolean qrCodeEnable;
	private boolean barcodeEnable;
	private boolean mdiBarcodeRecognitionEnable;
	
	public SKSystemConfig(SKSystemConfigDto skSystemConfigDto) {
		this.enable = skSystemConfigDto.isEnable();
		this.qrCodeEnable = skSystemConfigDto.isQrCodeEnable();
		this.barcodeEnable = skSystemConfigDto.isBarcodeEnable();
		this.mdiBarcodeRecognitionEnable = skSystemConfigDto.isMdiBarcodeRecognitionEnable();
	}
}

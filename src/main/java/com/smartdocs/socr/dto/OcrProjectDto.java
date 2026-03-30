package com.smartdocs.socr.dto;

import java.util.List;
import com.smartdocs.model.POLineMatchConfig;
import com.smartdocs.socr.model.helper.DataDerivaion;
import com.smartdocs.socr.model.helper.OCRProjectFieldMapping;
import com.smartdocs.socr.model.helper.OpenAiLineItemDetermineConfig;

import lombok.Data;

@Data
public class OcrProjectDto {

	private String id;
	private String name;
//	private String url;
//	private String auth;
	private String host;
	private String projectId;
	private String ownerId;
	private String projectNameOrGuid;
	private String logicalSystem;
	private String roleType;
	private String stationType;
	private String region;
	private String appId;
	private String appSecret;
	private int pageSize;
	private boolean isAuto;
	private List<OCRProjectFieldMapping> items;
	private List<DataDerivaion> dataDerivation;
	private boolean digitalSignature;
	private boolean stamp;
	private boolean mandatoryFieldsCheck;
	private List<String> poStartsWith;
	private List<String> grnStartsWith;
	private boolean fraudDetectionEnable;
	private String defaultCurrency;
	private POLineMatchConfig poLineConfig;
	private List<MappedCurrency> mappedCountryCurrency;
	private String mdiModelType;
	private String mdiModelVersion;
	private boolean checkVendorGSTIn;
	private OpenAiLineItemDetermineConfig openAiLineItemDetermineConfig;
	private String engineType;
	private String batchName;
	private boolean isQrCodeEnabled;
	private boolean glAccountAutoCodingEnable;
	private boolean costCenterAutoCodingEnable;
	private boolean grMatch;
	private boolean showLlmLogs;
	private boolean poUom;

}
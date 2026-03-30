package com.smartdocs.socr.model;

import java.time.ZonedDateTime;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.data.mongodb.core.mapping.Document;

import com.smartdocs.model.POLineMatchConfig;
import com.smartdocs.socr.dto.MappedCurrency;
import com.smartdocs.socr.dto.OcrProjectDto;
import com.smartdocs.socr.model.helper.DataDerivaion;
import com.smartdocs.socr.model.helper.OCRProjectFieldMapping;
import com.smartdocs.socr.model.helper.OpenAiLineItemDetermineConfig;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;


@Data
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "ocrProject")
public class OcrProject {
	
	public static final String CAT_HEADER="H";
	public static final String CAT_LINE="L";
	public static final String CAT_CUSTOM="C";
	
	public static final String ENGINE_TYPE_FCI = "FCI";
	public static final String ENGINE_TYPE_SOCR = "SOCR";

	@Id
	private String id;
	private String name;
	private String host;
//	private String url;
//	private String auth;
	private String projectId;
	private String roleType;
	private String stationType;
	private String logicalSystem;
	private String projectNameOrGuid;
	private String ownerId;
	private String errorStatus;
	private String lastUpdatedBy;
	private ZonedDateTime lastUpdated;
	private String region;
	private String appId;
	private String appSecret;
	private boolean isAuto;
	private int pageSize;
	
	private String poNumberField;
	
	private List<DataDerivaion> dataDerivation;
	
	private List<OCRProjectFieldMapping> items;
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

	public OcrProject(OcrProjectDto dto) {
		this.name = dto.getName();
		this.host = dto.getHost();
//		this.url = dto.getUrl();
//		this.auth = dto.getAuth();
		this.projectId = dto.getProjectId();
		this.roleType = dto.getRoleType();
		this.stationType = dto.getStationType();
		this.logicalSystem = dto.getLogicalSystem();
		this.projectNameOrGuid = dto.getProjectNameOrGuid();
		this.ownerId = dto.getOwnerId();
		this.region = dto.getRegion();
		this.appId = dto.getAppId();
		this.items=dto.getItems();
		this.dataDerivation=dto.getDataDerivation();
		this.digitalSignature = dto.isDigitalSignature();
		this.stamp = dto.isStamp();
		this.mandatoryFieldsCheck = dto.isMandatoryFieldsCheck();
		this.poStartsWith = dto.getPoStartsWith();
		this.grnStartsWith = dto.getGrnStartsWith();
		this.fraudDetectionEnable = dto.isFraudDetectionEnable();
		this.defaultCurrency = dto.getDefaultCurrency();
		this.poLineConfig = dto.getPoLineConfig();
		this.mappedCountryCurrency = dto.getMappedCountryCurrency();
		this.mdiModelType = dto.getMdiModelType();
		this.mdiModelVersion = dto.getMdiModelVersion();
		this.checkVendorGSTIn = dto.isCheckVendorGSTIn();
		this.engineType = dto.getEngineType();
		this.batchName = dto.getBatchName();
		this.isQrCodeEnabled = dto.isQrCodeEnabled();
		this.glAccountAutoCodingEnable = dto.isGlAccountAutoCodingEnable();
		this.costCenterAutoCodingEnable = dto.isCostCenterAutoCodingEnable();
		this.grMatch = dto.isGrMatch();
		this.showLlmLogs= dto.isShowLlmLogs();
		this.poUom = dto.isPoUom();
	}

	public OcrProject(OcrProject ocrProject) {
		this.name = ocrProject.getName();
		this.host = ocrProject.getHost();
//		this.url = ocrProject.getUrl();
//		this.auth = ocrProject.getAuth();
		this.projectId = ocrProject.getProjectId();
		this.roleType = ocrProject.getRoleType();
		this.stationType = ocrProject.getStationType();
		this.logicalSystem = ocrProject.getLogicalSystem();
		this.projectNameOrGuid = ocrProject.getProjectNameOrGuid();
		this.ownerId = ocrProject.getOwnerId();
		this.region = ocrProject.getRegion();
		this.appId = ocrProject.getAppId();
		this.appSecret = ocrProject.getAppSecret();
		this.isAuto = ocrProject.isAuto();
		this.pageSize = ocrProject.getPageSize();
		this.errorStatus = ocrProject.getErrorStatus();
		this.lastUpdatedBy = ocrProject.getLastUpdatedBy();
		this.lastUpdated = ocrProject.getLastUpdated();
		this.items=ocrProject.getItems();
		this.dataDerivation=ocrProject.getDataDerivation();
		this.digitalSignature = ocrProject.isDigitalSignature();
		this.stamp = ocrProject.isStamp();
		this.mandatoryFieldsCheck = ocrProject.isMandatoryFieldsCheck();
		this.poStartsWith = ocrProject.getPoStartsWith();
		this.grnStartsWith = ocrProject.getGrnStartsWith();
		this.mappedCountryCurrency = ocrProject.getMappedCountryCurrency();
		this.mdiModelType = ocrProject.getMdiModelType();
		this.mdiModelVersion = ocrProject.getMdiModelVersion();
		this.checkVendorGSTIn = ocrProject.isCheckVendorGSTIn();
		this.engineType = ocrProject.getEngineType();
		this.batchName = ocrProject.getBatchName();
		this.isQrCodeEnabled = ocrProject.isQrCodeEnabled();
		this.grMatch = ocrProject.isGrMatch();
		this.showLlmLogs= ocrProject.isShowLlmLogs();
		this.poUom = ocrProject.isPoUom();
	}
	public List<OCRProjectFieldMapping> getHeaderMappings() {
		if (items == null) {
			return Collections.emptyList();
		}
		return items.stream()
	                .filter(item -> item.getCategory().equals(CAT_HEADER))
	                .collect(Collectors.toList());

	}
	public List<OCRProjectFieldMapping> getLineMappings() {
		if (items == null) {
			return Collections.emptyList();
		}
		return items.stream()
	                .filter(item -> item.getCategory().equals(CAT_LINE))
	                .collect(Collectors.toList());

	}
	
	public List<OCRProjectFieldMapping> getCustomMappings() {
		if (items == null) {
			return Collections.emptyList();
		}
		return items.stream()
	                .filter(item -> item.getCategory().equals(CAT_CUSTOM))
	                .collect(Collectors.toList());

	}
}

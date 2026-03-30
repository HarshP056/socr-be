package com.smartdocs.constant;

public class SOCRConstants {

	public static final String Job_1_MOVE_TO_PAGE_SEPERATION = "MOVE_TO_PAGE_SEPERATION"; 
	public static final String Job_2_MOVE_TO_DIGITAL_SIGNATURE = "MOVE_TO_DIGITAL_SIGNATURE";  
	public static final String Job_3_MOVE_TO_STAMP_AND_PHYSICAL_SIGNATURE = "MOVE_TO_STAMP_AND_PHYSICAL_SIGNATURE"; 
	public static final String Job_2_MOVE_TO_RECOGNIZING = "MOVE_TO_RECOGNIZING"; 
	public static final String Job_3_MOVE_TO_RULE_ENGINE = "MOVE_TO_RULE_ENGINE"; 
	public static final String Job_4_MOVE_TO_DATA_DERIVE = "MOVE_TO_DATA_DERIVE"; 
	public static final String Job_5_MOVE_TO_PROCESSED = "MOVE_TO_PROCESSED"; 
	
	public static final String OCR_STAGE_NEW = "New";
	public static final String OCR_STAGE_PAGE_SEPERATION = "PageSeperation";
	public static final String OCR_STAGE_DIGITAL_SIGNATURE = "DigitalSignature";
	public static final String OCR_STAGE_STAMP_AND_PYSICAL_SIGNATURE = "StampAndPhysicalSignature";
	public static final String OCR_STAGE_DATA_RECONIZATION = "DataReconization";
	public static final String OCR_STAGE_RULE_ENGINE = "RuleEngine";
	public static final String OCR_STAGE_DATA_DERIVE = "DataDerive";
	public static final String OCR_STAGE_MANUAL_VERIFICATION = "Verification";
	public static final String OCR_STAGE_PROCESSED = "Processed";
	public static final String OCR_STAGE_EXCEPTION = "Exception";

	public static final String SEQUENCE_DOC_REQUEST = "SOCR_DOCREQUEST";
		
	public static final int OCR_STATE_EXECUTING = 1;
	public static final int OCR_STATE_EX_COMPLETED = 0;
	
	public static final String OCR_MDI_INOICE_MODEL_TYPE="prebuilt-invoice";
	public static final String OCR_MDI_READ_MODEL_TYPE="prebuilt-read";
	public static final String MDI_INVOICE_MODEL_PREVIEW_VERSION="2024-07-31-Preview";
	public static final String MDI_INVOICE_MODEL_GA_VERSION="2023-07-31(GA)";
	
	public static final String RULE_TYPE_REMOVE_SPECIAL_CHAR = "removeSpecialChar";
	public static final String RULE_TYPE_REPLACE_TEXT = "replaceText";
	public static final String RULE_TYPE_REGEX = "regex";
	public static final String RULE_TYPE_CHARACTER_OR_DIGIT = "LimitTheCharacterOrDigit";
	public static final String RULE_TYPE_SCRIPT = "Script";
	
	public static final String RULE_TYPE_RC_EXACT = "Exact";
	public static final String RULE_TYPE_RC_FUZZY = "Fuzzy";
	
	public static final String RULE_TYPE_RC_PREFIX = "prefix";
	public static final String RULE_TYPE_RC_PREFIX_SUFFIX = "prefixandsuffix";
	public static final String RULE_TYPE_RC_SUFFIX = "suffix";
	public static final String RULE_TYPE_RC_WHOLE_TEXT = "wholetext";
	
	public static final String DATA_DERIVE_RULE_TYPE_VENDORID = "vendorIdDerivation";
	public static final String DATA_DERIVE_RULE_TYPE_FIXED = "fixed";
	public static final String DATA_DERIVE_RULE_TYPE_PO_LINE = "poLine";
	public static final String DATA_DERIVE_RULE_TYPE_KEY_VALUE = "KeyValue";
	public static final String DATA_DERIVE_RULE_TYPE_CONDITIONAL = "conditionalMapping";
	public static final String CUSTOM_FIELD_TYPE_REGX = "Regx";
	public static final String CUSTOM_FIELD_TYPE_POSSIBLE_VALUE = "PossibleValue";
	public static final String CUSTOM_FIELD_TYPE_SCRIPT = "Script";
	

}

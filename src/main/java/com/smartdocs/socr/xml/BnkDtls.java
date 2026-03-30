package com.smartdocs.socr.xml;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "BNK_DTLS")
public class BnkDtls {

	@XmlElement
	public String REF_ID;
	@XmlElement
	public String BNK_KEY;
	
	@XmlElement
	public String BNK_ACC_NO;
	@XmlElement
	public String BNK_CNTRY_KEY;

	@XmlElement
	public String BNK_NAME;

	@XmlElement
	public String BNK_ADDRESS;

	@XmlElement
	public String BNK_IFSC_CODE;

	@XmlElement
	public String BNK_SWIFT_CODE;

	public BnkDtls() {
		super();
	}

	public BnkDtls(String bNK_ACC_NO, String bNK_CNTRY_KEY) {
		super();
		BNK_ACC_NO = bNK_ACC_NO;
		BNK_CNTRY_KEY = bNK_CNTRY_KEY;
	}

	public BnkDtls(String refId,String bNK_ACC_NO, String bankName, String bankAddress, String ifsc, String swift) {
		super();
		REF_ID= refId;
		BNK_ACC_NO = bNK_ACC_NO;
		BNK_NAME = bankName;
		BNK_ADDRESS = bankAddress;
		BNK_IFSC_CODE = ifsc;
		BNK_SWIFT_CODE = swift;

	}

}

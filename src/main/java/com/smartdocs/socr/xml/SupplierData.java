package com.smartdocs.socr.xml;

import java.util.List;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlElementWrapper;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name="SUPPLR_DATA")
public class SupplierData {

	@XmlElement
	public String ID;
	
	@XmlElement
	public String SUPPLR_ID;
	
	@XmlElement
	public String SUPPLR_NAME;
	
	@XmlElement
	public String DBA_NAME;
	
	
	@XmlElement
	public boolean PAYMENT_BLOCK;
	
	@XmlElement
	public boolean MSME;
	
	@XmlElement
	public String MSME_TYPE;
	
	@XmlElement
	public String GST;
	
	@XmlElement
	public String PAN_NUMBER;
	
	@XmlElement
	public String ACC_GROUP;
	
	@XmlElement
	public String PRIMARY_EMAIL;
	
	@XmlElement
	public String PHONE_NUMBER;

	@XmlElement
	public String PHONE_CNTRYCODE;
	
	@XmlElement
	public String PHONE_EXT;
	
	@XmlElement
	public String FAX_NUMBER;
	
	@XmlElement
	public String FAX_CNTRYCODE;

	@XmlElement
	public String SSN_NO;
 
	@XmlElement
	public String EMP_ID_NO;
	
	@XmlElement
	public String PAYMENT_TERM;
	
	@XmlElement
	public ADDRESS ADDRESS;
	
	@XmlElement
	public boolean EINVOICE;
	
	@XmlElementWrapper(name = "REMITANCE_ADDRESSES")
	@XmlElement(name = "REMITANCE_ADDRESS")
	public List<PayeeRemitetance> REMITANCE_ADDRESSES;
	
	@XmlElement
	public List<Cntcts> CNTCTS;
	
	@XmlElementWrapper(name = "PRODUCT_CATAGORIES")
	@XmlElement(name = "PRODUCT_CATAGORY")
	public List<String> PRODUCT_CATAGORIES;

	@XmlElementWrapper(name = "DIVERSE_BUSINESSES")
	@XmlElement(name = "DIVERSE_BUSINESS")
	public List<SelectedDiverseBuisnessXML> DIVERSE_BUSINESS_STATUS;
	
	@XmlElementWrapper(name = "COMPANY_CODES")
	@XmlElement(name = "COMPANY_DATA")
	public List<VendorCompanyData> COMPANY_DATA;
	
	@XmlElement
	public List<BnkDtls> BNK_DTLS;

	@XmlElementWrapper(name = "VENDOR_MASTER_DOCS")
	@XmlElement(name = "VENDOR_MASTER_DOC")
	public List<VendorMasterDocument> VENDOR_MASTER_DOCS;
		
	@XmlElement
	public boolean NON_PO;	 
	
	@XmlElement(name = "RESPONSE")
	public String RESPONSE;
	
	@XmlElement(name = "ERROR")
	public ErrorResponse ERROR ;
	
	public SupplierData() {
		super();
	}
 
}

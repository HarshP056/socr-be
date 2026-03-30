package com.smartdocs.socr.model;

import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import com.smartdocs.model.helper.Address;
import com.smartdocs.service.util.GeneralUtil;
import com.smartdocs.socr.dto.VendorDto;
import com.smartdocs.socr.model.helper.BankAccount;
import com.smartdocs.socr.model.helper.CompanyEntitiy;
import com.smartdocs.socr.model.helper.Contact;
import com.smartdocs.socr.model.helper.DiverseBusinessClassifications;
import com.smartdocs.socr.model.helper.WithHoldingTax;
import com.smartdocs.socr.xml.BnkDtls;
import com.smartdocs.socr.xml.Cntcts;
import com.smartdocs.socr.xml.SelectedDiverseBuisnessXML;
import com.smartdocs.socr.xml.SupplierData;
import com.smartdocs.socr.xml.VendorCompanyData;
import com.smartdocs.socr.xml.WithHoldingTaxXml;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Document(collection = "supplier")
public class Vendor {

	@Id
	private String id;
	private String supplierId;
	private String name;
	private String dbaName;
	private String primaryEmail;
	private String phone;
	private String phoneCntryCode;
	private String fax;
	private String faxCntryCode;
	private String ssnNo;
	private String empIdNo;
	private boolean paymentBlock;
	private Address address;
	private String location;
	private String accountingGroup;
	private String gstNo;
	private String panNo;
	private String logicalSystem;

	private String paymentTerms;

	private List<String> productCategories;

	private boolean isDBVendor;

	private Long createddatetime;
	private Long modifieddatetime;
	private String clientId;
	private List<Contact> contacts;
	private Boolean isVendorReigistered;
	private Boolean isSAPSynch;
	private Long SAPSynchDate;
	private Boolean isSAPSynchACK;
	private String category;
	private float score;
	private String websiteUrl;
	private String ecomURL;
	private ZonedDateTime auditExpiration;
	private boolean  msme;
	private String  msmeType;
	private boolean syncToAbby;
	private Boolean isSyanpseSync;
	private boolean nonPo;
	private boolean analyticsSyncStatus;
	private boolean eInvoice;
	private List<CompanyEntitiy> companies;
	private List<WithHoldingTax> tax = new ArrayList<>();
	private List<DiverseBusinessClassifications>  diverseBusinessClassifications ;
	private List<BankAccount> bankaccounts;
	private String name2;

	public Vendor(VendorDto vendorDto) {
		this.id = vendorDto.getSupplierId()+"_"+vendorDto.getLogicalSystem();
		this.supplierId = vendorDto.getSupplierId();
		this.name = vendorDto.getName();
		this.primaryEmail = vendorDto.getPrimaryEmail();
		this.phone = vendorDto.getPhone();
		this.phoneCntryCode = vendorDto.getPhoneCntryCode();
		this.address = vendorDto.getAddress();
		this.accountingGroup = vendorDto.getAccountingGroup();
		this.gstNo = vendorDto.getGstNo();
		this.panNo = vendorDto.getPanNo();
		this.logicalSystem = vendorDto.getLogicalSystem();
		this.name2 = vendorDto.getName2();
	}

	public Vendor(String systemId,SupplierData xml) {
		super();
		this.id = xml.SUPPLR_ID+"_"+systemId;
		this.logicalSystem=systemId;
		this.supplierId = xml.SUPPLR_ID;
		this.name = xml.SUPPLR_NAME;
		this.analyticsSyncStatus = true;
		this.paymentBlock=xml.PAYMENT_BLOCK;
		this.primaryEmail = xml.PRIMARY_EMAIL;
		this.phone = xml.PHONE_NUMBER;
		this.dbaName = xml.DBA_NAME;
		this.phoneCntryCode = xml.PHONE_CNTRYCODE;
		this.fax = xml.FAX_NUMBER;
		this.faxCntryCode = xml.FAX_CNTRYCODE;
		this.ssnNo = xml.SSN_NO;
		this.empIdNo = xml.EMP_ID_NO;
		this.productCategories=xml.PRODUCT_CATAGORIES;
		this.accountingGroup=xml.ACC_GROUP;
		this.gstNo = xml.GST;
		this.panNo = xml.PAN_NUMBER;
		this.eInvoice = xml.EINVOICE;
		this.msme=xml.MSME;
		this.msmeType=xml.MSME_TYPE;	
		
		if(xml.ADDRESS!=null) {
			this.address=new Address(xml.ADDRESS.NAME,xml.ADDRESS.ADDRESS1,xml.ADDRESS.ADDRESS2,xml.ADDRESS.ADDRESS3,xml.ADDRESS.CITY,xml.ADDRESS.STATE,xml.ADDRESS.CNTRY,xml.ADDRESS.ZIP,xml.ADDRESS.LOCATION);
		}		
		
		this.paymentTerms=xml.PAYMENT_TERM;
		List<Contact> contactList=new ArrayList<>();
		if(xml.CNTCTS!=null){
			for(Cntcts singleCn : xml.CNTCTS) {
				contactList.add(new Contact(singleCn));
			}
		}
		this.contacts = contactList;
		if(xml.COMPANY_DATA!=null && xml.COMPANY_DATA.size()>0) {
			this.companies=new ArrayList<>();
			for(VendorCompanyData dbXml :xml.COMPANY_DATA) {
				this.companies.add(new CompanyEntitiy(dbXml));
			}
			for (VendorCompanyData companyData : xml.COMPANY_DATA) {
				if (companyData.TAX != null && !companyData.TAX.isEmpty()) {
					for (WithHoldingTaxXml tax : companyData.TAX) {
						this.tax.add(new WithHoldingTax(tax, companyData.COMPANY_CODE));
					}
				}
			}			
		}
		
		this.productCategories = xml.PRODUCT_CATAGORIES;
		
		if(xml.DIVERSE_BUSINESS_STATUS!=null && xml.DIVERSE_BUSINESS_STATUS.size()>0) {
			this.diverseBusinessClassifications=new ArrayList<>();
			for(SelectedDiverseBuisnessXML dbXml :xml.DIVERSE_BUSINESS_STATUS) {
				this.diverseBusinessClassifications.add(new DiverseBusinessClassifications(dbXml.dbe,dbXml.DBE_DES,GeneralUtil.longSAPStringtoZonedDateTime(null),GeneralUtil.longSAPStringtoZonedDateTime(dbXml.EXPIRATION_DATE)));
			}
		}
 
		List<BankAccount> bankDetailList=new ArrayList<>();
		BankAccount bnk=new BankAccount();
		if(xml.BNK_DTLS!=null) {
			for (BnkDtls bn:xml.BNK_DTLS) {
				bnk.setBnk_acc_no(bn.BNK_ACC_NO);
				bnk.setBnk_address(bn.BNK_ADDRESS);
				bnk.setBnk_cntry_key(bn.BNK_CNTRY_KEY);
				bnk.setBnk_routing_no(bn.BNK_KEY);
				bnk.setBnk_name(bn.BNK_NAME);
				bankDetailList.add(bnk);
			}
			this.bankaccounts = bankDetailList;		
		}
	
		this.nonPo=xml.NON_PO;
	}

}

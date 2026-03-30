package com.smartdocs.s1.model;

import java.time.ZonedDateTime;
import java.util.List;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import com.smartdocs.model.helper.Address;
import com.smartdocs.model.helper.DocumentHelper;
import com.smartdocs.s1.dto.DiverseBusinessStatus;
import com.smartdocs.s1.dto.HesqManagement;
import com.smartdocs.s1.dto.PurchasingOrgDetail;
import com.smartdocs.s1.dto.Rating;
import com.smartdocs.socr.model.helper.BankAccount;
import com.smartdocs.socr.model.helper.CompanyEntitiy;
import com.smartdocs.socr.model.helper.Contact;
import com.smartdocs.socr.model.helper.DiverseBusinessClassifications;
import com.smartdocs.socr.model.helper.WithHoldingTax;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Document(collection = "supplier")
public class Supplier {
	
	public static final String PRIORITY_CRITICAL = "Critical";
	public static final String  PRIORITY_STANDARD = "Standard";

	@Id
	private String id;
	private String supplierId;
	private String name;
	private String dbaName;
	private String primaryEmail;	
	private String phone;
	private String phoneCntryCode;	
	private String phoneExtension;
	private String fax;
	private String faxCntryCode;
	private String ssnNo;
	private String empIdNo;
	private boolean  paymentBlock;
	private boolean  msme;
	private String  msmeType;
	private Address address;
	private String location;
	private String accountingGroup;
	private DiverseBusinessStatus diverseBusinessStatus;
	private List<WithHoldingTax> tax;
	private List<CompanyEntitiy> companies;
	private String paymentTerms;
	private String proprietorName;
	private List<BankAccount> bankaccounts;
	private List<Contact> contacts;
	private List<DocumentHelper> documents;
	private List<String> productCategories;	
	private List<DiverseBusinessClassifications>  diverseBusinessClassifications ;	
	private String category;	
	private boolean isDBVendor;	
	private Long createddatetime;
	private Long modifieddatetime;	
	private Boolean isVendorReigistered;
	private Boolean isSAPSynch;
	private Long sapSynchDate;
	private Boolean isSAPSynchACK;	
	private boolean nonPo;	
	private float score;
	private String websiteUrl;
	private String ecomURL;
	private boolean tandcaccepted;	
	private ZonedDateTime auditExpiration;	
	private List<Rating> rating;	
	private boolean syncToAbby;	
	private String logicalSystem;
	private String clientId;	
	private String gst;
	private String panNumber;	
	private boolean eInvoice;	
	private List<PurchasingOrgDetail> vendorPurchaseOrg;	
	private String name2;	
	private String priority;
	private ZonedDateTime msmeCommencementDate;
	private String pfRegistrationNo;
	private String esiRegistrationNo;	
	private String status;
	private HesqManagement hesqManagement;	
	private String website;
	private String ownershipPattern;
	private String cin;
	private Long yearEstablishment;
	private Long numberOfEmployee;
	private double turnoverInINR;
	private String gstClass;
	private String supplierCategory;
	private String supplierSubCategory;
	private boolean tradeCertificate;
	private boolean isoCertified;
	private boolean supplierShipping;
	private String supplierShippingName;
	private String activeClients;
	private String udyamNo;
	private List<String> commodities;
	private List<String> locations;
	private String paymentRemittanceEmail;
	private String compPayRemittanceEmail;
	private String keyContactPersonal;
	private String hst;
	private String pst;
	private String vatId;
	private String otherCommodities;
	private Boolean critical; 
	private String paymentMethod;
	private String otherPaymentMethod;
	private String ownershipPatternName;
	private String vendorTypeDesc;
	private List<BankAccount> intermediatoryBank;
	private ZonedDateTime lastReconciledDate;  
	private String complianceStatus; 
	private String otherSubCategoryName;
	private Boolean irnEnabled;
	private boolean syncToSOCR;

}

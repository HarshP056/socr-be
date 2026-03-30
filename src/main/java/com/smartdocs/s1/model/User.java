package com.smartdocs.s1.model;

import com.smartdocs.s1.dto.CustomRoles;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.ZonedDateTime;
import java.util.List;
import java.util.Map;

@Data
@Document(collection = "user")
public class User {

    @Id
    private String id;
    private String email;
    private String name;
    private String password;
    private String firstname;
    private String lastname;
    private String mobile;
    private String countryCode;
    private String location;
    private String language;
    private String timezone;
    private String dateformate;
    private String timeFormate;
    private String dateAndTimeFormate;
    private String decimalformate;
    private String currency;
    private String supplier;
    private String supplierId;
    private String systemId;
    private String role;
    private String companycode;
    private String azureId;
    private String pic;
    private String dafaultLogicalSystem;
    private String dafaultPOInvoiceType;
    private String dafaultNPOInvoiceType;
    private Long createddatetime;
    private Long modifieddatetime;
    private int invalidPasswordAttempts;
    private String profileId;
    private List<String> authPermissionGroups;
    private List<CustomRoles> userRoles;
    private ZonedDateTime passwordExpiry;
    private ZonedDateTime lastLogin;
    private ZonedDateTime lastActivity;
    private boolean isEmailEnabled;
    private boolean analyticsSyncStatus;
    private String accessControl;
    private String mobileAccess;
    private String accessToken;
    private boolean isSAPSynchACK;
    private Map<String,Boolean> erpSynchStatus;
    private String authType;
    private String erpUserID;
    private String imageURL;
    private int retryOTPAttempts;
    private ZonedDateTime setupPasswordDate;
    private int failedOTPAttempts;
    private String lastLoginIP;
    private String requisitionCode;
}
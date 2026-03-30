package com.smartdocs.s1.helper;

import lombok.Data;

import java.time.ZonedDateTime;

@Data
public class DocumentHelper {

    public static final int USR_UPLOADED_VENDOR=0;
    public static final int USR_UPLOADED_COMPANY=1;
    public static final int USR_UPLOADED_SAP=2;

    private String documentid;
    private String filename;
    private String filetype;
    private String attid;
    private String arid;
    private String upload;

    // deprecated
    //public Long createdate;
    //deprecated
    //public Long createtime;

    public String creator;

    private String uploadedBy;
    //private boolean uploadedByVendor;
    // -1 for non system user,
    // 0 for vendor
    // 1 for  company user
    // 2 for sap
    private int usrUploaded;
    private ZonedDateTime uploadedDate;

    private String documentType;
    private String documentTypeDesc;
    private ZonedDateTime validFromDate;
    private ZonedDateTime expiryDate;

    private Integer versionNo;
    private String versionType;

    private boolean restricted;
    private boolean primaryDoc;
    private String fileSize;
}

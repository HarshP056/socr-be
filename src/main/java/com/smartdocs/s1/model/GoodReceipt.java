package com.smartdocs.s1.model;

import com.smartdocs.s1.helper.CommentLog;
import com.smartdocs.s1.helper.DocumentHelper;
import com.smartdocs.s1.helper.GRItm;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.ZonedDateTime;
import java.util.List;

@Getter
@Setter
@Document(collection = "goodsReceipt")
public class GoodReceipt {

    @Id
    private String id;
    private String logicalSystem;
    private String clientId;

    private String ponumber;
    private String supplierId;
    private String grreference;
    private String createdBy;
    private String notes;
    private String grrId;

    private String grNo;
    private String fYear;
    private String creator;
    private String grRefNo;

    private String sapInvoiceNo;
    //
    // private long sspGRNumber;
    // private Integer FYEAR;
    private ZonedDateTime grDate;

    //private Long GR_REF;
    private List<GRItm> items;
    private List<DocumentHelper> attachments;

    private List<CommentLog> commentLogs;


    private ZonedDateTime createdDate;

    private Boolean isSAPSynch;
    private ZonedDateTime sapSynchDate;
    private Boolean isSAPSynchACK;

    private String deliveryNote;

    @Override
    public String toString() {
        return "GoodReceipt{" +
                "id='" + id + '\'' +
                ", logicalSystem='" + logicalSystem + '\'' +
                ", clientId='" + clientId + '\'' +
                ", ponumber='" + ponumber + '\'' +
                ", supplierId='" + supplierId + '\'' +
                ", grreference='" + grreference + '\'' +
                ", createdBy='" + createdBy + '\'' +
                ", notes='" + notes + '\'' +
                ", grrId='" + grrId + '\'' +
                ", grNo='" + grNo + '\'' +
                ", fYear='" + fYear + '\'' +
                ", creator='" + creator + '\'' +
                ", grRefNo='" + grRefNo + '\'' +
                ", sapInvoiceNo='" + sapInvoiceNo + '\'' +
                ", grDate=" + grDate +
                ", items=" + items +
                ", attachments=" + attachments +
                ", commentLogs=" + commentLogs +
                ", createdDate=" + createdDate +
                ", isSAPSynch=" + isSAPSynch +
                ", sapSynchDate=" + sapSynchDate +
                ", isSAPSynchACK=" + isSAPSynchACK +
                ", deliveryNote='" + deliveryNote + '\'' +
                '}';
    }
}

package com.smartdocs.s1.helper;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class GRItemTable {

    private String ponumber;
    private String supplierId;
    private String createdBy;
    private String notes;
    private String grNo;
    private String fYear;
    private String creator;
    private String grRefNo;
    private GRItm  items;

    @Override
    public String toString() {
        return "GRItemTable{" +
                "ponumber='" + ponumber + '\'' +
                ", grNo='" + grNo + '\'' +
                " grRefNo='" + grRefNo + '\'' +
                ", items=" + (items != null ? items.toString() : "null") +
                '}';
    }

}

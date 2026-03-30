package com.smartdocs.s1.helper;

import lombok.Data;

import java.util.List;

@Data
public class GRItm {

    //private Integer PO_LNE;
	/*private String MAT_CODE;
	private String MAT_DES;
	private Double QTY;
	private String UOM;
	private String PLANT;
	private String SPARTNO;
	private String SLOCATION;
	private ZonedDateTime GR_DATE;*/
    private String MAT_CODE;
    private String MAT_DES;
    private Double QTY;
    private String UOM;
    private String PLANT;
    private String SPARTNO;
    private String SLOCATION;
    private String GR_DATE;
    private String PO_NO;
    private String PO_ITEM;
    private String STATUS;
    private String AMNT;
    private String CURRENCY;
    private String GR_ITEM_NO;
    private String GR_ITEM_DES;

    private boolean isConsumed;

    private String plantDesc;
    private  String storageLocationDesc;
    private String uomDesc;
    private String MVT_TYPE;
    private boolean isReturn;

    private String TAX_CODE;
    private String TAX_PRCNTG;
    public Double TAX_AMT;
    public Double FRGHT_AMT;

    private String taxCodeDesc;

    private double ACCEPTED_QTY;

    private double REJECTED_QTY;

    private String HSN_CODE;

    private String GL_ACC_NO;

    private String COST_CENTER;
    private double CONSUMED_QTY;
    public List<GlAccountNumber> GL_ALLOC;

    @Override
    public String toString() {
        return "GRItm{" +
                "GR_ITEM_NO='" + GR_ITEM_NO + '\'' +
                ", GR_ITEM_DES='" + GR_ITEM_DES + '\'' +
                ", PO_NO='" + PO_NO + '\'' +
                ", PO_ITEM='" + PO_ITEM + '\'' +
                ", QTY=" + QTY +
                ", STATUS='" + STATUS + '\'' +
                "IS_CONSUMED=" + isConsumed +
                '}';
    }

}

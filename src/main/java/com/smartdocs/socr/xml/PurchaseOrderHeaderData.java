package com.smartdocs.socr.xml;

import java.util.List;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlElementWrapper;

public class PurchaseOrderHeaderData {
	
	@XmlElement
	public String SYSTEM_ID;
	
	@XmlElement
	public String PO;
	
	@XmlElement
	public String PO_DESC;

	@XmlElement
	public String CCODE;

	@XmlElement
	public String DLVRY_DATE;

	@XmlElement
	public Double PO_AMT;
	
	@XmlElement
	public  Double TAX_AMT;

	@XmlElement
	public String PO_CUR;

	@XmlElement
	public String STATUS;

	@XmlElement
	public String PAY_TERMS;
	
	@XmlElement(name="GSTN")
	public String GSTN;
	
	@XmlElement(name="PAN")
	public String PAN;

	@XmlElementWrapper(name = "RMT_ADDRESSES")
	@XmlElement(name = "RMT_ADDRESS")
	public List<ADDRESS> RMT_ADDRESS;

	@XmlElementWrapper(name = "SHP_ADDRESSES")
	@XmlElement(name = "SHP_ADDRESS")
	public List<ADDRESS> SHP_ADDRESS;

	@XmlElement
	public String SUPPLR_ID;

	@XmlElement
	public String CR_DATE;
	@XmlElement
	public String CR_TIME;

	@XmlElement
	public String PORG;

	@XmlElement
	public String PGRP;

	@XmlElement
	public String POTYPE;

	@XmlElement
	public String PODATE;

	@XmlElement
	public String RCONTRACT_NO;

	@XmlElement
	public String BUYER;

	@XmlElement
	public String REQUESTOR;

	@XmlElement
	public String SHIPMENT_TYPE;
	
	@XmlElement
	public Boolean ORDER_ACK_STATUS;

	@XmlElement
	public String ORDER_ACK_TIME;

	@XmlElement
	public String ORDER_ACK_DATE;
	
	@XmlElement
	public boolean BG_EXISTS;
	
	@XmlElement
	public boolean LD_EXISTS;
	
	@XmlElement
	public boolean RETENTION_CLAUSE;
	
	
	@XmlElement(name="COMP_GST")
	public String COMP_GST;
	
	@XmlElement(name="PRIMARY_PLANT")
	public String PRIMARY_PLANT;
	
	@XmlElement(name="PO_CATEGORY")
	public String PO_CATEGORY;
	
	@XmlElement
	public boolean BLANKET_PO;
	
	@XmlElement
	public String VALID_PERIOD;
	
	@XmlElement
	public String DEPARTMENT;
	
	@XmlElement
	public Boolean HIDE_AMT;
	
	@XmlElement
	public String VESSEL_PR_NO;
	
	@XmlElement
	public String PO_NCR;
	
	@XmlElement
	public String GRF_STATUS;
	
	@XmlElement
	public Double ALLOCATED_BUDGET;
	
	@XmlElement
	public Double CONSUMED_BUDGET;
	
	@XmlElement
	public Double AVAILABLE_BUDGET;
	

}

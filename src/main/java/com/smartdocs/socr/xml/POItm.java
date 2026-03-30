package com.smartdocs.socr.xml;

import java.util.List;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlElementWrapper;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "PO_ITM")
public class POItm {

	@XmlElement
	public Integer PO_LNE;
	
	@XmlElement
	public String MAT_CODE;
	
	@XmlElement
	public String MAT_DES;
	
	@XmlElement
	public Double PO_QTY;
	
	@XmlElement
	public String PO_UOM;
	
	@XmlElement
	public boolean DELIVERY_COMP_IND;
	
	@XmlElement
	public Double PO_UNT_PRCE;
	
	@XmlElement
	public String PLANT;
	
	@XmlElement
	public String SPARTNO;
	
	@XmlElement
	public String SLOCATION;
	
	@XmlElement
	public String DLVRY_DATE;
	
	@XmlElement
	public String PLND_DATE;
	
	@XmlElement
	public Double DIS_AMT;
	
	@XmlElement
	public Long PER;
	
	@XmlElement
	public String PER_UOM;
	
	@XmlElement
	public Double NET_VALUE;
	
	@XmlElement
	public ADDRESS SHIP_TO_ADDRESS;
	
	@XmlElement
	public boolean GRN_REQUIRED;
	
	@XmlElement
	public boolean DELETED;
	
	@XmlElement
	public String TAX_CODE;
	
	@XmlElement
	public Double TAX_AMT;

	@XmlElement
	public String MNFC_PART;

	@XmlElement
	public Double TAX_PRCNTG;

	@XmlElement
	public String ITM_CAT;

	@XmlElement
	public String ITM_CAT_DES;

	@XmlElement
	public boolean ADV_PAY_EXIST;
	
	@XmlElement
	public Double FRGHT_AMT;
	
	@XmlElement
	public String HSN_CODE;
	
	@XmlElementWrapper(name = "PO_COND_LINES")
	@XmlElement(name = "PO_COND_LINE")
	public List<POConditionalLines> PO_CONDITIONAL_LINES;

	public POItm() {
		super();
	}

}
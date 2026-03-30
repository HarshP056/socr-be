package com.smartdocs.socr.xml;

import java.util.List;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "PO_DATA_TRANSMIT")
public class PODataDispatch {

	@XmlElement(name = "PO_DATA")
	public List<PurchaseOrderData> PO_DATA;

	@XmlElement
	public String error = null;

	public PODataDispatch(List<PurchaseOrderData> pO_DATA, String error) {
		super();
		PO_DATA = pO_DATA;
		this.error = error;
	}

	public PODataDispatch() {
		super();
	}

}

package com.smartdocs.socr.xml;

import java.util.List;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "SUPPLR_DATA_TRANSMIT")
public class SupplierDispatch {

	@XmlElement(name = "SUPPLR_DATA")
	public List<SupplierData> SUPPLR_DATA;

}
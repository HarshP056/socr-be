package com.smartdocs.erp.xml;

import java.util.ArrayList;
import java.util.List;

import jakarta.xml.bind.JAXBElement;
import jakarta.xml.bind.annotation.XmlAnyElement;

public class MapWrapper {

	 @XmlAnyElement
	 public List<JAXBElement<String>> properties = new ArrayList<JAXBElement<String>>();
}

package com.smartdocs.erp.xml;

import java.util.HashMap;
import java.util.Map;

import jakarta.xml.bind.annotation.adapters.XmlJavaTypeAdapter;



public class DataDynamicLinesContrainer {
	
	
	@XmlJavaTypeAdapter(MapAdapter.class)
	public Map<String, String> LINE_DATA = new HashMap<String, String>();

}

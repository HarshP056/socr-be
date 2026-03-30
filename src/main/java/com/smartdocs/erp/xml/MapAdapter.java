package com.smartdocs.erp.xml;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.naming.OperationNotSupportedException;
import javax.xml.namespace.QName;

import com.google.common.base.CaseFormat;

import jakarta.xml.bind.JAXBElement;
import jakarta.xml.bind.annotation.adapters.XmlAdapter;

public class MapAdapter extends XmlAdapter<MapWrapper, Map<String, String>> {
	@Override
	public MapWrapper marshal(Map<String, String> m) throws Exception {
		MapWrapper wrapper = new MapWrapper();
		List<JAXBElement<String>> elements = new ArrayList<JAXBElement<String>>();
		for (Map.Entry<String, String> property : m.entrySet()) {
			elements.add(new JAXBElement<String>(new QName(property.getKey().toUpperCase()), String.class,
					property.getValue()));
		}	
		wrapper.properties = elements;
		return wrapper;
	}

	@Override
	public Map<String, String> unmarshal(MapWrapper v) throws Exception {
		// TODO
		throw new OperationNotSupportedException();
	}

	private String getCleanLabel(String attributeLabel) {
		attributeLabel = attributeLabel.replaceAll("[()]", "").replaceAll("[^\\w\\s]", "_").replaceAll(" ", "_")
				.toUpperCase();
		attributeLabel = CaseFormat.UPPER_UNDERSCORE.to(CaseFormat.LOWER_CAMEL, attributeLabel);
		return attributeLabel;
	}
}
package com.smartdocs.service.util;

import java.io.ByteArrayInputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;

import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;

import com.smartdocs.dto.response.JsonData;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;
@Slf4j
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class OCRXmlUtil {

	
	public  static void getOcrMappedDataItem(List<JsonData> jsonList,String response) {
		try {
			 
			Document doc = convertStringToDocument(response);
			if(doc!=null) {
				doc.getDocumentElement().normalize();
				NodeList rootList = doc.getChildNodes();
					for (int j = 0; j < rootList.getLength(); j++) {
						Node rootNode = rootList.item(j);
						NodeList childList = rootNode.getChildNodes();
						for (int k = 0; k < childList.getLength(); k++) {
							Node workItemNode = childList.item(k);
							NodeList workItemList = workItemNode.getChildNodes();
							boolean isLineprocessed=false;
							for (int x = 0; x < workItemList.getLength(); x++) {
								Node elem = workItemList.item(x);
								if(elem.getNodeName().equalsIgnoreCase("addData:AdditionalInfo")) {
									
								}
								else if(elem.getNodeName().equalsIgnoreCase("_LineItems")) {
									if(!isLineprocessed) {
										NodeList subList = elem.getChildNodes();
										for (int p = 0; p < subList.getLength(); p++) {
											Node nod = subList.item(p);
											if(!nod.getNodeName().equalsIgnoreCase("#text")) {
												jsonList.add(new JsonData(nod.getNodeName(), nod.getTextContent(), "L"));
												
											}
										}
										isLineprocessed=true;
									}
								}
								else if(elem.getNodeName().equalsIgnoreCase("#text")) {
									
								}
								else if(elem.getNodeName().equalsIgnoreCase("_PurchaseOrder")) {
									jsonList.add(new JsonData("_PurchaseOrder","String",  "H"));
								}
								else {
									jsonList.add(new JsonData(elem.getNodeName(),elem.getTextContent(), "H"));
								}
							}
						}
					}
				
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public  static List<Map<String, String>> getOcrMappedDataForLineItem(String response) {
		try {
			List<Map<String, String>> map = new ArrayList<>();
			Document doc = convertStringToDocument(response);
			if(doc!=null) {
				doc.getDocumentElement().normalize();
				NodeList rootList = doc.getChildNodes();
				map = getLineItemXmlData(rootList);
			}
			return map;

		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}
	
	private static List<Map<String, String>> getLineItemXmlData(NodeList rootList){
		List<Map<String, String>> listOfLine = new ArrayList<Map<String,String>>();
		for (int j = 0; j < rootList.getLength(); j++) {
			Node rootNode = rootList.item(j);
			NodeList childList = rootNode.getChildNodes();
			for (int k = 0; k < childList.getLength(); k++) {
				Node workItemNode = childList.item(k);
				NodeList workItemList = workItemNode.getChildNodes();
				for (int x = 0; x < workItemList.getLength(); x++) {
					Node elem = workItemList.item(x);
					if(elem.getNodeName().equalsIgnoreCase("_LineItems")) {
						Map<String, String> line = new HashMap<>();
						NodeList subList = elem.getChildNodes();
						for (int p = 0; p < subList.getLength(); p++) {
							Node nod = subList.item(p);
							if(nod.getNodeName().equalsIgnoreCase("#text")) {
								
							}else {
								line.put(nod.getNodeName(), nod.getTextContent());
							}
						}
						listOfLine.add(line);
					}
				}
			}
		}
		return listOfLine;
	}
	private static Map<String,String> getHeaderItemXmlData(NodeList rootList){
		Map<String, String> map = new HashMap<>();
	    boolean firstPOProcessed = false;

		for (int j = 0; j < rootList.getLength(); j++) {
			Node rootNode = rootList.item(j);
			NodeList childList = rootNode.getChildNodes();
			for (int k = 0; k < childList.getLength(); k++) {
				Node workItemNode = childList.item(k);
				NodeList workItemList = workItemNode.getChildNodes();
				for (int x = 0; x < workItemList.getLength(); x++) {
					Node elem = workItemList.item(x);
					if(elem.getNodeName().equalsIgnoreCase("addData:AdditionalInfo")) {
						
					}
					else if(elem.getNodeName().equalsIgnoreCase("_LineItems")) {
					}
					else if(elem.getNodeName().equalsIgnoreCase("_VendorId")) {
						map.put(elem.getNodeName(), elem.getTextContent());
					}
					else if(elem.getNodeName().equalsIgnoreCase("_PurchaseOrder")) {
	                    if (!firstPOProcessed) {
							NodeList getOrderNo = elem.getChildNodes();
							for(int c = 0; c < getOrderNo.getLength(); c++) {
								Node orderNo = getOrderNo.item(c);
								if(orderNo.getNodeName().equalsIgnoreCase("_OrderNumber")) {
									map.put(orderNo.getNodeName(), orderNo.getTextContent());
									firstPOProcessed = true;
	                                break;                             
								}
							}
	                    }
					}
					else {
						map.put(elem.getNodeName(), elem.getTextContent());
					}
				}
			}
		}
		return map;
	}
	public static Map<String,String>  getOcrMappedDataForHeaderItem(String response) {
		try {
			Map<String, String> map = new HashMap<>();
			Document doc = convertStringToDocument(response);
			if(doc!=null) {
				doc.getDocumentElement().normalize();
				NodeList rootList = doc.getChildNodes();
				map = getHeaderItemXmlData(rootList);
			}
			
			return map;

		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}
	
	public static Document convertStringToDocument(String xmlStr) {
	
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        DocumentBuilder builder;
        try {
            builder = factory.newDocumentBuilder();

            if (xmlStr != null) {
                // Trim leading/trailing whitespace
                xmlStr = xmlStr.trim();

                // Remove Byte Order Mark (BOM) if present
                if (xmlStr.startsWith("\uFEFF")) {
                    xmlStr = xmlStr.substring(1);
                }
                xmlStr = xmlStr.trim().replaceFirst("^([\\W]+)<","<");

                // Parse the cleaned XML string into a Document object
                Document doc = builder.parse(new InputSource(new ByteArrayInputStream(xmlStr.getBytes("UTF-8"))));
               // Document doc = builder.parse(new InputSource(new StringReader(xmlStr)));
                return doc;
            }
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Error converting XML string to Document: " + e.getMessage());
        }
        return null;
    }



   
	public static Map<String, String> getMetaData(String response) {
		try {
			Map<String, String> map = new HashMap<>();
			Document doc = convertStringToDocument(response);
			if(doc!=null) {
				doc.getDocumentElement().normalize();
				NodeList rootList = doc.getChildNodes();
				map = getMetaXMLData(rootList);
			}
			
			return map;

		} catch (Exception e) {
			e.printStackTrace();
			log.info("Error in getMetaData: "+e);
			System.out.println("Error in getMetaData: " + e.getMessage());
			}
		return null;
    }
	
	private static Map<String, String> getMetaXMLData(NodeList rootList) {
		Map<String, String> map = new HashMap<>();

	    for (int j = 0; j < rootList.getLength(); j++) {
	        Node rootNode = rootList.item(j);
	        if ("METADATA".equalsIgnoreCase(rootNode.getNodeName())) { 
	            NodeList childList = rootNode.getChildNodes();
	            for (int k = 0; k < childList.getLength(); k++) {
	                Node childNode = childList.item(k);
	                if (childNode.getNodeType() == Node.ELEMENT_NODE) { 
	                    map.put(childNode.getNodeName(), childNode.getTextContent());
	                }
	            }
	        }
	    }
	    return map;
	}
	
}

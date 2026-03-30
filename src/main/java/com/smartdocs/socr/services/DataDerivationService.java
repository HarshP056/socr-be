package com.smartdocs.socr.services;

import java.util.Optional;

import com.smartdocs.s1.model.PurchaseOrder;
import com.smartdocs.s1.repository.S1PurchaseOrderRepository;
import org.springframework.stereotype.Component;

import com.smartdocs.constant.SOCRConstants;
import com.smartdocs.socr.model.MDIResponse;
import com.smartdocs.socr.model.MdiResponsePreview;
import com.smartdocs.socr.model.SOCRResponse;
import com.smartdocs.socr.model.helper.DataDerivaion;
import com.smartdocs.socr.model.helper.SOCRResponseField;
import com.smartdocs.socr.repository.VendorRepository;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Component
@Slf4j
@AllArgsConstructor
public class DataDerivationService {
	
	public  final S1PurchaseOrderRepository purchaseOrderRepository;
	public final VendorRepository vendorRepository;

	public String execute(String logicalSystem, String poField, DataDerivaion rule, SOCRResponse socrResponse, Optional<MDIResponse> mdiResponse, Optional<MdiResponsePreview> mdiResponsePreview) {
		log.info("Executing Data Derivation :{}", rule.getType());

		switch (rule.getType()) {
		case SOCRConstants.DATA_DERIVE_RULE_TYPE_VENDORID:
			handleVendorId(logicalSystem, poField, socrResponse, rule);
			break;

		case SOCRConstants.DATA_DERIVE_RULE_TYPE_FIXED:
			setHeaderResponseValue(rule.getDataField(), rule.getFixedValue(), socrResponse);
			break;

		case SOCRConstants.DATA_DERIVE_RULE_TYPE_PO_LINE:
			break;

		case SOCRConstants.DATA_DERIVE_RULE_TYPE_KEY_VALUE:
			handleKeyValue(rule, mdiResponse, mdiResponsePreview, socrResponse);
			break;

		default:
			log.warn("Unhandled rule type: {}", rule.getType());
			break;
		}
		return "";
	}

	private void handleVendorId(String logicalSystem, String poField, SOCRResponse socrResponse, DataDerivaion rule) {
		String vendorId = deriveVendorId(logicalSystem, poField, socrResponse, rule.getDataField());
		if (vendorId != null) {
			log.info("Vendor Id :{}", vendorId);
			setHeaderResponseValue("VendorId", vendorId, socrResponse);
		}
	}
	
	private void handleKeyValue(DataDerivaion rule, Optional<MDIResponse> mdiResponse,
			Optional<MdiResponsePreview> mdiResponsePreview, SOCRResponse socrResponse) {
		String value = "";
		try {
	        if (mdiResponse.isPresent()) {
	        	value = deriveKeyValue(rule, mdiResponse.get());
	        } else if (mdiResponsePreview.isPresent()) {
	        	value = deriveKeyValue(rule, mdiResponsePreview.get());
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
		if (value != null) {
			setHeaderResponseValue(rule.getDataField(), value, socrResponse);
		}
	}

	private String deriveVendorId(String logicalSystem, String poField, SOCRResponse socrResponse, String dataField) {
		log.info("Deriving Vendor Id");
		String poNumber = getHeaderResponseValue(socrResponse, dataField);
		if (poNumber != null) {
			log.info("PO Number :{} ", poNumber);
			PurchaseOrder purchaseOrder = purchaseOrderRepository
					.findOneByLogicalSystemAndPurchaseOrderNumber(logicalSystem, poNumber);
			if (purchaseOrder == null) {
				log.info("PO not found in DB :{} ", poNumber);
			} else {
				return purchaseOrder.getSupplierId();
			}
		}
		return "";
	}
	
	private String deriveKeyValue(DataDerivaion rule, MDIResponse mdiResponse) {
		log.info("Deriving Key Value");
		if(mdiResponse != null  && mdiResponse.getKeyValuePairs() != null && !mdiResponse.getKeyValuePairs().isEmpty()) {
			return mdiResponse.getKeyValuePairs().stream()
					.filter(keyValue -> keyValue != null 
	                        && keyValue.getKey() != null 
	                        && keyValue.getKey().getContent() != null 
	                        && keyValue.getKey().getContent().equals(rule.getKey()))
					.map(keyValue -> keyValue.getValue().getContent() != null ? keyValue.getValue().getContent(): "").findFirst().orElse("");
		}
		return "";
	}
	
	private String deriveKeyValue(DataDerivaion rule, MdiResponsePreview mdiResponsePreview) {
		log.info("Deriving Key Value");
		if(mdiResponsePreview != null  && mdiResponsePreview.getKeyValuePairs() != null && !mdiResponsePreview.getKeyValuePairs().isEmpty()) {
			return mdiResponsePreview.getKeyValuePairs().stream()
					.filter(keyValue -> keyValue != null 
	                        && keyValue.getKey() != null 
	                        && keyValue.getKey().getContent() != null 
	                        && keyValue.getKey().getContent().equals(rule.getKey()))
					.map(keyValue -> keyValue.getValue().getContent() != null ? keyValue.getValue().getContent(): "").findFirst().orElse("");
		}
		return "";
	}

	private void setHeaderResponseValue(String fieldName, String value, SOCRResponse socrResponse) {
		log.info(" - Setting Header Response Value");
		socrResponse.getHeaderFields().stream().filter(field -> field.getName().equals(fieldName)).findFirst()
				.ifPresent(field -> {
					log.info("Setting Header Response Value :{} ", value);
					field.setValue(value);
				});
	}

	private String getHeaderResponseValue(SOCRResponse socrResponse, String fieldName) {
		log.info("Getting Header Response Value");

		if (socrResponse == null || socrResponse.getHeaderFields() == null || fieldName == null) {
			return "";
		}

		for (SOCRResponseField field : socrResponse.getHeaderFields()) {
			if (field != null && fieldName.equals(field.getName())) {
				return field.getValue() != null ? field.getValue() : "";
			}
		}

		return "";
	}

}

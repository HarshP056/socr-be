package com.smartdocs.service.util;

import java.util.ArrayList;
import java.util.List;

import com.smartdocs.model.helper.DocumentHelper;
import com.smartdocs.socr.model.PurchaseOrder;
import com.smartdocs.socr.model.RemitToAddress;
import com.smartdocs.socr.model.Vendor;
import com.smartdocs.socr.model.helper.POitmHelper;
import com.smartdocs.socr.xml.Attachments;
import com.smartdocs.socr.xml.POItm;
import com.smartdocs.socr.xml.PayeeRemitetance;
import com.smartdocs.socr.xml.PurchaseOrderData;
import com.smartdocs.socr.xml.SupplierData;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class Mapper {
	
	private static Mapper poMapper = new Mapper();

	private Mapper() {}

	public static Mapper getInstance() {
		return poMapper;
	}
	
	public Vendor convertXmlToSupplier(String logicalSystem, SupplierData xml) {
		Vendor supplier = null;
		if (xml != null) {
			supplier = new Vendor(logicalSystem,xml);

			supplier.setIsVendorReigistered(false);
			supplier.setIsSAPSynch(false);
			supplier.setIsSAPSynchACK(false);
		}
		return supplier;
	}

	public List<RemitToAddress> getRemitToAddressXmlToSupplier(String logicalSystem, SupplierData xml) {
		List<RemitToAddress> remittoAddress = null;
		if (xml.REMITANCE_ADDRESSES != null && xml.REMITANCE_ADDRESSES.size() > 0) {
			remittoAddress = new ArrayList<>();

			for (PayeeRemitetance remitanceAddress : xml.REMITANCE_ADDRESSES) {
				if (xml.REMITANCE_ADDRESSES.size() == 1) {
					remittoAddress.add(new RemitToAddress(xml.SUPPLR_ID,logicalSystem, true, remitanceAddress));
				} else {
					remittoAddress.add(new RemitToAddress(xml.SUPPLR_ID,logicalSystem, false, remitanceAddress));
				}
			}
			return remittoAddress;
		} else
			return null;
	}

	public PurchaseOrder convertPODataXMLToPurchaseOrder(PurchaseOrderData xml, String logicalSystem) {
		log.info("--------------PO Conversion ------------ start");
		PurchaseOrder po = new PurchaseOrder(xml.HEADER, logicalSystem);
		if (xml.HEADER != null && xml != null) {
			List<DocumentHelper> dHelpers = null;
			if (xml.ATTCHMNTS != null && !xml.ATTCHMNTS.isEmpty()) {
				dHelpers = new ArrayList<>();
				for (Attachments attchmnt : xml.ATTCHMNTS) {
					dHelpers.add(convertAttchmntToDocumentHelper(attchmnt));
				}
			}
			po.setAttachments(dHelpers);
			List<POitmHelper> lineitems = null;
			if (xml.PO_ITMS != null && !xml.PO_ITMS.isEmpty()) {
				lineitems = new ArrayList<>();
				for (POItm itemsXML : xml.PO_ITMS) {
					lineitems.add(new POitmHelper(itemsXML));
				}
			}
			po.setPoitms(lineitems);
			List<DocumentHelper> documents = null;
			try {
				if (xml.ATTCHMNTS != null && !xml.ATTCHMNTS.isEmpty()) {
					documents = new ArrayList<>();
					for (Attachments attchmnt : xml.ATTCHMNTS) {
						documents.add(convertAttchmntToDocumentHelper(attchmnt));
					}
				}
			} catch (Exception e) {
				documents = null;
				e.getMessage();
			}
			po.setAttachments(documents);

			List<DocumentHelper> originalDocuments = null;
			try {
				if (xml.ORIGINAL_DOCUMENTS != null && !xml.ORIGINAL_DOCUMENTS.isEmpty()) {
					originalDocuments = new ArrayList<>();
					for (Attachments attchmnt : xml.ORIGINAL_DOCUMENTS) {
						originalDocuments.add(convertAttchmntToDocumentHelper(attchmnt));
					}
				}
			} catch (Exception e) {
				originalDocuments = null;
				e.getMessage();
			}
			po.setOriginalDocuments(originalDocuments);

		}
		return po;
	}

	private DocumentHelper convertAttchmntToDocumentHelper(Attachments attchmnt) {
		log.info("Converting Attchmnt To Document. ");
		return new DocumentHelper(attchmnt);
	}

}

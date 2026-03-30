package com.smartdocs.constant;

import java.util.HashSet;
import java.util.Set;

import com.smartdocs.model.LogicalSystem;
import com.smartdocs.mongo.S1_MongoConfiguration;
import com.smartdocs.mongo.SOCR_MongoConfiguration;
import com.smartdocs.s1.model.*;
import com.smartdocs.socr.model.RemitToAddress;
import com.smartdocs.socr.model.VectorDocuments;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

/**
 * Registering collections for mongo contexts in  {@link S1_MongoConfiguration} and {@link SOCR_MongoConfiguration}
 */

@Getter
@RequiredArgsConstructor
public enum CollectionRegistry {

    //S1 Collections
    INVOICE_BUFFER_S1("S1", InvoiceBuffer.class),
    PURCHASE_ORDER_S1("S1", PurchaseOrder.class),
    INVOICE_TYPE_S1("S1", InvoiceType.class),
    SUPPLIER_S1("S1", Supplier.class),
	COMPANY_CODE_S1("S1", CompanyCode.class),
	REMIT_TO_ADDRESS("S1", RemitToAddress.class),
	STORE_MASTER ("S1", Location.class),
	EXPENSE_TYPE ("S1", ExpenseType.class),
	GL_ACCOUNT ("S1", GLAccount.class),
	COST_CENTER("S1", CostCenter.class),
	INVOICE("S1",Invoice.class),
    LOCATION("S1", Location.class),
    GOOD_RECEIPT("S1", GoodReceipt.class),
    USER("S1", User.class),
    //SOCR
    LOGICAL_SYSTEM("SOCR", LogicalSystem.class),
	VECTOR_DOCUMENTS("SOCR", VectorDocuments.class);
	
    private final String type;
    private final Class<?> classType;

    public static Set<Class<?>> getS1Entities() {
        Set<Class<?>> classes = new HashSet<>();
        for (CollectionRegistry collectionRegistry : CollectionRegistry.values()) {
            if (collectionRegistry.getType().equals("S1")) {
                classes.add(collectionRegistry.getClassType());
            }
        }
        return classes;
    }

    public static Set<Class<?>> getSOCREntities() {
        Set<Class<?>> classes = new HashSet<>();
        for (CollectionRegistry collectionRegistry : CollectionRegistry.values()) {
            if (collectionRegistry.getType().equals("SOCR")) {
                classes.add(collectionRegistry.getClassType());
            }
        }
        return classes;
    }
}

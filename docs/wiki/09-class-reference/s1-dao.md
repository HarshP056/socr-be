# Package: `com.smartdocs.s1.dao`

_S1 module data access objects_

**Classes:** 3

## Class Index

| # | Class | Type | Methods | Dependencies | Fields |
|---|-------|------|---------|-------------|--------|
| 1 | [`GoodRecieptDao`](#goodrecieptdao) | class | 1 | 0 | 0 |
| 2 | [`S1CommonDao`](#s1commondao) | class | 2 | 0 | 0 |
| 3 | [`S1PurchaseOrderDao`](#s1purchaseorderdao) | class | 1 | 0 | 0 |

---

## Class Details

### GoodRecieptDao

**Type:** `class`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `List<GRItemTable>` | `getInvoiceLineItemView` | `String poNumber` |

---

### S1CommonDao

**Type:** `class`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `void` | `updatePoSyncToSocrStatus` | `PurchaseOrder s1Po` |
| `void` | `updateVendorSyncToSocrStatus` | `Supplier s1Supplier` |

---

### S1PurchaseOrderDao

**Type:** `class`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `Page<PurchaseOrder>` | `findAllPurchase` | `Map<String, Object> queryParams, Pageable pageable` |

---

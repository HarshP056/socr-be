# Package: `com.smartdocs.socr.dao`

_SOCR data access objects_

**Classes:** 7

## Class Index

| # | Class | Type | Methods | Dependencies | Fields |
|---|-------|------|---------|-------------|--------|
| 1 | [`ConditionalMappingDao`](#conditionalmappingdao) | class | 1 | 0 | 0 |
| 2 | [`OCRReqExecutionLogDao`](#ocrreqexecutionlogdao) | class | 1 | 0 | 0 |
| 3 | [`OcrProjectDao`](#ocrprojectdao) | class | 3 | 0 | 0 |
| 4 | [`PurchaseOrderDao`](#purchaseorderdao) | class | 2 | 0 | 0 |
| 5 | [`RulesDao`](#rulesdao) | class | 1 | 0 | 0 |
| 6 | [`SocrRequestDataDao`](#socrrequestdatadao) | class | 1 | 0 | 0 |
| 7 | [`VendorDao`](#vendordao) | class | 5 | 0 | 0 |

---

## Class Details

### ConditionalMappingDao

**Type:** `class`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `Page<ConditionalMapping>` | `findAllConditionalMapping` | `Map<String, Object> queryParam,Pageable pageable` |

---

### OCRReqExecutionLogDao

**Type:** `class`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `Page<OCRReqExecutionLog>` | `findAll` | `Map<String, Object> queryParam, Pageable pageable` |

---

### OcrProjectDao

**Type:** `class`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `Page<OcrProject>` | `findAll` | `Map<String, Object> queryParam, Pageable pageable` |
| `long` | `getOCRPRojectCount` | `String projectNameOrGuid, List<String> ids` |
| `Page<OcrProject>` | `findAllOCRProjects` | `String projectNameOrGuid, List<String> ids, Pageable pageable` |

---

### PurchaseOrderDao

**Type:** `class`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `Page<PurchaseOrder>` | `findAllPurchase` | `Map<String, Object> queryParams, Pageable pageable` |
| `PurchaseOrder` | `save` | `PurchaseOrder po` |

---

### RulesDao

**Type:** `class`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `Page<Rules>` | `findAll` | `String projectId, Pageable pageable` |

---

### SocrRequestDataDao

**Type:** `class`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `Page<SOCRRequestData>` | `findAllSOCRRequestData` | `Map<String, Object> queryParam,Pageable pageable, ZonedDateTime fromDate, ZonedDateTime toDate` |

---

### VendorDao

**Type:** `class`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `Page<Vendor>` | `findAllVendor` | `Map<String, Object> queryParam, Pageable pageable` |
| `Vendor` | `getSupplier` | `String systemId, String supplierId` |
| `Vendor` | `createOrUpdateSupplier` | `Vendor supplier` |
| `void` | `clearVendorRemitanceAddresses` | `String supplierId` |
| `boolean` | `save` | `List<RemitToAddress> remitToAddress` |

---

# Package: `com.smartdocs.erp.controllers`

_ERP integration REST controllers_

**Classes:** 1

## Class Index

| # | Class | Type | Methods | Dependencies | Fields |
|---|-------|------|---------|-------------|--------|
| 1 | [`ERPDataController`](#erpdatacontroller) | class | 7 | 6 | 6 |

---

## Class Details

### ERPDataController

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `ERPService` | `erpService` |
| `ExceptionLogService` | `exceptionLogService` |
| `ERPSyncLogService` | `erpSyncLogService` |
| `TokenProviderService` | `tokenProviderService` |
| `VendorService` | `vendorService` |
| `PurchaseOrderService` | `purchaseOrderService` |

**Dependencies (Injected):**

- `ERPService` -> `erpService`
- `ExceptionLogService` -> `exceptionLogService`
- `ERPSyncLogService` -> `erpSyncLogService`
- `TokenProviderService` -> `tokenProviderService`
- `VendorService` -> `vendorService`
- `PurchaseOrderService` -> `purchaseOrderService`

**REST Endpoints:**

| Method | Path |
|--------|------|
| `RequestMapping` | `value = "/erp"` |
| `GetMapping` | `value = "/sync-invoice",  produces = MediaType.APPLICATION_XML_VALUE` |
| `PostMapping` | `value = "/sync/ack", consumes = MediaType.APPLICATION_XML_VALUE` |
| `PostMapping` | `value = "/generate-docId", consumes = MediaType.APPLICATION_XML_VALUE, produces = MediaType.APPLICATION_XML_VALUE` |
| `PostMapping` | `value = "/generate/docIds", consumes = MediaType.APPLICATION_XML_VALUE, produces = MediaType.APPLICATION_XML_VALUE` |
| `PostMapping` | `value = "/syncVendor"` |
| `PostMapping` | `value = "/syncPo"` |

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `DocumentRecv` | `getInvoiceBufferDocument` | `HttpServletRequest request, HttpServletResponse response` |
| `String` | `ackDocuments` | `HttpServletRequest request, HttpServletResponse response, @RequestBody String body` |
| `DocIdGenerationRequest` | `generateDocId` | `HttpServletRequest request, HttpServletResponse response, @RequestBody String body` |
| `DocIdGenerationRequest` | `scannerDocIds` | `HttpServletRequest request, HttpServletResponse response, @RequestBody String body` |
| `String` | `addLog` | `String errorCode, Exception ex, HttpServletRequest request` |
| `String` | `postSuppliers` | `@RequestBody String body, HttpServletRequest request, HttpServletResponse response` |
| `String` | `postPurchaseOrder` | `@RequestBody String body, HttpServletRequest request, HttpServletResponse response` |

---

# Package: `com.smartdocs.erp.service`

_ERP synchronization services_

**Classes:** 3

## Class Index

| # | Class | Type | Methods | Dependencies | Fields |
|---|-------|------|---------|-------------|--------|
| 1 | [`ERPService`](#erpservice) | class | 5 | 9 | 9 |
| 2 | [`ERPSyncLogService`](#erpsynclogservice) | class | 1 | 2 | 2 |
| 3 | [`TokenProviderService`](#tokenproviderservice) | class | 9 | 3 | 8 |

---

## Class Details

### ERPService

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `InvoiceBufferRepository` | `invoiceBufferRepository` |
| `ChannelRepository` | `channelRepository` |
| `DocIdLogRepository` | `docIdLogRepository` |
| `RegionRepository` | `regionRepository` |
| `InvoiceBufferDao` | `invoiceBufferDao` |
| `SequenceDao` | `sequenceDao` |
| `ProcessDocumentService` | `processDocumentService` |
| `DocIdRangeRepository` | `docIdRangeRepository` |
| `OcrProjectRepository` | `ocrProjectRepository` |

**Dependencies (Injected):**

- `InvoiceBufferRepository` -> `invoiceBufferRepository`
- `ChannelRepository` -> `channelRepository`
- `DocIdLogRepository` -> `docIdLogRepository`
- `RegionRepository` -> `regionRepository`
- `InvoiceBufferDao` -> `invoiceBufferDao`
- `SequenceDao` -> `sequenceDao`
- `ProcessDocumentService` -> `processDocumentService`
- `DocIdRangeRepository` -> `docIdRangeRepository`
- `OcrProjectRepository` -> `ocrProjectRepository`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `DocumentRecv` | `getAllDocumentsByLogicalSystem` | `String logicalSystem` |
| `void` | `updateAckStatus` | `String refNo, String docId` |
| `DocumentRecv` | `getAllDocuments` | `String status` |
| `void` | `generateDocId` | `DocIdGenerationRequest docIdGenerationRequest, String logicalSystem` |
| `void` | `scannerDocIds` | `DocIdGenerationRequest docIdGenerationRequest, String logicalSystem` |

---

### ERPSyncLogService

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `ERPSyncStatusRepository` | `erpSyncStatusRepository` |
| `ERPSyncDataRepository` | `erpSyncDataRepository` |

**Dependencies (Injected):**

- `ERPSyncStatusRepository` -> `erpSyncStatusRepository`
- `ERPSyncDataRepository` -> `erpSyncDataRepository`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `String` | `saveERPxml` | `String logicalSystem,String xmlbody, String type, String subType, String status, String response,String errorLog` |

---

### TokenProviderService

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `jwtSecret` |
| `JwtProvider` | `jwtProvider` |
| `ApplicationRepository` | `applicationDao` |
| `ChannelRepository` | `channelRepository` |
| `boolean` | `secureapi` |
| `String` | `logicalSystem` |
| `String` | `systemType` |
| `Channels` | `channel` |

**Dependencies (Injected):**

- `JwtProvider` -> `jwtProvider`
- `ApplicationRepository` -> `applicationDao`
- `ChannelRepository` -> `channelRepository`

**Configuration Values:**

- `{'key': '${com.smartdocs.jwtSecret}', 'field': 'jwtSecret'}`
- `{'key': '${secureapi}', 'field': 'secureapi'}`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `boolean` | `tokenValidation` | `HttpServletRequest request` |
| `String` | `getLogicalSystem` | `-` |
| `String` | `getSystemType` | `-` |
| `boolean` | `scannerTokenValidation` | `HttpServletRequest request` |
| `Channels` | `getChannel` | `-` |
| `boolean` | `tokenValidations` | `HttpServletRequest request` |
| `String` | `resolveToken` | `HttpServletRequest request` |
| `String` | `getApplication` | `String token` |
| `String` | `createToken` | `String appId` |

---

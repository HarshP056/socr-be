# Package: `com.smartdocs.dao`

_Data access objects using MongoTemplate_

**Classes:** 11

## Class Index

| # | Class | Type | Methods | Dependencies | Fields |
|---|-------|------|---------|-------------|--------|
| 1 | [`ChannelDao`](#channeldao) | class | 3 | 1 | 1 |
| 2 | [`CommonDao`](#commondao) | class | 7 | 1 | 1 |
| 3 | [`DocIdLogDao`](#docidlogdao) | class | 1 | 1 | 1 |
| 4 | [`EmailTemplatesDao`](#emailtemplatesdao) | class | 3 | 1 | 1 |
| 5 | [`ErpSyncStatusDao`](#erpsyncstatusdao) | class | 2 | 1 | 1 |
| 6 | [`ExceptionLogDao`](#exceptionlogdao) | class | 1 | 1 | 1 |
| 7 | [`InvoiceBufferDao`](#invoicebufferdao) | class | 6 | 1 | 1 |
| 8 | [`MetaDataConfigDao`](#metadataconfigdao) | class | 3 | 1 | 1 |
| 9 | [`NotificationLogDao`](#notificationlogdao) | class | 1 | 0 | 0 |
| 10 | [`SequenceDao`](#sequencedao) | class | 4 | 2 | 2 |
| 11 | [`UserDao`](#userdao) | class | 1 | 1 | 1 |

---

## Class Details

### ChannelDao

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `MongoTemplate` | `mongoOperation` |

**Dependencies (Injected):**

- `MongoTemplate` -> `mongoOperation`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `Page<Channels>` | `findAllChannel` | `Map<String, Object> queryParam, Pageable pageable` |
| `Page<ChannelExecutionLog>` | `findAllChannelExecutionLog` | `ZonedDateTime fromDate, ZonedDateTime toDate,    Pageable pageable, String status, String channelId` |
| `List<Channels>` | `findAllByChannelAndTagNameAndIsScanned` | `String channel,String tagName` |

---

### CommonDao

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `MongoTemplate` | `mongoOperation` |

**Dependencies (Injected):**

- `MongoTemplate` -> `mongoOperation`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `Page<CompanyGSTNumbers>` | `findGSTPages` | `Map<String, Object> queryParam, Pageable pageable` |
| `long` | `findInvoiceCount` | `String channel, String ocrProject` |
| `long` | `findInvoiceCountPages` | `String channel, String ocrProject` |
| `long` | `findInvoiceStagesCount` | `String channel, String ocrProject, String stage` |
| `Page<EmailClassifications>` | `findAllEmailClassifications` | `Map<String, Object> queryParam, Pageable pageable` |
| `Page<WorkflowConfig>` | `findAllWFs` | `String classifierId, Map<String, Object> queryParam, Pageable pageable` |
| `Page<WorkflowConditions>` | `findAllWFCondition` | `Map<String, Object> queryParam, Pageable pageable` |

---

### DocIdLogDao

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `MongoTemplate` | `mongoOperation` |

**Dependencies (Injected):**

- `MongoTemplate` -> `mongoOperation`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `Page<DocIdLog>` | `findAll` | `String docId, String region, String status, Pageable pageable` |

---

### EmailTemplatesDao

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `MongoTemplate` | `mongoOperation` |

**Dependencies (Injected):**

- `MongoTemplate` -> `mongoOperation`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `Page<EmailTemplates>` | `findAllEmailTempaltes` | `String type, Pageable pageable` |
| `long` | `getEmailTemplatesCount` | `List<String> ids` |
| `Page<EmailTemplates>` | `findAllEmailTemplates` | `List<String> ids, Pageable pageable` |

---

### ErpSyncStatusDao

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `MongoTemplate` | `mongoOperation` |

**Dependencies (Injected):**

- `MongoTemplate` -> `mongoOperation`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `Page<ERPSyncStatus>` | `findAllERPSyncStatus` | `String logicalSystem, String uuId, String type, Pageable pageable, ZonedDateTime fromDate, ZonedDateTime toDate, String subType` |
| `Page<ERPSyncData>` | `getSAPLogs` | `String logicalSystem, Pageable pageable, String query, ZonedDateTime fromDate,    ZonedDateTime toDate` |

---

### ExceptionLogDao

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `MongoTemplate` | `mongoOperation` |

**Dependencies (Injected):**

- `MongoTemplate` -> `mongoOperation`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `Page<ExceptionLog>` | `getPage` | `Map<String, Object> queryParam, ZonedDateTime fromDate, ZonedDateTime toDate,    Pageable pageable` |

---

### InvoiceBufferDao

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `MongoTemplate` | `mongoOperation` |

**Dependencies (Injected):**

- `MongoTemplate` -> `mongoOperation`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `Page<InvoiceBuffer>` | `findAllInvoiceBuffer` | `Map<String, Object> queryParam, ZonedDateTime fromDate,    ZonedDateTime toDate, Pageable pageable, String status, Boolean isScanned, String to,Boolean training` |
| `void` | `updateInvoiceBufferAck` | `long refNo, String docId` |
| `long` | `findAllCount` | `List<String> status, String channel, Boolean isScanned, String tagName,Boolean training` |
| `long` | `findInvoiceCount` | `String channelEmail, String ocrProfileId` |
| `ChannelEmailCountDto` | `getChannelEmailCount` | `String channelEmail, String ocrProfileId` |
| `boolean` | `updateInvoiceBuffer` | `List<String> id` |

---

### MetaDataConfigDao

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `MongoTemplate` | `mongoOperation` |

**Dependencies (Injected):**

- `MongoTemplate` -> `mongoOperation`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `Page<MetaDataConfig>` | `findAll` | `Map<String, Object> queryParam, Pageable pageable` |
| `long` | `getMetaDataMappingCount` | `String name, List<String> ids` |
| `Page<MetaDataConfig>` | `findAllMetadataConfig` | `String name, List<String> ids, Pageable pageable` |

---

### NotificationLogDao

**Type:** `class`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `Page<NotificationLog>` | `findAll` | `Map<String, Object> queryParam, Pageable pageable` |

---

### SequenceDao

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `MongoTemplate` | `mongoOperation` |
| `ExceptionLogService` | `exceptionLogService` |

**Dependencies (Injected):**

- `MongoTemplate` -> `mongoOperation`
- `ExceptionLogService` -> `exceptionLogService`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `long` | `getNextSequenceId` | `String key` |
| `String` | `getNextSequenceIdString` | `String key` |
| `long` | `getRegionNextSequenceId` | `String key, String value` |
| `long` | `getPlantBasedNextSequenceId` | `String key, String plant, String fiscalYear` |

---

### UserDao

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `MongoTemplate` | `mongoOperation` |

**Dependencies (Injected):**

- `MongoTemplate` -> `mongoOperation`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `Page<User>` | `findAllUsers` | `String query, String role, Pageable pageable` |

---

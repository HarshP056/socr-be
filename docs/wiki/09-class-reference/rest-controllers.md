# Package: `com.smartdocs.rest.controllers`

_Admin/config REST controllers_

**Classes:** 34

## Class Index

| # | Class | Type | Methods | Dependencies | Fields |
|---|-------|------|---------|-------------|--------|
| 1 | [`AICriteriaController`](#aicriteriacontroller) | class | 2 | 1 | 1 |
| 2 | [`AdminEmailConfigController`](#adminemailconfigcontroller) | class | 4 | 1 | 1 |
| 3 | [`AlertLogController`](#alertlogcontroller) | class | 3 | 2 | 2 |
| 4 | [`ApplicationController`](#applicationcontroller) | class | 5 | 1 | 1 |
| 5 | [`ApplicationLogController`](#applicationlogcontroller) | class | 1 | 1 | 1 |
| 6 | [`ChannelConfigController`](#channelconfigcontroller) | class | 7 | 1 | 1 |
| 7 | [`ChannelExecutionLogController`](#channelexecutionlogcontroller) | class | 1 | 1 | 1 |
| 8 | [`ChannelLogController`](#channellogcontroller) | class | 1 | 1 | 1 |
| 9 | [`CommonController`](#commoncontroller) | class | 14 | 5 | 5 |
| 10 | [`DataSyncController`](#datasynccontroller) | class | 6 | 6 | 6 |
| 11 | [`DocIdLogController`](#docidlogcontroller) | class | 2 | 1 | 1 |
| 12 | [`DocIdRangeController`](#docidrangecontroller) | class | 5 | 1 | 1 |
| 13 | [`ERPController`](#erpcontroller) | class | 4 | 2 | 2 |
| 14 | [`EmailClassificationConfigController`](#emailclassificationconfigcontroller) | class | 6 | 1 | 1 |
| 15 | [`EmailTemplatesController`](#emailtemplatescontroller) | class | 8 | 1 | 1 |
| 16 | [`ExceptionLogController`](#exceptionlogcontroller) | class | 3 | 1 | 1 |
| 17 | [`InvoiceBufferController`](#invoicebuffercontroller) | class | 8 | 2 | 2 |
| 18 | [`LLMLogsController`](#llmlogscontroller) | class | 1 | 1 | 1 |
| 19 | [`LicenseController`](#licensecontroller) | class | 4 | 1 | 1 |
| 20 | [`LogicalSystemController`](#logicalsystemcontroller) | class | 5 | 1 | 1 |
| 21 | [`MetaDataConfigController`](#metadataconfigcontroller) | class | 8 | 1 | 1 |
| 22 | [`NotificationLogController`](#notificationlogcontroller) | class | 1 | 1 | 1 |
| 23 | [`OAuthClientConfigController`](#oauthclientconfigcontroller) | class | 6 | 1 | 1 |
| 24 | [`OCRRequestDataExceptionLogController`](#ocrrequestdataexceptionlogcontroller) | class | 1 | 1 | 1 |
| 25 | [`ReadEmailController`](#reademailcontroller) | class | 12 | 3 | 3 |
| 26 | [`RegionController`](#regioncontroller) | class | 5 | 1 | 1 |
| 27 | [`SKSystemConfigController`](#sksystemconfigcontroller) | class | 4 | 1 | 1 |
| 28 | [`SSOClientConfigController`](#ssoclientconfigcontroller) | class | 5 | 1 | 1 |
| 29 | [`SmartStoreConfigurationController`](#smartstoreconfigurationcontroller) | class | 4 | 1 | 1 |
| 30 | [`SpringJobController`](#springjobcontroller) | class | 3 | 1 | 1 |
| 31 | [`Test2Controller`](#test2controller) | class | 9 | 1 | 1 |
| 32 | [`UserController`](#usercontroller) | class | 7 | 1 | 1 |
| 33 | [`WfConditionsController`](#wfconditionscontroller) | class | 6 | 1 | 1 |
| 34 | [`WorkflowConfigController`](#workflowconfigcontroller) | class | 6 | 1 | 1 |

---

## Class Details

### AICriteriaController

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `AICriteriaService` | `aiCriteriaService` |

**Dependencies (Injected):**

- `AICriteriaService` -> `aiCriteriaService`

**REST Endpoints:**

| Method | Path |
|--------|------|
| `RequestMapping` | `"/aiCriteria"` |
| `GetMapping` | `"/{id}"` |
| `PutMapping` | `"/{id}"` |

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `JsonResponse` | `getAICriteria` | `@PathVariable("id"` |
| `JsonResponse` | `saveOrUpdateAICriteria` | `@RequestBody AICriteriaDto aiCriteriaDto,@PathVariable("id"` |

---

### AdminEmailConfigController

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `AdminEmailConfigService` | `adminEmailConfigService` |

**Dependencies (Injected):**

- `AdminEmailConfigService` -> `adminEmailConfigService`

**REST Endpoints:**

| Method | Path |
|--------|------|
| `RequestMapping` | `value = "/admin/emailConfig", produces = "application/json"` |
| `PostMapping` | `value = "/create"` |
| `PutMapping` | `value = "/{id}"` |
| `GetMapping` | `value = "/{id}",  produces = MediaType.APPLICATION_JSON_VALUE` |
| `DeleteMapping` | `value = "/delete/{id}"` |

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `JsonResponse` | `createAdminEmailConfig` | `@RequestBody AdminEmailConfigDto dto` |
| `JsonResponse` | `updateAdminEmailConfig` | `@PathVariable("id"` |
| `JsonResponse` | `getAdminEmailConfigById` | `@PathVariable("id"` |
| `JsonResponse` | `deleteAdminEmailConfig` | `@PathVariable("id"` |

---

### AlertLogController

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `AlertLogService` | `alertLogService` |
| `AlertLogRepository` | `alertLogRepository` |

**Dependencies (Injected):**

- `AlertLogService` -> `alertLogService`
- `AlertLogRepository` -> `alertLogRepository`

**REST Endpoints:**

| Method | Path |
|--------|------|
| `RequestMapping` | `"/alertLog"` |
| `GetMapping` | `value = "/getAll"` |
| `PostMapping` | `"/{id}"` |
| `GetMapping` | `"/count"` |

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `Page<AlertLog>` | `getAllAlertLog` | `@RequestParam(value = "page"` |
| `JsonResponse` | `markAlertLogAsRead` | `@PathVariable(name = "id"` |
| `long` | `countUnreadAlertLogs` | `-` |

---

### ApplicationController

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `ApplicationService` | `applicationService` |

**Dependencies (Injected):**

- `ApplicationService` -> `applicationService`

**REST Endpoints:**

| Method | Path |
|--------|------|
| `RequestMapping` | `value = "/application", produces = "application/json"` |
| `PutMapping` | `"/{id}"` |
| `GetMapping` | `"/page"` |
| `GetMapping` | `"/{id}"` |
| `DeleteMapping` | `"/{id}"` |

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `JsonResponse` | `create` | `@RequestBody ApplicationDto dto` |
| `JsonResponse` | `update` | `@PathVariable String id,@RequestBody ApplicationDto dto` |
| `Page<Application>` | `getAll` | `@RequestParam(name = "order"` |
| `JsonResponse` | `get` | `@PathVariable String id` |
| `JsonResponse` | `delete` | `@PathVariable String id` |

---

### ApplicationLogController

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `ApplicationLogService` | `applicationLogService` |

**Dependencies (Injected):**

- `ApplicationLogService` -> `applicationLogService`

**REST Endpoints:**

| Method | Path |
|--------|------|
| `RequestMapping` | `value = "/application-log", produces = "application/json"` |
| `GetMapping` | `"/page"` |

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `Page<ApplicationLog>` | `findAll` | `@RequestParam String orderBy,     @RequestParam int page, @RequestParam int size` |

---

### ChannelConfigController

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `ChannelConfigService` | `channelConfigService` |

**Dependencies (Injected):**

- `ChannelConfigService` -> `channelConfigService`

**REST Endpoints:**

| Method | Path |
|--------|------|
| `RequestMapping` | `"/channelConfig"` |
| `PostMapping` | `value = "/save"` |
| `PutMapping` | `value = "/{id}"` |
| `GetMapping` | `value = "/findAll"` |
| `GetMapping` | `value = "/findById/{id}"` |
| `DeleteMapping` | `value = "/deleteById/{id}"` |
| `GetMapping` | `value = "/page"` |
| `GetMapping` | `value = "/channelHeaderData"` |

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `JsonResponse` | `save` | `@RequestBody ChannelDto channelDto` |
| `JsonResponse` | `update` | `@Parameter(hidden = true` |
| `List<Channels>` | `findAll` | `-` |
| `Optional<Channels>` | `findById` | `@PathVariable String id` |
| `JsonResponse` | `deleteById` | `@PathVariable String id` |
| `Page<Channels>` | `findChannelPages` | `@RequestParam(name = "username", required = false` |
| `Page<ChannelHeaderDto>` | `findChannelHeaderData` | `@RequestParam(name = "order"` |

---

### ChannelExecutionLogController

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `ChannelExecutionLogService` | `channelExecutionLogService` |

**Dependencies (Injected):**

- `ChannelExecutionLogService` -> `channelExecutionLogService`

**REST Endpoints:**

| Method | Path |
|--------|------|
| `RequestMapping` | `"/channelExecutionLog"` |
| `GetMapping` | `value = "/getAll/{channelId}"` |

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `Page<ChannelExecutionLog>` | `getAllChannelExecutionLog` | `@PathVariable(value = "channelId"` |

---

### ChannelLogController

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `ChannelLogService` | `channelLogService` |

**Dependencies (Injected):**

- `ChannelLogService` -> `channelLogService`

**REST Endpoints:**

| Method | Path |
|--------|------|
| `RequestMapping` | `"/channelLog"` |
| `GetMapping` | `value = "/getAllChannelLog/{channelExLogId}"` |

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `List<ChannelLog>` | `getAllChannelLog` | `@PathVariable(value = "channelExLogId"` |

---

### CommonController

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `DocumentUploadService` | `documentService` |
| `ChannelConfigService` | `channelConfigService` |
| `SmartStoreConfigurationRepository` | `ssConfigurationRepository` |
| `InvoiceBufferService` | `invoiceBufferService` |
| `Site24By7repo` | `site24By7repo` |

**Dependencies (Injected):**

- `DocumentUploadService` -> `documentService`
- `ChannelConfigService` -> `channelConfigService`
- `SmartStoreConfigurationRepository` -> `ssConfigurationRepository`
- `InvoiceBufferService` -> `invoiceBufferService`
- `Site24By7repo` -> `site24By7repo`

**REST Endpoints:**

| Method | Path |
|--------|------|
| `RequestMapping` | `"/common"` |
| `GetMapping` | `value = "/buildDownloadDocURL/{systemId}/{docId}",  produces = MediaType.APPLICATION_JSON_VALUE` |
| `GetMapping` | `"/channel/types"` |
| `GetMapping` | `"/channel/authtype"` |
| `GetMapping` | `"/channel/processortypes"` |
| `GetMapping` | `"/channel/supported-filetypes"` |
| `GetMapping` | `"/channel/modetypes"` |
| `GetMapping` | `"/auth2type"` |
| `GetMapping` | `"/ocrConfig/engineTypes"` |
| `PutMapping` | `value = "/status/change/{id}"` |
| `PutMapping` | `value = "/status/change"` |
| `GetMapping` | `"/getAllChannels"` |
| `GetMapping` | `"/dashboardcount"` |
| `GetMapping` | `"/count"` |
| `GetMapping` | `"/alertforSite24"` |

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `JsonResponse` | `buildDownloadDocURL` | `@PathVariable("systemId"` |
| `List<String>` | `getChannel` | `-` |
| `List<String>` | `getAuthType` | `-` |
| `List<String>` | `getProcessorType` | `-` |
| `List<String>` | `supportedFiletypes` | `-` |
| `List<String>` | `channelModeTypes` | `-` |
| `List<String>` | `getAuth2Type` | `-` |
| `List<String>` | `getEngineTypes` | `-` |
| `JsonResponse` | `invoiceBufferStatusUpdate` | `HttpServletRequest request,    @PathVariable("id"` |
| `JsonResponse` | `invoiceBufferStatusUpdateBulk` | `HttpServletRequest request,    @RequestBody List<String> ids, @RequestParam(required = true` |
| `List<Channels>` | `getAllChannels` | `-` |
| `DashboardDto` | `getCount` | `@RequestParam(name = "channelEmail", required = false` |
| `ChannelEmailCountDto` | `getEmailCount` | `@Parameter(hidden = true` |
| `ResponseEntity<String>` | `alertForSite24By7` | `-` |

---

### DataSyncController

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `DataSyncService` | `dataSyncService` |
| `TokenProviderService` | `tokenProviderService` |
| `ApplicationRepository` | `applicationRepository` |
| `InvoiceBufferService` | `invoiceBufferService` |
| `SOCRService` | `socrService` |
| `FormRecognizerService` | `formRecognizerService` |

**Dependencies (Injected):**

- `DataSyncService` -> `dataSyncService`
- `TokenProviderService` -> `tokenProviderService`
- `ApplicationRepository` -> `applicationRepository`
- `InvoiceBufferService` -> `invoiceBufferService`
- `SOCRService` -> `socrService`
- `FormRecognizerService` -> `formRecognizerService`

**REST Endpoints:**

| Method | Path |
|--------|------|
| `RequestMapping` | `"/data/sync"` |
| `GetMapping` | `"/getAllChannels"` |
| `GetMapping` | `value = "/invoiceBuffer/page"` |
| `GetMapping` | `value = "/stl/count"` |
| `GetMapping` | `"/getToken"` |
| `GetMapping` | `"/socrProcess"` |
| `GetMapping` | `value = "/ocrXml/{requestId}"` |

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `List<Channels>` | `getAllChannels` | `HttpServletRequest request` |
| `Page<InvoiceBuffer>` | `getAll` | `HttpServletRequest request, @RequestParam(name = "fromEmail", required = false` |
| `StlNavigationDTO` | `nav` | `HttpServletRequest request, @RequestParam(name = "channel"` |
| `ResponseEntity<Object>` | `getSuppliers` | `HttpServletRequest request, HttpServletResponse response` |
| `JsonResponse` | `socrProcess` | `HttpServletRequest request` |
| `String` | `getOCRXml` | `@PathVariable("requestId"` |

---

### DocIdLogController

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `DocIdLogService` | `docIdLogService` |

**Dependencies (Injected):**

- `DocIdLogService` -> `docIdLogService`

**REST Endpoints:**

| Method | Path |
|--------|------|
| `RequestMapping` | `value = "/docIdLog"` |
| `GetMapping` | `"/page"` |
| `DeleteMapping` | `"/deleteAll"` |

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `Page<DocIdLog>` | `findAll` | `@RequestParam(name = "docId", required = false` |
| `JsonResponse` | `deleteAll` | `-` |

---

### DocIdRangeController

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `DocIdRangeService` | `docIdRangeService` |

**Dependencies (Injected):**

- `DocIdRangeService` -> `docIdRangeService`

**REST Endpoints:**

| Method | Path |
|--------|------|
| `RequestMapping` | `"/docIdRange"` |
| `PostMapping` | `value = "/save"` |
| `GetMapping` | `value = "/findAll"` |
| `GetMapping` | `value = "/{id}"` |
| `DeleteMapping` | `value = "/{id}"` |
| `PutMapping` | `value = "/{id}"` |

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `JsonResponse` | `createDocId` | `@RequestBody DocIdRangeDto docIdRangeDto` |
| `List<DocIdRange>` | `getAllDocIdRanges` | `-` |
| `DocIdRange` | `getDocIdRangeById` | `@PathVariable(value = "id"` |
| `JsonResponse` | `removeDocIdRange` | `@PathVariable(value = "id"` |
| `JsonResponse` | `updateDocId` | `@PathVariable(value = "id"` |

---

### ERPController

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `ERPConfigService` | `erpConfigService` |
| `ExceptionLogService` | `exceptionLogService` |

**Dependencies (Injected):**

- `ERPConfigService` -> `erpConfigService`
- `ExceptionLogService` -> `exceptionLogService`

**REST Endpoints:**

| Method | Path |
|--------|------|
| `RequestMapping` | `value = "/erp", produces = "application/json"` |
| `GetMapping` | `"/ERPSyncStatus/page"` |
| `GetMapping` | `"/ERPSyncData/{uuid}"` |
| `GetMapping` | `value = "/getERPxml/{uuid}"` |
| `GetMapping` | `"/erpSyncXMLLike"` |

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `Page<ERPSyncStatus>` | `getPage` | `@RequestParam(name = "logicalSystem", required = false` |
| `JsonResponse` | `getPage` | `@PathVariable String uuid` |
| `void` | `getERPxml` | `@PathVariable("uuid"` |
| `Page<ERPSyncData>` | `getSAPLogs` | `@RequestParam(name = "logicalSystem", required = true` |

---

### EmailClassificationConfigController

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `EmailClassificationConfigService` | `emailClassificationConfigService` |

**Dependencies (Injected):**

- `EmailClassificationConfigService` -> `emailClassificationConfigService`

**REST Endpoints:**

| Method | Path |
|--------|------|
| `RequestMapping` | `value = "/email/classification", produces = "application/json"` |
| `PostMapping` | `value = "/create"` |
| `PutMapping` | `value = "/{id}"` |
| `GetMapping` | `value = "/{id}",  produces = MediaType.APPLICATION_JSON_VALUE` |
| `GetMapping` | `value = "/findAll"` |
| `GetMapping` | `value = "/page"` |
| `DeleteMapping` | `value = "/delete/{id}"` |

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `JsonResponse` | `createEmailClassificationConfig` | `@RequestBody EmailClassificationsDto dto` |
| `JsonResponse` | `updateEmailClassificationConfig` | `@PathVariable("id"` |
| `JsonResponse` | `getEmailClassificationConfigById` | `@PathVariable("id"` |
| `List<EmailClassifications>` | `getAllEmailClassfications` | `-` |
| `Page<EmailClassifications>` | `getEmailClassificationPages` | `@RequestParam(value = "query", required = false` |
| `JsonResponse` | `deleteEmailClassificationConfig` | `@PathVariable("id"` |

---

### EmailTemplatesController

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `EmailTemplatesService` | `emailTemplatesService` |

**Dependencies (Injected):**

- `EmailTemplatesService` -> `emailTemplatesService`

**REST Endpoints:**

| Method | Path |
|--------|------|
| `RequestMapping` | `value = "/email-templates", produces = "application/json"` |
| `PutMapping` | `"/{id}"` |
| `GetMapping` | `"/page"` |
| `GetMapping` | `"/getAll"` |
| `GetMapping` | `"/{id}"` |
| `GetMapping` | `value = "/getAllEmailTemplateTypes"` |
| `DeleteMapping` | `"/{id}"` |
| `PostMapping` | `"/export"` |

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `JsonResponse` | `create` | `@RequestBody EmailTemplatesDto dto` |
| `JsonResponse` | `update` | `@PathVariable String id, @RequestBody EmailTemplatesDto dto` |
| `Page<EmailTemplates>` | `getAll` | `@RequestParam(name = "type", required = false` |
| `List<EmailTemplates>` | `getAllEmailTemplates` | `-` |
| `JsonResponse` | `getById` | `@PathVariable String id` |
| `List<String>` | `getAllEmailTemplateTypes` | `-` |
| `JsonResponse` | `delete` | `@PathVariable String id` |
| `ResponseEntity<byte[]>` | `downloadEmailTemplatesData` | `@RequestBody List<String> ids` |

---

### ExceptionLogController

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `ExceptionLogService` | `exceptionLogService` |

**Dependencies (Injected):**

- `ExceptionLogService` -> `exceptionLogService`

**REST Endpoints:**

| Method | Path |
|--------|------|
| `RequestMapping` | `value = "/exception-log",produces = "application/json"` |
| `GetMapping` | `value = "/exceptionLog", params = { "page", "limit", "order" }` |
| `GetMapping` | `value = "/exceptionLog/{txId}"` |
| `DeleteMapping` | `"/deleteAll"` |
| `PutMapping` | `"/resolver/{txId}"` |

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `Page<ExceptionLog>` | `getExceptionLog` | `@RequestParam(value = "title", required = false` |
| `JsonResponse` | `deleteAll` | `-` |
| `JsonResponse` | `resolvedError` | `@PathVariable String txId,    @RequestParam(required = false` |

---

### InvoiceBufferController

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `InvoiceBufferService` | `invoiceBufferService` |
| `ProcessDocumentService` | `processDocumentService` |

**Dependencies (Injected):**

- `InvoiceBufferService` -> `invoiceBufferService`
- `ProcessDocumentService` -> `processDocumentService`

**REST Endpoints:**

| Method | Path |
|--------|------|
| `RequestMapping` | `"/invoiceBuffer"` |
| `PutMapping` | `value = "/save"` |
| `GetMapping` | `value = "/findById/{id}"` |
| `GetMapping` | `value = "/findAll"` |
| `GetMapping` | `value = "/page"` |
| `DeleteMapping` | `value = "/delete/{id}"` |
| `GetMapping` | `"/xml-field-mapping/{id}"` |
| `PutMapping` | `"/erpSync/{id}"` |
| `GetMapping` | `value = "/stl/count"` |
| `GetMapping` | `"/stageCount"` |

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `JsonResponse` | `saveInvoiceBuffer` | `@RequestBody InvoiceBufferDto invoiceBufferDto` |
| `Optional<InvoiceBuffer>` | `getById` | `@PathVariable String id` |
| `List<InvoiceBuffer>` | `getAllInvoiceBuffers` | `-` |
| `Page<InvoiceBuffer>` | `getAll` | `@RequestParam(name = "fromEmail", required = false` |
| `JsonResponse` | `deleteById` | `@PathVariable String id` |
| `void` | `setDataXMLTOFields` | `@PathVariable String id` |
| `JsonResponse` | `updateErpSyncFlag` | `@PathVariable String id, @RequestParam boolean sync` |
| `StlNavigationDTO` | `nav` | `@RequestParam(name = "channel"` |

---

### LLMLogsController

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `LLMLoggingService` | `llmLoggingService` |

**Dependencies (Injected):**

- `LLMLoggingService` -> `llmLoggingService`

**REST Endpoints:**

| Method | Path |
|--------|------|
| `RequestMapping` | `"/llmLogs"` |
| `GetMapping` | `"/{requestId}"` |

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `Optional<LLMData>` | `getLLMLogs` | `@PathVariable String requestId` |

---

### LicenseController

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `LicenseService` | `licenseService` |

**Dependencies (Injected):**

- `LicenseService` -> `licenseService`

**REST Endpoints:**

| Method | Path |
|--------|------|
| `RequestMapping` | `value = "/licenseConfig", produces = "application/json"` |
| `PostMapping` | `value = "/create"` |
| `PutMapping` | `value = "/{id}"` |
| `GetMapping` | `value = "/{id}",  produces = MediaType.APPLICATION_JSON_VALUE` |
| `DeleteMapping` | `value = "/delete/{id}"` |

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `JsonResponse` | `createLicenseConfig` | `@RequestBody LicenseConfigDto dto` |
| `JsonResponse` | `updateLicenseConfig` | `@PathVariable("id"` |
| `JsonResponse` | `getLicenseConfigById` | `@PathVariable("id"` |
| `JsonResponse` | `deleteLicenseConfig` | `@PathVariable("id"` |

---

### LogicalSystemController

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `LogicalSystemService` | `logicalSystemService` |

**Dependencies (Injected):**

- `LogicalSystemService` -> `logicalSystemService`

**REST Endpoints:**

| Method | Path |
|--------|------|
| `RequestMapping` | `"/logicalSystem"` |
| `PostMapping` | `value = "/save"` |
| `GetMapping` | `value = "/findAll"` |
| `GetMapping` | `value = "/{id}"` |
| `DeleteMapping` | `value = "/{id}"` |
| `PutMapping` | `value = "/{id}"` |

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `JsonResponse` | `createLogicalSystem` | `@RequestBody LogicalSystemDto logicalSystemDto` |
| `List<LogicalSystem>` | `findAllLogicalSystem` | `-` |
| `LogicalSystem` | `findLogicalSystemById` | `@PathVariable(value = "id"` |
| `JsonResponse` | `removeLogicalSystem` | `@PathVariable(value = "id"` |
| `JsonResponse` | `updateLogicalSystem` | `@PathVariable(value = "id"` |

---

### MetaDataConfigController

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `MetaDataConfigService` | `metaDataConfigService` |

**Dependencies (Injected):**

- `MetaDataConfigService` -> `metaDataConfigService`

**REST Endpoints:**

| Method | Path |
|--------|------|
| `RequestMapping` | `"/metaDataConfig"` |
| `PostMapping` | `value = "/create"` |
| `GetMapping` | `value = "/findAll"` |
| `GetMapping` | `value = "/findById/{id}"` |
| `DeleteMapping` | `value = "delete/{id}"` |
| `GetMapping` | `value = "/page"` |
| `PutMapping` | `value = "/{id}"` |
| `GetMapping` | `value = "/findByName/{name}"` |
| `PostMapping` | `"/export"` |

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `JsonResponse` | `createMetaDataConfig` | `@RequestBody MetaDataConfigDto metaMapperConfigDto` |
| `List<MetaDataConfig>` | `getAllMetaDataConfig` | `-` |
| `Optional<MetaDataConfig>` | `getMetaMapperConfigById` | `@PathVariable String id` |
| `JsonResponse` | `deleteById` | `@PathVariable String id` |
| `Page<MetaDataConfig>` | `findMetaMapperConfigPages` | `@RequestParam(name = "name", required = false` |
| `JsonResponse` | `updateMetaMapperConfig` | `@PathVariable String id,@RequestBody MetaDataConfigDto metaMapperConfigDto` |
| `Optional<MetaDataConfig>` | `getMetaMapperConfigByName` | `@PathVariable String name` |
| `ResponseEntity<byte[]>` | `downloadMetaDataMapping` | `@RequestParam(value = "name", required = false` |

---

### NotificationLogController

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `NotificationLogService` | `notificationLogService` |

**Dependencies (Injected):**

- `NotificationLogService` -> `notificationLogService`

**REST Endpoints:**

| Method | Path |
|--------|------|
| `RequestMapping` | `"/notificationLog"` |
| `GetMapping` | `"/findAll"` |

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `Page<NotificationLog>` | `getAllNotificationLog` | `@RequestParam(value = "query", required = false` |

---

### OAuthClientConfigController

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `OAuthClientConfigService` | `othAuthClientConfigService` |

**Dependencies (Injected):**

- `OAuthClientConfigService` -> `othAuthClientConfigService`

**REST Endpoints:**

| Method | Path |
|--------|------|
| `RequestMapping` | `value = "/oauth-client-config", produces = "application/json"` |
| `GetMapping` | `"/getAll"` |
| `PutMapping` | `"/{id}"` |
| `DeleteMapping` | `"/{id}"` |
| `GetMapping` | `"/{id}"` |
| `GetMapping` | `"/getdetail"` |

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `JsonResponse` | `create` | `@RequestBody OAuthClientConfigDto dto` |
| `JsonResponse` | `getAll` | `-` |
| `JsonResponse` | `update` | `@PathVariable String id, @RequestBody OAuthClientConfigDto dto` |
| `JsonResponse` | `delete` | `@PathVariable String id` |
| `JsonResponse` | `getById` | `@PathVariable String id` |
| `List<OAuthClientConfigDetailDto>` | `getById` | `-` |

---

### OCRRequestDataExceptionLogController

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `OCRRequestDataExceptionLogService` | `ocrRequestDataExceptionLogService` |

**Dependencies (Injected):**

- `OCRRequestDataExceptionLogService` -> `ocrRequestDataExceptionLogService`

**REST Endpoints:**

| Method | Path |
|--------|------|
| `RequestMapping` | `value = "/ocrRequestDataExceptionLog"` |
| `GetMapping` | `value = "/{requestId}"` |

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `OCRRequestDataExceptionLog` | `getByRequestId` | `@PathVariable("requestId"` |

---

### ReadEmailController

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `ChannelProcessor` | `channelProcessor` |
| `TokenProviderService` | `tokenProviderService` |
| `SchedularService` | `schedularService` |

**Dependencies (Injected):**

- `ChannelProcessor` -> `channelProcessor`
- `TokenProviderService` -> `tokenProviderService`
- `SchedularService` -> `schedularService`

**REST Endpoints:**

| Method | Path |
|--------|------|
| `RequestMapping` | `"/readEmail"` |
| `GetMapping` | `value = "/{channelId}"` |
| `GetMapping` | `value = "/processAll"` |
| `GetMapping` | `value = "/update/initInvoice"` |
| `GetMapping` | `value = "/update/initInvoice/{id}"` |
| `GetMapping` | `value = "/update/newInvoice"` |
| `GetMapping` | `value = "/update/ocrInvoice"` |
| `GetMapping` | `value = "/test/{channelId}"` |
| `PostMapping` | `value = "/upload",consumes = {MediaType.MULTIPART_FORM_DATA_VALUE}` |
| `GetMapping` | `value = "/s1Ack"` |
| `GetMapping` | `value = "/updateOCRCompletedInvoices"` |
| `GetMapping` | `value = "/trainInvoices"` |
| `PostMapping` | `value = "/submitDocument",consumes = {MediaType.MULTIPART_FORM_DATA_VALUE}` |

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `JsonResponse` | `sendBufferEmail` | `@PathVariable(value = "channelId"` |
| `JsonResponse` | `readEmail` | `-` |
| `JsonResponse` | `updateInitInvoices` | `-` |
| `JsonResponse` | `updateInvoices` | `@PathVariable(value = "id"` |
| `JsonResponse` | `updateNewInvoices` | `-` |
| `JsonResponse` | `updateOCRInvoices` | `-` |
| `JsonResponse` | `testMailRead` | `@PathVariable(value = "channelId"` |
| `JsonResponse` | `submitScannedDocument` | `HttpServletRequest request, HttpServletResponse response,    @ModelAttribute CustomDTO data` |
| `JsonResponse` | `getS1Ack` | `-` |
| `JsonResponse` | `updateOCRCompletedInvoices` | `-` |
| `JsonResponse` | `trainInvoices` | `-` |
| `JsonResponse` | `submitDocument` | `HttpServletRequest request, HttpServletResponse response,             @RequestParam("invoice"` |

---

### RegionController

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `RegionService` | `regionService` |

**Dependencies (Injected):**

- `RegionService` -> `regionService`

**REST Endpoints:**

| Method | Path |
|--------|------|
| `RequestMapping` | `"/region"` |
| `PostMapping` | `value = "/save"` |
| `GetMapping` | `value = "/findAll"` |
| `GetMapping` | `value = "/{id}"` |
| `DeleteMapping` | `value = "/{id}"` |
| `PutMapping` | `value = "/{id}"` |

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `JsonResponse` | `createRegion` | `@RequestBody RegionDto regionDto` |
| `List<Region>` | `getAllRegion` | `-` |
| `Region` | `getRegionById` | `@PathVariable(value = "id"` |
| `JsonResponse` | `removeRegionById` | `@PathVariable(value = "id"` |
| `JsonResponse` | `updateRegion` | `@PathVariable(value = "id"` |

---

### SKSystemConfigController

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `SKSystemConfigService` | `skSystemConfigService` |

**Dependencies (Injected):**

- `SKSystemConfigService` -> `skSystemConfigService`

**REST Endpoints:**

| Method | Path |
|--------|------|
| `RequestMapping` | `"/sk/systemConfig"` |
| `PutMapping` | `value = "/save/{id}"` |
| `GetMapping` | `value = "/findAll"` |
| `GetMapping` | `value = "/{id}"` |
| `DeleteMapping` | `value = "/{id}"` |

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `JsonResponse` | `createSKSystemConfig` | `@RequestBody SKSystemConfigDto skSystemConfigDto,@PathVariable("id"` |
| `List<SKSystemConfig>` | `findAllSKSystemConfig` | `-` |
| `SKSystemConfig` | `findSKSystemConfigById` | `@PathVariable(value = "id"` |
| `JsonResponse` | `removeSKSystemConfig` | `@PathVariable(value = "id"` |

---

### SSOClientConfigController

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `SSOClientConfigService` | `ssoClientConfigService` |

**Dependencies (Injected):**

- `SSOClientConfigService` -> `ssoClientConfigService`

**REST Endpoints:**

| Method | Path |
|--------|------|
| `RequestMapping` | `"/ssoClientConfig"` |
| `PostMapping` | `value = "/save"` |
| `GetMapping` | `value = "/findAll"` |
| `GetMapping` | `value = "/{id}"` |
| `DeleteMapping` | `value = "/{id}"` |
| `PutMapping` | `value = "/{id}"` |

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `JsonResponse` | `createSSOClientConfig` | `@RequestBody SSOClientConfigDto ssoClientConfigDto` |
| `List<SSOClientConfig>` | `getAllSSOClientConfig` | `-` |
| `SSOClientConfig` | `getSSOClientConfigById` | `@PathVariable(value = "id"` |
| `JsonResponse` | `removeSSOClientConfig` | `@PathVariable(value = "id"` |
| `JsonResponse` | `updateSSOClientConfig` | `@PathVariable(value = "id"` |

---

### SmartStoreConfigurationController

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `SmartStoreConfigurationService` | `smartStoreConfigurationService` |

**Dependencies (Injected):**

- `SmartStoreConfigurationService` -> `smartStoreConfigurationService`

**REST Endpoints:**

| Method | Path |
|--------|------|
| `RequestMapping` | `value = "/smart-store-configuration", produces = "application/json"` |
| `GetMapping` | `value = "/{systemId}",  produces = MediaType.APPLICATION_JSON_VALUE` |
| `PutMapping` | `value = "/{systemId}"` |
| `PostMapping` | `value = "/create/{systemId}"` |
| `DeleteMapping` | `value = "/delete/{systemId}"` |

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `JsonResponse` | `get` | `@PathVariable("systemId"` |
| `JsonResponse` | `update` | `@PathVariable("systemId"` |
| `JsonResponse` | `createSmartStoreConfig` | `@PathVariable("systemId"` |
| `JsonResponse` | `deleteSmartStoreConfig` | `@PathVariable("systemId"` |

---

### SpringJobController

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `SpringJobService` | `springJobService` |

**Dependencies (Injected):**

- `SpringJobService` -> `springJobService`

**REST Endpoints:**

| Method | Path |
|--------|------|
| `RequestMapping` | `"/springJob"` |
| `PostMapping` | `"/schedule"` |
| `GetMapping` | `"/jobs"` |
| `GetMapping` | `"/logs/{jobName}"` |

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `JsonResponse` | `scheduleJob` | `@RequestBody SpringJobDto springJobDto` |
| `Page<SpringJobDetail>` | `getJobs` | `@RequestParam String orderBy,     @RequestParam int page, @RequestParam int size` |
| `Page<SpringJobLog>` | `getLogs` | `@PathVariable String jobName,    @RequestParam String orderBy,     @RequestParam int page, @RequestParam int size` |

---

### Test2Controller

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `TestService` | `testService` |

**Dependencies (Injected):**

- `TestService` -> `testService`

**REST Endpoints:**

| Method | Path |
|--------|------|
| `RequestMapping` | `value = "/test2"` |
| `GetMapping` | `"/getInputFiles"` |
| `GetMapping` | `"/getInputFiles1"` |
| `GetMapping` | `"/getInputFiles2"` |
| `GetMapping` | `"/getInputFiles21"` |
| `GetMapping` | `"/getInputFiles22"` |
| `GetMapping` | `"/getInputFiles3"` |
| `GetMapping` | `"/getInputFiles31"` |
| `GetMapping` | `"/getInputFiles4"` |
| `GetMapping` | `"/getInputFiles5"` |

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `String` | `getInputFiles` | `-` |
| `String` | `getInputFiles1` | `-` |
| `String` | `getInputFiles2` | `-` |
| `String` | `getInputFiles21` | `-` |
| `String` | `getInputFiles22` | `-` |
| `String` | `getInputFiles3` | `-` |
| `String` | `getInputFiles31` | `-` |
| `String` | `getInputFiles4` | `-` |
| `String` | `getInputFiles5` | `-` |

---

### UserController

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `UserService` | `userService` |

**Dependencies (Injected):**

- `UserService` -> `userService`

**REST Endpoints:**

| Method | Path |
|--------|------|
| `RequestMapping` | `"/users"` |
| `GetMapping` | `"/{id}"` |
| `GetMapping` | `"/page"` |
| `PutMapping` | `"/{id}"` |
| `DeleteMapping` | `"/{id}"` |
| `GetMapping` | `"/getAllRoles"` |
| `PutMapping` | `"/update/password"` |

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `JsonResponse` | `create` | `@Parameter(hidden = true` |
| `User` | `get` | `@Parameter(hidden = true` |
| `Page<User>` | `getAll` | `@Parameter(hidden = true` |
| `JsonResponse` | `update` | `@Parameter(hidden = true` |
| `JsonResponse` | `delete` | `@Parameter(hidden = true` |
| `List<String>` | `getAllRoles` | `-` |
| `JsonResponse` | `updatePassword` | `@Parameter(hidden = true` |

---

### WfConditionsController

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `WfConditionsService` | `workflowConfigService` |

**Dependencies (Injected):**

- `WfConditionsService` -> `workflowConfigService`

**REST Endpoints:**

| Method | Path |
|--------|------|
| `RequestMapping` | `value = "/wfConditions", produces = "application/json"` |
| `PostMapping` | `value = "/create"` |
| `PutMapping` | `value = "/{id}"` |
| `GetMapping` | `value = "/{id}",  produces = MediaType.APPLICATION_JSON_VALUE` |
| `GetMapping` | `value = "/findAll"` |
| `GetMapping` | `value = "/page"` |
| `DeleteMapping` | `value = "/delete/{id}"` |

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `JsonResponse` | `createWFConditions` | `@RequestBody WorkflowConditionsDto dto` |
| `JsonResponse` | `updateWFConditions` | `@PathVariable("id"` |
| `JsonResponse` | `getWFConditionsById` | `@PathVariable("id"` |
| `List<WorkflowConditions>` | `getAllWFConditions` | `-` |
| `Page<WorkflowConditions>` | `getWFConditionsPages` | `@RequestParam(value = "name", required = false` |
| `JsonResponse` | `deleteWFConditions` | `@PathVariable("id"` |

---

### WorkflowConfigController

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `WorkflowConfigService` | `workflowConfigService` |

**Dependencies (Injected):**

- `WorkflowConfigService` -> `workflowConfigService`

**REST Endpoints:**

| Method | Path |
|--------|------|
| `RequestMapping` | `value = "/wf", produces = "application/json"` |
| `PostMapping` | `value = "/create"` |
| `PutMapping` | `value = "/{id}"` |
| `GetMapping` | `value = "/{id}",  produces = MediaType.APPLICATION_JSON_VALUE` |
| `GetMapping` | `value = "/findAll"` |
| `GetMapping` | `value = "/page/{classifierId}"` |
| `DeleteMapping` | `value = "/delete/{id}"` |

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `JsonResponse` | `createWFConfig` | `@RequestBody WorkflowConfigDto dto` |
| `JsonResponse` | `updateWFConfig` | `@PathVariable("id"` |
| `JsonResponse` | `getWFConfigById` | `@PathVariable("id"` |
| `List<WorkflowConfig>` | `getAllWF` | `-` |
| `Page<WorkflowConfig>` | `getWFPages` | `@PathVariable("classifierId"` |
| `JsonResponse` | `deleteWFConfig` | `@PathVariable("id"` |

---

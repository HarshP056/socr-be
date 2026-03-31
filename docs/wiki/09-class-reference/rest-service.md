# Package: `com.smartdocs.rest.service`

_Admin/config service layer_

**Classes:** 33

## Class Index

| # | Class | Type | Methods | Dependencies | Fields |
|---|-------|------|---------|-------------|--------|
| 1 | [`AICriteriaService`](#aicriteriaservice) | class | 2 | 1 | 1 |
| 2 | [`AdminEmailConfigService`](#adminemailconfigservice) | class | 4 | 1 | 1 |
| 3 | [`AlertLogService`](#alertlogservice) | class | 2 | 1 | 1 |
| 4 | [`ApplicationLogService`](#applicationlogservice) | class | 1 | 1 | 1 |
| 5 | [`ApplicationService`](#applicationservice) | class | 5 | 1 | 2 |
| 6 | [`ChannelConfigService`](#channelconfigservice) | class | 16 | 4 | 5 |
| 7 | [`ChannelExecutionLogService`](#channelexecutionlogservice) | class | 1 | 1 | 1 |
| 8 | [`ChannelLogService`](#channellogservice) | class | 1 | 1 | 1 |
| 9 | [`ChannelService`](#channelservice) | class | 1 | 1 | 1 |
| 10 | [`DataSyncService`](#datasyncservice) | class | 1 | 2 | 2 |
| 11 | [`DocIdLogService`](#docidlogservice) | class | 2 | 2 | 2 |
| 12 | [`DocIdRangeService`](#docidrangeservice) | class | 5 | 1 | 1 |
| 13 | [`ERPConfigService`](#erpconfigservice) | class | 4 | 2 | 2 |
| 14 | [`EmailClassificationConfigService`](#emailclassificationconfigservice) | class | 6 | 2 | 2 |
| 15 | [`EmailTemplatesService`](#emailtemplatesservice) | class | 6 | 3 | 3 |
| 16 | [`ExceptionLogService`](#exceptionlogservice) | class | 6 | 3 | 3 |
| 17 | [`InvoiceBufferService`](#invoicebufferservice) | class | 14 | 8 | 8 |
| 18 | [`LLMLoggingService`](#llmloggingservice) | class | 2 | 1 | 1 |
| 19 | [`LicenseService`](#licenseservice) | class | 4 | 1 | 1 |
| 20 | [`LogicalSystemService`](#logicalsystemservice) | class | 6 | 1 | 1 |
| 21 | [`MetaDataConfigService`](#metadataconfigservice) | class | 7 | 4 | 4 |
| 22 | [`NotificationLogService`](#notificationlogservice) | class | 1 | 1 | 1 |
| 23 | [`OAuthClientConfigService`](#oauthclientconfigservice) | class | 6 | 3 | 3 |
| 24 | [`OAuthClientService`](#oauthclientservice) | class | 4 | 3 | 12 |
| 25 | [`OauthUtils`](#oauthutils) | class | 10 | 1 | 0 |
| 26 | [`RegionService`](#regionservice) | class | 5 | 1 | 1 |
| 27 | [`SKSystemConfigService`](#sksystemconfigservice) | class | 4 | 1 | 1 |
| 28 | [`SSOClientConfigService`](#ssoclientconfigservice) | class | 5 | 1 | 1 |
| 29 | [`SmartStoreConfigurationService`](#smartstoreconfigurationservice) | class | 4 | 1 | 1 |
| 30 | [`SpringJobService`](#springjobservice) | class | 3 | 2 | 2 |
| 31 | [`UserService`](#userservice) | class | 8 | 4 | 4 |
| 32 | [`WfConditionsService`](#wfconditionsservice) | class | 6 | 2 | 2 |
| 33 | [`WorkflowConfigService`](#workflowconfigservice) | class | 6 | 2 | 2 |

---

## Class Details

### AICriteriaService

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `AICriteriaRepository` | `aiCriteriaRepository` |

**Dependencies (Injected):**

- `AICriteriaRepository` -> `aiCriteriaRepository`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `JsonResponse` | `getAICriteria` | `String id` |
| `JsonResponse` | `saveOrUpdateAICriteria` | `AICriteriaDto aiCriteriaDto, String id` |

---

### AdminEmailConfigService

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `AdminEmailConfigRepository` | `adminEmailConfigRepository` |

**Dependencies (Injected):**

- `AdminEmailConfigRepository` -> `adminEmailConfigRepository`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `JsonResponse` | `createAdminEmailConfig` | `AdminEmailConfigDto dto` |
| `JsonResponse` | `updateAdminEmailConfig` | `String id, AdminEmailConfigDto dto` |
| `JsonResponse` | `getAdminEmailConfigById` | `String id` |
| `JsonResponse` | `deleteAdminEmailConfig` | `String id` |

---

### AlertLogService

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `AlertLogRepository` | `alertLogRepository` |

**Dependencies (Injected):**

- `AlertLogRepository` -> `alertLogRepository`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `JsonResponse` | `markAlertLogAsRead` | `String id` |
| `long` | `countUnreadAlertLogs` | `-` |

---

### ApplicationLogService

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `ApplicationLogRepository` | `applicationLogRepository` |

**Dependencies (Injected):**

- `ApplicationLogRepository` -> `applicationLogRepository`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `Page<ApplicationLog>` | `findAll` | `String orderBy, int page, int size` |

---

### ApplicationService

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `ApplicationRepository` | `applicationRepository` |
| `Random` | `rand` |

**Dependencies (Injected):**

- `ApplicationRepository` -> `applicationRepository`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `JsonResponse` | `createApplication` | `ApplicationDto applicationCredentialDto` |
| `JsonResponse` | `updateApplication` | `ApplicationDto dto, String id` |
| `Page<Application>` | `getAllApplicationCredentialPages` | `String orderBy, int pageIndex, int size` |
| `JsonResponse` | `getApplicationCredentialByID` | `String id` |
| `JsonResponse` | `deleteApplicationCredential` | `String id` |

---

### ChannelConfigService

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `ChannelRepository` | `channelRepository` |
| `ChannelDao` | `channelDao` |
| `Random` | `rand` |
| `ExceptionLogService` | `exceptionLogService` |
| `ApplicationLogRepository` | `applicationLogRepository` |

**Dependencies (Injected):**

- `ChannelRepository` -> `channelRepository`
- `ChannelDao` -> `channelDao`
- `ExceptionLogService` -> `exceptionLogService`
- `ApplicationLogRepository` -> `applicationLogRepository`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `JsonResponse` | `create` | `ChannelDto channelDto` |
| `JsonResponse` | `updateChannelConfig` | `ChannelDto channelDto, String id, UserPrincipal loggedInUser` |
| `List<Channels>` | `getAllChannels` | `-` |
| `Optional<Channels>` | `getById` | `String id` |
| `JsonResponse` | `remove` | `String id` |
| `Page<Channels>` | `getChannelPages` | `String username, String type, String orderBy, int pageIndex, int size` |
| `Channels` | `getChannels` | `Channels channels` |
| `Page<ChannelHeaderDto>` | `getChannelHeaderData` | `int pageIndex, int pageSize, String orderBy` |
| `ChannelHeaderDto` | `getData` | `Channels channel` |
| `List<String>` | `getChannel` | `-` |
| `List<String>` | `getAuthType` | `-` |
| `List<String>` | `getProcessorType` | `-` |
| `List<String>` | `getAuth2Types` | `-` |
| `List<String>` | `getSupportedFileTypes` | `-` |
| `List<String>` | `getChannelModes` | `-` |
| `List<Channels>` | `getAllChannel` | `-` |

---

### ChannelExecutionLogService

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `ChannelDao` | `channelDao` |

**Dependencies (Injected):**

- `ChannelDao` -> `channelDao`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `Page<ChannelExecutionLog>` | `getAllChannelExecutionLog` | `String channelId, int page, int size, String orderBy, String status, String fromDate, String toDate, String clientTz` |

---

### ChannelLogService

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `ChannelLogRepository` | `channelLogRepository` |

**Dependencies (Injected):**

- `ChannelLogRepository` -> `channelLogRepository`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `List<ChannelLog>` | `getAllChannelLog` | `String channelExLogId` |

---

### ChannelService

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `ChannelRepository` | `channelRepository` |

**Dependencies (Injected):**

- `ChannelRepository` -> `channelRepository`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `List<Channels>` | `getChannel` | `String mode, boolean enabled` |

---

### DataSyncService

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `ChannelRepository` | `channelRepository` |
| `ChannelConfigService` | `channelConfigService` |

**Dependencies (Injected):**

- `ChannelRepository` -> `channelRepository`
- `ChannelConfigService` -> `channelConfigService`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `List<Channels>` | `getAllChannels` | `-` |

---

### DocIdLogService

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `DocIdLogRepository` | `docIdLogRepository` |
| `DocIdLogDao` | `docIdLogDao` |

**Dependencies (Injected):**

- `DocIdLogRepository` -> `docIdLogRepository`
- `DocIdLogDao` -> `docIdLogDao`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `Page<DocIdLog>` | `findAll` | `String docId, String region, String status, String orderBy, int page, int size` |
| `JsonResponse` | `deleteAll` | `-` |

---

### DocIdRangeService

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `DocIdRangeRepository` | `docIdRangeRepository` |

**Dependencies (Injected):**

- `DocIdRangeRepository` -> `docIdRangeRepository`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `JsonResponse` | `createDocId` | `DocIdRangeDto docIdRangeDto` |
| `List<DocIdRange>` | `getAllDocIdRanges` | `-` |
| `DocIdRange` | `getDocIdRangeById` | `String id` |
| `JsonResponse` | `removeDocIdRange` | `String id` |
| `JsonResponse` | `updateDocId` | `String id, DocIdRangeDto docIdRangeDto` |

---

### ERPConfigService

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `ERPSyncDataRepository` | `erpSyncDataRepository` |
| `ErpSyncStatusDao` | `erpSyncStatusDao` |

**Dependencies (Injected):**

- `ERPSyncDataRepository` -> `erpSyncDataRepository`
- `ErpSyncStatusDao` -> `erpSyncStatusDao`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `Page<ERPSyncStatus>` | `getPage` | `String logicalSystem, String uuId,String type, int pageIndex, int pageSize,    String orderBy, String fromDate, String toDate, String clientTz, String subType` |
| `JsonResponse` | `getERPSyncData` | `String uuId` |
| `ERPSyncData` | `getERPSyncDataDownload` | `String uuid` |
| `Page<ERPSyncData>` | `getSAPLogs` | `String logicalSystem, String query, String fromDate, String toDate,    String orderBy, int pageIndex, int size, String clientTz` |

---

### EmailClassificationConfigService

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `EmailClassificationConfigRepository` | `emailClassificationConfigRepository` |
| `CommonDao` | `commonDao` |

**Dependencies (Injected):**

- `EmailClassificationConfigRepository` -> `emailClassificationConfigRepository`
- `CommonDao` -> `commonDao`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `JsonResponse` | `createEmailClassificationConfig` | `EmailClassificationsDto dto` |
| `JsonResponse` | `updateEmailClassificationConfig` | `String id, EmailClassificationsDto dto` |
| `JsonResponse` | `getEmailClassificationConfigById` | `String id` |
| `List<EmailClassifications>` | `getAllEmailClassfications` | `-` |
| `Page<EmailClassifications>` | `getEmailClassificationPages` | `String query, String orderBy, int pageIndex, int size` |
| `JsonResponse` | `deleteEmailClassificationConfig` | `String id` |

---

### EmailTemplatesService

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `EmailTemplatesRepository` | `emailTemplatesRepository` |
| `EmailTemplatesDao` | `emailTemplatesDao` |
| `ExcelGeneratorService` | `excelGeneratorService` |

**Dependencies (Injected):**

- `EmailTemplatesRepository` -> `emailTemplatesRepository`
- `EmailTemplatesDao` -> `emailTemplatesDao`
- `ExcelGeneratorService` -> `excelGeneratorService`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `JsonResponse` | `createEmailTemplates` | `EmailTemplatesDto emailTemplatesDto` |
| `Page<EmailTemplates>` | `getAll` | `String type, int pageIndex, int pageSize,    String orderBy` |
| `JsonResponse` | `getById` | `String id` |
| `JsonResponse` | `updateEmailTemplates` | `String id, EmailTemplatesDto dto` |
| `JsonResponse` | `deleteEmailTemplates` | `String id` |
| `List<EmailTemplates>` | `getAllEmailTemplates` | `-` |

---

### ExceptionLogService

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `ExceptionLogRepository` | `exceptionLogRepository` |
| `ExceptionLogDetailRepository` | `exceptionLogDetailRepository` |
| `ExceptionLogDao` | `exceptionLogDao` |

**Dependencies (Injected):**

- `ExceptionLogRepository` -> `exceptionLogRepository`
- `ExceptionLogDetailRepository` -> `exceptionLogDetailRepository`
- `ExceptionLogDao` -> `exceptionLogDao`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `void` | `addLog` | `String errorCode, Exception ex,String uri` |
| `String` | `addLog` | `String title, String uri, String request, String erorCode, String errorLog` |
| `ExceptionLogDetail` | `getExceptionLogDetail` | `String txId` |
| `Page<ExceptionLog>` | `getExceptionLogLogs` | `String title, String txId, String uri, String errorCode,    String status, String fromDateStr, String toDateStr, String orderBy, int pageIndex, int size,    String clientTz` |
| `JsonResponse` | `deleteAllRecords` | `-` |
| `JsonResponse` | `resolveException` | `String comment, String txId, String status` |

---

### InvoiceBufferService

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `InvoiceBufferRepository` | `invoiceBufferRepository` |
| `InvoiceBufferDao` | `invoiceBufferDao` |
| `OCRStatusLogRepository` | `ocrStatusLogRepository` |
| `ChannelDao` | `channelDao` |
| `LicenseConfigRepository` | `licenseConfigRepository` |
| `SocrRequestDataDao` | `socrRequestDataDao` |
| `ExceptionLogService` | `exceptionLogService` |
| `CommonDao` | `commonDao` |

**Dependencies (Injected):**

- `InvoiceBufferRepository` -> `invoiceBufferRepository`
- `InvoiceBufferDao` -> `invoiceBufferDao`
- `OCRStatusLogRepository` -> `ocrStatusLogRepository`
- `ChannelDao` -> `channelDao`
- `LicenseConfigRepository` -> `licenseConfigRepository`
- `SocrRequestDataDao` -> `socrRequestDataDao`
- `ExceptionLogService` -> `exceptionLogService`
- `CommonDao` -> `commonDao`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `JsonResponse` | `saveInvoiceBuffer` | `InvoiceBufferDto invoiceBufferDto` |
| `Optional<InvoiceBuffer>` | `findById` | `String id` |
| `InvoiceBuffer` | `save` | `InvoiceBuffer invoiceBuffer` |
| `List<InvoiceBuffer>` | `findAllInvoiceBuffers` | `-` |
| `Page<InvoiceBuffer>` | `getAll` | `String from, String to, String subject, String batchId, String docId,    String status, String fromDate, String toDate, String orderBy, int page, int size, String clientTz,    String channel, Boolean isScanned, String tagName,Boolean training` |
| `JsonResponse` | `removeInvoiceBuffer` | `String id` |
| `JsonResponse` | `statusUpdate` | `String id, String status` |
| `JsonResponse` | `updateErpSyncFlag` | `String id, boolean sync` |
| `JsonResponse` | `invoiceBufferStatusUpdateBulk` | `List<String> ids, String status` |
| `long` | `findAllCountSTL` | `List<String> status, String channel, Boolean isScanned, String tagName,Boolean training` |
| `InvoiceBuffer` | `findByJobId` | `String txId` |
| `void` | `addLevel2Details` | `StlNavigationDTO nav, String channel, Boolean isScanned, String tagName` |
| `DashboardDto` | `dashBoardCount` | `String channel,String ocrProject` |
| `ChannelEmailCountDto` | `count` | `String emailChannel,String ocrProfileId` |

---

### LLMLoggingService

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `LLMDataRepository` | `llmDataRepository` |

**Dependencies (Injected):**

- `LLMDataRepository` -> `llmDataRepository`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `void` | `saveLogs` | `String requestId, LLMLogs llmLogs` |
| `Optional<LLMData>` | `getLLMLogs` | `String requestId` |

---

### LicenseService

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `LicenseConfigRepository` | `licenseConfigRepository` |

**Dependencies (Injected):**

- `LicenseConfigRepository` -> `licenseConfigRepository`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `JsonResponse` | `createLicenseConfig` | `LicenseConfigDto dto` |
| `JsonResponse` | `updateLicenseConfig` | `String id, LicenseConfigDto dto` |
| `JsonResponse` | `getLicenseConfigById` | `String id` |
| `JsonResponse` | `deleteLicenseConfig` | `String id` |

---

### LogicalSystemService

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `LogicalSystemRepository` | `logicalSystemRepository` |

**Dependencies (Injected):**

- `LogicalSystemRepository` -> `logicalSystemRepository`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `JsonResponse` | `createLogicalSystem` | `LogicalSystemDto logicalSystemDto` |
| `List<LogicalSystem>` | `findAllLogicalSystem` | `-` |
| `LogicalSystem` | `findLogicalSystemById` | `String systemId` |
| `LogicalSystem` | `getSystem` | `LogicalSystem system` |
| `JsonResponse` | `removeLogicalSystem` | `String systemId` |
| `JsonResponse` | `updateLogicalSystem` | `String systemId, LogicalSystemDto logicalSystemDto` |

---

### MetaDataConfigService

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `MetaDataConfigDao` | `metaDataConfigDao` |
| `MetaDataConfigRepository` | `metaDataConfigRepository` |
| `ExceptionLogService` | `exceptionLogService` |
| `ExcelGeneratorService` | `excelGeneratorService` |

**Dependencies (Injected):**

- `MetaDataConfigDao` -> `metaDataConfigDao`
- `MetaDataConfigRepository` -> `metaDataConfigRepository`
- `ExceptionLogService` -> `exceptionLogService`
- `ExcelGeneratorService` -> `excelGeneratorService`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `JsonResponse` | `createMetaDataConfig` | `MetaDataConfigDto metaDataConfigDto` |
| `List<MetaDataConfig>` | `getAllMetaDataConfig` | `-` |
| `Optional<MetaDataConfig>` | `getMetaMapperConfigById` | `String id` |
| `JsonResponse` | `remove` | `String id` |
| `Page<MetaDataConfig>` | `findMetaMapperConfigPages` | `String name, int pageIndex, int size, String orderBy` |
| `JsonResponse` | `updateMetaMapperConfig` | `MetaDataConfigDto metaDataConfigDto, String id` |
| `Optional<MetaDataConfig>` | `getMetaMapperConfigByName` | `String name` |

---

### NotificationLogService

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `NotificationLogDao` | `notificationLogDao` |

**Dependencies (Injected):**

- `NotificationLogDao` -> `notificationLogDao`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `Page<NotificationLog>` | `getAllNotificationLog` | `String query, int page, int size, String orderBy` |

---

### OAuthClientConfigService

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `OAuthClientConfigRepository` | `oAuthClientConfigRepository` |
| `ChannelRepository` | `channelRepository` |
| `ExceptionLogService` | `exceptionLogService` |

**Dependencies (Injected):**

- `OAuthClientConfigRepository` -> `oAuthClientConfigRepository`
- `ChannelRepository` -> `channelRepository`
- `ExceptionLogService` -> `exceptionLogService`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `JsonResponse` | `createOAuthClientConfig` | `OAuthClientConfigDto dto` |
| `JsonResponse` | `getAllOAuthClientConfig` | `-` |
| `JsonResponse` | `updateOAuthClientConfig` | `String id, OAuthClientConfigDto dto` |
| `JsonResponse` | `getById` | `String id` |
| `JsonResponse` | `deleteOAuthClientConfig` | `String id` |
| `List<OAuthClientConfigDetailDto>` | `get` | `-` |

---

### OAuthClientService

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `OAuthClientConfigRepository` | `oauthClientConfigRepository` |
| `ChannelRepository` | `channelRepository` |
| `String` | `msImapHost` |
| `int` | `msImapPort` |
| `String` | `msImapTlsv` |
| `int` | `googleImapPort` |
| `String` | `googleImapHost` |
| `String` | `googleImapStoreProtocol` |
| `String` | `googleImapSecure` |
| `String` | `googleSMTPHost` |
| `String` | `googleSMTPPort` |
| `ApplicationLogRepository` | `applicationLogRepository` |

**Dependencies (Injected):**

- `OAuthClientConfigRepository` -> `oauthClientConfigRepository`
- `ChannelRepository` -> `channelRepository`
- `ApplicationLogRepository` -> `applicationLogRepository`

**Configuration Values:**

- `{'key': '${ms.imap.host}', 'field': 'msImapHost'}`
- `{'key': '${ms.imap.port}', 'field': 'msImapPort'}`
- `{'key': '${ms.imap.tslv}', 'field': 'msImapTlsv'}`
- `{'key': '${google.imap.port}', 'field': 'googleImapPort'}`
- `{'key': '${google.imap.host}', 'field': 'googleImapHost'}`
- `{'key': '${google.imap.storeprotocol}', 'field': 'googleImapStoreProtocol'}`
- `{'key': '${google.imap.secure}', 'field': 'googleImapSecure'}`
- `{'key': '${google.smtp.host}', 'field': 'googleSMTPHost'}`
- `{'key': '${google.smtp.port}', 'field': 'googleSMTPPort'}`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `OAuthClientConfig` | `findOneByClientId` | `String clientId` |
| `String` | `signInURL` | `String clientId,String userEmail` |
| `String` | `validateResponse` | `String code,String state` |
| `OauthState` | `decodeState` | `String state` |

---

### OauthUtils

**Type:** `class`

**Dependencies (Injected):**

- `static` -> `ExceptionLogService`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `String` | `authorize` | `HttpServletRequest httpServletRequest,String appId,String state` |
| `String` | `getRedirectUri` | `HttpServletRequest req` |
| `JSONObject` | `getAccessToken` | `String code, String redirectUri,String appId, String appSecreat` |
| `JSONObject` | `getSMTPAccessToken` | `String code,  String redirectUri,String appId, String appSecreat,String tenantId` |
| `JSONObject` | `getGraphAccessToken` | `String code,  String redirectUri,String appId, String appSecreat,String tenantId` |
| `JSONObject` | `getGoogleAccessToken` | `String code,  String redirectUri,String appId, String appSecreat` |
| `JSONObject` | `getGoogleIMAPAccessToken` | `String code,  String redirectUri,String appId, String appSecreat` |
| `JSONObject` | `refreshMSToken` | `String refreshToken,String clientId,String redirectURI, String clientSecret, String tenantId` |
| `JSONObject` | `refreshGoogleToken` | `String refreshToken,String clientId,  String clientSecret` |
| `String` | `getGoogleEmail` | `String accessToken` |

---

### RegionService

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `RegionRepository` | `regionRepository` |

**Dependencies (Injected):**

- `RegionRepository` -> `regionRepository`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `JsonResponse` | `createRegion` | `RegionDto regionDto` |
| `List<Region>` | `getAllRegion` | `-` |
| `Region` | `getRegionById` | `String id` |
| `JsonResponse` | `removeRegionById` | `String id` |
| `JsonResponse` | `updateRegion` | `String id, RegionDto regionDto` |

---

### SKSystemConfigService

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `SKSystemConfigRepository` | `skSystemConfigRepository` |

**Dependencies (Injected):**

- `SKSystemConfigRepository` -> `skSystemConfigRepository`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `JsonResponse` | `createSKSystemConfig` | `SKSystemConfigDto skSystemConfigDto, String id` |
| `List<SKSystemConfig>` | `findAllSKSystemConfig` | `-` |
| `SKSystemConfig` | `findSKSystemConfigById` | `String id` |
| `JsonResponse` | `removeSKSystemConfig` | `String id` |

---

### SSOClientConfigService

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `SSOClientConfigRepository` | `ssoClientConfigRepository` |

**Dependencies (Injected):**

- `SSOClientConfigRepository` -> `ssoClientConfigRepository`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `JsonResponse` | `createSSOClientConfig` | `SSOClientConfigDto ssoClientConfigDto` |
| `List<SSOClientConfig>` | `getAllSSOClientConfig` | `-` |
| `SSOClientConfig` | `getSSOClientConfigById` | `String id` |
| `JsonResponse` | `removeSSOClientConfig` | `String id` |
| `JsonResponse` | `updateSSOClientConfig` | `String id, SSOClientConfigDto ssoClientConfigDto` |

---

### SmartStoreConfigurationService

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `SmartStoreConfigurationRepository` | `spConfigurationRepository` |

**Dependencies (Injected):**

- `SmartStoreConfigurationRepository` -> `spConfigurationRepository`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `JsonResponse` | `getById` | `String systemId` |
| `JsonResponse` | `updateSmartStoreConfig` | `String id, SmartStoreConfigurationDto dto` |
| `JsonResponse` | `createSmartStoreConfig` | `String systemId, SmartStoreConfigurationDto dto` |
| `JsonResponse` | `deleteSmartStoreConfig` | `String systemId` |

---

### SpringJobService

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `SpringJobRepository` | `springJobRepository` |
| `SpringJobLogRepository` | `springJobLogRepository` |

**Dependencies (Injected):**

- `SpringJobRepository` -> `springJobRepository`
- `SpringJobLogRepository` -> `springJobLogRepository`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `JsonResponse` | `scheduling` | `SpringJobDto springJobDto` |
| `Page<SpringJobDetail>` | `getAll` | `int page, int size, String orderBy` |
| `Page<SpringJobLog>` | `getLogs` | `String jobName, int page, int size, String orderBy` |

---

### UserService

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `UserRepository` | `userRepository` |
| `PasswordEncoder` | `passwordEncoder` |
| `AuthenticationManager` | `authenticationManager` |
| `UserDao` | `userDao` |

**Dependencies (Injected):**

- `UserRepository` -> `userRepository`
- `PasswordEncoder` -> `passwordEncoder`
- `AuthenticationManager` -> `authenticationManager`
- `UserDao` -> `userDao`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `JsonResponse` | `create` | `UserDto dto` |
| `User` | `getUserById` | `String id` |
| `Page<User>` | `getAllUsers` | `String query,String role, int pageIndex, int pageSize, String orderBy` |
| `User` | `getUser` | `User user` |
| `JsonResponse` | `updateUser` | `UserPrincipal logedInUser,String id, UserDto dto` |
| `JsonResponse` | `deleteUser` | `UserPrincipal logedInUser,String id` |
| `Optional<User>` | `getUserByEmail` | `String email` |
| `JsonResponse` | `updatePassword` | `UserPrincipal logedInUser, UpdatePasswordDto updatePasswordDto` |

---

### WfConditionsService

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `WfConditionsRepository` | `wfConditionsRepository` |
| `CommonDao` | `commonDao` |

**Dependencies (Injected):**

- `WfConditionsRepository` -> `wfConditionsRepository`
- `CommonDao` -> `commonDao`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `JsonResponse` | `createWFConditions` | `WorkflowConditionsDto dto` |
| `JsonResponse` | `updateWFConditions` | `String id, WorkflowConditionsDto dto` |
| `JsonResponse` | `getWFConditionsById` | `String id` |
| `List<WorkflowConditions>` | `getAllWFConditions` | `-` |
| `Page<WorkflowConditions>` | `getWFConditionsPages` | `String name, String orderBy, int pageIndex, int size` |
| `JsonResponse` | `deleteWFConditions` | `String id` |

---

### WorkflowConfigService

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `WorkFlowConfigRepository` | `workFlowConfigRepository` |
| `CommonDao` | `commonDao` |

**Dependencies (Injected):**

- `WorkFlowConfigRepository` -> `workFlowConfigRepository`
- `CommonDao` -> `commonDao`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `JsonResponse` | `createWFConfig` | `WorkflowConfigDto dto` |
| `JsonResponse` | `updateWFConfig` | `String id, WorkflowConfigDto dto` |
| `JsonResponse` | `getWFConfigById` | `String id` |
| `List<WorkflowConfig>` | `getAllWF` | `-` |
| `Page<WorkflowConfig>` | `getWFPages` | `String classifierId, String name, String orderBy, int pageIndex, int size` |
| `JsonResponse` | `deleteWFConfig` | `String id` |

---

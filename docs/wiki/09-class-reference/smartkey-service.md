# Package: `com.smartdocs.smartkey.service`

_SmartKey channel processing services_

**Classes:** 19

## Class Index

| # | Class | Type | Methods | Dependencies | Fields |
|---|-------|------|---------|-------------|--------|
| 1 | [`ChannelProcessor`](#channelprocessor) | class | 11 | 15 | 19 |
| 2 | [`ClassifierReadEmailService`](#classifierreademailservice) | class | 2 | 1 | 1 |
| 3 | [`EmailChannelProcessor`](#emailchannelprocessor) | class | 2 | 6 | 6 |
| 4 | [`EmailClassiferService`](#emailclassiferservice) | class | 1 | 7 | 7 |
| 5 | [`FTPChannelProcessor`](#ftpchannelprocessor) | class | 1 | 2 | 2 |
| 6 | [`FtpNonScannerService`](#ftpnonscannerservice) | class | 1 | 2 | 2 |
| 7 | [`FtpScannerService`](#ftpscannerservice) | class | 1 | 2 | 2 |
| 8 | [`LocalFileBasedService`](#localfilebasedservice) | class | 3 | 11 | 11 |
| 9 | [`LocalFileProcessor`](#localfileprocessor) | class | 1 | 2 | 2 |
| 10 | [`LocalNonScannerService`](#localnonscannerservice) | class | 1 | 3 | 3 |
| 11 | [`LocalScannerService`](#localscannerservice) | class | 1 | 3 | 3 |
| 12 | [`NetworkFileAttachmentProcessor`](#networkfileattachmentprocessor) | class | 1 | 7 | 7 |
| 13 | [`NetworkFileBasedService`](#networkfilebasedservice) | class | 3 | 11 | 11 |
| 14 | [`NetworkFileProcessor`](#networkfileprocessor) | class | 1 | 2 | 2 |
| 15 | [`NetworkNonScannerService`](#networknonscannerservice) | class | 1 | 2 | 2 |
| 16 | [`NetworkScannerService`](#networkscannerservice) | class | 1 | 3 | 3 |
| 17 | [`ProcessDocumentService`](#processdocumentservice) | class | 6 | 25 | 27 |
| 18 | [`RestBasedProcessor`](#restbasedprocessor) | class | 2 | 2 | 2 |
| 19 | [`SchedularService`](#schedularservice) | class | 5 | 15 | 17 |

---

## Class Details

### ChannelProcessor

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `long` | `readMailFixedDelay` |
| `long` | `splitPageFixedDelay` |
| `long` | `sendToOCRFixedDelay` |
| `long` | `ocrRecognitionFixedDelay` |
| `ChannelRepository` | `channelRepository` |
| `EmailChannelProcessor` | `emailChannelProcessor` |
| `FTPChannelProcessor` | `ftpChannelProcessor` |
| `ProcessDocumentService` | `processDocumentService` |
| `ExceptionLogService` | `exceptionLogService` |
| `SpringJobRepository` | `springJobRepository` |
| `SpringJobLogRepository` | `springJobLogRepository` |
| `ChannelService` | `channelService` |
| `RestBasedProcessor` | `restBasedProcessor` |
| `LocalFileProcessor` | `localFileProcessor` |
| `NetworkFileProcessor` | `networkFileProcessor` |
| `InvoiceBufferRepository` | `invoiceBufferRepository` |
| `S1InvoiceBufferRepository` | `s1InvoiceBufferRepository` |
| `Site24By7repo` | `site24By7repo` |
| `ThreadPoolTaskScheduler` | `taskScheduler` |

**Dependencies (Injected):**

- `ChannelRepository` -> `channelRepository`
- `EmailChannelProcessor` -> `emailChannelProcessor`
- `FTPChannelProcessor` -> `ftpChannelProcessor`
- `ProcessDocumentService` -> `processDocumentService`
- `ExceptionLogService` -> `exceptionLogService`
- `SpringJobRepository` -> `springJobRepository`
- `SpringJobLogRepository` -> `springJobLogRepository`
- `ChannelService` -> `channelService`
- `RestBasedProcessor` -> `restBasedProcessor`
- `LocalFileProcessor` -> `localFileProcessor`
- `NetworkFileProcessor` -> `networkFileProcessor`
- `InvoiceBufferRepository` -> `invoiceBufferRepository`
- `S1InvoiceBufferRepository` -> `s1InvoiceBufferRepository`
- `Site24By7repo` -> `site24By7repo`
- `ThreadPoolTaskScheduler` -> `taskScheduler`

**Configuration Values:**

- `{'key': '${readMail.fixedDelay}', 'field': 'readMailFixedDelay'}`
- `{'key': '${splitPage.fixedDelay}', 'field': 'splitPageFixedDelay'}`
- `{'key': '${sendToOCR.fixedDelay}', 'field': 'sendToOCRFixedDelay'}`
- `{'key': '${ocrRecognition.fixedDelay}', 'field': 'ocrRecognitionFixedDelay'}`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `String` | `process` | `-` |
| `void` | `process` | `String channelId,int executionMode` |
| `void` | `process` | `Channels channel,int executionMode` |
| `String` | `updateOCRInvoices` | `-` |
| `String` | `updateInitInvoices` | `-` |
| `String` | `updateInvoicesLineLevel` | `Long id` |
| `String` | `updateNewInvoices` | `-` |
| `void` | `testMailRead` | `String channelId` |
| `void` | `submitScannedDocument` | `CustomDTO data, Channels channels, int executionMode` |
| `String` | `getS1Ack` | `-` |
| `JsonResponse` | `submitDocument` | `MultipartFile invoice, MultipartFile metaFile, int exTypeManual` |

---

### ClassifierReadEmailService

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `EmailClassificationConfigRepository` | `emailClassificationConfigRepository` |

**Dependencies (Injected):**

- `EmailClassificationConfigRepository` -> `emailClassificationConfigRepository`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `void` | `processMultipartAttachment` | `String txIda, Message msg, DocumentHelper email, Channels channel,    String emailBody, String from, String to, int totalAttachments, int totalMultipart, String invoiceStatus,    String subject, String htmlBody` |
| `void` | `processBase64EmailAttachment` | `Message msg, Channels channel, String invoiceStatus, String emailBody,    String from, String subject, int totalMultipart, String txId, DocumentHelper email, String htmlBody` |

---

### EmailChannelProcessor

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `OauthEmailProcessor` | `oauthEmailProcessor` |
| `GraphEmailProcessor` | `graphEmailProcessor` |
| `BasicEmailProcessor` | `basicEmailProcessor` |
| `ExceptionLogService` | `exceptionLogService` |
| `OAuthClientConfigRepository` | `authClientConfigRepository` |
| `EmailClassiferService` | `emailClassiferService` |

**Dependencies (Injected):**

- `OauthEmailProcessor` -> `oauthEmailProcessor`
- `GraphEmailProcessor` -> `graphEmailProcessor`
- `BasicEmailProcessor` -> `basicEmailProcessor`
- `ExceptionLogService` -> `exceptionLogService`
- `OAuthClientConfigRepository` -> `authClientConfigRepository`
- `EmailClassiferService` -> `emailClassiferService`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `void` | `process` | `Channels channel, int mode` |
| `void` | `testMailRead` | `Channels channel` |

---

### EmailClassiferService

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `ChannelLogRepository` | `channelLogRepository` |
| `ClassifierReadEmailService` | `classifierReadEmailService` |
| `UploadFilesToSmartStoreService` | `uploadFilesToSmartStoreService` |
| `AlertLogRepository` | `alertLogRepository` |
| `ExceptionLogService` | `exceptionLogService` |
| `OauthEmailProcessor` | `oauthEmailProcessor` |
| `SendEmailService` | `sendEmailService` |

**Dependencies (Injected):**

- `ChannelLogRepository` -> `channelLogRepository`
- `ClassifierReadEmailService` -> `classifierReadEmailService`
- `UploadFilesToSmartStoreService` -> `uploadFilesToSmartStoreService`
- `AlertLogRepository` -> `alertLogRepository`
- `ExceptionLogService` -> `exceptionLogService`
- `OauthEmailProcessor` -> `oauthEmailProcessor`
- `SendEmailService` -> `sendEmailService`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `boolean` | `readEmail` | `Channels channel, OAuthClientConfig oauthClient, int mode` |

---

### FTPChannelProcessor

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `FTPReadAttachmentProcessor` | `fTPReadAttachmentProcessor` |
| `ExceptionLogService` | `exceptionLogService` |

**Dependencies (Injected):**

- `FTPReadAttachmentProcessor` -> `fTPReadAttachmentProcessor`
- `ExceptionLogService` -> `exceptionLogService`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `void` | `process` | `Channels channel, int executionMode` |

---

### FtpNonScannerService

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `ExceptionLogService` | `exceptionLogService` |
| `MultipartReadEmailService` | `multipartReadEmailService` |

**Dependencies (Injected):**

- `ExceptionLogService` -> `exceptionLogService`
- `MultipartReadEmailService` -> `multipartReadEmailService`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `void` | `nonScannedInvoices` | `List<String> metadataFiles, String targetFile, Map<String, String> listOfFiles,    ChannelFtpConfig ftpConfig, int totalAttachments, String logTxId, Channels channels, String invoiceStatus,    ChannelSftp channelSftp, ChannelExecutionLog exlog` |

---

### FtpScannerService

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `MultipartReadEmailService` | `multipartReadEmailService` |
| `ExceptionLogService` | `exceptionLogService` |

**Dependencies (Injected):**

- `MultipartReadEmailService` -> `multipartReadEmailService`
- `ExceptionLogService` -> `exceptionLogService`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `void` | `scannedInvoices` | `List<String> metadataFiles, String targetFile, Map<String, String> listOfFiles,    ChannelFtpConfig ftpConfig, int totalAttachments, String logTxId, Channels channels, String invoiceStatus, ChannelSftp channelSftp, List<String> targetSupportingFiles, ChannelExecutionLog exlog` |

---

### LocalFileBasedService

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `ChannelLogRepository` | `channelLogRepository` |
| `InvoiceBufferService` | `invoiceBufferService` |
| `InvoiceBufferLogRepository` | `invoiceBufferLogRepository` |
| `SequenceDao` | `sequenceDao` |
| `UploadFilesToSmartStoreService` | `uploadFilesToSmartStoreService` |
| `MetaDataConfigRepository` | `metaDataConfigRepository` |
| `ExceptionLogService` | `exceptionLogService` |
| `LocalFileMovingUtil` | `localFileMovingUtil` |
| `S1InvoiceBufferRepository` | `s1InvoiceBufferRepository` |
| `ChannelExecutionLogRepository` | `channelExLogRepository` |
| `ConsumedInvoicePagesRepository` | `consumedInvoicePagesRepository` |

**Dependencies (Injected):**

- `ChannelLogRepository` -> `channelLogRepository`
- `InvoiceBufferService` -> `invoiceBufferService`
- `InvoiceBufferLogRepository` -> `invoiceBufferLogRepository`
- `SequenceDao` -> `sequenceDao`
- `UploadFilesToSmartStoreService` -> `uploadFilesToSmartStoreService`
- `MetaDataConfigRepository` -> `metaDataConfigRepository`
- `ExceptionLogService` -> `exceptionLogService`
- `LocalFileMovingUtil` -> `localFileMovingUtil`
- `S1InvoiceBufferRepository` -> `s1InvoiceBufferRepository`
- `ChannelExecutionLogRepository` -> `channelExLogRepository`
- `ConsumedInvoicePagesRepository` -> `consumedInvoicePagesRepository`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `JsonResponse` | `processLocalFileAttachment` | `String targetFile, Map<String, String> listOfFiles, Channels channels,                ChannelFtpConfig ftpConfig, String invoiceStatus, int totalAttachments, boolean isJunk,                String getPrimaryDoc, List<String> targetSupportingFiles, String logTxId, List<String> metadataFiles, boolean isScanned, ChannelExecutionLog exlog` |
| `int` | `getPdfPageCount` | `String fileName, InputStream inputStream` |
| `String` | `convertInputStreamToString` | `InputStream inputStream` |

---

### LocalFileProcessor

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `LocalFileAttachmentProcessor` | `localFileAttachmentProcessor` |
| `ExceptionLogService` | `exceptionLogService` |

**Dependencies (Injected):**

- `LocalFileAttachmentProcessor` -> `localFileAttachmentProcessor`
- `ExceptionLogService` -> `exceptionLogService`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `void` | `process` | `Channels channel, int executionMode` |

---

### LocalNonScannerService

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `LocalFileBasedService` | `localFileBasedService` |
| `ExceptionLogService` | `exceptionLogService` |
| `LocalFileMovingUtil` | `localFileMovingUtil` |

**Dependencies (Injected):**

- `LocalFileBasedService` -> `localFileBasedService`
- `ExceptionLogService` -> `exceptionLogService`
- `LocalFileMovingUtil` -> `localFileMovingUtil`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `void` | `nonScannedInvoices` | `List<String> metadataFiles, String targetFile, Map<String, String> listOfFiles,            ChannelFtpConfig ftpConfig, int totalAttachments, String logTxId, Channels channels, String invoiceStatus,            List<String> targetSupportingFiles, ChannelExecutionLog exLog, String extension` |

---

### LocalScannerService

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `LocalFileBasedService` | `localFileBasedService` |
| `ExceptionLogService` | `exceptionLogService` |
| `LocalFileMovingUtil` | `localFileMovingUtil` |

**Dependencies (Injected):**

- `LocalFileBasedService` -> `localFileBasedService`
- `ExceptionLogService` -> `exceptionLogService`
- `LocalFileMovingUtil` -> `localFileMovingUtil`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `void` | `scannedInvoices` | `List<String> metadataFiles, String targetFile, Map<String, String> listOfFiles, ChannelFtpConfig ftpConfig, int totalAttachments, String logTxId, Channels channels, String invoiceStatus, List<String> targetSupportingFiles,         ChannelExecutionLog exLog, String extension` |

---

### NetworkFileAttachmentProcessor

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `ChannelExecutionLogRepository` | `channelExecutionLogRepository` |
| `NetworkScannerService` | `networkScannerService` |
| `NetworkNonScannerService` | `networkNonScannerService` |
| `FileLogsRepository` | `fileLogsRepository` |
| `ExceptionLogService` | `exceptionLogService` |
| `FailedFileRepo` | `failedFileRepo` |
| `FileMovingUtil` | `fileMovingUtil` |

**Dependencies (Injected):**

- `ChannelExecutionLogRepository` -> `channelExecutionLogRepository`
- `NetworkScannerService` -> `networkScannerService`
- `NetworkNonScannerService` -> `networkNonScannerService`
- `FileLogsRepository` -> `fileLogsRepository`
- `ExceptionLogService` -> `exceptionLogService`
- `FailedFileRepo` -> `failedFileRepo`
- `FileMovingUtil` -> `fileMovingUtil`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `void` | `readFile` | `Channels channel, int executionMode` |

---

### NetworkFileBasedService

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `ChannelLogRepository` | `channelLogRepository` |
| `InvoiceBufferService` | `invoiceBufferService` |
| `InvoiceBufferLogRepository` | `invoiceBufferLogRepository` |
| `SequenceDao` | `sequenceDao` |
| `UploadFilesToSmartStoreService` | `uploadFilesToSmartStoreService` |
| `MetaDataConfigRepository` | `metaDataConfigRepository` |
| `ExceptionLogService` | `exceptionLogService` |
| `FileMovingUtil` | `fileMovingUtil` |
| `S1InvoiceBufferRepository` | `invoiceBufferRepository` |
| `ChannelExecutionLogRepository` | `channelExLogRepository` |
| `ConsumedInvoicePagesRepository` | `consumedInvoicePagesRepository` |

**Dependencies (Injected):**

- `ChannelLogRepository` -> `channelLogRepository`
- `InvoiceBufferService` -> `invoiceBufferService`
- `InvoiceBufferLogRepository` -> `invoiceBufferLogRepository`
- `SequenceDao` -> `sequenceDao`
- `UploadFilesToSmartStoreService` -> `uploadFilesToSmartStoreService`
- `MetaDataConfigRepository` -> `metaDataConfigRepository`
- `ExceptionLogService` -> `exceptionLogService`
- `FileMovingUtil` -> `fileMovingUtil`
- `S1InvoiceBufferRepository` -> `invoiceBufferRepository`
- `ChannelExecutionLogRepository` -> `channelExLogRepository`
- `ConsumedInvoicePagesRepository` -> `consumedInvoicePagesRepository`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `JsonResponse` | `processNetworkFileAttachment` | `String targetFile, Map<String, String> listOfFiles, Channels channels,               ChannelFtpConfig ftpConfig, String invoiceStatus, int totalAttachments, boolean isJunk,               String getPrimaryDoc, String logTxId, List<String> metadataFiles, boolean isScanned, ChannelExecutionLog exlog` |
| `int` | `getPdfPageCount` | `String fileName, InputStream inputStream` |
| `String` | `convertInputStreamToString` | `InputStream inputStream` |

---

### NetworkFileProcessor

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `NetworkFileAttachmentProcessor` | `networkFileAttachmentProcessor` |
| `ExceptionLogService` | `exceptionLogService` |

**Dependencies (Injected):**

- `NetworkFileAttachmentProcessor` -> `networkFileAttachmentProcessor`
- `ExceptionLogService` -> `exceptionLogService`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `void` | `process` | `Channels channel, int executionMode` |

---

### NetworkNonScannerService

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `NetworkFileBasedService` | `networkFileBasedService` |
| `ExceptionLogService` | `exceptionLogService` |

**Dependencies (Injected):**

- `NetworkFileBasedService` -> `networkFileBasedService`
- `ExceptionLogService` -> `exceptionLogService`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `void` | `nonScannedInvoices` | `List<String> metadataFiles, String targetFile, Map<String, String> listOfFiles,            ChannelFtpConfig ftpConfig, int totalAttachments, String logTxId, Channels channels, String invoiceStatus, ChannelExecutionLog exlog, String extension` |

---

### NetworkScannerService

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `NetworkFileBasedService` | `networkFileBasedService` |
| `ExceptionLogService` | `exceptionLogService` |
| `FileMovingUtil` | `fileMovingUtil` |

**Dependencies (Injected):**

- `NetworkFileBasedService` -> `networkFileBasedService`
- `ExceptionLogService` -> `exceptionLogService`
- `FileMovingUtil` -> `fileMovingUtil`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `void` | `scannedInvoices` | `List<String> metadataFiles, String targetFile, Map<String, String> listOfFiles, ChannelFtpConfig ftpConfig, int totalAttachments, String logTxId, Channels channels, String invoiceStatus, ChannelExecutionLog exlog,         String extension` |

---

### ProcessDocumentService

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `tempFilePath` |
| `String` | `socrTempFilePath` |
| `InvoiceBufferRepository` | `invoiceBufferRepository` |
| `AbbyService` | `abbyService` |
| `InitToOCRCronLogRepository` | `initToOCRCronLogRepository` |
| `ChannelRepository` | `channelRepository` |
| `InvoiceBufferLogRepository` | `invoiceBufferLogRepository` |
| `UploadFilesToSmartStoreService` | `uploadFilesToSmartStoreService` |
| `DocumentUploadService` | `documentUploadService` |
| `SmartStoreConfigurationRepository` | `smartStoreConfigurationRepository` |
| `SplitFunctionalityService` | `splitFunctionalityService` |
| `RestTemplate` | `restTemplate` |
| `SequenceDao` | `sequenceDao` |
| `OcrProjectRepository` | `ocrProjectRepository` |
| `SocrRequestDataRepository` | `socrRequestDataRepository` |
| `SOCRResponseRepository` | `socrResponseRepository` |
| `S1InvoiceBufferRepository` | `s1invoiceBufferRepository` |
| `S1PurchaseOrderRepository` | `s1purchaseOrderRepository` |
| `S1InvoiceTypeRepository` | `s1InvoiceTypeRepository` |
| `FormRecognizerService` | `formRecognizerService` |
| `S1CompanyCodeRepository` | `s1CompanyCodeRepository` |
| `S1RemitToAddressRepository` | `s1RemitToAddressRepository` |
| `LicenseConfigRepository` | `licenseConfigRepository` |
| `S1CostCenterRepository` | `s1CostCenterRepository` |
| `S1GlAccountRepository` | `s1GlAccountRepository` |
| `S1ExpenseTypeRepository` | `s1ExpenseTypeRepository` |
| `S1UserRepository` | `s1UserRepository` |

**Dependencies (Injected):**

- `InvoiceBufferRepository` -> `invoiceBufferRepository`
- `AbbyService` -> `abbyService`
- `InitToOCRCronLogRepository` -> `initToOCRCronLogRepository`
- `ChannelRepository` -> `channelRepository`
- `InvoiceBufferLogRepository` -> `invoiceBufferLogRepository`
- `UploadFilesToSmartStoreService` -> `uploadFilesToSmartStoreService`
- `DocumentUploadService` -> `documentUploadService`
- `SmartStoreConfigurationRepository` -> `smartStoreConfigurationRepository`
- `SplitFunctionalityService` -> `splitFunctionalityService`
- `RestTemplate` -> `restTemplate`
- `SequenceDao` -> `sequenceDao`
- `OcrProjectRepository` -> `ocrProjectRepository`
- `SocrRequestDataRepository` -> `socrRequestDataRepository`
- `SOCRResponseRepository` -> `socrResponseRepository`
- `S1InvoiceBufferRepository` -> `s1invoiceBufferRepository`
- `S1PurchaseOrderRepository` -> `s1purchaseOrderRepository`
- `S1InvoiceTypeRepository` -> `s1InvoiceTypeRepository`
- `FormRecognizerService` -> `formRecognizerService`
- `S1CompanyCodeRepository` -> `s1CompanyCodeRepository`
- `S1RemitToAddressRepository` -> `s1RemitToAddressRepository`
- `LicenseConfigRepository` -> `licenseConfigRepository`
- `S1CostCenterRepository` -> `s1CostCenterRepository`
- `S1GlAccountRepository` -> `s1GlAccountRepository`
- `S1ExpenseTypeRepository` -> `s1ExpenseTypeRepository`
- `S1UserRepository` -> `s1UserRepository`

**Configuration Values:**

- `{'key': '${tempFilePath}', 'field': 'tempFilePath'}`
- `{'key': '${socrTempFilePath}', 'field': 'socrTempFilePath'}`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `String` | `updateOCRInvoices` | `-` |
| `LineItems` | `getLineItemWithHighestAmount` | `List<LineItems> invoiceItems` |
| `void` | `mappingXMLTagsTOInvoiceFields` | `String invBuffId` |
| `void` | `updateInitInvoices` | `-` |
| `void` | `updateInvoicesLineLevel` | `Long id` |
| `void` | `updateNewInvoices` | `-` |

---

### RestBasedProcessor

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `RestBasedAttachmentProcessor` | `restBasedAttachmentProcessor` |
| `ExceptionLogService` | `exceptionLogService` |

**Dependencies (Injected):**

- `RestBasedAttachmentProcessor` -> `restBasedAttachmentProcessor`
- `ExceptionLogService` -> `exceptionLogService`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `JsonResponse` | `processDocument` | `Channels channel, int executionMode, MultipartFile invoice, MultipartFile metaFile` |
| `void` | `process` | `Channels channel, int executionMode, CustomDTO data` |

---

### SchedularService

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `ExceptionLogService` | `exceptionLogService` |
| `S1InvoiceBufferRepository` | `s1InvoiceBufferRepository` |
| `S1PurchaseOrderRepository` | `s1PurchaseOrderRepository` |
| `S1SupplierRepository` | `s1SupplierRepository` |
| `VendorRepository` | `vendorRepository` |
| `RestTemplate` | `restTemplate` |
| `VectorDocumentsRepository` | `vectorDocumentsRepository` |
| `String` | `s1SyncPath` |
| `boolean` | `s1Sync` |
| `AzureOpenAiService` | `azureOpenAiService` |
| `SpringJobRepository` | `springJobRepository` |
| `SpringJobLogRepository` | `springJobLogRepository` |
| `S1CommonDao` | `commonDao` |
| `S1InvoiceRepository` | `s1InvoiceRepository` |
| `ChannelRepository` | `channelRepository` |
| `MultipartReadEmailService` | `multipartReadEmailService` |
| `InvoiceBufferService` | `invoiceBufferService` |

**Dependencies (Injected):**

- `ExceptionLogService` -> `exceptionLogService`
- `S1InvoiceBufferRepository` -> `s1InvoiceBufferRepository`
- `S1PurchaseOrderRepository` -> `s1PurchaseOrderRepository`
- `S1SupplierRepository` -> `s1SupplierRepository`
- `VendorRepository` -> `vendorRepository`
- `RestTemplate` -> `restTemplate`
- `VectorDocumentsRepository` -> `vectorDocumentsRepository`
- `AzureOpenAiService` -> `azureOpenAiService`
- `SpringJobRepository` -> `springJobRepository`
- `SpringJobLogRepository` -> `springJobLogRepository`
- `S1CommonDao` -> `commonDao`
- `S1InvoiceRepository` -> `s1InvoiceRepository`
- `ChannelRepository` -> `channelRepository`
- `MultipartReadEmailService` -> `multipartReadEmailService`
- `InvoiceBufferService` -> `invoiceBufferService`

**Configuration Values:**

- `{'key': '${s1SyncPath}', 'field': 's1SyncPath'}`
- `{'key': '${s1Sync}', 'field': 's1Sync'}`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `String` | `updateOCRCompletedInvoices` | `-` |
| `JsonResponse` | `getPoSync` | `-` |
| `JsonResponse` | `getVendorSync` | `-` |
| `void` | `migrateData` | `Vendor vendor` |
| `String` | `trainInvoices` | `-` |

---

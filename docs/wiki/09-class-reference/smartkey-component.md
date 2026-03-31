# Package: `com.smartdocs.smartkey.component`

_SmartKey email/file reading components_

**Classes:** 9

## Class Index

| # | Class | Type | Methods | Dependencies | Fields |
|---|-------|------|---------|-------------|--------|
| 1 | [`Base64ReadEmailService`](#base64reademailservice) | class | 2 | 10 | 10 |
| 2 | [`BasicEmailProcessor`](#basicemailprocessor) | class | 2 | 9 | 9 |
| 3 | [`FTPReadAttachmentProcessor`](#ftpreadattachmentprocessor) | class | 1 | 4 | 4 |
| 4 | [`GraphEmailProcessor`](#graphemailprocessor) | class | 1 | 7 | 7 |
| 5 | [`LocalFileAttachmentProcessor`](#localfileattachmentprocessor) | class | 1 | 7 | 7 |
| 6 | [`MultipartGraphReadEmailService`](#multipartgraphreademailservice) | class | 1 | 7 | 8 |
| 7 | [`MultipartReadEmailService`](#multipartreademailservice) | class | 6 | 13 | 13 |
| 8 | [`OauthEmailProcessor`](#oauthemailprocessor) | class | 3 | 9 | 9 |
| 9 | [`RestBasedAttachmentProcessor`](#restbasedattachmentprocessor) | class | 3 | 11 | 11 |

---

## Class Details

### Base64ReadEmailService

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `InvoiceBufferLogRepository` | `invoiceBufferLogRepository` |
| `InvoiceBufferService` | `invoiceBufferService` |
| `ChannelLogRepository` | `channelLogRepository` |
| `SendEmailService` | `sendEmailService` |
| `UploadFilesToSmartStoreService` | `uploadFilesToSmartStoreService` |
| `SequenceDao` | `sequenceDao` |
| `ChannelExecutionLogRepository` | `channelExLogRepository` |
| `S1InvoiceBufferRepository` | `invoiceBufferRepository` |
| `ExceptionLogService` | `exceptionLogService` |
| `ConsumedInvoicePagesRepository` | `consumedInvoicePagesRepository` |

**Dependencies (Injected):**

- `InvoiceBufferLogRepository` -> `invoiceBufferLogRepository`
- `InvoiceBufferService` -> `invoiceBufferService`
- `ChannelLogRepository` -> `channelLogRepository`
- `SendEmailService` -> `sendEmailService`
- `UploadFilesToSmartStoreService` -> `uploadFilesToSmartStoreService`
- `SequenceDao` -> `sequenceDao`
- `ChannelExecutionLogRepository` -> `channelExLogRepository`
- `S1InvoiceBufferRepository` -> `invoiceBufferRepository`
- `ExceptionLogService` -> `exceptionLogService`
- `ConsumedInvoicePagesRepository` -> `consumedInvoicePagesRepository`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `JsonResponse` | `processBase64EmailAttachment` | `Message msg, Channels channel, String invoiceStatus, String emailBody,    String from, String subject, int totalMultipart, String txIda, DocumentHelper email, ChannelLog channelLog, ChannelExecutionLog exlog, String htmlBody` |
| `void` | `sendSucessEmailToInitiator` | `Channels channel, String from, String subject, String fileName, Long requestId, String bufferId,    String msgId` |

---

### BasicEmailProcessor

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `ChannelLogRepository` | `channelLogRepository` |
| `UploadFilesToSmartStoreService` | `uploadFilesToSmartStoreService` |
| `MultipartReadEmailService` | `multipartReadEmailService` |
| `ChannelExecutionLogRepository` | `channelExLogRepository` |
| `ExceptionLogService` | `exceptionLogService` |
| `AlertLogRepository` | `alertLogRepository` |
| `ChannelRepository` | `channelRepository` |
| `SendEmailService` | `sendEmailService` |
| `Base64ReadEmailService` | `base64ReadEmailService` |

**Dependencies (Injected):**

- `ChannelLogRepository` -> `channelLogRepository`
- `UploadFilesToSmartStoreService` -> `uploadFilesToSmartStoreService`
- `MultipartReadEmailService` -> `multipartReadEmailService`
- `ChannelExecutionLogRepository` -> `channelExLogRepository`
- `ExceptionLogService` -> `exceptionLogService`
- `AlertLogRepository` -> `alertLogRepository`
- `ChannelRepository` -> `channelRepository`
- `SendEmailService` -> `sendEmailService`
- `Base64ReadEmailService` -> `base64ReadEmailService`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `boolean` | `readEmail` | `Channels channel, int executionMode` |
| `Store` | `authentication` | `ChannelImapConfig imapConfig` |

---

### FTPReadAttachmentProcessor

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `ChannelExecutionLogRepository` | `channelExecutionLogRepository` |
| `FtpScannerService` | `ftpScannerService` |
| `FtpNonScannerService` | `ftpNonScannerService` |
| `ExceptionLogService` | `exceptionLogService` |

**Dependencies (Injected):**

- `ChannelExecutionLogRepository` -> `channelExecutionLogRepository`
- `FtpScannerService` -> `ftpScannerService`
- `FtpNonScannerService` -> `ftpNonScannerService`
- `ExceptionLogService` -> `exceptionLogService`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `void` | `readFile` | `Channels channels, int executionMode` |

---

### GraphEmailProcessor

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `ChannelLogRepository` | `channelLogRepository` |
| `MultipartGraphReadEmailService` | `multipartGraphReadEmailService` |
| `ChannelRepository` | `channelRepository` |
| `ChannelExecutionLogRepository` | `channelExecutionLogRepository` |
| `AlertLogRepository` | `alertLogRepository` |
| `UploadFilesToSmartStoreService` | `uploadFilesToSmartStoreService` |
| `ExceptionLogService` | `exceptionLogService` |

**Dependencies (Injected):**

- `ChannelLogRepository` -> `channelLogRepository`
- `MultipartGraphReadEmailService` -> `multipartGraphReadEmailService`
- `ChannelRepository` -> `channelRepository`
- `ChannelExecutionLogRepository` -> `channelExecutionLogRepository`
- `AlertLogRepository` -> `alertLogRepository`
- `UploadFilesToSmartStoreService` -> `uploadFilesToSmartStoreService`
- `ExceptionLogService` -> `exceptionLogService`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `boolean` | `readEmail` | `Channels channel,OAuthClientConfig oauthClient,int executionMode` |

---

### LocalFileAttachmentProcessor

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `ChannelExecutionLogRepository` | `channelExecutionLogRepository` |
| `LocalScannerService` | `localScannerService` |
| `LocalNonScannerService` | `localNonScannerService` |
| `FileLogsRepository` | `fileLogsRepository` |
| `ExceptionLogService` | `exceptionLogService` |
| `FailedFileRepo` | `failedFileRepo` |
| `LocalFileMovingUtil` | `localFileMovingUtil` |

**Dependencies (Injected):**

- `ChannelExecutionLogRepository` -> `channelExecutionLogRepository`
- `LocalScannerService` -> `localScannerService`
- `LocalNonScannerService` -> `localNonScannerService`
- `FileLogsRepository` -> `fileLogsRepository`
- `ExceptionLogService` -> `exceptionLogService`
- `FailedFileRepo` -> `failedFileRepo`
- `LocalFileMovingUtil` -> `localFileMovingUtil`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `void` | `readFile` | `Channels channel, int executionMode` |

---

### MultipartGraphReadEmailService

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `tempFilePath` |
| `GraphAPIUrlService` | `graphAPIUrlService` |
| `InvoiceBufferRepository` | `invoiceBufferRepository` |
| `UploadFilesToSmartStoreService` | `uploadFilesToSmartStoreService` |
| `ChannelLogRepository` | `channelLogRepository` |
| `SequenceDao` | `sequenceDao` |
| `InvoiceBufferLogRepository` | `invoiceBufferLogRepository` |
| `ExceptionLogService` | `exceptionLogService` |

**Dependencies (Injected):**

- `GraphAPIUrlService` -> `graphAPIUrlService`
- `InvoiceBufferRepository` -> `invoiceBufferRepository`
- `UploadFilesToSmartStoreService` -> `uploadFilesToSmartStoreService`
- `ChannelLogRepository` -> `channelLogRepository`
- `SequenceDao` -> `sequenceDao`
- `InvoiceBufferLogRepository` -> `invoiceBufferLogRepository`
- `ExceptionLogService` -> `exceptionLogService`

**Configuration Values:**

- `{'key': '${tempFilePath}', 'field': 'tempFilePath'}`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `void` | `processMultipartAttachmentGraph` | `String txIda,String accessToken, com.microsoft.graph.models.Message message,    List<Attachment> attachmnet, Channels channel, String invoiceStatus, String emailBody, String from,    String primaryDoc, boolean isJunk, String subject, DocumentHelper email` |

---

### MultipartReadEmailService

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `InvoiceBufferService` | `invoiceBufferService` |
| `UploadFilesToSmartStoreService` | `uploadFilesToSmartStoreService` |
| `InvoiceBufferLogRepository` | `invoiceBufferLogRepository` |
| `ChannelLogRepository` | `channelLogRepository` |
| `SequenceDao` | `sequenceDao` |
| `SendEmailService` | `sendEmailService` |
| `MetaDataConfigRepository` | `metaDataConfigRepository` |
| `DocIdGenerationLogicUtil` | `docIdGenerationLogicUtil` |
| `S1InvoiceBufferRepository` | `invoiceBufferRepository` |
| `ExceptionLogService` | `exceptionLogService` |
| `S1PurchaseOrderRepository` | `purchaseOrderRepository` |
| `ChannelExecutionLogRepository` | `channelExLogRepository` |
| `ConsumedInvoicePagesRepository` | `consumedInvoicePagesRepository` |

**Dependencies (Injected):**

- `InvoiceBufferService` -> `invoiceBufferService`
- `UploadFilesToSmartStoreService` -> `uploadFilesToSmartStoreService`
- `InvoiceBufferLogRepository` -> `invoiceBufferLogRepository`
- `ChannelLogRepository` -> `channelLogRepository`
- `SequenceDao` -> `sequenceDao`
- `SendEmailService` -> `sendEmailService`
- `MetaDataConfigRepository` -> `metaDataConfigRepository`
- `DocIdGenerationLogicUtil` -> `docIdGenerationLogicUtil`
- `S1InvoiceBufferRepository` -> `invoiceBufferRepository`
- `ExceptionLogService` -> `exceptionLogService`
- `S1PurchaseOrderRepository` -> `purchaseOrderRepository`
- `ChannelExecutionLogRepository` -> `channelExLogRepository`
- `ConsumedInvoicePagesRepository` -> `consumedInvoicePagesRepository`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `void` | `processMultipartAttachment` | `String txIda, Message msg, DocumentHelper email, Channels channel,    String emailBody, String from, String to, int totalAttachments, int totalMultipart, String invoiceStatus,    String subject, ChannelLog channelLog, ChannelExecutionLog exlog, String htmlBody` |
| `void` | `dataDerivation` | `Channels channel, String emailBody, Message msg, String from, InvoiceBuffer invbuffer` |
| `int` | `getPdfPageCount` | `String fileName, InputStream inputStream` |
| `void` | `sendSucessEmailToInitiator` | `Channels channel, String from, String subject, String fileName,    Long requestId, String bufferId, String msgId` |
| `JsonResponse` | `processSftpAttachment` | `String targetFile, Map<String, String> listOfFiles, Channels channels,    ChannelFtpConfig ftpConfig, String invoiceStatus, int totalAttachments,    ChannelSftp channelSftp, boolean isJunk, String primaryDoc,    String logTxId, List<String> metadataFiles, boolean isScanned, ChannelExecutionLog exlog` |
| `String` | `convertInputStreamToString` | `InputStream inputStream` |

---

### OauthEmailProcessor

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `ChannelLogRepository` | `channelLogRepository` |
| `ChannelRepository` | `channelRepository` |
| `MultipartReadEmailService` | `multipartReadEmailService` |
| `UploadFilesToSmartStoreService` | `uploadFilesToSmartStoreService` |
| `ChannelExecutionLogRepository` | `channelExLogRepository` |
| `SendEmailService` | `sendEmailService` |
| `AlertLogRepository` | `alertLogRepository` |
| `ExceptionLogService` | `exceptionLogService` |
| `Base64ReadEmailService` | `base64ReadEmailService` |

**Dependencies (Injected):**

- `ChannelLogRepository` -> `channelLogRepository`
- `ChannelRepository` -> `channelRepository`
- `MultipartReadEmailService` -> `multipartReadEmailService`
- `UploadFilesToSmartStoreService` -> `uploadFilesToSmartStoreService`
- `ChannelExecutionLogRepository` -> `channelExLogRepository`
- `SendEmailService` -> `sendEmailService`
- `AlertLogRepository` -> `alertLogRepository`
- `ExceptionLogService` -> `exceptionLogService`
- `Base64ReadEmailService` -> `base64ReadEmailService`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `boolean` | `readEmail` | `Channels channel,OAuthClientConfig oauthClient,int executionMode` |
| `Store` | `oauthAuthentication` | `Channels channel,ChannelImapConfig imapConfig,OAuthClientConfig oauthClient` |
| `boolean` | `testMailRead` | `Channels channel, OAuthClientConfig oauthClient` |

---

### RestBasedAttachmentProcessor

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `UploadFilesToSmartStoreService` | `uploadFilesToSmartStoreService` |
| `ChannelRepository` | `channelRepository` |
| `ChannelExecutionLogRepository` | `channelExLogRepository` |
| `InvoiceBufferRepository` | `invoiceBufferRepository` |
| `InvoiceBufferLogRepository` | `invoiceBufferLogRepository` |
| `ChannelLogRepository` | `channelLogRepository` |
| `ExceptionLogService` | `exceptionLogService` |
| `MetaDataConfigRepository` | `metaDataConfigRepository` |
| `InvoiceBufferService` | `invoiceBufferService` |
| `S1InvoiceBufferRepository` | `s1InvoiceBufferRepository` |
| `SequenceDao` | `sequenceDao` |

**Dependencies (Injected):**

- `UploadFilesToSmartStoreService` -> `uploadFilesToSmartStoreService`
- `ChannelRepository` -> `channelRepository`
- `ChannelExecutionLogRepository` -> `channelExLogRepository`
- `InvoiceBufferRepository` -> `invoiceBufferRepository`
- `InvoiceBufferLogRepository` -> `invoiceBufferLogRepository`
- `ChannelLogRepository` -> `channelLogRepository`
- `ExceptionLogService` -> `exceptionLogService`
- `MetaDataConfigRepository` -> `metaDataConfigRepository`
- `InvoiceBufferService` -> `invoiceBufferService`
- `S1InvoiceBufferRepository` -> `s1InvoiceBufferRepository`
- `SequenceDao` -> `sequenceDao`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `JsonResponse` | `readFile` | `Channels channel, int executionMode, MultipartFile invoiceFile, MultipartFile metaFile` |
| `String` | `convertInputStreamToString` | `InputStream inputStream` |
| `JsonResponse` | `readFile` | `Channels channel, int executionMode, CustomDTO data` |

---

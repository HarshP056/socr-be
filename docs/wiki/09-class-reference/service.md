# Package: `com.smartdocs.service`

_Core application services (email, OCR engines)_

**Classes:** 4

## Class Index

| # | Class | Type | Methods | Dependencies | Fields |
|---|-------|------|---------|-------------|--------|
| 1 | [`AbbyService`](#abbyservice) | class | 11 | 2 | 2 |
| 2 | [`OauthEmailService`](#oauthemailservice) | class | 1 | 2 | 2 |
| 3 | [`SendEmailService`](#sendemailservice) | class | 14 | 5 | 5 |
| 4 | [`TestService`](#testservice) | class | 9 | 1 | 1 |

---

## Class Details

### AbbyService

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `SequenceDao` | `sequenceDao` |
| `LicenseConfigRepository` | `licenseConfigRepository` |

**Dependencies (Injected):**

- `SequenceDao` -> `sequenceDao`
- `LicenseConfigRepository` -> `licenseConfigRepository`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `String` | `opensession` | `OcrProject ocrProject, byte[] bytes, String fileName, InvoiceBuffer invbuffer` |
| `String` | `openproject` | `OcrProject ocrProject, byte[] bytes, String fileName, String sessionId,    InvoiceBuffer invbuffer` |
| `String` | `addnewbatch` | `OcrProject ocrProject, byte[] bytes, String fileName, String sessionId,    InvoiceBuffer invbuffer` |
| `String` | `openbatch` | `String auth, String host, String serverUrl, byte[] bytes, String fileName, String sessionId,    String batchId` |
| `String` | `addNewImage` | `String auth, String host, String serverUrl, byte[] bytes, String fileName,    String sessionId, String batchId` |
| `String` | `closebatch` | `String auth, String host, String serverUrl, String sessionId, String batchId` |
| `String` | `processbatch` | `String auth, String host, String serverUrl, String sessionId, String batchId` |
| `String` | `getqueues` | `String auth, String host, String serverUrl, String sessionId, String batchId` |
| `String` | `getbatch` | `String auth, String host, String serverUrl, String batchId` |
| `String` | `getdocuments` | `String auth,String host,String serverUrl,String sessionId, String batchId` |
| `String` | `loaddocumentresult` | `String auth,String host,String serverUrl,String sessionId, String batchId,String docId` |

---

### OauthEmailService

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `ExceptionLogService` | `exceptionLogService` |
| `ChannelRepository` | `channelRepository` |

**Dependencies (Injected):**

- `ExceptionLogService` -> `exceptionLogService`
- `ChannelRepository` -> `channelRepository`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `boolean` | `sendMail` | `String body, Channels channel, ChannelImapConfig imapConfig, EmailDto email, ChannelOauthConfig oAuthConfig,    OAuthClientConfig oAuthClientConfig` |

---

### SendEmailService

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `OauthEmailService` | `oauthEmailService` |
| `EmailTemplatesRepository` | `emailTemplatesRepository` |
| `NotificationLogRepository` | `notificationLogRepository` |
| `AdminEmailConfigRepository` | `adminEmailConfigRepository` |
| `InvoiceBufferDao` | `invoiceBufferDao` |

**Dependencies (Injected):**

- `OauthEmailService` -> `oauthEmailService`
- `EmailTemplatesRepository` -> `emailTemplatesRepository`
- `NotificationLogRepository` -> `notificationLogRepository`
- `AdminEmailConfigRepository` -> `adminEmailConfigRepository`
- `InvoiceBufferDao` -> `invoiceBufferDao`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `void` | `sendSuccessNotification` | `String docId, String toRecipient, String subject, Channels channel,    OAuthClientConfig oauthClient` |
| `void` | `sendNoAttachmentEmail` | `Channels channel, String id, String toReceipent, String subject, String bufferId, String msgId` |
| `void` | `sendPOValidationEmail` | `Channels channel, String id, String toReceipent, String subject, String bufferId, String msgId` |
| `void` | `sendNonSupportedFileEmail` | `Channels channel, String id, String toReceipent, String subject, String fileName, String bufferId,    String msgId` |
| `void` | `sendFileSizeExceededEmail` | `Channels channel, String id, String toReceipent, String subject, String filename,long filesize,     String bufferId, String msgId` |
| `void` | `sendSucessEmailToInitiator` | `Channels channel, String id, String toReceipent, String subject, String filename, Long requestId,    String bufferId, String msgId` |
| `PasswordAuthentication` | `getPasswordAuthentication` | `-` |
| `void` | `sendLicenseExhaustedEmail` | `String type, LicenseConfig licenseConfig, AdminEmailConfig adminEmailConfig` |
| `PasswordAuthentication` | `getPasswordAuthentication` | `-` |
| `PasswordAuthentication` | `getPasswordAuthentication` | `-` |
| `void` | `sendAlertLicenseEmail` | `EmailTemplates emailTemplates, LicenseConfig licenseConfig, AdminEmailConfig adminEmailConfig` |
| `void` | `notifyToSupportTeamIfAnyInvoiceGotStuck` | `List<InvoiceBuffer> invoiceBuffers` |
| `void` | `sendSmartStoreFailedAlert` | `LicenseConfig licenseConfig, EmailTemplates emailTemplates, AdminEmailConfig adminEmailConfig` |
| `PasswordAuthentication` | `getPasswordAuthentication` | `-` |

---

### TestService

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `ExceptionLogService` | `exceptionLogService` |

**Dependencies (Injected):**

- `ExceptionLogService` -> `exceptionLogService`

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

# Package: `com.smartdocs.document.service`

_Document upload and storage services_

**Classes:** 4

## Class Index

| # | Class | Type | Methods | Dependencies | Fields |
|---|-------|------|---------|-------------|--------|
| 1 | [`DocumentUploadService`](#documentuploadservice) | class | 5 | 1 | 1 |
| 2 | [`GraphAPIUrlService`](#graphapiurlservice) | class | 3 | 1 | 2 |
| 3 | [`SplitFunctionalityService`](#splitfunctionalityservice) | class | 1 | 1 | 1 |
| 4 | [`UploadFilesToSmartStoreService`](#uploadfilestosmartstoreservice) | class | 15 | 7 | 8 |

---

## Class Details

### DocumentUploadService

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
| `String` | `buildURL` | `SmartStoreConfiguration smartStoreConfiguration, String documentId, String method,    String fileName` |
| `String` | `convertLocalTimeToUTCPlus` | `int minuts` |
| `Date` | `addHoursToJavaUtilDate` | `Date date, int minuts` |
| `String` | `getFileExtension` | `String fileName` |
| `String` | `buildURL` | `SmartStoreConfiguration smartStoreConfiguration, String documentId, String method` |

---

### GraphAPIUrlService

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `graphUrl` |
| `ExceptionLogService` | `exceptionLogService` |

**Dependencies (Injected):**

- `ExceptionLogService` -> `exceptionLogService`

**Configuration Values:**

- `{'key': '${microsoft.graph.url}', 'field': 'graphUrl'}`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `InputStream` | `getAttachmentValue` | `String attachmentId, String accessToken, String mailId` |
| `void` | `updateMessageAsRead` | `String accessToken, String messageId` |
| `void` | `moveMessage` | `String accessToken, String messageId` |

---

### SplitFunctionalityService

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
| `byte[]` | `splitPDF` | `byte[] b, Long pageSplitCount` |

---

### UploadFilesToSmartStoreService

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `tempFilePath` |
| `SmartStoreConfigurationRepository` | `smartStoreConfigurationRepository` |
| `DocumentUploadService` | `documentUploadService` |
| `SendEmailService` | `sendEmailService` |
| `LicenseConfigRepository` | `licenseConfigRepository` |
| `EmailTemplatesRepository` | `emailTemplatesRepository` |
| `ExceptionLogService` | `exceptionLogService` |
| `AdminEmailConfigRepository` | `adminEmailConfigRepository` |

**Dependencies (Injected):**

- `SmartStoreConfigurationRepository` -> `smartStoreConfigurationRepository`
- `DocumentUploadService` -> `documentUploadService`
- `SendEmailService` -> `sendEmailService`
- `LicenseConfigRepository` -> `licenseConfigRepository`
- `EmailTemplatesRepository` -> `emailTemplatesRepository`
- `ExceptionLogService` -> `exceptionLogService`
- `AdminEmailConfigRepository` -> `adminEmailConfigRepository`

**Configuration Values:**

- `{'key': '${tempFilePath}', 'field': 'tempFilePath'}`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `byte[]` | `getOutlookMessage` | `String accessToken, String msgId` |
| `DocumentHelper` | `uploadMimeBodyPartToSmartStore` | `String systemId,String fileId, String fileName, InputStream inputStream, Message msg` |
| `int` | `uploadMimeBodyPartFile` | `String url, InputStream inputStream, String conenttype, Message msg` |
| `DocumentHelper` | `uploadMimeBodyPartToSmartStore` | `String systemId,String fileId, String fileName, MimeBodyPart part, Message msg` |
| `int` | `uploadMimeBodyPartFile` | `String url, MimeBodyPart part, String conenttype, Message msg` |
| `int` | `uploadFile` | `String url, ByteArrayOutputStream in, String conenttype` |
| `DocumentHelper` | `uploadFile` | `String systemId,MultipartFile file` |
| `DocumentHelper` | `uploadHtmlFileBytesToSmartStore` | `String systemId,String fileId, String fileName, byte[] mimeByte` |
| `DocumentHelper` | `uploadMimeBodyPartToSmartStore` | `String systemId,String fileName, byte[] b` |
| `DocumentHelper` | `uploadEmlToSmartStore` | `String systemId,String fileId, Message msg, String fileName` |
| `DocumentHelper` | `uploadIPtoSS` | `String systemId,String fileId, String fileName, byte[] bytes` |
| `DocumentHelper` | `uploadSupportingDoctoSS` | `String systemId,String fileId, String fileName, byte[] bytes` |
| `DocumentHelper` | `uploadSupportingMimeBodyPartToSmartStore` | `String systemId,String fileId, String fileName, MimeBodyPart part, Message msg` |
| `DocumentHelper` | `uploadFile` | `String systemId,String fileName, MultipartFile file` |
| `DocumentHelper` | `uploadMimeBodyPart` | `String systemId,String fileName, byte[] b` |

---

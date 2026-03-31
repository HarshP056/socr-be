# Package: `com.smartdocs.service.util`

_Utility services (encryption, Excel, file ops)_

**Classes:** 11

## Class Index

| # | Class | Type | Methods | Dependencies | Fields |
|---|-------|------|---------|-------------|--------|
| 1 | [`DocIdGenerationLogicUtil`](#docidgenerationlogicutil) | class | 2 | 2 | 2 |
| 2 | [`EncryptionDecryption`](#encryptiondecryption) | class | 4 | 0 | 0 |
| 3 | [`ExcelGeneratorService`](#excelgeneratorservice) | class | 2 | 6 | 6 |
| 4 | [`FileMovingUtil`](#filemovingutil) | class | 12 | 1 | 1 |
| 5 | [`GeneralUtil`](#generalutil) | class | 19 | 0 | 0 |
| 6 | [`HttpClientUtil`](#httpclientutil) | class | 2 | 0 | 0 |
| 7 | [`HttpReqRespUtils`](#httpreqresputils) | class | 1 | 0 | 0 |
| 8 | [`LocalFileMovingUtil`](#localfilemovingutil) | class | 7 | 1 | 1 |
| 9 | [`Mapper`](#mapper) | class | 4 | 0 | 0 |
| 10 | [`OCRXmlUtil`](#ocrxmlutil) | class | 3 | 0 | 0 |
| 11 | [`RSAUtil`](#rsautil) | class | 2 | 0 | 0 |

---

## Class Details

### DocIdGenerationLogicUtil

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `LogicalSystemRepository` | `logicalSystemRepository` |
| `SequenceDao` | `sequenceDao` |

**Dependencies (Injected):**

- `LogicalSystemRepository` -> `logicalSystemRepository`
- `SequenceDao` -> `sequenceDao`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `long` | `getDocId` | `Channels channel, String subject, ZonedDateTime date` |
| `String` | `getFiscalYear` | `ZonedDateTime zdt` |

---

### EncryptionDecryption

**Type:** `class`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `void` | `setEncryptionSecret` | `String encryptionSecret` |
| `void` | `setKey` | `String myKey` |
| `String` | `encrypt` | `String strToEncrypt` |
| `String` | `decrypt` | `final String strToDecrypt` |

---

### ExcelGeneratorService

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `OcrProjectDao` | `ocrProjectDao` |
| `EmailTemplatesDao` | `emailTemplatesDao` |
| `MetaDataConfigDao` | `metaDataConfigDao` |
| `SequenceDao` | `sequenceDao` |
| `OcrProjectRepository` | `ocrProjectRepository` |
| `EmailTemplatesRepository` | `emailTemplatesRepository` |

**Dependencies (Injected):**

- `OcrProjectDao` -> `ocrProjectDao`
- `EmailTemplatesDao` -> `emailTemplatesDao`
- `MetaDataConfigDao` -> `metaDataConfigDao`
- `SequenceDao` -> `sequenceDao`
- `OcrProjectRepository` -> `ocrProjectRepository`
- `EmailTemplatesRepository` -> `emailTemplatesRepository`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `JsonResponse` | `convertExcelDataToOCRProject` | `InputStream inputStream` |
| `JsonResponse` | `convertExcelDataToEmailTemplates` | `InputStream inputStream` |

---

### FileMovingUtil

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
| `void` | `moveFileToFailedFolder` | `String invoiceInputFolder, String processedFolder, String targetFile, String extension` |
| `boolean` | `moveFileToFolder` | `String invoiceInputFolder, String processedFolder, String targetFile, String failedFolder` |
| `void` | `moveMetaFileToFolder` | `String invoiceInputFolder, String processedFolder, String targetFile` |
| `void` | `moveSupportingFileToFolder` | `String source, String dest, String targetFile` |
| `boolean` | `fileExists` | `String sourcePath` |
| `boolean` | `processInputFiles` | `String targetFile, ChannelFtpConfig ftpConfig, Channels channels` |
| `void` | `createFolderIfNotExist` | `String destPath` |
| `void` | `processMetadataFiles` | `String targetFile, ChannelFtpConfig ftpConfig` |
| `void` | `processTargetSupportingFile` | `String targetFile, ChannelFtpConfig ftpConfig` |
| `void` | `processTargetSupportingFileNotExist` | `String targetFile,ChannelFtpConfig ftpConfig` |
| `void` | `processFailedInputFiles` | `String targetFile, ChannelFtpConfig ftpConfig, String extension` |
| `void` | `processFailedMetaFiles` | `String targetFile, ChannelFtpConfig ftpConfig` |

---

### GeneralUtil

**Type:** `class`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `Pageable` | `getSortPageRequest` | `String orderBy, int pageIndex, int size` |
| `String` | `base64Encode` | `String plainText` |
| `boolean` | `isValidPassword` | `String password` |
| `String` | `base64Decode` | `String encodedText` |
| `String` | `regexMatchCaseInsencitive` | `String regex,String in` |
| `String` | `regexMatch` | `String regex,String in` |
| `ZonedDateTime` | `getFromDate` | `String fromDateStr, String clientTz` |
| `ZonedDateTime` | `getToDate` | `String toDateStr, String clientTz` |
| `String` | `dateFormatter` | `ZonedDateTime date` |
| `String` | `timeFormatter` | `ZonedDateTime date` |
| `String` | `dateFormatterWithoutZone` | `ZonedDateTime date` |
| `ZonedDateTime` | `formatStringDatetoZoneDate` | `String date,String format, Channels channel` |
| `String` | `formatDateFromFormatedStringtoSAPCompaitable` | `String dateStr` |
| `ZonedDateTime` | `longSAPStringtoZonedDateTimeEDT` | `String date,String time` |
| `ZonedDateTime` | `longSAPStringtoZonedDateTime` | `String date` |
| `ZonedDateTime` | `scannerStringtoZonedDateTime` | `String date` |
| `ZonedDateTime` | `scannerStringtoZonedDateTime` | `String date, String time` |
| `String` | `formatDateToString` | `LocalDate date, String format` |
| `String` | `formatDateToString` | `String date, String format` |

---

### HttpClientUtil

**Type:** `class`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `HttpResponse` | `executeGet` | `HttpGet httpGet` |
| `CloseableHttpResponse` | `executePost` | `HttpPost request` |

---

### HttpReqRespUtils

**Type:** `class`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `String` | `getClientIpAddressIfServletRequestExist` | `-` |

---

### LocalFileMovingUtil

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
| `boolean` | `processInputFiles` | `String targetFile, ChannelFtpConfig ftpConfig, Channels channels` |
| `void` | `createFolderIfNotExist` | `String destPath` |
| `void` | `processFailedInputFiles` | `String targetFile, ChannelFtpConfig ftpConfig, String extension` |
| `void` | `processMetadataFiles` | `String targetFile, ChannelFtpConfig ftpConfig` |
| `void` | `processFailedMetaFiles` | `String targetFile, ChannelFtpConfig ftpConfig` |
| `void` | `processTargetSupportingFile` | `String targetFile, ChannelFtpConfig ftpConfig` |
| `void` | `processTargetSupportingFileNotExist` | `String targetFile, ChannelFtpConfig ftpConfig` |

---

### Mapper

**Type:** `class`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `Mapper` | `getInstance` | `-` |
| `Vendor` | `convertXmlToSupplier` | `String logicalSystem, SupplierData xml` |
| `List<RemitToAddress>` | `getRemitToAddressXmlToSupplier` | `String logicalSystem, SupplierData xml` |
| `PurchaseOrder` | `convertPODataXMLToPurchaseOrder` | `PurchaseOrderData xml, String logicalSystem` |

---

### OCRXmlUtil

**Type:** `class`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `void` | `getOcrMappedDataItem` | `List<JsonData> jsonList,String response` |
| `Map<String,String>` | `getOcrMappedDataForHeaderItem` | `String response` |
| `Document` | `convertStringToDocument` | `String xmlStr` |

---

### RSAUtil

**Type:** `class`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `String` | `encryptMessage` | `String plainText, String publickey` |
| `Key` | `loadPublicKey` | `String stored` |

---

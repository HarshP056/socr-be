# Package: `com.smartdocs.dto.model`

**Classes:** 25

## Class Index

| # | Class | Type | Methods | Dependencies | Fields |
|---|-------|------|---------|-------------|--------|
| 1 | [`AICriteriaDto`](#aicriteriadto) | class | 0 | 0 | 2 |
| 2 | [`ApplicationDto`](#applicationdto) | class | 0 | 0 | 7 |
| 3 | [`ChannelDto`](#channeldto) | class | 0 | 0 | 30 |
| 4 | [`ChannelHeaderDto`](#channelheaderdto) | class | 0 | 0 | 13 |
| 5 | [`ChannelOauthConfigDto`](#channeloauthconfigdto) | class | 0 | 0 | 8 |
| 6 | [`DocIdRangeDto`](#docidrangedto) | class | 0 | 0 | 4 |
| 7 | [`EmailClassificationsDto`](#emailclassificationsdto) | class | 0 | 0 | 4 |
| 8 | [`EmailDto`](#emaildto) | class | 0 | 0 | 11 |
| 9 | [`EmailTemplatesDto`](#emailtemplatesdto) | class | 0 | 0 | 6 |
| 10 | [`InvoiceBufferDto`](#invoicebufferdto) | class | 0 | 0 | 30 |
| 11 | [`LicenseConfigDto`](#licenseconfigdto) | class | 0 | 0 | 5 |
| 12 | [`LogicalSystemDto`](#logicalsystemdto) | class | 0 | 0 | 8 |
| 13 | [`MetaDataConfigDto`](#metadataconfigdto) | class | 0 | 0 | 3 |
| 14 | [`OAuthClientConfigDetailDto`](#oauthclientconfigdetaildto) | class | 0 | 0 | 3 |
| 15 | [`OAuthClientConfigDto`](#oauthclientconfigdto) | class | 0 | 0 | 9 |
| 16 | [`OauthState`](#oauthstate) | class | 0 | 0 | 2 |
| 17 | [`OcrOptionValue`](#ocroptionvalue) | class | 4 | 0 | 2 |
| 18 | [`RegionDto`](#regiondto) | class | 0 | 0 | 2 |
| 19 | [`SKSystemConfigDto`](#sksystemconfigdto) | class | 0 | 0 | 4 |
| 20 | [`SSOClientConfigDto`](#ssoclientconfigdto) | class | 0 | 0 | 10 |
| 21 | [`SmartStoreConfigurationDto`](#smartstoreconfigurationdto) | class | 0 | 0 | 8 |
| 22 | [`SpringJobDto`](#springjobdto) | class | 0 | 0 | 9 |
| 23 | [`UpdatePasswordDto`](#updatepassworddto) | class | 0 | 0 | 2 |
| 24 | [`UserDto`](#userdto) | class | 0 | 0 | 8 |
| 25 | [`WorkflowConfigDto`](#workflowconfigdto) | class | 0 | 0 | 6 |

---

## Class Details

### AICriteriaDto

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `List<String>` | `prompt` |
| `List<String>` | `criteria` |

---

### ApplicationDto

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `appName` |
| `boolean` | `ipWhiteListEnabled` |
| `String` | `ipWhiteList` |
| `String` | `scope` |
| `String` | `logicalSystem` |
| `String` | `encodingMethod` |
| `ZonedDateTime` | `expiryDate` |

---

### ChannelDto

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `usernameId` |
| `String` | `type` |
| `String` | `channels` |
| `boolean` | `enabled` |
| `String` | `mode` |
| `String` | `ocrProject` |
| `int` | `maxFileSize` |
| `List<String>` | `supportedFileTypes` |
| `List<String>` | `blockedEmails` |
| `String` | `poInvoiceType` |
| `String` | `npoInvoiceType` |
| `String` | `processorType` |
| `String` | `dataObject` |
| `String` | `authType` |
| `ChannelImapConfig` | `channelImapConfig` |
| `ChannelOauthConfig` | `channelOAuthConfig` |
| `ChannelFtpConfig` | `channelFtpConfig` |
| `List<ChannelFieldConfig>` | `fieldsConfig` |
| `String` | `metadataFilePath` |
| `String` | `originalFilePath` |
| `String` | `ocrinFilePath` |
| `long` | `pageSplitCount` |
| `String` | `defaultType` |
| `String` | `logicalSystem` |
| `ChannelNotificationConfig` | `channelNotificationConfig` |
| `String` | `docRangeType` |
| `boolean` | `storeEmlFile` |
| `boolean` | `noAttachment` |
| `String` | `s1SyncPath` |
| `boolean` | `singleAttachment` |

---

### ChannelHeaderDto

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `title` |
| `String` | `type` |
| `String` | `channels` |
| `String` | `usernameId` |
| `boolean` | `enabled` |
| `String` | `ocrProfileId` |
| `String` | `ocrFieldMapping` |
| `boolean` | `npoLines` |
| `String` | `poInvoiceType` |
| `String` | `npoInvoiceType` |
| `String` | `dataObject` |
| `String` | `authType` |
| `int` | `maxFileSize` |

---

### ChannelOauthConfigDto

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `clientId` |
| `String` | `accessToken` |
| `String` | `refreshToken` |
| `Long` | `expiryIn` |
| `ZonedDateTime` | `lastUpdated` |
| `String` | `authType` |
| `String` | `redirectURI` |
| `String` | `username` |

---

### DocIdRangeDto

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `id` |
| `Long` | `sequence` |
| `Long` | `seqStart` |
| `Long` | `seqEnd` |

---

### EmailClassificationsDto

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `name` |
| `String` | `desc` |
| `double` | `confidence` |
| `boolean` | `enabled` |

---

### EmailDto

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `subject` |
| `String` | `type` |
| `String` | `to` |
| `String` | `cc` |
| `String` | `body` |
| `ZonedDateTime` | `dateTime` |
| `String` | `templateId` |
| `String` | `fromEmail` |
| `String` | `status` |
| `boolean` | `emailSent` |
| `String` | `engine` |

---

### EmailTemplatesDto

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `title` |
| `String` | `type` |
| `String` | `body` |
| `boolean` | `enabled` |
| `Long` | `licensePages` |
| `List<String>` | `emails` |

---

### InvoiceBufferDto

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `long` | `channelId` |
| `String` | `logicalSystem` |
| `String` | `clientId` |
| `String` | `source` |
| `String` | `fromEmail` |
| `String` | `subject` |
| `String` | `channelEmail` |
| `String` | `status` |
| `int` | `totalAttachments` |
| `ZonedDateTime` | `receivedDate` |
| `OCRProcessLog` | `ocrLog` |
| `DocumentHelper` | `email` |
| `List<DocumentHelper>` | `attachments` |
| `String` | `title` |
| `String` | `jobId` |
| `String` | `invoiceDocId` |
| `String` | `txDocId` |
| `String` | `groupId` |
| `String` | `abbyAuth` |
| `String` | `abbyBatchId` |
| `String` | `abbySessionId` |
| `String` | `invoiceNumber` |
| `String` | `companyCode` |
| `String` | `supplierId` |
| `String` | `supplier` |
| `String` | `gstNumber` |
| `ZonedDateTime` | `invoiceDate` |
| `ZonedDateTime` | `dueDate` |
| `ZonedDateTime` | `createdDate` |
| `ZonedDateTime` | `supplyDate` |

---

### LicenseConfigDto

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `licenseKey` |
| `Long` | `totalPages` |
| `Long` | `pagesConsumed` |
| `Long` | `remainingPages` |
| `String` | `url` |

---

### LogicalSystemDto

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `systemId` |
| `String` | `systemType` |
| `String` | `description` |
| `String` | `environment` |
| `String` | `host` |
| `String` | `username` |
| `String` | `password` |
| `String` | `docIdLogicType` |

---

### MetaDataConfigDto

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `name` |
| `String` | `language` |
| `List<MetaDataMapping>` | `items` |

---

### OAuthClientConfigDetailDto

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `name` |
| `String` | `clientId` |
| `String` | `type` |

---

### OAuthClientConfigDto

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `name` |
| `String` | `clientId` |
| `String` | `clientSecret` |
| `String` | `tenantId` |
| `String` | `redirectURI` |
| `String` | `scope` |
| `String` | `type` |
| `String` | `oauthType` |
| `ZonedDateTime` | `createdDate` |

---

### OauthState

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `cleitnId` |
| `String` | `userEmail` |

---

### OcrOptionValue

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `label` |
| `String` | `value` |

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `String` | `getLabel` | `-` |
| `void` | `setLabel` | `String label` |
| `String` | `getValue` | `-` |
| `void` | `setValue` | `String value` |

---

### RegionDto

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `name` |
| `String` | `docIdRange` |

---

### SKSystemConfigDto

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `boolean` | `enable` |
| `boolean` | `qrCodeEnable` |
| `boolean` | `barcodeEnable` |
| `boolean` | `mdiBarcodeRecognitionEnable` |

---

### SSOClientConfigDto

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `name` |
| `String` | `clientId` |
| `String` | `clientSecret` |
| `String` | `tenantId` |
| `String` | `redirectURI` |
| `String` | `scope` |
| `String` | `type` |
| `ZonedDateTime` | `createdDate` |
| `String` | `frontEndUrl` |
| `String` | `userInfoEndPoint` |

---

### SmartStoreConfigurationDto

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `serverURL` |
| `String` | `system` |
| `String` | `pVersion` |
| `String` | `contRep` |
| `String` | `compId` |
| `String` | `authId` |
| `String` | `expiration` |
| `String` | `secKey` |

---

### SpringJobDto

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `cronType` |
| `int` | `hour` |
| `int` | `minute` |
| `int` | `dayOfWeek` |
| `int` | `dayOfMonth` |
| `String` | `cronExpession` |
| `String` | `jobName` |
| `String` | `job` |
| `String` | `jobDesc` |

---

### UpdatePasswordDto

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `newPassword` |
| `String` | `oldPassword` |

---

### UserDto

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `email` |
| `String` | `firstName` |
| `String` | `lastName` |
| `String` | `password` |
| `String` | `role` |
| `int` | `invalidPasswordAttempts` |
| `List<String>` | `channel` |
| `List<String>` | `ocrProject` |

---

### WorkflowConfigDto

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `classifierId` |
| `String` | `name` |
| `String` | `type` |
| `List<WFConditions>` | `conditions` |
| `boolean` | `isDefault` |
| `List<DocumentHelper>` | `attachments` |

---

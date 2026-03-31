# Package: `com.smartdocs.model`

_Core MongoDB document models_

**Classes:** 25

## Class Index

| # | Class | Type | Methods | Dependencies | Fields |
|---|-------|------|---------|-------------|--------|
| 1 | [`AICriteria`](#aicriteria) | class | 0 | 0 | 3 |
| 2 | [`AlertLog`](#alertlog) | class | 0 | 0 | 5 |
| 3 | [`Application`](#application) | class | 0 | 0 | 10 |
| 4 | [`Channels`](#channels) | class | 0 | 0 | 30 |
| 5 | [`ConsumedInvoicesPages`](#consumedinvoicespages) | class | 0 | 0 | 5 |
| 6 | [`CronServiceLog`](#cronservicelog) | class | 0 | 0 | 11 |
| 7 | [`DocIdRange`](#docidrange) | class | 0 | 0 | 4 |
| 8 | [`EmailBuffer`](#emailbuffer) | class | 0 | 0 | 5 |
| 9 | [`EmailClassifications`](#emailclassifications) | class | 0 | 0 | 5 |
| 10 | [`EmailTemplates`](#emailtemplates) | class | 0 | 0 | 7 |
| 11 | [`InvoiceBuffer`](#invoicebuffer) | class | 0 | 0 | 30 |
| 12 | [`InvoiceBufferLog`](#invoicebufferlog) | class | 0 | 0 | 8 |
| 13 | [`LicenseConfig`](#licenseconfig) | class | 0 | 0 | 8 |
| 14 | [`LogicalSystem`](#logicalsystem) | class | 0 | 0 | 8 |
| 15 | [`MetaDataConfig`](#metadataconfig) | class | 0 | 0 | 4 |
| 16 | [`OAuthClientConfig`](#oauthclientconfig) | class | 0 | 0 | 10 |
| 17 | [`POLineMatchConfig`](#polinematchconfig) | class | 0 | 0 | 5 |
| 18 | [`Region`](#region) | class | 0 | 0 | 3 |
| 19 | [`SKSystemConfig`](#sksystemconfig) | class | 0 | 0 | 5 |
| 20 | [`SSOClientConfig`](#ssoclientconfig) | class | 0 | 0 | 11 |
| 21 | [`SmartStoreConfiguration`](#smartstoreconfiguration) | class | 0 | 0 | 9 |
| 22 | [`SpringJobDetail`](#springjobdetail) | class | 0 | 0 | 13 |
| 23 | [`User`](#user) | class | 1 | 0 | 10 |
| 24 | [`WorkflowConditions`](#workflowconditions) | class | 0 | 0 | 3 |
| 25 | [`WorkflowConfig`](#workflowconfig) | class | 0 | 0 | 8 |

---

## Class Details

### AICriteria

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `id` |
| `List<String>` | `prompt` |
| `List<String>` | `criteria` |

---

### AlertLog

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `id` |
| `String` | `fromEmail` |
| `String` | `subject` |
| `ZonedDateTime` | `date` |
| `boolean` | `isRead` |

---

### Application

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `id` |
| `String` | `appName` |
| `String` | `appId` |
| `String` | `appSecret` |
| `boolean` | `ipWhiteListEnabled` |
| `String` | `ipWhiteList` |
| `String` | `scope` |
| `String` | `logicalSystem` |
| `String` | `encodingMethod` |
| `ZonedDateTime` | `expiryDate` |

---

### Channels

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `id` |
| `String` | `title` |
| `String` | `type` |
| `String` | `channels` |
| `String` | `usernameId` |
| `boolean` | `enabled` |
| `String` | `ocrProject` |
| `boolean` | `npoLines` |
| `String` | `poInvoiceType` |
| `String` | `npoInvoiceType` |
| `String` | `authType` |
| `int` | `maxFileSize` |
| `String` | `logicalSystem` |
| `String` | `processorType` |
| `String` | `mode` |
| `boolean` | `debug` |
| `String` | `metadataFilePath` |
| `String` | `originalFilePath` |
| `String` | `ocrinFilePath` |
| `long` | `pageSplitCount` |
| `String` | `defaultType` |
| `String` | `docRangeType` |
| `boolean` | `storeEmlFile` |
| `String` | `stage` |
| `boolean` | `isCheckin` |
| `ZonedDateTime` | `checkinDate` |
| `List<String>` | `supportedFileTypes` |
| `List<String>` | `blockedEmails` |
| `ChannelImapConfig` | `channelImapConfig` |
| `ChannelOauthConfig` | `channelOAuthConfig` |

---

### ConsumedInvoicesPages

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `id` |
| `String` | `channel` |
| `String` | `ocrProject` |
| `int` | `pageCount` |
| `ZonedDateTime` | `createdDate` |

---

### CronServiceLog

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `id` |
| `ZonedDateTime` | `dateTime` |
| `String` | `description` |
| `String` | `direction` |
| `ZonedDateTime` | `startTime` |
| `ZonedDateTime` | `endTime` |
| `String` | `jobId` |
| `String` | `name` |
| `String` | `status` |
| `String` | `type` |
| `String` | `cronExpr` |

---

### DocIdRange

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `id` |
| `Long` | `sequence` |
| `Long` | `seqStart` |
| `Long` | `seqEnd` |

---

### EmailBuffer

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `id` |
| `String` | `subject` |
| `String` | `emailBody` |
| `byte[]` | `attachments` |
| `List<EmailClassifications>` | `emailClassifications` |

---

### EmailClassifications

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `id` |
| `String` | `name` |
| `String` | `desc` |
| `double` | `confidence` |
| `boolean` | `enabled` |

---

### EmailTemplates

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `id` |
| `String` | `title` |
| `String` | `type` |
| `String` | `body` |
| `boolean` | `enabled` |
| `Long` | `licensePages` |
| `List<String>` | `emails` |

---

### InvoiceBuffer

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `id` |
| `String` | `logicalSystem` |
| `String` | `channelId` |
| `String` | `fromEmail` |
| `String` | `subject` |
| `String` | `channelEmail` |
| `String` | `status` |
| `int` | `totalAttachments` |
| `ZonedDateTime` | `receivedDate` |
| `OCRProcessLog` | `ocrLog` |
| `String` | `invoiceDocId` |
| `String` | `originalInvoiceDocId` |
| `List<DocumentHelper>` | `attachments` |
| `String` | `title` |
| `String` | `jobId` |
| `String` | `txDocId` |
| `String` | `groupId` |
| `String` | `sspInvoiceReferenceNo` |
| `String` | `invoiceNumber` |
| `String` | `companyCode` |
| `String` | `supplierId` |
| `String` | `supplier` |
| `ZonedDateTime` | `invoiceDate` |
| `ZonedDateTime` | `dueDate` |
| `ZonedDateTime` | `createdDate` |
| `ZonedDateTime` | `supplyDate` |
| `String` | `currency` |
| `float` | `taxPercent` |
| `double` | `subTotal` |
| `double` | `discount` |

---

### InvoiceBufferLog

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `id` |
| `String` | `invoiceBufferId` |
| `ZonedDateTime` | `dateTime` |
| `String` | `title` |
| `String` | `status` |
| `String` | `tag` |
| `String` | `description` |
| `List<InvoiceBuffer>` | `list` |

---

### LicenseConfig

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `id` |
| `String` | `licenseKey` |
| `Long` | `totalPages` |
| `Long` | `pagesConsumed` |
| `Long` | `remainingPages` |
| `boolean` | `licensePageExhausted` |
| `boolean` | `alertTriggered` |
| `String` | `url` |

---

### LogicalSystem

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

### MetaDataConfig

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `id` |
| `String` | `name` |
| `String` | `language` |
| `List<MetaDataMapping>` | `items` |

---

### OAuthClientConfig

**Type:** `class`

**MongoDB Collection:** `oauthClientConfig`

**Fields:**

| Type | Name |
|------|------|
| `String` | `id` |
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

### POLineMatchConfig

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `boolean` | `amount` |
| `boolean` | `description` |
| `boolean` | `quantity` |
| `boolean` | `unit` |
| `boolean` | `unitPrice` |

---

### Region

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `id` |
| `String` | `name` |
| `String` | `docIdRange` |

---

### SKSystemConfig

**Type:** `class`

**MongoDB Collection:** `skSystemConfig`

**Fields:**

| Type | Name |
|------|------|
| `String` | `id` |
| `boolean` | `enable` |
| `boolean` | `qrCodeEnable` |
| `boolean` | `barcodeEnable` |
| `boolean` | `mdiBarcodeRecognitionEnable` |

---

### SSOClientConfig

**Type:** `class`

**MongoDB Collection:** `ssoClientConfig`

**Fields:**

| Type | Name |
|------|------|
| `String` | `id` |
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

### SmartStoreConfiguration

**Type:** `class` | **Extends:** `SystemSettings`

**Fields:**

| Type | Name |
|------|------|
| `String` | `id` |
| `String` | `serverURL` |
| `String` | `system` |
| `String` | `pVersion` |
| `String` | `contRep` |
| `String` | `compId` |
| `String` | `authId` |
| `String` | `expiration` |
| `String` | `secKey` |

---

### SpringJobDetail

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `id` |
| `String` | `jobName` |
| `String` | `cronType` |
| `String` | `job` |
| `String` | `jobDesc` |
| `LocalDateTime` | `createdDate` |
| `LocalDateTime` | `lastUpdated` |
| `String` | `status` |
| `Integer` | `hour` |
| `Integer` | `minute` |
| `Integer` | `dayOfWeek` |
| `Integer` | `dayOfMonth` |
| `String` | `cronExpession` |

---

### User

**Type:** `class` | **Implements:** `Serializable`

**Fields:**

| Type | Name |
|------|------|
| `String` | `id` |
| `String` | `email` |
| `String` | `firstName` |
| `String` | `lastName` |
| `String` | `password` |
| `String` | `role` |
| `int` | `invalidPasswordAttempts` |
| `String` | `accessToken` |
| `List<String>` | `channel` |
| `List<String>` | `ocrProject` |

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `void` | `addInvalidPasswordAttempt` | `-` |

---

### WorkflowConditions

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `id` |
| `String` | `name` |
| `String` | `type` |

---

### WorkflowConfig

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `id` |
| `String` | `classifierId` |
| `String` | `name` |
| `String` | `type` |
| `List<WFConditions>` | `conditions` |
| `boolean` | `isDefault` |
| `boolean` | `enabled` |
| `List<DocumentHelper>` | `attachments` |

---

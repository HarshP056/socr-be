# Package: `com.smartdocs.socr.model`

_SOCR MongoDB document models_

**Classes:** 20

## Class Index

| # | Class | Type | Methods | Dependencies | Fields |
|---|-------|------|---------|-------------|--------|
| 1 | [`CompanyGSTNumbers`](#companygstnumbers) | class | 0 | 0 | 3 |
| 2 | [`ConditionalMapping`](#conditionalmapping) | class | 1 | 0 | 7 |
| 3 | [`LLMData`](#llmdata) | class | 0 | 0 | 2 |
| 4 | [`LlmRules`](#llmrules) | class | 0 | 0 | 9 |
| 5 | [`MDIResponse`](#mdiresponse) | class | 0 | 0 | 13 |
| 6 | [`MdiResponsePreview`](#mdiresponsepreview) | class | 0 | 0 | 15 |
| 7 | [`OCRReqExecutionLog`](#ocrreqexecutionlog) | class | 0 | 0 | 9 |
| 8 | [`OCRRequestDataExceptionLog`](#ocrrequestdataexceptionlog) | class | 0 | 0 | 8 |
| 9 | [`OCRRequestJobDetails`](#ocrrequestjobdetails) | class | 0 | 0 | 5 |
| 10 | [`OCRRuleEngineLog`](#ocrruleenginelog) | class | 0 | 0 | 8 |
| 11 | [`OcrProject`](#ocrproject) | class | 3 | 0 | 30 |
| 12 | [`OpenAIConfig`](#openaiconfig) | class | 0 | 0 | 4 |
| 13 | [`OpenAiPromptConfig`](#openaipromptconfig) | class | 0 | 0 | 7 |
| 14 | [`PurchaseOrder`](#purchaseorder) | class | 0 | 0 | 30 |
| 15 | [`RemitToAddress`](#remittoaddress) | class | 0 | 0 | 13 |
| 16 | [`Rules`](#rules) | class | 0 | 0 | 13 |
| 17 | [`SOCRRequestData`](#socrrequestdata) | class | 0 | 0 | 19 |
| 18 | [`SOCRResponse`](#socrresponse) | class | 0 | 0 | 8 |
| 19 | [`VectorDocuments`](#vectordocuments) | class | 0 | 0 | 7 |
| 20 | [`Vendor`](#vendor) | class | 0 | 0 | 30 |

---

## Class Details

### CompanyGSTNumbers

**Type:** `class`

**MongoDB Collection:** `companyGST`

**Fields:**

| Type | Name |
|------|------|
| `String` | `id` |
| `String` | `gstNo` |
| `String` | `logicalSystem` |

---

### ConditionalMapping

**Type:** `class`

**MongoDB Collection:** `conditionalMapping`

**Fields:**

| Type | Name |
|------|------|
| `String` | `id` |
| `String` | `logicalSystem` |
| `String` | `taxCode` |
| `String` | `description` |
| `String` | `erpCode` |
| `String` | `erpDescription` |
| `String` | `generalLedger` |

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `String` | `toString` | `-` |

---

### LLMData

**Type:** `class`

**MongoDB Collection:** `llmData`

**Fields:**

| Type | Name |
|------|------|
| `String` | `requestId` |
| `List<LLMLogs>` | `llmLogs` |

---

### LlmRules

**Type:** `class`

**MongoDB Collection:** `llmRules`

**Fields:**

| Type | Name |
|------|------|
| `String` | `id` |
| `String` | `projectId` |
| `String` | `vendorId` |
| `List<String>` | `userPrompt` |
| `String` | `ruleName` |
| `String` | `ruleType` |
| `boolean` | `isVendorSpecific` |
| `String` | `vendorName` |
| `boolean` | `lineEnabled` |

---

### MDIResponse

**Type:** `class`

**MongoDB Collection:** `mdiResponse`

**Fields:**

| Type | Name |
|------|------|
| `String` | `id` |
| `String` | `requestId` |
| `String` | `modelId` |
| `String` | `fileName` |
| `String` | `content` |
| `List<PageDto>` | `pages` |
| `List<Table>` | `tables` |
| `List<KeyValuePair>` | `keyValuePairs` |
| `List<DocumentDto>` | `documents` |
| `String` | `contentFormat` |
| `String` | `createdBy` |
| `String` | `projectId` |
| `Barcodes` | `barcodes` |

---

### MdiResponsePreview

**Type:** `class`

**MongoDB Collection:** `mdiResponsePreview`

**Fields:**

| Type | Name |
|------|------|
| `String` | `id` |
| `String` | `requestId` |
| `String` | `modelId` |
| `String` | `apiVersion` |
| `String` | `fileName` |
| `String` | `content` |
| `List<PageDto>` | `pages` |
| `List<Table>` | `tables` |
| `List<KeyValuePair>` | `keyValuePairs` |
| `List<DocumentDto>` | `documents` |
| `String` | `contentFormat` |
| `String` | `createdBy` |
| `String` | `projectId` |
| `List<Paragraphs>` | `paragraphs` |
| `Barcodes` | `barcodes` |

---

### OCRReqExecutionLog

**Type:** `class`

**MongoDB Collection:** `ocrReqExecutionLog`

**Fields:**

| Type | Name |
|------|------|
| `String` | `id` |
| `String` | `txId` |
| `String` | `requestId` |
| `String` | `jobId` |
| `String` | `projectId` |
| `String` | `status` |
| `String` | `stage` |
| `ZonedDateTime` | `startDate` |
| `ZonedDateTime` | `endDate` |

---

### OCRRequestDataExceptionLog

**Type:** `class`

**MongoDB Collection:** `ocrRequestDataExceptionLog`

**Fields:**

| Type | Name |
|------|------|
| `String` | `id` |
| `String` | `txId` |
| `String` | `requestId` |
| `String` | `stage` |
| `String` | `projectId` |
| `String` | `title` |
| `String` | `errorLog` |
| `ZonedDateTime` | `createdDate` |

---

### OCRRequestJobDetails

**Type:** `class`

**MongoDB Collection:** `ocrRequestJobDetails`

**Fields:**

| Type | Name |
|------|------|
| `String` | `id` |
| `String` | `description` |
| `ZonedDateTime` | `lastExecution` |
| `String` | `pettern` |
| `boolean` | `isEnable` |

---

### OCRRuleEngineLog

**Type:** `class`

**MongoDB Collection:** `ruleEngineLog`

**Fields:**

| Type | Name |
|------|------|
| `String` | `id` |
| `String` | `requestId` |
| `ZonedDateTime` | `date` |
| `String` | `ruleId` |
| `String` | `fieldType` |
| `String` | `fieldId` |
| `String` | `oldValue` |
| `String` | `newValue` |

---

### OcrProject

**Type:** `class`

**MongoDB Collection:** `ocrProject`

**Fields:**

| Type | Name |
|------|------|
| `String` | `id` |
| `String` | `name` |
| `String` | `host` |
| `String` | `url` |
| `String` | `auth` |
| `String` | `projectId` |
| `String` | `roleType` |
| `String` | `stationType` |
| `String` | `logicalSystem` |
| `String` | `projectNameOrGuid` |
| `String` | `ownerId` |
| `String` | `errorStatus` |
| `String` | `lastUpdatedBy` |
| `ZonedDateTime` | `lastUpdated` |
| `String` | `region` |
| `String` | `appId` |
| `String` | `appSecret` |
| `boolean` | `isAuto` |
| `int` | `pageSize` |
| `String` | `poNumberField` |
| `List<DataDerivaion>` | `dataDerivation` |
| `List<OCRProjectFieldMapping>` | `items` |
| `boolean` | `digitalSignature` |
| `boolean` | `stamp` |
| `boolean` | `mandatoryFieldsCheck` |
| `List<String>` | `poStartsWith` |
| `List<String>` | `grnStartsWith` |
| `boolean` | `fraudDetectionEnable` |
| `String` | `defaultCurrency` |
| `POLineMatchConfig` | `poLineConfig` |

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `List<OCRProjectFieldMapping>` | `getHeaderMappings` | `-` |
| `List<OCRProjectFieldMapping>` | `getLineMappings` | `-` |
| `List<OCRProjectFieldMapping>` | `getCustomMappings` | `-` |

---

### OpenAIConfig

**Type:** `class` | **Extends:** `SystemSettings`

**MongoDB Collection:** `systemSettings`

**Fields:**

| Type | Name |
|------|------|
| `String` | `id` |
| `String` | `key` |
| `String` | `url` |
| `String` | `modelName` |

---

### OpenAiPromptConfig

**Type:** `class`

**MongoDB Collection:** `openAIPrompts`

**Fields:**

| Type | Name |
|------|------|
| `String` | `promptName` |
| `String` | `modelName` |
| `double` | `temperature` |
| `String` | `responseFormat` |
| `List<String>` | `instructionList` |
| `List<String>` | `contextDetails` |
| `List<String>` | `responseInstruction` |

---

### PurchaseOrder

**Type:** `class`

**MongoDB Collection:** `purchaseorder`

**Fields:**

| Type | Name |
|------|------|
| `String` | `id` |
| `String` | `purchaseOrderNumber` |
| `String` | `PODesc` |
| `String` | `companyCode` |
| `ZonedDateTime` | `deliveryDate` |
| `Amount` | `amount` |
| `String` | `purchasingOrg` |
| `String` | `purchasingGroup` |
| `String` | `poType` |
| `ZonedDateTime` | `poDate` |
| `String` | `paymentTerms` |
| `String` | `contractNo` |
| `String` | `buyer` |
| `String` | `status` |
| `String` | `requestor` |
| `List<Address>` | `remitToAddress` |
| `List<Address>` | `shipToAddress` |
| `String` | `supplierId` |
| `String` | `supplierName` |
| `String` | `logicalSystem` |
| `String` | `notes` |
| `List<POitmHelper>` | `poitms` |
| `List<DocumentHelper>` | `attachments` |
| `List<DocumentHelper>` | `originalDocuments` |
| `boolean` | `isupdate` |
| `boolean` | `bgExists` |
| `boolean` | `ldExists` |
| `boolean` | `retentionClause` |
| `boolean` | `hundi` |
| `boolean` | `billOFEntry` |

---

### RemitToAddress

**Type:** `class`

**MongoDB Collection:** `remitToAddress`

**Fields:**

| Type | Name |
|------|------|
| `String` | `id` |
| `String` | `supplierId` |
| `String` | `logicalSystem` |
| `boolean` | `defaultRemitToAddress` |
| `String` | `payeeName` |
| `String` | `address1` |
| `String` | `address2` |
| `String` | `address3` |
| `String` | `city` |
| `String` | `country` |
| `String` | `zip` |
| `String` | `location` |
| `String` | `state` |

---

### Rules

**Type:** `class`

**MongoDB Collection:** `rules`

**Fields:**

| Type | Name |
|------|------|
| `String` | `id` |
| `String` | `fieldName` |
| `int` | `limit` |
| `String` | `limitCharacterOrDigit` |
| `String` | `projectId` |
| `String` | `regexValue` |
| `String` | `type` |
| `String` | `value` |
| `int` | `decimalLimit` |
| `int` | `integerLimit` |
| `List<RuleItems>` | `items` |
| `String` | `scriptValue` |
| `boolean` | `keyValueEnabled` |

---

### SOCRRequestData

**Type:** `class`

**MongoDB Collection:** `socrRequestData`

**Fields:**

| Type | Name |
|------|------|
| `String` | `id` |
| `String` | `projectId` |
| `String` | `requestId` |
| `String` | `taxId` |
| `String` | `fileName` |
| `String` | `projectName` |
| `String` | `logicalSystem` |
| `String` | `stage` |
| `int` | `state` |
| `String` | `errorStage` |
| `String` | `createdBy` |
| `ZonedDateTime` | `createdDate` |
| `DocumentHelper` | `attachment` |
| `int` | `totalPageNo` |
| `String` | `channel` |
| `String` | `application` |
| `Long` | `docId` |
| `ZonedDateTime` | `modifiedDate` |
| `List<DocumentHelper>` | `images` |

---

### SOCRResponse

**Type:** `class`

**MongoDB Collection:** `socrResponse`

**Fields:**

| Type | Name |
|------|------|
| `String` | `requestId` |
| `String` | `logicalSystem` |
| `ZonedDateTime` | `analysisDate` |
| `List<SOCRResponseField>` | `headerFields` |
| `List<SOCRResponseField>` | `customFields` |
| `List<SOCRResponseLineItem>` | `lineFields` |
| `Map<String, Object>` | `signaturesAndStamps` |
| `String` | `fraudDetection` |

---

### VectorDocuments

**Type:** `class`

**MongoDB Collection:** `VectorDocuments`

**Fields:**

| Type | Name |
|------|------|
| `String` | `id` |
| `String` | `documentName` |
| `String` | `documentContent` |
| `String` | `siteId` |
| `List<Double>` | `embeddings` |
| `String` | `documentId` |
| `int` | `page` |

---

### Vendor

**Type:** `class`

**MongoDB Collection:** `supplier`

**Fields:**

| Type | Name |
|------|------|
| `String` | `id` |
| `String` | `supplierId` |
| `String` | `name` |
| `String` | `dbaName` |
| `String` | `primaryEmail` |
| `String` | `phone` |
| `String` | `phoneCntryCode` |
| `String` | `fax` |
| `String` | `faxCntryCode` |
| `String` | `ssnNo` |
| `String` | `empIdNo` |
| `boolean` | `paymentBlock` |
| `Address` | `address` |
| `String` | `location` |
| `String` | `accountingGroup` |
| `String` | `gstNo` |
| `String` | `panNo` |
| `String` | `logicalSystem` |
| `String` | `paymentTerms` |
| `List<String>` | `productCategories` |
| `boolean` | `isDBVendor` |
| `Long` | `createddatetime` |
| `Long` | `modifieddatetime` |
| `String` | `clientId` |
| `List<Contact>` | `contacts` |
| `Boolean` | `isVendorReigistered` |
| `Boolean` | `isSAPSynch` |
| `Long` | `SAPSynchDate` |
| `Boolean` | `isSAPSynchACK` |
| `String` | `category` |

---

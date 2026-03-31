# Data Models & MongoDB Collections

Complete inventory of all MongoDB document models and their collections.

## SOCR Database Models

| Model Class | Collection | Package | Key Fields |
|-------------|-----------|---------|------------|
| `CompanyGSTNumbers` | `companyGST` | `socr.model` | id, gstNo, logicalSystem |
| `ConditionalMapping` | `conditionalMapping` | `socr.model` | id, logicalSystem, taxCode, description, erpCode, ... |
| `ERPSyncStatus` | `erpSyncStatus` | `log.model` | id, logicalSystem, type, subType, uuid, ... |
| `LLMData` | `llmData` | `socr.model` | requestId, llmLogs |
| `LlmRules` | `llmRules` | `socr.model` | id, projectId, vendorId, userPrompt, ruleName, ... |
| `MDIResponse` | `mdiResponse` | `socr.model` | id, requestId, modelId, fileName, content, ... |
| `MdiResponsePreview` | `mdiResponsePreview` | `socr.model` | id, requestId, modelId, apiVersion, fileName, ... |
| `OAuthClientConfig` | `oauthClientConfig` | `model` | id, name, clientId, clientSecret, tenantId, ... |
| `OCRReqExecutionLog` | `ocrReqExecutionLog` | `socr.model` | id, txId, requestId, jobId, projectId, ... |
| `OCRRequestDataExceptionLog` | `ocrRequestDataExceptionLog` | `socr.model` | id, txId, requestId, stage, projectId, ... |
| `OCRRequestJobDetails` | `ocrRequestJobDetails` | `socr.model` | id, description, lastExecution, pettern, isEnable |
| `OCRRuleEngineLog` | `ruleEngineLog` | `socr.model` | id, requestId, date, ruleId, fieldType, ... |
| `OcrProject` | `ocrProject` | `socr.model` | id, name, host, url, auth, ... |
| `OpenAIConfig` | `systemSettings` | `socr.model` | id, key, url, modelName |
| `OpenAiPromptConfig` | `openAIPrompts` | `socr.model` | promptName, modelName, temperature, responseFormat, instructionList, ... |
| `PurchaseOrder` | `purchaseorder` | `socr.model` | id, purchaseOrderNumber, PODesc, companyCode, deliveryDate, ... |
| `RemitToAddress` | `remitToAddress` | `socr.model` | id, supplierId, logicalSystem, defaultRemitToAddress, payeeName, ... |
| `Rules` | `rules` | `socr.model` | id, fieldName, limit, limitCharacterOrDigit, projectId, ... |
| `SKSystemConfig` | `skSystemConfig` | `model` | id, enable, qrCodeEnable, barcodeEnable, mdiBarcodeRecognitionEnable |
| `SOCRRequestData` | `socrRequestData` | `socr.model` | id, projectId, requestId, taxId, fileName, ... |
| `SOCRResponse` | `socrResponse` | `socr.model` | requestId, logicalSystem, analysisDate, headerFields, customFields, ... |
| `SSOClientConfig` | `ssoClientConfig` | `model` | id, name, clientId, clientSecret, tenantId, ... |
| `Site24By7` | `site24By7` | `mongo` | id, lastExecutedDate, nextExecutedDate, pattern |
| `VectorDocuments` | `VectorDocuments` | `socr.model` | id, documentName, documentContent, siteId, embeddings, ... |
| `Vendor` | `supplier` | `socr.model` | id, supplierId, name, dbaName, primaryEmail, ... |

## S1 Database Models

| Model Class | Collection | Package | Key Fields |
|-------------|-----------|---------|------------|
| `CompanyCode` | `companycode` | `s1.model` | id, companycode, name, isMain, primaryAddress, ... |
| `CostCenter` | `CostCenter` | `s1.model` | id, centerCode, name, description, logicalSystem, ... |
| `ExpenseType` | `ExpenseType` | `s1.model` | id, type, glCode, name, description, ... |
| `GLAccount` | `GLAccount` | `s1.model` | id, accountNo, title, description, logicalSystem, ... |
| `GoodReceipt` | `goodsReceipt` | `s1.model` | id, logicalSystem, clientId, ponumber, supplierId, ... |
| `Invoice` | `invoice` | `s1.model` | id, sspInvoiceReferenceNo, logicalSystem, clientId, invoiceNumber, ... |
| `InvoiceBuffer` | `InvoiceBuffer` | `s1.model` | id, logicalSystem, clientId, source, fromEmail, ... |
| `InvoiceType` | `invoiceType` | `s1.model` | id, name, desc, tags, defaultSelected, ... |
| `Location` | `Location` | `s1.model` | id, name, address, description, imageUrl, ... |
| `PurchaseOrder` | `purchaseorder` | `s1.model` | id, purchaseOrderNumber, poDesc, companyCode, deliveryDate, ... |
| `Supplier` | `supplier` | `s1.model` | id, supplierId, name, dbaName, primaryEmail, ... |
| `User` | `user` | `s1.model` | id, email, name, password, firstname, ... |
| `UserView` | `user` | `s1.model` | email, firstname, lastname, mobile, role, ... |

## Core Model Details

### InvoiceBuffer
**Collection:** `invoiceBuffer` | **Package:** `model`

The central document model for tracking invoice documents through the processing pipeline.

**Status Lifecycle:**
- `NEW` -- Document just received from channel
- `JUNK` -- Classified as junk/spam
- `INIT` -- Initialized for processing
- `OCR` -- Sent to OCR engine for recognition
- `INPROCESS` -- Currently being processed
- `OCR_COMPLETED` -- OCR processing complete
- `ERP` -- Sent to ERP system
- `PROCESSED` -- Fully processed
- `ERROR` -- Error occurred during processing

**Key Fields:**
- `id` (String) -- MongoDB document ID
- `requestId` (Long) -- Unique request identifier
- `channelId`, `channelEmail`, `channel` -- Source channel information
- `status` (String) -- Current processing status
- `logicalSystem` (String) -- Associated logical system
- `fromEmail`, `subject` -- Email metadata (for email channels)
- `invoiceNumber`, `invoiceDate`, `dueDate` -- Invoice header data
- `supplierId`, `supplier`, `companyCode` -- Vendor/company data
- `totalAmount`, `subTotal`, `taxAmount`, `discount` -- Financial data
- `poNumber`, `invoiceCategory`, `invoiceType` -- Classification
- `ocrXML` (String) -- Raw OCR response data
- `attachments` (List) -- Attached documents
- `headerfields`, `lineItemsFields`, `derivefields` -- Mapped fields
- `engineType` -- OCR engine type (FCI or SOCR)
- `erpSync` (boolean) -- ERP synchronization flag

### SOCRRequestData
**Collection:** `socrRequestData` | **Package:** `socr.model`

Tracks individual OCR processing requests through the SOCR pipeline.

**Key Fields:**
- `requestId` -- Unique SOCR request identifier
- `projectId` -- Associated OCR project
- `stage` -- Current processing stage (New/PageSeperation/DataReconization/RuleEngine/DataDerive/Verification/Processed/Exception)
- `state` -- Execution state (0=completed, 1=executing)
- `fileName` -- Source document file name
- `attachment` (DocumentHelper) -- Original document
- `images` (List) -- Page images after split

### OcrProject
**Collection:** `ocrProject` | **Package:** `socr.model`

Configuration for OCR processing projects.

**Key Fields:**
- `name`, `projectId` -- Project identification
- `engineType` -- `FCI` or `SOCR`
- `mdiModelType` -- `prebuilt-invoice` or `prebuilt-read`
- `mdiModelVersion` -- Azure MDI model version
- `items` (List) -- Field mapping configuration
- `dataDerivation` (List) -- Data derivation rules
- `digitalSignature`, `stamp` -- Signature detection flags
- `fraudDetectionEnable` -- Fraud detection toggle
- `poLineConfig` -- PO line matching configuration

### Channels
**Collection:** `channels` | **Package:** `model`

Configuration for document input channels.

**Channel Types:** `email`, `thickClient`, `ftp`, `rest-based`, `local-file`, `network-file`
**Auth Types:** `basic`, `oauth`
**Processor Types:** `ocr`, `manual`, `erp`, `thickClient`
**Modes:** `auto`, `manual`

**Key Fields:**
- `type` -- Channel type
- `channels` -- Channel tag (EMAIL/NETWORK/LOCAL/FTP/REST/SCANNER)
- `usernameId` -- Channel identifier
- `ocrProject` -- Linked OCR project ID
- `mode` -- Processing mode (auto/manual)
- `processorType` -- Processing engine
- `channelImapConfig`, `channelOAuthConfig`, `channelFtpConfig` -- Protocol-specific configs
- `supportedFileTypes` -- Allowed file extensions

### User
**Collection:** `user` | **Package:** `model`

**Roles:** `SuperAdmin`, `SystemAdmin`, `BusinessAdmin`, `CompanyUser`

**Key Fields:**
- `email`, `firstName`, `lastName`, `password`
- `role` -- User role
- `channel` (List) -- Assigned channels
- `ocrProject` (List) -- Assigned OCR projects
- `invalidPasswordAttempts` -- Failed login counter

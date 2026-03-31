# Package: `com.smartdocs.socr.services`

_SOCR OCR pipeline services_

**Classes:** 27

## Class Index

| # | Class | Type | Methods | Dependencies | Fields |
|---|-------|------|---------|-------------|--------|
| 1 | [`CompanyGSTService`](#companygstservice) | class | 5 | 2 | 2 |
| 2 | [`ConditionalMappingService`](#conditionalmappingservice) | class | 5 | 0 | 0 |
| 3 | [`CronService`](#cronservice) | class | 10 | 3 | 6 |
| 4 | [`DataDerivationService`](#dataderivationservice) | class | 1 | 0 | 0 |
| 5 | [`DataMigrationService`](#datamigrationservice) | class | 4 | 4 | 4 |
| 6 | [`FormRecognizerService`](#formrecognizerservice) | class | 26 | 0 | 5 |
| 7 | [`GSTIdentifyService`](#gstidentifyservice) | class | 2 | 0 | 0 |
| 8 | [`InvoiceFieldRulesService`](#invoicefieldrulesservice) | class | 1 | 0 | 0 |
| 9 | [`JSEngineService`](#jsengineservice) | class | 6 | 0 | 0 |
| 10 | [`LlmRulesService`](#llmrulesservice) | class | 4 | 1 | 1 |
| 11 | [`MDIImageService`](#mdiimageservice) | class | 3 | 3 | 4 |
| 12 | [`MdiGaVersionService`](#mdigaversionservice) | class | 5 | 0 | 5 |
| 13 | [`MdiPreviewVersionService`](#mdipreviewversionservice) | class | 6 | 0 | 6 |
| 14 | [`OCRReqJobDetailsService`](#ocrreqjobdetailsservice) | class | 4 | 2 | 2 |
| 15 | [`OCRRequestDataExceptionLogService`](#ocrrequestdataexceptionlogservice) | class | 2 | 1 | 1 |
| 16 | [`OcrProjectService`](#ocrprojectservice) | class | 10 | 4 | 4 |
| 17 | [`OpenAIService`](#openaiservice) | class | 1 | 5 | 10 |
| 18 | [`OpenAiPromptConfigService`](#openaipromptconfigservice) | class | 4 | 0 | 0 |
| 19 | [`PurchaseOrderService`](#purchaseorderservice) | class | 9 | 5 | 5 |
| 20 | [`ReadModelService`](#readmodelservice) | class | 3 | 0 | 1 |
| 21 | [`RuleEngineService`](#ruleengineservice) | class | 3 | 1 | 1 |
| 22 | [`RulesService`](#rulesservice) | class | 8 | 0 | 0 |
| 23 | [`SOCRService`](#socrservice) | class | 16 | 0 | 5 |
| 24 | [`SOCRStudioService`](#socrstudioservice) | class | 5 | 0 | 2 |
| 25 | [`SystemSettingService`](#systemsettingservice) | class | 2 | 0 | 0 |
| 26 | [`VendorService`](#vendorservice) | class | 8 | 3 | 3 |
| 27 | [`XMLDownloadService`](#xmldownloadservice) | class | 2 | 4 | 4 |

---

## Class Details

### CompanyGSTService

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `CompanyGstRepository` | `companyGstRepository` |
| `CommonDao` | `commonDao` |

**Dependencies (Injected):**

- `CompanyGstRepository` -> `companyGstRepository`
- `CommonDao` -> `commonDao`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `JsonResponse` | `createGST` | `CompanyGSTNumbersDto dto` |
| `JsonResponse` | `updateGST` | `String id, CompanyGSTNumbersDto dto` |
| `JsonResponse` | `getGSTById` | `String id` |
| `JsonResponse` | `deleteGST` | `String id` |
| `Page<CompanyGSTNumbers>` | `findGSTPages` | `String gstNo, String logicalSystem, int pageIndex, int size, String orderBy` |

---

### ConditionalMappingService

**Type:** `class`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `JsonResponse` | `create` | `ConditionalMapping mapping` |
| `JsonResponse` | `get` | `String id` |
| `JsonResponse` | `remove` | `String id` |
| `JsonResponse` | `update` | `ConditionalMapping mapping, String id` |
| `Page<ConditionalMapping>` | `getPage` | `String orderBy, int page, int size, String logicalSystem` |

---

### CronService

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `socrTempFilePath` |
| `boolean` | `newEnabled` |
| `boolean` | `recognizingEnabled` |
| `SOCRService` | `socrService` |
| `InvoiceBufferRepository` | `invoiceBufferRepository` |
| `SendEmailService` | `sendEmailService` |

**Dependencies (Injected):**

- `SOCRService` -> `socrService`
- `InvoiceBufferRepository` -> `invoiceBufferRepository`
- `SendEmailService` -> `sendEmailService`

**Configuration Values:**

- `{'key': '${socrTempFilePath}', 'field': 'socrTempFilePath'}`
- `{'key': '${cron.expression.ocr.request.new}', 'field': 'newEnabled'}`
- `{'key': '${cron.expression.ocr.request.recognizing}', 'field': 'recognizingEnabled'}`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `void` | `convertPdfToPngNewDoc` | `-` |
| `void` | `convertPdfToPngNewDoc` | `boolean runManually` |
| `void` | `proceedNewRequest` | `SOCRRequestData socrRequestData` |
| `void` | `executeMDI` | `-` |
| `void` | `executeDataDerivation` | `-` |
| `void` | `executeDataDerivation` | `boolean runManually` |
| `void` | `executeMDI` | `boolean runManually` |
| `void` | `executeRuleEngine` | `-` |
| `void` | `executeRuleEngine` | `boolean runManually` |
| `void` | `sendEmailForStuckInvoices` | `-` |

---

### DataDerivationService

**Type:** `class`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `String` | `execute` | `String logicalSystem, String poField, DataDerivaion rule, SOCRResponse socrResponse, Optional<MDIResponse> mdiResponse, Optional<MdiResponsePreview> mdiResponsePreview` |

---

### DataMigrationService

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `VendorRepository` | `vendorRepository` |
| `VectorDocumentsRepository` | `vectorDocumentRepository` |
| `AzureOpenAiService` | `azureOpenAiService` |
| `S1LocationRepository` | `locationRepository` |

**Dependencies (Injected):**

- `VendorRepository` -> `vendorRepository`
- `VectorDocumentsRepository` -> `vectorDocumentRepository`
- `AzureOpenAiService` -> `azureOpenAiService`
- `S1LocationRepository` -> `locationRepository`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `void` | `insertVectorData` | `Vendor vendor` |
| `void` | `migrateDataVendor` | `-` |
| `void` | `migrateDataCostCenter` | `-` |
| `JsonResponse` | `trainVendor` | `String supplierId` |

---

### FormRecognizerService

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `socrTempFilePath` |
| `String` | `modelName` |
| `String` | `openAiApiKey` |
| `String` | `openAiUrl` |
| `String` | `openaidb` |

**Configuration Values:**

- `{'key': '${socrTempFilePath}', 'field': 'socrTempFilePath'}`
- `{'key': '${openai.model.completion}', 'field': 'modelName'}`
- `{'key': '${openai.secret.apikey}', 'field': 'openAiApiKey'}`
- `{'key': '${openai.completion.url}', 'field': 'openAiUrl'}`
- `{'key': '${openaidb}', 'field': 'openaidb'}`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `List<String>` | `getStages` | `-` |
| `Page<SOCRRequestData>` | `getAll` | `String fileName, String docId, String orderBy, int page, int size,    String clientTz, String stage, String projectId, String fromDate, String toDate, String requestId` |
| `JsonResponse` | `uploadFile` | `MultipartFile multiPartFile, String projectId, UserPrincipal loggedInUser` |
| `int` | `splitePage` | `int splitPageNo, String outputPath, PDDocument pDocument` |
| `JsonResponse` | `getByRequestId` | `String id` |
| `JsonResponse` | `getMDIResponse` | `String id` |
| `JsonResponse` | `getSOCRResponse` | `String id` |
| `JsonResponse` | `getOCRRequestData` | `String id` |
| `OcrRequestDataDetail` | `getDetail` | `String id, boolean mdi` |
| `JsonResponse` | `updateHeaderAndLineFields` | `String requestId, SOCRResponse socrResponse` |
| `void` | `lineItemMatchTest` | `String requestId, SOCRResponse socrResponse, List<String> purchaseOrderList, OcrProject ocrProject` |
| `void` | `fraudDetection` | `String requestId, Optional<SOCRResponse> socrResponseOpt` |
| `String` | `nonPoVendorIdDetection` | `String topVendors, String invoiceContent, boolean isCostCenter, Optional<OcrProject> ocrProject, String requestId` |
| `String` | `detemineVendor` | `MDIResponse mdiResponse,Optional<OcrProject> ocrProject` |
| `String` | `detemineVendor` | `MdiResponsePreview mdiResponse, Optional<OcrProject> ocrProject` |
| `String` | `getSyncData` | `String requestId, HttpServletResponse response` |
| `String` | `generateGeneralRegex` | `String inputString` |
| `void` | `matchLineItemGLAccounts` | `String requestId, Optional<SOCRResponse> socrOptional` |
| `String` | `determineCostCenter` | `Optional<MDIResponse> mdiResponse, Optional<OcrProject> ocrProject` |
| `void` | `GlCostIdentification` | `String requestId, Optional<SOCRResponse> socrResponseOpt, Optional<OcrProject> ocrProject` |
| `String` | `makeLineItemStringForAI` | `List<com.smartdocs.model.helper.LineItems> lineItems` |
| `void` | `grMatchLineItems` | `String requestId, SOCRResponse socrResponse, String poNumber, OcrProject ocrProject` |
| `List<GRItemTable>` | `getGoodReceipts` | `String poNumber, SOCRResponse socrResponse` |
| `void` | `applyVendorSpecificRules` | `SOCRResponse socrResponse, OcrProject ocrProject` |
| `String` | `getAllHeaderFields` | `List<SOCRResponseField> headerFields` |
| `String` | `getAllLineFields` | `List<SOCRResponseLineItem> lineFields` |

---

### GSTIdentifyService

**Type:** `class`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `List<String>` | `findPanNumber` | `String mdiResponse` |
| `List<String>` | `findGSTIN` | `String mdiResponse` |

---

### InvoiceFieldRulesService

**Type:** `class`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `SOCRResponse` | `executeAllRules` | `SOCRResponse socrResponse, OcrProject ocrFieldProfile,MDIResponse mdiResponse,MdiResponsePreview mdiResponsePreview` |

---

### JSEngineService

**Type:** `class`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `String` | `scriptCustomField` | `MDIResponse mdiResponse, OCRProjectFieldMapping mapping` |
| `String` | `scriptCustomField` | `MdiResponsePreview mdiResponse, OCRProjectFieldMapping mapping` |
| `String` | `executeLineItemScriptRules` | `MDIResponse mdiResponse,Rules rule` |
| `String` | `executeLineItemScriptRules` | `MdiResponsePreview mdiResponse,Rules rule` |
| `String` | `executeHeaderFieldsScriptRules` | `MDIResponse mdiResponse, Rules rule` |
| `String` | `executeHeaderFieldsScriptRules` | `MdiResponsePreview mdiResponsePreview, Rules rule` |

---

### LlmRulesService

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `LlmRulesRepository` | `llmRulesRepository` |

**Dependencies (Injected):**

- `LlmRulesRepository` -> `llmRulesRepository`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `JsonResponse` | `saveOrUpdate` | `LlmRuleRequestDto llmRuleRequestDto` |
| `Page<LlmRules>` | `listRules` | `String ruleName, int page, int size, String sortBy, String dir` |
| `List<LlmRules>` | `getRuleByProjectAndVendor` | `String projectId, String vendorId` |
| `JsonResponse` | `deleteRule` | `String id` |

---

### MDIImageService

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `socrTempFilePath` |
| `SocrRequestDataRepository` | `socrRequestDataRepository` |
| `SmartStoreConfigurationRepository` | `smartStoreConfigurationRepository` |
| `DocumentUploadService` | `documentUploadService` |

**Dependencies (Injected):**

- `SocrRequestDataRepository` -> `socrRequestDataRepository`
- `SmartStoreConfigurationRepository` -> `smartStoreConfigurationRepository`
- `DocumentUploadService` -> `documentUploadService`

**Configuration Values:**

- `{'key': '${socrTempFilePath}', 'field': 'socrTempFilePath'}`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `ResponseEntity<Object>` | `showImage` | `String docId, int pageNo` |
| `String` | `getJsonFile` | `String docId` |
| `void` | `pageSeperationAndImageProcessing` | `SOCRRequestData socrRequestData` |

---

### MdiGaVersionService

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `socrTempFilePath` |
| `boolean` | `isSignatureEnabled` |
| `boolean` | `poNumberEnable` |
| `boolean` | `poLineMatchEnable` |
| `boolean` | `fraudDetectionEnable` |

**Configuration Values:**

- `{'key': '${socrTempFilePath}', 'field': 'socrTempFilePath'}`
- `{'key': '${socr.signature.enable}', 'field': 'isSignatureEnabled'}`
- `{'key': '${po.number.enable}', 'field': 'poNumberEnable'}`
- `{'key': '${po.linematch.enable}', 'field': 'poLineMatchEnable'}`
- `{'key': '${fraud.detection.enable}', 'field': 'fraudDetectionEnable'}`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `void` | `reconizingProcessing` | `SOCRRequestData socrRequestData, OcrProject ocrProject` |
| `void` | `sendLicenseExhaustedEmail` | `LicenseConfig licenseConfig, AdminEmailConfig adminEmailConfig` |
| `SOCRResponse` | `getResponse` | `AnalyzeResult analyzeResult, String requestId, OcrProject ocrProject, MDIResponse mdiResponse, String url` |
| `SOCRResponse` | `processCustomFields` | `SOCRResponse response, MDIResponse mdiResponse, OcrProject ocrProject` |
| `String` | `processCustomFieldsForLineItem` | `List<Cell> cells, OcrProject ocrProject` |

---

### MdiPreviewVersionService

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `socrTempFilePath` |
| `boolean` | `isSignatureEnabled` |
| `boolean` | `poNumberEnable` |
| `boolean` | `poLineMatchEnable` |
| `boolean` | `fraudDetectionEnable` |
| `boolean` | `fileBytes` |

**Configuration Values:**

- `{'key': '${socrTempFilePath}', 'field': 'socrTempFilePath'}`
- `{'key': '${socr.signature.enable}', 'field': 'isSignatureEnabled'}`
- `{'key': '${po.number.enable}', 'field': 'poNumberEnable'}`
- `{'key': '${po.linematch.enable}', 'field': 'poLineMatchEnable'}`
- `{'key': '${fraud.detection.enable}', 'field': 'fraudDetectionEnable'}`
- `{'key': '${fileBytes}', 'field': 'fileBytes'}`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `void` | `reconizingProcessing` | `SOCRRequestData socrRequestData, OcrProject ocrProject` |
| `List<String>` | `multiplePoDetection` | `String requestId, SOCRResponse socrResponse` |
| `void` | `sendLicenseExhaustedEmail` | `LicenseConfig licenseConfig, AdminEmailConfig adminEmailConfig` |
| `SOCRResponse` | `getResponse` | `AnalyzeResult analyzeResult, String requestId, OcrProject ocrProject,    MdiResponsePreview mdiResponse, String url` |
| `SOCRResponse` | `processCustomFields` | `SOCRResponse response, MdiResponsePreview mdiResponse, OcrProject ocrProject` |
| `String` | `processCustomFieldsForLineItem` | `List<Cell> list, OcrProject ocrProject` |

---

### OCRReqJobDetailsService

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `OCRRequestJobDetailsRepository` | `ocrRequestJobDetailsRepository` |
| `OCRReqExecutionLogDao` | `ocReqExecutionLogDao` |

**Dependencies (Injected):**

- `OCRRequestJobDetailsRepository` -> `ocrRequestJobDetailsRepository`
- `OCRReqExecutionLogDao` -> `ocReqExecutionLogDao`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `Page<OCRRequestJobDetails>` | `getPage` | `String orderBy, int page, int size` |
| `Page<OCRReqExecutionLog>` | `getJobExecutionLogs` | `String orderBy, int page, int size, String requestId, String txId, String projectId,String jobId` |
| `JsonResponse` | `runJob` | `String id` |
| `JsonResponse` | `updateOCRRequestJobDetails` | `String id, OCRRequestJobDetailsDto ocrRequestJobDetailsDto` |

---

### OCRRequestDataExceptionLogService

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `OCRRequestDataExceptionLogRepository` | `ocrRequestDataExceptionLogRepository` |

**Dependencies (Injected):**

- `OCRRequestDataExceptionLogRepository` -> `ocrRequestDataExceptionLogRepository`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `void` | `addLog` | `Exception ex,String txId,String requestId,String stage,String projectId` |
| `OCRRequestDataExceptionLog` | `getByRequestId` | `String requestId` |

---

### OcrProjectService

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `OcrProjectRepository` | `ocrProjectRepository` |
| `OcrProjectDao` | `ocrProjectDao` |
| `SequenceDao` | `sequenceDao` |
| `ExcelGeneratorService` | `excelGeneratorService` |

**Dependencies (Injected):**

- `OcrProjectRepository` -> `ocrProjectRepository`
- `OcrProjectDao` -> `ocrProjectDao`
- `SequenceDao` -> `sequenceDao`
- `ExcelGeneratorService` -> `excelGeneratorService`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `JsonResponse` | `createOcrProject` | `OcrProjectDto ocrProjectDto` |
| `List<OcrProject>` | `getAllOcrProject` | `-` |
| `Optional<OcrProject>` | `getOcrProjectById` | `String id` |
| `JsonResponse` | `remove` | `String id` |
| `Page<OcrProject>` | `findOcrProjectPages` | `String name, int pageIndex, int size, String orderBy` |
| `List<OCRConfigResponse>` | `getAllNames` | `-` |
| `JsonResponse` | `updateOCRProject` | `String id, OcrProjectDto dto` |
| `JsonResponse` | `createDuplicate` | `String id` |
| `JsonResponse` | `createCustomRule` | `CustomFieldDto customFieldDto, String projectId` |
| `JsonResponse` | `convertExcelDataToOCRProject` | `InputStream inputStream` |

---

### OpenAIService

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `OcrProjectRepository` | `ocrProjectRepository` |
| `String` | `openAiApiKey` |
| `String` | `modelName` |
| `String` | `openAiUrl` |
| `String` | `embeddingModel` |
| `String` | `embeddingUrl` |
| `S1PurchaseOrderRepository` | `purchaseOrderRepository` |
| `AzureOpenAiService` | `azureOpenAiService` |
| `RfpAiPromptConfigRepository` | `rfpAiPromptConfigRepository` |
| `LLMLoggingService` | `llmLoggingService` |

**Dependencies (Injected):**

- `OcrProjectRepository` -> `ocrProjectRepository`
- `S1PurchaseOrderRepository` -> `purchaseOrderRepository`
- `AzureOpenAiService` -> `azureOpenAiService`
- `RfpAiPromptConfigRepository` -> `rfpAiPromptConfigRepository`
- `LLMLoggingService` -> `llmLoggingService`

**Configuration Values:**

- `{'key': '${openai.secret.apikey}', 'field': 'openAiApiKey'}`
- `{'key': '${openai.model.completion}', 'field': 'modelName'}`
- `{'key': '${openai.completion.url}', 'field': 'openAiUrl'}`
- `{'key': '${openai.model.embeddging}', 'field': 'embeddingModel'}`
- `{'key': '${openai.embedding.url}', 'field': 'embeddingUrl'}`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `MatchedItems` | `getLineItemMatchTestResponse` | `String invoiceData, List<String> purchaseOrderList, String projectId, String requestId, OcrProject ocrProject` |

---

### OpenAiPromptConfigService

**Type:** `class`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `JsonResponse` | `createConfig` | `OpenAiPromptConfig config` |
| `JsonResponse` | `getConfigById` | `String promptName` |
| `JsonResponse` | `updateConfig` | `String promptName, OpenAiPromptConfig config` |
| `JsonResponse` | `deleteConfig` | `String promptName` |

---

### PurchaseOrderService

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `PurchaseOrderRepository` | `purchaseOrderRepository` |
| `S1PurchaseOrderRepository` | `s1PurchaseOrderRepository` |
| `PurchaseOrderDao` | `purchaseOrderDao` |
| `S1PurchaseOrderDao` | `s1PurchaseOrderDao` |
| `MongoTemplate` | `mongoTemplate` |

**Dependencies (Injected):**

- `PurchaseOrderRepository` -> `purchaseOrderRepository`
- `S1PurchaseOrderRepository` -> `s1PurchaseOrderRepository`
- `PurchaseOrderDao` -> `purchaseOrderDao`
- `S1PurchaseOrderDao` -> `s1PurchaseOrderDao`
- `MongoTemplate` -> `mongoTemplate`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `JsonResponse` | `createPurchaseOrder` | `PurchaseOrderDto purchaseOrderDto` |
| `JsonResponse` | `getPurchaseOrder` | `String id` |
| `JsonResponse` | `removePurchaseOrder` | `String id` |
| `JsonResponse` | `updatePurchaseOrder` | `PurchaseOrderDto purchaseOrderDto, String id` |
| `Page<com.smartdocs.s1.model.PurchaseOrder>` | `getPurchaseOrders` | `String orderBy, int page, int size, String purchaseOrderNumber, String logicalSystem` |
| `List<PurchaseOrderDto>` | `convertExcelDataToPurchaseOrder` | `InputStream inputStream, String logicalSystem` |
| `PurchaseOrderData` | `createPoUsingPoData` | `PurchaseOrderData xml, String logicalSystem` |
| `String` | `convertNonStandardTypes` | `String jsonString` |
| `void` | `processJSONArray` | `JSONArray jsonArray, String logicalSystem` |

---

### ReadModelService

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `socrTempFilePath` |

**Configuration Values:**

- `{'key': '${socrTempFilePath}', 'field': 'socrTempFilePath'}`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `void` | `reconizingProcessing` | `SOCRRequestData socrRequestData, OcrProject ocrProject` |
| `SOCRResponse` | `getResponse` | `String requestId, OcrProject ocrProject, InvoiceNumValDto invoiceNumbers` |
| `void` | `sendLicenseExhaustedEmail` | `LicenseConfig licenseConfig, AdminEmailConfig adminEmailConfig` |

---

### RuleEngineService

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `JSEngineService` | `jsEngineService` |

**Dependencies (Injected):**

- `JSEngineService` -> `jsEngineService`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `String` | `execute` | `Rules rule, SOCRResponseField field, SOCRResponse socrResponse, MDIResponse mdiResponse, MdiResponsePreview mdiResponsePreview, OCRProjectFieldMapping ocrProjectFieldMapping` |
| `String` | `executeCommonScriptRule` | `SOCRResponse socrResponse, Rules rule` |
| `String` | `removeWholeText` | `String content, RuleItems item` |

---

### RulesService

**Type:** `class`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `JsonResponse` | `createRuleSet` | `RulesDto rulesDto, String projectId` |
| `List<Rules>` | `getAllRules` | `-` |
| `Rules` | `getRulesById` | `String id` |
| `JsonResponse` | `removeRulesById` | `String id` |
| `JsonResponse` | `updateRules` | `String id, RulesDto rulesDto, String projectId` |
| `Page<Rules>` | `getAllRulesPage` | `String projectId, Pageable pageable` |
| `JsonResponse` | `getRuleEngineLog` | `String requestId` |
| `JsonResponse` | `test` | `String id, TestRuleRequest request` |

---

### SOCRService

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `socrTempFilePath` |
| `boolean` | `isSignatureEnabled` |
| `boolean` | `poNumberEnable` |
| `boolean` | `poLineMatchEnable` |
| `boolean` | `fraudDetectionEnable` |

**Configuration Values:**

- `{'key': '${socrTempFilePath}', 'field': 'socrTempFilePath'}`
- `{'key': '${socr.signature.enable}', 'field': 'isSignatureEnabled'}`
- `{'key': '${po.number.enable}', 'field': 'poNumberEnable'}`
- `{'key': '${po.linematch.enable}', 'field': 'poLineMatchEnable'}`
- `{'key': '${fraud.detection.enable}', 'field': 'fraudDetectionEnable'}`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `JsonResponse` | `proceedToNextStage` | `String requestId` |
| `void` | `proceedNewRequest` | `SOCRRequestData socrRequestData` |
| `void` | `pageSeperationAndImageProcessing` | `SOCRRequestData socrRequestData` |
| `void` | `reconizingProcessing` | `SOCRRequestData socrRequestData, OcrProject ocrProject` |
| `void` | `executeRules` | `SOCRRequestData socrRequestData` |
| `void` | `processRules` | `SOCRRequestData socrRequestData, boolean poNumberEnable` |
| `void` | `executeDataDerivation` | `SOCRRequestData socrRequestData` |
| `String` | `getVendorId` | `Optional<MDIResponse> mdiResponse, Optional<MdiResponsePreview> mdiResponsePreview, Optional<OcrProject> ocrProject` |
| `JsonResponse` | `executeVerification` | `String requestId, SOCRResponse socrResponse` |
| `JsonResponse` | `backToPreviousStage` | `String requestId` |
| `JsonResponse` | `reProcessSOCRResponse` | `String requestId` |
| `void` | `executeSOCRResponse` | `OcrProject ocrProject, MDIResponse mdiResponse,SOCRResponse socrResponse,    SOCRRequestData socrRequestData` |
| `String` | `processCustomFieldsForLineItem` | `List<Cell> cells, OcrProject ocrProject` |
| `JsonResponse` | `socrProcess` | `-` |
| `String` | `processCustomFieldsForLineItemPreview` | `List<com.smartdocs.socr.preview.dto.Cell> cells, OcrProject ocrProject` |
| `void` | `executeSOCRResponse` | `OcrProject ocrProject, MdiResponsePreview mdiResponsePreview,SOCRResponse socrResponse,          SOCRRequestData socrRequestData` |

---

### SOCRStudioService

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `socrTempFilePath` |
| `String` | `stampAndSignURL` |

**Configuration Values:**

- `{'key': '${socrTempFilePath}', 'field': 'socrTempFilePath'}`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `boolean` | `verifySignature` | `File file` |
| `StampDto` | `stampAndPhysicalSign` | `File file` |
| `JsonResponse` | `addDocument` | `MultipartFile multiPartFile, String projectId, UserPrincipal logedInUser` |
| `int` | `splitePage` | `int splitPageNo, String outputPath,PDDocument pDocument` |
| `JsonResponse` | `executeMDI` | `String projectId, String txDocId, UserPrincipal loggedInUser` |

---

### SystemSettingService

**Type:** `class`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `void` | `update` | `String systemDefaultId, Object object` |
| `SystemSettings` | `get` | `String systemDefaultId` |

---

### VendorService

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `VendorRepository` | `vendorRepository` |
| `VendorDao` | `vendorDao` |
| `SchedularService` | `schedularService` |

**Dependencies (Injected):**

- `VendorRepository` -> `vendorRepository`
- `VendorDao` -> `vendorDao`
- `SchedularService` -> `schedularService`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `JsonResponse` | `createVendor` | `VendorDto vendorDto` |
| `JsonResponse` | `getVendor` | `String id` |
| `JsonResponse` | `getVendorBySupplierId` | `String id` |
| `Page<Vendor>` | `getVendors` | `String orderBy, int page, int size, String supplierId, String name,    String logicalSystem` |
| `JsonResponse` | `updateVendor` | `VendorDto vendorDto, String id` |
| `JsonResponse` | `removeVendor` | `String id` |
| `List<VendorDto>` | `convertExcelDataToVendor` | `InputStream inputStream, String logicalSystem` |
| `SupplierData` | `createSupplier` | `SupplierData supplData, String logicalSystem` |

---

### XMLDownloadService

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `SOCRResponseRepository` | `socrResponseRepository` |
| `OcrProjectRepository` | `ocrProjectRepository` |
| `InvoiceBufferRepository` | `invoiceBufferRepository` |
| `ChannelRepository` | `channelRepository` |

**Dependencies (Injected):**

- `SOCRResponseRepository` -> `socrResponseRepository`
- `OcrProjectRepository` -> `ocrProjectRepository`
- `InvoiceBufferRepository` -> `invoiceBufferRepository`
- `ChannelRepository` -> `channelRepository`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `SOCRDocumentReceive` | `getDocumentData` | `SOCRRequestData socrRequestData` |
| `SOCRDocumentReceive` | `getSyncData` | `SOCRRequestData socrRequestData` |

---

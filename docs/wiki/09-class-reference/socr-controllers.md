# Package: `com.smartdocs.socr.controllers`

_SOCR OCR pipeline REST controllers_

**Classes:** 11

## Class Index

| # | Class | Type | Methods | Dependencies | Fields |
|---|-------|------|---------|-------------|--------|
| 1 | [`CompanyGSTController`](#companygstcontroller) | class | 5 | 1 | 1 |
| 2 | [`DataBroweserController`](#databrowesercontroller) | class | 20 | 0 | 0 |
| 3 | [`DataMigrationController`](#datamigrationcontroller) | class | 3 | 1 | 1 |
| 4 | [`FormRecognizerController`](#formrecognizercontroller) | class | 21 | 0 | 0 |
| 5 | [`LlmRuleController`](#llmrulecontroller) | class | 4 | 1 | 1 |
| 6 | [`OCRProjectController`](#ocrprojectcontroller) | class | 11 | 1 | 1 |
| 7 | [`OCRReqJobDetailsController`](#ocrreqjobdetailscontroller) | class | 4 | 1 | 1 |
| 8 | [`OpenAiPromptConfigController`](#openaipromptconfigcontroller) | class | 4 | 0 | 0 |
| 9 | [`PropertiesFileController`](#propertiesfilecontroller) | class | 0 | 0 | 0 |
| 10 | [`RulesController`](#rulescontroller) | class | 8 | 1 | 1 |
| 11 | [`SystemSettingController`](#systemsettingcontroller) | class | 2 | 0 | 0 |

---

## Class Details

### CompanyGSTController

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `CompanyGSTService` | `gstService` |

**Dependencies (Injected):**

- `CompanyGSTService` -> `gstService`

**REST Endpoints:**

| Method | Path |
|--------|------|
| `RequestMapping` | `value = "/gst"` |
| `PostMapping` | `value = "/create"` |
| `PutMapping` | `value = "/{id}"` |
| `GetMapping` | `value = "/{id}",  produces = MediaType.APPLICATION_JSON_VALUE` |
| `DeleteMapping` | `value = "/delete/{id}"` |
| `GetMapping` | `value = "/page"` |

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `JsonResponse` | `createGST` | `@RequestBody CompanyGSTNumbersDto dto` |
| `JsonResponse` | `updateGST` | `@PathVariable("id"` |
| `JsonResponse` | `getGSTById` | `@PathVariable("id"` |
| `JsonResponse` | `deleteGST` | `@PathVariable("id"` |
| `Page<CompanyGSTNumbers>` | `findGSTPages` | `@RequestParam(name = "gstNo", required = false` |

---

### DataBroweserController

**Type:** `class`

**REST Endpoints:**

| Method | Path |
|--------|------|
| `RequestMapping` | `"/dataBrowser"` |
| `PostMapping` | `value = "/conditionalmapping"` |
| `PutMapping` | `value = "/conditionalmapping/{id}"` |
| `GetMapping` | `value = "/conditionalmapping/{id}"` |
| `DeleteMapping` | `value = "/conditionalmapping/{id}"` |
| `GetMapping` | `"/conditionalmapping"` |
| `PostMapping` | `value = "/vendor"` |
| `PutMapping` | `value = "/vendor/{id}"` |
| `GetMapping` | `value = "/vendor/{id}"` |
| `GetMapping` | `value = "/vendorById/{id}"` |
| `DeleteMapping` | `value = "/vendor/{id}"` |
| `GetMapping` | `"/vendor"` |
| `PostMapping` | `value = "/upload/vendor/{logicalSystem}"` |
| `PostMapping` | `value = "/purchaseOrder"` |
| `PutMapping` | `value = "/purchaseOrder/{id}"` |
| `GetMapping` | `value = "/purchaseOrder/{id}"` |
| `DeleteMapping` | `value = "/purchaseOrder/{id}"` |
| `GetMapping` | `"/purchaseOrder"` |
| `PostMapping` | `value = "/upload/purchaseOrder/{logicalSystem}"` |
| `GetMapping` | `value = "/poSync"` |
| `GetMapping` | `value = "/vendorSync"` |

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `JsonResponse` | `createMapping` | `@RequestBody ConditionalMapping mapping` |
| `JsonResponse` | `updateMapping` | `@PathVariable("id"` |
| `JsonResponse` | `getMapping` | `@PathVariable("id"` |
| `JsonResponse` | `deleteMapping` | `@PathVariable("id"` |
| `Page<ConditionalMapping>` | `getMappings` | `@RequestParam(name = "logicalSystem", required = false` |
| `JsonResponse` | `createVendor` | `@RequestBody VendorDto vendorDto` |
| `JsonResponse` | `updateVendor` | `@PathVariable("id"` |
| `JsonResponse` | `getVendor` | `@PathVariable("id"` |
| `JsonResponse` | `getVendorBySupplierId` | `@PathVariable("id"` |
| `JsonResponse` | `deleteVendor` | `@PathVariable("id"` |
| `Page<Vendor>` | `getVendors` | `@RequestParam(name = "name", required = false` |
| `JsonResponse` | `uploadVendorContactsPages` | `@RequestPart("file"` |
| `JsonResponse` | `createPurchaseOrder` | `@RequestBody PurchaseOrderDto purchaseOrderDto` |
| `JsonResponse` | `updatePurchaseOrder` | `@PathVariable("id"` |
| `JsonResponse` | `getPurchaseOrder` | `@PathVariable("id"` |
| `JsonResponse` | `deletePurchaseOrder` | `@PathVariable("id"` |
| `Page<PurchaseOrder>` | `getPurchaseOrder` | `@RequestParam(name = "purchaseOrderNumber", required = false` |
| `JsonResponse` | `uploadPurchaseOrder` | `@RequestPart("file"` |
| `JsonResponse` | `getPoSync` | `-` |
| `JsonResponse` | `getVendorSync` | `-` |

---

### DataMigrationController

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `DataMigrationService` | `dataMigrationService` |

**Dependencies (Injected):**

- `DataMigrationService` -> `dataMigrationService`

**REST Endpoints:**

| Method | Path |
|--------|------|
| `RequestMapping` | `"/migrate"` |
| `GetMapping` | `"/start"` |
| `GetMapping` | `"/location"` |
| `GetMapping` | `"/train/vendor/{supplierId}"` |

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `void` | `migrateData` | `-` |
| `String` | `migrateDataLocation` | `-` |
| `JsonResponse` | `trainVendor` | `@PathVariable String supplierId` |

---

### FormRecognizerController

**Type:** `class`

**REST Endpoints:**

| Method | Path |
|--------|------|
| `RequestMapping` | `value = "/formRecognizer"` |
| `GetMapping` | `value = "/stages/count"` |
| `GetMapping` | `value = "/page"` |
| `PostMapping` | `value = "/uploadFile/{projectId}"` |
| `GetMapping` | `value = "/{txDocId}"` |
| `GetMapping` | `value = "/getMDIResponse/{id}"` |
| `GetMapping` | `value = "/showImage/{docId}/{pageNo}"` |
| `GetMapping` | `value = "/getSOCRResponse/{id}"` |
| `GetMapping` | `value = "/downloadXML/{txDocId}", produces = MediaType.APPLICATION_XML_VALUE` |
| `GetMapping` | `"/sendNext/{requestId}"` |
| `GetMapping` | `value = "/getJsonFile/{docId}"` |
| `GetMapping` | `value = "/get/{txDocId}"` |
| `GetMapping` | `value = "/get/detail/{txDocId}"` |
| `PostMapping` | `value = "/studioUploadFile/{projectId}"` |
| `GetMapping` | `value = "/executeMDI/{projectId}/{txDocId}"` |
| `PostMapping` | `"/verification/process/{requestId}"` |
| `PostMapping` | `value = "/fields/{requestId}"` |
| `GetMapping` | `"/fraudDetection/{requestId}"` |
| `GetMapping` | `value ="/backToPreviousStage/{requestId}"` |
| `GetMapping` | `value = "/getSyncData/{requestId}", produces = MediaType.APPLICATION_XML_VALUE` |
| `GetMapping` | `"/multiFieldIdentify/{requestId}"` |
| `GetMapping` | `"/testCustomField/{projectId}/{requestId}"` |
| `GetMapping` | `"/executeRulesInVerification/{requestId}"` |
| `GetMapping` | `"/checkRule/{requstId}/{ruleId}"` |

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `Page<SOCRRequestData>` | `getAll` | `@RequestParam(name = "fileName", required = false` |
| `JsonResponse` | `analyzeInvoice` | `@Parameter(hidden = true` |
| `JsonResponse` | `getByRequestId` | `@PathVariable("txDocId"` |
| `JsonResponse` | `getMDIResponse` | `@PathVariable("id"` |
| `ResponseEntity<Object>` | `showImage` | `@PathVariable("docId"` |
| `JsonResponse` | `getSOCRResponse` | `@PathVariable("id"` |
| `void` | `getFormDocument` | `@PathVariable("txDocId"` |
| `JsonResponse` | `sendNext` | `@PathVariable("requestId"` |
| `String` | `getJsonFile` | `@PathVariable("docId"` |
| `JsonResponse` | `getOCRRestData` | `@PathVariable("txDocId"` |
| `OcrRequestDataDetail` | `getDetail` | `@PathVariable("txDocId"` |
| `JsonResponse` | `createNewDocForStudio` | `@Parameter(hidden = true` |
| `JsonResponse` | `executeMDIForStudio` | `@Parameter(hidden = true` |
| `JsonResponse` | `verificationProcess` | `@PathVariable("requestId"` |
| `JsonResponse` | `updateHeaderAndLineFields` | `@PathVariable("requestId"` |
| `void` | `fraudDetection` | `@PathVariable("requestId"` |
| `JsonResponse` | `backToPreviousStage` | `@PathVariable("requestId"` |
| `String` | `getSyncData` | `@PathVariable("requestId"` |
| `SOCRResponse` | `test` | `@PathVariable("projectId"` |
| `JsonResponse` | `executeRulesInVerification` | `@PathVariable("requestId"` |
| `String` | `checkRule` | `@PathVariable("requstId"` |

---

### LlmRuleController

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `LlmRulesService` | `llmRulesService` |

**Dependencies (Injected):**

- `LlmRulesService` -> `llmRulesService`

**REST Endpoints:**

| Method | Path |
|--------|------|
| `RequestMapping` | `"/ocrProject/lm-rule"` |
| `PostMapping` | `value = "/create"` |
| `GetMapping` | `value = "/getByProject"` |
| `GetMapping` | `"/getRules"` |
| `GetMapping` | `"/getRule"` |
| `DeleteMapping` | `"/deleteRule/{id}"` |

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `JsonResponse` | `createOcrProject` | `@RequestBody LlmRuleRequestDto llmRuleRequestDto` |
| `Page<LlmRules>` | `getRules` | `@RequestParam(required = false` |
| `List<LlmRules>` | `getRule` | `@RequestParam String projectId, @RequestParam String vendorId` |
| `JsonResponse` | `deleteRule` | `@PathVariable String id` |

---

### OCRProjectController

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `OcrProjectService` | `ocrProjectService` |

**Dependencies (Injected):**

- `OcrProjectService` -> `ocrProjectService`

**REST Endpoints:**

| Method | Path |
|--------|------|
| `RequestMapping` | `"/ocrProject"` |
| `PostMapping` | `value = "/create"` |
| `GetMapping` | `value = "/findAll"` |
| `GetMapping` | `value = "/findById/{id}"` |
| `DeleteMapping` | `value = "/delete/{id}"` |
| `GetMapping` | `value = "/page"` |
| `GetMapping` | `"/names"` |
| `PutMapping` | `"/{id}"` |
| `PostMapping` | `value = "/duplicate/{id}"` |
| `PutMapping` | `value = "/createCustomRule/{projectId}"` |
| `PostMapping` | `"/export"` |
| `PostMapping` | `value = "/upload"` |

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `JsonResponse` | `createOcrProject` | `@RequestBody OcrProjectDto ocrProjectDto` |
| `List<OcrProject>` | `getAllOcrProject` | `-` |
| `Optional<OcrProject>` | `getOcrProjectById` | `@PathVariable String id` |
| `JsonResponse` | `deleteById` | `@PathVariable String id` |
| `Page<OcrProject>` | `findOcrProjectPages` | `@RequestParam(name = "profileName", required = false` |
| `List<OCRConfigResponse>` | `getAllNamesWithDeatils` | `-` |
| `JsonResponse` | `updateOCRProject` | `@PathVariable String id, @RequestBody OcrProjectDto dto` |
| `JsonResponse` | `createDuplicate` | `@PathVariable("id"` |
| `JsonResponse` | `createCustomRule` | `@PathVariable("projectId"` |
| `ResponseEntity<byte[]>` | `downloadOCRProjectData` | `@RequestParam(value = "projectNameOrGuid", required = false` |
| `JsonResponse` | `uploadOCRProject` | `@RequestParam("file"` |

---

### OCRReqJobDetailsController

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `OCRReqJobDetailsService` | `ocrReqJobDetailsService` |

**Dependencies (Injected):**

- `OCRReqJobDetailsService` -> `ocrReqJobDetailsService`

**REST Endpoints:**

| Method | Path |
|--------|------|
| `RequestMapping` | `"/cronJob"` |
| `GetMapping` | `value = "/page"` |
| `GetMapping` | `value = "/executeLog/page"` |
| `GetMapping` | `"/runJob/{id}"` |
| `PutMapping` | `"/{id}"` |

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `Page<OCRRequestJobDetails>` | `getPage` | `@RequestParam(name = "order"` |
| `Page<OCRReqExecutionLog>` | `getJobExecutionLogs` | `@RequestParam(name = "txId", required = false` |
| `JsonResponse` | `runJob` | `@PathVariable("id"` |
| `JsonResponse` | `getJobDetails` | `@PathVariable("id"` |

---

### OpenAiPromptConfigController

**Type:** `class`

**REST Endpoints:**

| Method | Path |
|--------|------|
| `RequestMapping` | `"/api/prompt-configs"` |
| `GetMapping` | `"/{promptName}"` |
| `PutMapping` | `"/{promptName}"` |
| `DeleteMapping` | `"/{promptName}"` |

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `JsonResponse` | `createConfig` | `@RequestBody OpenAiPromptConfig config` |
| `JsonResponse` | `getConfigById` | `@PathVariable String promptName` |
| `JsonResponse` | `updateConfig` | `@PathVariable String promptName,             @RequestBody OpenAiPromptConfig config` |
| `JsonResponse` | `deleteConfig` | `@PathVariable String promptName` |

---

### PropertiesFileController

**Type:** `class`

**REST Endpoints:**

| Method | Path |
|--------|------|
| `RequestMapping` | `"/propertiesFile"` |

---

### RulesController

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `RulesService` | `rulesService` |

**Dependencies (Injected):**

- `RulesService` -> `rulesService`

**REST Endpoints:**

| Method | Path |
|--------|------|
| `RequestMapping` | `"/rules"` |
| `PostMapping` | `"/create"` |
| `GetMapping` | `value = "/findAll"` |
| `GetMapping` | `value = "/{id}"` |
| `DeleteMapping` | `value = "/{id}"` |
| `PutMapping` | `value = "/{id}"` |
| `GetMapping` | `value = "/getAll"` |
| `GetMapping` | `"/ruleEngineLog/{requestId}"` |
| `PostMapping` | `value = "/test/{id}"` |

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `JsonResponse` | `createRuleSet` | `@RequestBody RulesDto rulesDto, @RequestParam("projectId"` |
| `List<Rules>` | `getAllRules` | `-` |
| `Rules` | `getRulesById` | `@PathVariable(value = "id"` |
| `JsonResponse` | `removeRulesById` | `@PathVariable(value = "id"` |
| `JsonResponse` | `updateRules` | `@PathVariable(value = "id"` |
| `Page<Rules>` | `getAllRulesPage` | `@RequestParam(value = "projectId", required = false` |
| `JsonResponse` | `getRuleEngineLog` | `@PathVariable("requestId"` |
| `JsonResponse` | `testRule` | `@PathVariable(value = "id"` |

---

### SystemSettingController

**Type:** `class`

**REST Endpoints:**

| Method | Path |
|--------|------|
| `RequestMapping` | `"system-settings"` |
| `PutMapping` | `"/{systemDefaultId}"` |
| `GetMapping` | `"/{systemDefaultId}"` |

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `JsonResponse` | `putMethodName` | `@PathVariable String systemDefaultId, @RequestBody Object entity` |
| `SystemSettings` | `getMethodName` | `@PathVariable String systemDefaultId` |

---

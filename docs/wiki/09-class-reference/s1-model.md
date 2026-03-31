# Package: `com.smartdocs.s1.model`

_S1 module MongoDB document models_

**Classes:** 13

## Class Index

| # | Class | Type | Methods | Dependencies | Fields |
|---|-------|------|---------|-------------|--------|
| 1 | [`CompanyCode`](#companycode) | class | 18 | 0 | 8 |
| 2 | [`CostCenter`](#costcenter) | class | 0 | 0 | 9 |
| 3 | [`ExpenseType`](#expensetype) | class | 16 | 0 | 8 |
| 4 | [`GLAccount`](#glaccount) | class | 0 | 0 | 10 |
| 5 | [`GoodReceipt`](#goodreceipt) | class | 1 | 0 | 26 |
| 6 | [`Invoice`](#invoice) | class | 30 | 0 | 30 |
| 7 | [`InvoiceBuffer`](#invoicebuffer) | class | 1 | 0 | 30 |
| 8 | [`InvoiceType`](#invoicetype) | class | 30 | 0 | 30 |
| 9 | [`Location`](#location) | class | 0 | 0 | 7 |
| 10 | [`PurchaseOrder`](#purchaseorder) | class | 30 | 0 | 30 |
| 11 | [`Supplier`](#supplier) | class | 0 | 0 | 30 |
| 12 | [`User`](#user) | class | 0 | 0 | 30 |
| 13 | [`UserView`](#userview) | class | 12 | 0 | 6 |

---

## Class Details

### CompanyCode

**Type:** `class`

**MongoDB Collection:** `companycode`

**Fields:**

| Type | Name |
|------|------|
| `String` | `id` |
| `String` | `companycode` |
| `String` | `name` |
| `boolean` | `isMain` |
| `Address` | `primaryAddress` |
| `List<Address>` | `address` |
| `Long` | `createddatetime` |
| `Long` | `modifieddatetime` |

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `String` | `getId` | `-` |
| `void` | `setId` | `String id` |
| `String` | `getCompanycode` | `-` |
| `void` | `setCompanycode` | `String companycode` |
| `String` | `getName` | `-` |
| `void` | `setName` | `String name` |
| `List<Address>` | `getAddress` | `-` |
| `void` | `setAddress` | `List<Address> address` |
| `Long` | `getCreateddatetime` | `-` |
| `void` | `setCreateddatetime` | `Long createddatetime` |
| `Long` | `getModifieddatetime` | `-` |
| `void` | `setModifieddatetime` | `Long modifieddatetime` |
| `String` | `toString` | `-` |
| `void` | `copy` | `CompanyCode cc` |
| `Address` | `getPrimaryAddress` | `-` |
| `void` | `setPrimaryAddress` | `Address primaryAddress` |
| `boolean` | `isMain` | `-` |
| `void` | `setMain` | `boolean isMain` |

---

### CostCenter

**Type:** `class`

**MongoDB Collection:** `CostCenter`

**Fields:**

| Type | Name |
|------|------|
| `String` | `id` |
| `String` | `centerCode` |
| `String` | `name` |
| `String` | `description` |
| `String` | `logicalSystem` |
| `String` | `clientId` |
| `String` | `companyCode` |
| `String` | `profitCenter` |
| `String` | `status` |

---

### ExpenseType

**Type:** `class`

**MongoDB Collection:** `ExpenseType`

**Fields:**

| Type | Name |
|------|------|
| `String` | `id` |
| `String` | `type` |
| `String` | `glCode` |
| `String` | `name` |
| `String` | `description` |
| `String` | `priority` |
| `String` | `logicalSystem` |
| `boolean` | `special` |

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `String` | `getId` | `-` |
| `void` | `setId` | `String id` |
| `String` | `getGlCode` | `-` |
| `void` | `setGlCode` | `String glCode` |
| `String` | `getName` | `-` |
| `void` | `setName` | `String name` |
| `String` | `getDescription` | `-` |
| `void` | `setDescription` | `String description` |
| `String` | `getType` | `-` |
| `void` | `setType` | `String type` |
| `String` | `getPriority` | `-` |
| `void` | `setPriority` | `String priority` |
| `String` | `getLogicalSystem` | `-` |
| `void` | `setLogicalSystem` | `String logicalSystem` |
| `boolean` | `isSpecial` | `-` |
| `void` | `setSpecial` | `boolean special` |

---

### GLAccount

**Type:** `class`

**MongoDB Collection:** `GLAccount`

**Fields:**

| Type | Name |
|------|------|
| `String` | `id` |
| `String` | `accountNo` |
| `String` | `title` |
| `String` | `description` |
| `String` | `logicalSystem` |
| `String` | `clientId` |
| `String` | `companyCode` |
| `boolean` | `aiEnable` |
| `String` | `aiDescription` |
| `String` | `status` |

---

### GoodReceipt

**Type:** `class`

**MongoDB Collection:** `goodsReceipt`

**Fields:**

| Type | Name |
|------|------|
| `String` | `id` |
| `String` | `logicalSystem` |
| `String` | `clientId` |
| `String` | `ponumber` |
| `String` | `supplierId` |
| `String` | `grreference` |
| `String` | `createdBy` |
| `String` | `notes` |
| `String` | `grrId` |
| `String` | `grNo` |
| `String` | `fYear` |
| `String` | `creator` |
| `String` | `grRefNo` |
| `String` | `sapInvoiceNo` |
| `long` | `sspGRNumber` |
| `Integer` | `FYEAR` |
| `ZonedDateTime` | `grDate` |
| `Long` | `GR_REF` |
| `List<GRItm>` | `items` |
| `List<DocumentHelper>` | `attachments` |
| `List<CommentLog>` | `commentLogs` |
| `ZonedDateTime` | `createdDate` |
| `Boolean` | `isSAPSynch` |
| `ZonedDateTime` | `sapSynchDate` |
| `Boolean` | `isSAPSynchACK` |
| `String` | `deliveryNote` |

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `String` | `toString` | `-` |

---

### Invoice

**Type:** `class`

**MongoDB Collection:** `invoice`

**Fields:**

| Type | Name |
|------|------|
| `String` | `id` |
| `long` | `sspInvoiceReferenceNo` |
| `String` | `logicalSystem` |
| `String` | `clientId` |
| `String` | `invoiceNumber` |
| `String` | `sapInvoiceNo` |
| `String` | `fiInvoiceNo` |
| `String` | `fiInvoiceYear` |
| `String` | `companyCode` |
| `String` | `supplierId` |
| `String` | `supplier` |
| `BankDetail` | `bankDetails` |
| `boolean` | `oneTime` |
| `String` | `tempBufferId` |
| `ZonedDateTime` | `invoiceDate` |
| `String` | `capexNo` |
| `ZonedDateTime` | `dueDate` |
| `ZonedDateTime` | `createdDate` |
| `ZonedDateTime` | `supplyDate` |
| `ZonedDateTime` | `postedDate` |
| `String` | `msmeType` |
| `String` | `source` |
| `String` | `docheaderText` |
| `Address` | `remittoaddress` |
| `Address` | `shiptoaddress` |
| `String` | `currency` |
| `float` | `taxPercent` |
| `double` | `subTotal` |
| `double` | `discount` |
| `double` | `netAmount` |

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `String` | `getId` | `-` |
| `long` | `getSspInvoiceReferenceNo` | `-` |
| `String` | `getInvoiceNumber` | `-` |
| `String` | `getIrnNumber` | `-` |
| `void` | `setIrnNumber` | `String irnNumber` |
| `boolean` | `isUtility` | `-` |
| `void` | `setUtility` | `boolean utility` |
| `boolean` | `isAutoDebit` | `-` |
| `void` | `setAutoDebit` | `boolean autoDebit` |
| `ZonedDateTime` | `getInvoiceDate` | `-` |
| `ZonedDateTime` | `getDueDate` | `-` |
| `String` | `getStage` | `-` |
| `void` | `setStage` | `String stage` |
| `ZonedDateTime` | `getCreatedDate` | `-` |
| `ZonedDateTime` | `getSupplyDate` | `-` |
| `String` | `getBusinessSection` | `-` |
| `void` | `setBusinessSection` | `String businessSection` |
| `Address` | `getRemittoaddress` | `-` |
| `Address` | `getShiptoaddress` | `-` |
| `String` | `getPaymentterms` | `-` |
| `String` | `getFreightCarrier` | `-` |
| `String` | `getPoNumber` | `-` |
| `String` | `getInvoiceCategory` | `-` |
| `String` | `getSupplierId` | `-` |
| `String` | `getStatus` | `-` |
| `String` | `getInvoiceType` | `-` |
| `String` | `getCreator` | `-` |
| `String` | `getChannel` | `-` |
| `String` | `getRequestId` | `-` |
| `List<DocumentHelper>` | `getAttachments` | `-` |

---

### InvoiceBuffer

**Type:** `class`

**MongoDB Collection:** `InvoiceBuffer`

**Fields:**

| Type | Name |
|------|------|
| `String` | `id` |
| `String` | `logicalSystem` |
| `String` | `clientId` |
| `String` | `source` |
| `String` | `fromEmail` |
| `String` | `subject` |
| `String` | `channelEmail` |
| `String` | `status` |
| `int` | `totalAttachments` |
| `ZonedDateTime` | `receivedDate` |
| `DocumentHelper` | `email` |
| `String` | `invoiceDocId` |
| `String` | `originalInvoiceDocId` |
| `List<DocumentHelper>` | `attachments` |
| `String` | `title` |
| `String` | `jobId` |
| `String` | `txDocId` |
| `String` | `groupId` |
| `String` | `vendorGSTNumber` |
| `String` | `ocrMappingProfile` |
| `boolean` | `utility` |
| `String` | `technicalEmailId` |
| `String` | `emlHtmlData` |
| `String` | `portalInvoiceType` |
| `String` | `abbyAuth` |
| `String` | `abbyBatchId` |
| `String` | `abbySessionId` |
| `String` | `invoiceNumber` |
| `String` | `companyCode` |
| `String` | `supplierId` |

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `String` | `toString` | `-` |

---

### InvoiceType

**Type:** `class`

**MongoDB Collection:** `invoiceType`

**Fields:**

| Type | Name |
|------|------|
| `String` | `id` |
| `String` | `name` |
| `String` | `desc` |
| `List<String>` | `tags` |
| `boolean` | `defaultSelected` |
| `boolean` | `isSupplier` |
| `boolean` | `isRemitToAddress` |
| `boolean` | `isShipToAddress` |
| `String[]` | `requiredDocTypes` |
| `String` | `dynamicHeaderFields` |
| `String` | `dynamicLineFields` |
| `List<FormField>` | `headerFields` |
| `List<FormField>` | `lineFields` |
| `boolean` | `oneTime` |
| `List<BusinessRules>` | `businessRules` |
| `String` | `category` |
| `String` | `workflowEngine` |
| `boolean` | `addressEditable` |
| `boolean` | `portalApproval` |
| `boolean` | `pdfCreate` |
| `boolean` | `adhoc` |
| `String` | `pdfCreateDocType` |
| `boolean` | `retention` |
| `int` | `retentionPeriod` |
| `String` | `apAgent` |
| `String` | `workflowType` |
| `String` | `version` |
| `List<WFStage>` | `wfStages` |
| `String` | `complianceDocType` |
| `String` | `digitalSigDocType` |

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `String` | `getId` | `-` |
| `void` | `setId` | `String id` |
| `String` | `getName` | `-` |
| `void` | `setName` | `String name` |
| `String` | `getDesc` | `-` |
| `void` | `setDesc` | `String desc` |
| `boolean` | `isSupplier` | `-` |
| `void` | `setSupplier` | `boolean isSupplier` |
| `String[]` | `getRequiredDocTypes` | `-` |
| `void` | `setRequiredDocTypes` | `String[] requiredDocTypes` |
| `List<BusinessRules>` | `getBusinessRules` | `-` |
| `void` | `setBusinessRules` | `List<BusinessRules> businessRules` |
| `List<FormField>` | `getHeaderFields` | `-` |
| `void` | `setHeaderFields` | `List<FormField> headerFields` |
| `List<FormField>` | `getLineFields` | `-` |
| `void` | `setLineFields` | `List<FormField> lineFields` |
| `String` | `getDynamicHeaderFields` | `-` |
| `void` | `setDynamicHeaderFields` | `String dynamicHeaderFields` |
| `String` | `getDynamicLineFields` | `-` |
| `void` | `setDynamicLineFields` | `String dynamicLineFields` |
| `String` | `getCategory` | `-` |
| `void` | `setCategory` | `String category` |
| `boolean` | `isRemitToAddress` | `-` |
| `void` | `setRemitToAddress` | `boolean isRemitToAddress` |
| `boolean` | `isShipToAddress` | `-` |
| `void` | `setShipToAddress` | `boolean isShipToAddress` |
| `boolean` | `isDefaultSelected` | `-` |
| `void` | `setDefaultSelected` | `boolean defaultSelected` |
| `List<String>` | `getTags` | `-` |
| `void` | `setTags` | `List<String> tags` |

---

### Location

**Type:** `class`

**MongoDB Collection:** `Location`

**Fields:**

| Type | Name |
|------|------|
| `String` | `id` |
| `String` | `name` |
| `Address` | `address` |
| `String` | `description` |
| `String` | `imageUrl` |
| `String` | `costCenter` |
| `List<UserView>` | `managers` |

---

### PurchaseOrder

**Type:** `class`

**MongoDB Collection:** `purchaseorder`

**Fields:**

| Type | Name |
|------|------|
| `String` | `id` |
| `String` | `purchaseOrderNumber` |
| `String` | `poDesc` |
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
| `boolean` | `synapseSyncStatus` |
| `String` | `supplierName` |
| `String` | `notes` |
| `List<DocumentHelper>` | `attachments` |
| `List<DocumentHelper>` | `originalDocuments` |
| `List<POitmHelper>` | `poitms` |
| `boolean` | `isUpdate` |
| `boolean` | `bgExists` |
| `boolean` | `hundi` |
| `boolean` | `billOFEntry` |
| `boolean` | `ldExists` |
| `boolean` | `retentionClause` |

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `String` | `getId` | `-` |
| `void` | `setId` | `String id` |
| `String` | `getPurchaseOrderNumber` | `-` |
| `void` | `setPurchaseOrderNumber` | `String purchaseOrderNumber` |
| `String` | `getCompanyCode` | `-` |
| `void` | `setCompanyCode` | `String companyCode` |
| `ZonedDateTime` | `getDeliveryDate` | `-` |
| `void` | `setDeliveryDate` | `ZonedDateTime deliveryDate` |
| `String` | `getPurchasingOrg` | `-` |
| `void` | `setPurchasingOrg` | `String purchasingOrg` |
| `String` | `getPurchasingGroup` | `-` |
| `void` | `setPurchasingGroup` | `String purchasingGroup` |
| `String` | `getPoType` | `-` |
| `void` | `setPoType` | `String poType` |
| `ZonedDateTime` | `getPoDate` | `-` |
| `void` | `setPoDate` | `ZonedDateTime poDate` |
| `String` | `getPaymentTerms` | `-` |
| `void` | `setPaymentTerms` | `String paymentTerms` |
| `String` | `getContractNo` | `-` |
| `void` | `setContractNo` | `String contractNo` |
| `String` | `getBuyer` | `-` |
| `void` | `setBuyer` | `String buyer` |
| `String` | `getStatus` | `-` |
| `void` | `setStatus` | `String status` |
| `String` | `getRequestor` | `-` |
| `void` | `setRequestor` | `String requestor` |
| `List<Address>` | `getRemitToAddress` | `-` |
| `void` | `setRemitToAddress` | `List<Address> remitToAddress` |
| `List<Address>` | `getShipToAddress` | `-` |
| `void` | `setShipToAddress` | `List<Address> shipToAddress` |

---

### Supplier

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
| `String` | `phoneExtension` |
| `String` | `fax` |
| `String` | `faxCntryCode` |
| `String` | `ssnNo` |
| `String` | `empIdNo` |
| `boolean` | `paymentBlock` |
| `boolean` | `msme` |
| `String` | `msmeType` |
| `Address` | `address` |
| `String` | `location` |
| `String` | `accountingGroup` |
| `DiverseBusinessStatus` | `diverseBusinessStatus` |
| `List<WithHoldingTax>` | `tax` |
| `List<CompanyEntitiy>` | `companies` |
| `String` | `paymentTerms` |
| `String` | `proprietorName` |
| `List<BankAccount>` | `bankaccounts` |
| `List<Contact>` | `contacts` |
| `List<DocumentHelper>` | `documents` |
| `List<String>` | `productCategories` |
| `List<DiverseBusinessClassifications>` | `diverseBusinessClassifications` |
| `String` | `category` |
| `boolean` | `isDBVendor` |

---

### User

**Type:** `class`

**MongoDB Collection:** `user`

**Fields:**

| Type | Name |
|------|------|
| `String` | `id` |
| `String` | `email` |
| `String` | `name` |
| `String` | `password` |
| `String` | `firstname` |
| `String` | `lastname` |
| `String` | `mobile` |
| `String` | `countryCode` |
| `String` | `location` |
| `String` | `language` |
| `String` | `timezone` |
| `String` | `dateformate` |
| `String` | `timeFormate` |
| `String` | `dateAndTimeFormate` |
| `String` | `decimalformate` |
| `String` | `currency` |
| `String` | `supplier` |
| `String` | `supplierId` |
| `String` | `systemId` |
| `String` | `role` |
| `String` | `companycode` |
| `String` | `azureId` |
| `String` | `pic` |
| `String` | `dafaultLogicalSystem` |
| `String` | `dafaultPOInvoiceType` |
| `String` | `dafaultNPOInvoiceType` |
| `Long` | `createddatetime` |
| `Long` | `modifieddatetime` |
| `int` | `invalidPasswordAttempts` |
| `String` | `profileId` |

---

### UserView

**Type:** `class`

**MongoDB Collection:** `user`

**Fields:**

| Type | Name |
|------|------|
| `String` | `email` |
| `String` | `firstname` |
| `String` | `lastname` |
| `String` | `mobile` |
| `String` | `role` |
| `List<CustomRoles>` | `userRoles` |

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `String` | `getEmail` | `-` |
| `String` | `getFirstname` | `-` |
| `String` | `getLastname` | `-` |
| `String` | `getMobile` | `-` |
| `String` | `getRole` | `-` |
| `List<CustomRoles>` | `getUserRoles` | `-` |
| `void` | `setEmail` | `String email` |
| `void` | `setFirstname` | `String firstname` |
| `void` | `setLastname` | `String lastname` |
| `void` | `setMobile` | `String mobile` |
| `void` | `setRole` | `String role` |
| `void` | `setUserRoles` | `List<CustomRoles> userRoles` |

---

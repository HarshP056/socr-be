# Package: `com.smartdocs.model.helper`

_Embedded document helper classes_

**Classes:** 31

## Class Index

| # | Class | Type | Methods | Dependencies | Fields |
|---|-------|------|---------|-------------|--------|
| 1 | [`ActivityLog`](#activitylog) | class | 30 | 0 | 22 |
| 2 | [`Address`](#address) | class | 0 | 0 | 10 |
| 3 | [`AdhocApprover`](#adhocapprover) | class | 4 | 0 | 2 |
| 4 | [`BankDetail`](#bankdetail) | class | 20 | 0 | 10 |
| 5 | [`ChannelFieldConfig`](#channelfieldconfig) | class | 0 | 0 | 5 |
| 6 | [`ChannelFtpConfig`](#channelftpconfig) | class | 0 | 0 | 11 |
| 7 | [`ChannelImapConfig`](#channelimapconfig) | class | 0 | 0 | 10 |
| 8 | [`ChannelNotificationConfig`](#channelnotificationconfig) | class | 0 | 0 | 9 |
| 9 | [`ChannelOauthConfig`](#channeloauthconfig) | class | 0 | 0 | 8 |
| 10 | [`ChannelRestAPIConfig`](#channelrestapiconfig) | class | 0 | 0 | 4 |
| 11 | [`CommentLog`](#commentlog) | class | 12 | 0 | 6 |
| 12 | [`ConfirmationCheckList`](#confirmationchecklist) | class | 10 | 0 | 5 |
| 13 | [`CustomUser`](#customuser) | class | 4 | 0 | 2 |
| 14 | [`DocIdConfigField`](#docidconfigfield) | class | 0 | 0 | 5 |
| 15 | [`DocumentHelper`](#documenthelper) | class | 0 | 0 | 15 |
| 16 | [`GRLines`](#grlines) | class | 0 | 0 | 4 |
| 17 | [`GeneralState`](#generalstate) | class | 8 | 0 | 4 |
| 18 | [`GlobalConfig`](#globalconfig) | class | 0 | 0 | 0 |
| 19 | [`InvoiceBufferDField`](#invoicebufferdfield) | class | 0 | 0 | 2 |
| 20 | [`InvoiceBufferHField`](#invoicebufferhfield) | class | 0 | 0 | 2 |
| 21 | [`InvoiceBufferLField`](#invoicebufferlfield) | class | 0 | 0 | 2 |
| 22 | [`InvoiceDuplicateRuleResult`](#invoiceduplicateruleresult) | class | 14 | 0 | 7 |
| 23 | [`InvoiceGSTDetails`](#invoicegstdetails) | class | 21 | 0 | 10 |
| 24 | [`InvoieValidationResult`](#invoievalidationresult) | class | 18 | 0 | 9 |
| 25 | [`LineItems`](#lineitems) | class | 0 | 0 | 30 |
| 26 | [`MetaData`](#metadata) | class | 0 | 0 | 20 |
| 27 | [`MetaDataMapping`](#metadatamapping) | class | 0 | 0 | 6 |
| 28 | [`OCRProcessLog`](#ocrprocesslog) | class | 0 | 0 | 6 |
| 29 | [`UtilityInvoiceData`](#utilityinvoicedata) | class | 10 | 0 | 5 |
| 30 | [`WFConditions`](#wfconditions) | class | 0 | 0 | 3 |
| 31 | [`WorkFlowState`](#workflowstate) | class | 20 | 0 | 10 |

---

## Class Details

### ActivityLog

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `int` | `step` |
| `int` | `seq` |
| `String` | `activityCode` |
| `String` | `activity` |
| `String` | `userName` |
| `String` | `userEmail` |
| `String` | `actualUser` |
| `String` | `comment` |
| `ZonedDateTime` | `dateTime` |
| `boolean` | `isCollaborate` |
| `String` | `collaboratedWith` |
| `boolean` | `synWithSAP` |
| `String` | `channel` |
| `String` | `type` |
| `String` | `exception` |
| `List<DocumentHelper>` | `attachments` |
| `String` | `onBehalfEmail` |
| `String` | `onBehalfUserName` |
| `String` | `signedPersonRole` |
| `String` | `collaboratedWithName` |
| `String` | `ip` |
| `String` | `displayName` |

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `void` | `addAttachments` | `DocumentHelper attachment` |
| `int` | `getStep` | `-` |
| `int` | `getSeq` | `-` |
| `String` | `getActivityCode` | `-` |
| `String` | `getActivity` | `-` |
| `String` | `getUserName` | `-` |
| `List<DocumentHelper>` | `getAttachments` | `-` |
| `void` | `setAttachments` | `List<DocumentHelper> attachments` |
| `String` | `getUserEmail` | `-` |
| `String` | `getComment` | `-` |
| `String` | `getSignedPersonRole` | `-` |
| `void` | `setSignedPersonRole` | `String signedPersonRole` |
| `ZonedDateTime` | `getDateTime` | `-` |
| `void` | `setStep` | `int step` |
| `void` | `setSeq` | `int seq` |
| `void` | `setActivityCode` | `String activityCode` |
| `void` | `setActivity` | `String activity` |
| `void` | `setUserName` | `String userName` |
| `void` | `setUserEmail` | `String userEmail` |
| `void` | `setComment` | `String comment` |
| `void` | `setDateTime` | `ZonedDateTime dateTime` |
| `String` | `getActualUser` | `-` |
| `void` | `setActualUser` | `String actualUser` |
| `String` | `getCollaboratedWithName` | `-` |
| `void` | `setCollaboratedWithName` | `String collaboratedWithName` |
| `String` | `getIp` | `-` |
| `void` | `setIp` | `String ip` |
| `boolean` | `isSynWithSAP` | `-` |
| `void` | `setSynWithSAP` | `boolean synWithSAP` |
| `String` | `toString` | `-` |

---

### Address

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `name` |
| `String` | `address1` |
| `String` | `address2` |
| `String` | `address3` |
| `String` | `city` |
| `String` | `country` |
| `String` | `zip` |
| `String` | `location` |
| `String` | `state` |
| `String` | `district` |

---

### AdhocApprover

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `int` | `step` |
| `List<String>` | `approvers` |

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `int` | `getStep` | `-` |
| `List<String>` | `getApprovers` | `-` |
| `void` | `setStep` | `int step` |
| `void` | `setApprovers` | `List<String> approvers` |

---

### BankDetail

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `accName` |
| `String` | `name` |
| `String` | `routingNumber` |
| `String` | `accountNumber` |
| `String` | `address` |
| `String` | `ifscCode` |
| `String` | `swiftCode` |
| `String` | `iban` |
| `String` | `currency` |
| `String` | `paymentMethod` |

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `String` | `getName` | `-` |
| `void` | `setName` | `String name` |
| `String` | `getAccountNumber` | `-` |
| `void` | `setAccountNumber` | `String accountNumber` |
| `String` | `getAddress` | `-` |
| `void` | `setAddress` | `String address` |
| `String` | `getIfscCode` | `-` |
| `void` | `setIfscCode` | `String ifscCode` |
| `String` | `getSwiftCode` | `-` |
| `void` | `setSwiftCode` | `String swiftCode` |
| `String` | `getRoutingNumber` | `-` |
| `void` | `setRoutingNumber` | `String routingNumber` |
| `String` | `getIban` | `-` |
| `void` | `setIban` | `String iban` |
| `String` | `getCurrency` | `-` |
| `void` | `setCurrency` | `String currency` |
| `String` | `getAccName` | `-` |
| `void` | `setAccName` | `String accName` |
| `String` | `getPaymentMethod` | `-` |
| `void` | `setPaymentMethod` | `String paymentMethod` |

---

### ChannelFieldConfig

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `field` |
| `String` | `regex` |
| `String` | `scope` |
| `String` | `type` |
| `String` | `value` |

---

### ChannelFtpConfig

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `username` |
| `String` | `password` |
| `String` | `host` |
| `int` | `port` |
| `String` | `invoiceInputFolder` |
| `String` | `invoiceSupportingDocFolder` |
| `String` | `invoiceMetadataFolder` |
| `String` | `invoiceOutputFolder` |
| `String` | `invoiceSupportingDocOutputFolder` |
| `String` | `invoiceMetadataOutputFolder` |
| `String` | `dataFolder` |

---

### ChannelImapConfig

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `host` |
| `int` | `port` |
| `String` | `username` |
| `String` | `mailStoredProtocol` |
| `String` | `securedConnection` |
| `String` | `smtpHost` |
| `String` | `smtpPort` |
| `String` | `password` |
| `String` | `tlsV` |
| `String` | `ssl` |

---

### ChannelNotificationConfig

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `boolean` | `enabled` |
| `boolean` | `issuccess` |
| `String` | `successTemplate` |
| `boolean` | `isNoAttachment` |
| `String` | `noAttachmentTemplate` |
| `boolean` | `isfileSizeExceeded` |
| `String` | `fileSizeExceededTemplate` |
| `boolean` | `isNonSupportedAttachment` |
| `String` | `nonSupportedAttachmentTemplate` |

---

### ChannelOauthConfig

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

### ChannelRestAPIConfig

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `appId` |
| `String` | `appSecret` |
| `String` | `encodingMethod` |
| `ZonedDateTime` | `expiryDate` |

---

### CommentLog

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `comment` |
| `ZonedDateTime` | `dateTime` |
| `String` | `userEmail` |
| `String` | `previousStatus` |
| `String` | `newStatus` |
| `boolean` | `workFlow` |

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `String` | `getComment` | `-` |
| `void` | `setComment` | `String comment` |
| `ZonedDateTime` | `getDateTime` | `-` |
| `void` | `setDateTime` | `ZonedDateTime dateTime` |
| `String` | `getUserEmail` | `-` |
| `void` | `setUserEmail` | `String userEmail` |
| `String` | `getPreviousStatus` | `-` |
| `void` | `setPreviousStatus` | `String previousStatus` |
| `String` | `getNewStatus` | `-` |
| `void` | `setNewStatus` | `String newStatus` |
| `boolean` | `isWorkFlow` | `-` |
| `void` | `setWorkFlow` | `boolean workFlow` |

---

### ConfirmationCheckList

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `id` |
| `String` | `title` |
| `String` | `index` |
| `boolean` | `selected` |
| `boolean` | `isRequired` |

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `String` | `getTitle` | `-` |
| `void` | `setTitle` | `String title` |
| `boolean` | `isRequired` | `-` |
| `void` | `setRequired` | `boolean isRequired` |
| `String` | `getId` | `-` |
| `void` | `setId` | `String id` |
| `String` | `getIndex` | `-` |
| `void` | `setIndex` | `String index` |
| `boolean` | `isSelected` | `-` |
| `void` | `setSelected` | `boolean selected` |

---

### CustomUser

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `name` |
| `String` | `email` |

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `String` | `getName` | `-` |
| `void` | `setName` | `String name` |
| `String` | `getEmail` | `-` |
| `void` | `setEmail` | `String email` |

---

### DocIdConfigField

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `field` |
| `String` | `regex` |
| `String` | `scope` |
| `String` | `type` |
| `String` | `value` |

---

### DocumentHelper

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `systemId` |
| `String` | `documentid` |
| `String` | `filename` |
| `String` | `filetype` |
| `String` | `fileSize` |
| `String` | `attid` |
| `String` | `arid` |
| `String` | `documentNo` |
| `String` | `documentType` |
| `String` | `uploadedBy` |
| `ZonedDateTime` | `uploadedDate` |
| `boolean` | `primaryDoc` |
| `String` | `category` |
| `String` | `documentTypeDesc` |
| `String` | `primary` |

---

### GRLines

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `grnNo` |
| `String` | `grLineNo` |
| `double` | `quantity` |
| `String` | `poLineNumber` |

---

### GeneralState

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `status` |
| `String` | `stlStatus` |
| `WorkFlowState` | `wfState` |
| `String` | `stage` |

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `String` | `getStatus` | `-` |
| `void` | `setStatus` | `String status` |
| `String` | `getStlStatus` | `-` |
| `void` | `setStlStatus` | `String stlStatus` |
| `WorkFlowState` | `getWfState` | `-` |
| `void` | `setWfState` | `WorkFlowState wfState` |
| `String` | `getStage` | `-` |
| `void` | `setStage` | `String stage` |

---

### GlobalConfig

**Type:** `class`

---

### InvoiceBufferDField

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `key` |
| `String` | `value` |

---

### InvoiceBufferHField

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `key` |
| `String` | `value` |

---

### InvoiceBufferLField

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `key` |
| `String` | `value` |

---

### InvoiceDuplicateRuleResult

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `Long` | `sspInvoiceReferenceNo` |
| `String` | `invoiceNumber` |
| `String` | `category` |
| `String` | `vendorId` |
| `String` | `vendorName` |
| `Double` | `amount` |
| `String` | `currency` |

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `Long` | `getSspInvoiceReferenceNo` | `-` |
| `void` | `setSspInvoiceReferenceNo` | `Long sspInvoiceReferenceNo` |
| `String` | `getInvoiceNumber` | `-` |
| `void` | `setInvoiceNumber` | `String invoiceNumber` |
| `String` | `getCategory` | `-` |
| `void` | `setCategory` | `String category` |
| `String` | `getVendorName` | `-` |
| `void` | `setVendorName` | `String vendorName` |
| `Double` | `getAmount` | `-` |
| `void` | `setAmount` | `Double amount` |
| `String` | `getCurrency` | `-` |
| `void` | `setCurrency` | `String currency` |
| `String` | `getVendorId` | `-` |
| `void` | `setVendorId` | `String vendorId` |

---

### InvoiceGSTDetails

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `sellerGstin` |
| `String` | `buyerGstin` |
| `String` | `docNo` |
| `String` | `docTyp` |
| `String` | `docDt` |
| `Double` | `totInvVal` |
| `int` | `itemCnt` |
| `String` | `mainHsnCode` |
| `Object` | `irn` |
| `String` | `irnDt` |

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `String` | `getSellerGstin` | `-` |
| `void` | `setSellerGstin` | `String sellerGstin` |
| `String` | `getBuyerGstin` | `-` |
| `void` | `setBuyerGstin` | `String buyerGstin` |
| `String` | `getDocNo` | `-` |
| `void` | `setDocNo` | `String docNo` |
| `String` | `getDocTyp` | `-` |
| `void` | `setDocTyp` | `String docTyp` |
| `String` | `getDocDt` | `-` |
| `void` | `setDocDt` | `String docDt` |
| `Double` | `getTotInvVal` | `-` |
| `void` | `setTotInvVal` | `Double totInvVal` |
| `int` | `getItemCnt` | `-` |
| `void` | `setItemCnt` | `int itemCnt` |
| `String` | `getMainHsnCode` | `-` |
| `void` | `setMainHsnCode` | `String mainHsnCode` |
| `Object` | `getIrn` | `-` |
| `void` | `setIrn` | `Object irn` |
| `String` | `getIrnDt` | `-` |
| `void` | `setIrnDt` | `String irnDt` |
| `String` | `toString` | `-` |

---

### InvoieValidationResult

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `boolean` | `success` |
| `String` | `type` |
| `String` | `message` |
| `String` | `description` |
| `List<String>` | `messages` |
| `List<InvoiceDuplicateRuleResult>` | `result` |
| `String` | `stage` |
| `Object` | `gstReturns` |
| `List<Object>` | `vendorBlockCheck` |

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `boolean` | `isSuccess` | `-` |
| `String` | `getType` | `-` |
| `String` | `getStage` | `-` |
| `void` | `setStage` | `String stage` |
| `void` | `setSuccess` | `boolean success` |
| `void` | `setType` | `String type` |
| `String` | `getMessage` | `-` |
| `List<InvoiceDuplicateRuleResult>` | `getResult` | `-` |
| `void` | `setResult` | `List<InvoiceDuplicateRuleResult> result` |
| `void` | `setMessage` | `String message` |
| `List<String>` | `getMessages` | `-` |
| `void` | `setMessages` | `List<String> messages` |
| `String` | `getDescription` | `-` |
| `void` | `setDescription` | `String description` |
| `Object` | `getGstReturns` | `-` |
| `void` | `setGstReturns` | `Object gstReturns` |
| `List<Object>` | `getVendorBlockCheck` | `-` |
| `void` | `setVendorBlockCheck` | `List<Object> vendorBlockCheck` |

---

### LineItems

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `poNumber` |
| `String` | `poLineNumber` |
| `String` | `poDesc` |
| `String` | `grnNo` |
| `String` | `sesNo` |
| `String` | `materialCode` |
| `String` | `materialGroup` |
| `String` | `materialDescription` |
| `Double` | `quantity` |
| `String` | `unitofmeasure` |
| `double` | `unitPrice` |
| `double` | `invUnitPrice` |
| `double` | `discountAmount` |
| `double` | `netAmount` |
| `double` | `tax` |
| `double` | `taxPercent` |
| `double` | `subTotal` |
| `double` | `total` |
| `ZonedDateTime` | `deliveryDate` |
| `Address` | `shipToAddress` |
| `String` | `glAccountCode` |
| `String` | `glAccountDesc` |
| `String` | `costCenter` |
| `String` | `costCenterDesc` |
| `String` | `wbsElement` |
| `String` | `wbsElementDesc` |
| `String` | `supplierPartNo` |
| `String` | `datesOfService` |
| `String` | `storageLocation` |
| `String` | `storageLocationDesc` |

---

### MetaData

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `plant` |
| `String` | `poNumber` |
| `String` | `invoiceNumber` |
| `String` | `vehicleNumber` |
| `String` | `remarks` |
| `int` | `fiscalYear` |
| `ZonedDateTime` | `challanDate` |
| `boolean` | `poChecked` |
| `String` | `invoiceCategory` |
| `String` | `companyCode` |
| `String` | `deliveryChallanNumb` |
| `ZonedDateTime` | `vehicleEntryDate` |
| `boolean` | `vehicleRcChecked` |
| `boolean` | `invEwayBillsChecked` |
| `boolean` | `vehicleRoadWorthy` |
| `boolean` | `safetyInstructionGiven` |
| `boolean` | `vehiclePucChecked` |
| `boolean` | `vehicleInsuranceChecked` |
| `boolean` | `driverLicenseChecked` |
| `String` | `workStationName` |

---

### MetaDataMapping

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `type` |
| `String` | `xmlField` |
| `String` | `dataField` |
| `String` | `tableField` |
| `String` | `dateFormat` |
| `boolean` | `enable` |

---

### OCRProcessLog

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `Long` | `id` |
| `String` | `fileName` |
| `String` | `status` |
| `ZonedDateTime` | `sentToFTP` |
| `String` | `ftpServer` |
| `ZonedDateTime` | `receivedFromFTP` |

---

### UtilityInvoiceData

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `accountNo` |
| `String` | `assetCode` |
| `Long` | `assetId` |
| `String` | `assetName` |
| `String` | `utilityType` |

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `String` | `getAccountNo` | `-` |
| `void` | `setAccountNo` | `String accountNo` |
| `String` | `getAssetCode` | `-` |
| `void` | `setAssetCode` | `String assetCode` |
| `Long` | `getAssetId` | `-` |
| `void` | `setAssetId` | `Long assetId` |
| `String` | `getAssetName` | `-` |
| `void` | `setAssetName` | `String assetName` |
| `String` | `getUtilityType` | `-` |
| `void` | `setUtilityType` | `String utilityType` |

---

### WFConditions

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `name` |
| `String` | `type` |
| `String` | `value` |

---

### WorkFlowState

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `stage` |
| `String` | `stageType` |
| `String` | `ruleId` |
| `String` | `agent` |
| `String` | `forwardedFromAgent` |
| `int` | `step` |
| `String` | `status` |
| `boolean` | `isEditable` |
| `boolean` | `stl` |
| `boolean` | `portalStl` |

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `String` | `getRuleId` | `-` |
| `void` | `setRuleId` | `String ruleId` |
| `String` | `getAgent` | `-` |
| `void` | `setAgent` | `String agent` |
| `int` | `getStep` | `-` |
| `void` | `setStep` | `int step` |
| `String` | `getStatus` | `-` |
| `void` | `setStatus` | `String status` |
| `boolean` | `isEditable` | `-` |
| `void` | `setEditable` | `boolean isEditable` |
| `boolean` | `isStl` | `-` |
| `void` | `setStl` | `boolean stl` |
| `String` | `getForwardedFromAgent` | `-` |
| `void` | `setForwardedFromAgent` | `String forwardedFromAgent` |
| `boolean` | `isPortalStl` | `-` |
| `void` | `setPortalStl` | `boolean portalStl` |
| `String` | `getStage` | `-` |
| `void` | `setStage` | `String stage` |
| `String` | `getStageType` | `-` |
| `void` | `setStageType` | `String stageType` |

---

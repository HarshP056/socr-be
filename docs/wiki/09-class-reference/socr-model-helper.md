# Package: `com.smartdocs.socr.model.helper`

_SOCR embedded document helpers_

**Classes:** 18

## Class Index

| # | Class | Type | Methods | Dependencies | Fields |
|---|-------|------|---------|-------------|--------|
| 1 | [`Amount`](#amount) | class | 0 | 0 | 2 |
| 2 | [`BankAccount`](#bankaccount) | class | 0 | 0 | 5 |
| 3 | [`CompanyEntitiy`](#companyentitiy) | class | 0 | 0 | 3 |
| 4 | [`Contact`](#contact) | class | 0 | 0 | 13 |
| 5 | [`DataDerivaion`](#dataderivaion) | class | 0 | 0 | 6 |
| 6 | [`DiverseBusinessClassifications`](#diversebusinessclassifications) | class | 0 | 0 | 4 |
| 7 | [`LLMLogs`](#llmlogs) | class | 0 | 0 | 3 |
| 8 | [`OCRProjectFieldMapping`](#ocrprojectfieldmapping) | class | 0 | 0 | 23 |
| 9 | [`OpenAiLineItemDetermineConfig`](#openailineitemdetermineconfig) | class | 0 | 0 | 7 |
| 10 | [`POConditionalLine`](#poconditionalline) | class | 0 | 0 | 7 |
| 11 | [`POitmHelper`](#poitmhelper) | class | 30 | 0 | 30 |
| 12 | [`Phone`](#phone) | class | 0 | 0 | 3 |
| 13 | [`RuleItems`](#ruleitems) | class | 0 | 0 | 6 |
| 14 | [`SOCRResponseField`](#socrresponsefield) | class | 1 | 0 | 8 |
| 15 | [`SOCRResponseLineItem`](#socrresponselineitem) | class | 1 | 0 | 8 |
| 16 | [`SystemConstant`](#systemconstant) | enum | 1 | 0 | 0 |
| 17 | [`SystemSettings`](#systemsettings) | class | 0 | 0 | 1 |
| 18 | [`WithHoldingTax`](#withholdingtax) | class | 0 | 0 | 5 |

---

## Class Details

### Amount

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `double` | `value` |
| `String` | `currency` |

---

### BankAccount

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `bnk_name` |
| `String` | `bnk_address` |
| `String` | `bnk_acc_no` |
| `String` | `bnk_cntry_key` |
| `String` | `bnk_routing_no` |

---

### CompanyEntitiy

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `companyCode` |
| `String` | `paymentTerm` |
| `boolean` | `paymentBlock` |

---

### Contact

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `contactId` |
| `String` | `firstname` |
| `String` | `lastname` |
| `String` | `email` |
| `Phone` | `phonenumber` |
| `Phone` | `fax` |
| `Phone` | `mobile` |
| `String` | `functionName` |
| `boolean` | `admin` |
| `boolean` | `asPrimaryEmail` |
| `boolean` | `isPortalAccount` |
| `List<String>` | `roles` |
| `ZonedDateTime` | `date` |

---

### DataDerivaion

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `type` |
| `String` | `dataField` |
| `boolean` | `condition` |
| `String` | `fixedValue` |
| `String` | `key` |
| `boolean` | `checkRule` |

---

### DiverseBusinessClassifications

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `categoryCode` |
| `String` | `title` |
| `ZonedDateTime` | `date` |
| `ZonedDateTime` | `expirationDate` |

---

### LLMLogs

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `logType` |
| `String` | `request` |
| `String` | `response` |

---

### OCRProjectFieldMapping

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `name` |
| `String` | `type` |
| `String` | `xmlField` |
| `String` | `dataField` |
| `String` | `dateFormat` |
| `String` | `category` |
| `String` | `erp` |
| `List<String>` | `rules` |
| `String` | `skeyField` |
| `int` | `index` |
| `boolean` | `enable` |
| `String` | `ds` |
| `String` | `ts` |
| `int` | `maxIntNo` |
| `int` | `maxDecimalNo` |
| `String` | `dateSeparator` |
| `boolean` | `mandatoryField` |
| `List<OcrOptionValue>` | `optionValue` |
| `String` | `fieldType` |
| `String` | `regularExpression` |
| `String` | `possibleValues` |
| `String` | `script` |
| `boolean` | `socrStudioField` |

---

### OpenAiLineItemDetermineConfig

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `modelName` |
| `String` | `responseFormat` |
| `String` | `openAiKey` |
| `double` | `temperature` |
| `List<String>` | `instructionList` |
| `List<String>` | `contentDetails` |
| `List<String>` | `responseFormatDetails` |

---

### POConditionalLine

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `poCond` |
| `String` | `poCondDesc` |
| `String` | `poCondCalType` |
| `Double` | `poCondBaseAmt` |
| `Double` | `poCondRate` |
| `Double` | `poCondAmt` |
| `String` | `poCondVendor` |

---

### POitmHelper

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `Integer` | `PO_LNE` |
| `String` | `MAT_CODE` |
| `String` | `MAT_DES` |
| `Double` | `PO_QTY` |
| `Double` | `OC_QTY` |
| `String` | `PO_UOM` |
| `Double` | `PO_UNT_PRCE` |
| `String` | `PLANT` |
| `String` | `SPARTNO` |
| `String` | `SLOCATION` |
| `String` | `storageLocationDesc` |
| `ZonedDateTime` | `DLVRY_DATE` |
| `Address` | `shipToAddress` |
| `boolean` | `grnRequired` |
| `String` | `manuFactorePartNo` |
| `Double` | `Original_OTY` |
| `Double` | `grQuantity` |
| `ZonedDateTime` | `ackDeliveryDate` |
| `String` | `plantDesc` |
| `String` | `PO_UOMDesc` |
| `String` | `perUOM` |
| `Long` | `per` |
| `Double` | `netValue` |
| `Double` | `pendingTolerance` |
| `boolean` | `deleted` |
| `double` | `freightAmount` |
| `double` | `taxAmount` |
| `boolean` | `DELIVERY_COMP_IND` |
| `String` | `taxCode` |
| `String` | `itemCategory` |

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `Integer` | `getPO_LNE` | `-` |
| `void` | `setPO_LNE` | `Integer pO_LNE` |
| `String` | `getMAT_CODE` | `-` |
| `void` | `setMAT_CODE` | `String mAT_CODE` |
| `String` | `getMAT_DES` | `-` |
| `void` | `setMAT_DES` | `String mAT_DES` |
| `Double` | `getPO_QTY` | `-` |
| `void` | `setPO_QTY` | `Double pO_QTY` |
| `String` | `getPO_UOM` | `-` |
| `void` | `setPO_UOM` | `String pO_UOM` |
| `Double` | `getPO_UNT_PRCE` | `-` |
| `void` | `setPO_UNT_PRCE` | `Double pO_UNT_PRCE` |
| `ZonedDateTime` | `getDLVRY_DATE` | `-` |
| `void` | `setDLVRY_DATE` | `ZonedDateTime dLVRY_DATE` |
| `String` | `getPLANT` | `-` |
| `void` | `setPLANT` | `String pLANT` |
| `String` | `getSPARTNO` | `-` |
| `void` | `setSPARTNO` | `String sPARTNO` |
| `String` | `getSLOCATION` | `-` |
| `void` | `setSLOCATION` | `String sLOCATION` |
| `Address` | `getShipToAddress` | `-` |
| `void` | `setShipToAddress` | `Address shipToAddress` |
| `Double` | `getOC_QTY` | `-` |
| `void` | `setOC_QTY` | `Double oC_QTY` |
| `boolean` | `isGrnRequired` | `-` |
| `void` | `setGrnRequired` | `boolean grnRequired` |
| `String` | `getManuFactorePartNo` | `-` |
| `void` | `setManuFactorePartNo` | `String manuFactorePartNo` |
| `Double` | `getOriginal_OTY` | `-` |
| `void` | `setOriginal_OTY` | `Double original_OTY` |

---

### Phone

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `countryCode` |
| `String` | `number` |
| `String` | `extension` |

---

### RuleItems

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `where` |
| `String` | `with` |
| `String` | `withText` |
| `String` | `replaceCharacter` |
| `String` | `replaceText` |
| `String` | `match` |

---

### SOCRResponseField

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `name` |
| `String` | `value` |
| `String` | `originalValue` |
| `List<String>` | `valueList` |
| `String` | `type` |
| `List<BoundingRegion>` | `boundingRegions` |
| `String` | `skeyField` |
| `double` | `confidence` |

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `String` | `toString` | `-` |

---

### SOCRResponseLineItem

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `lineNo` |
| `boolean` | `matched` |
| `POitmHelper` | `poItem` |
| `List<SOCRResponseField>` | `fields` |
| `String` | `identifiedPoNo` |
| `String` | `glCode` |
| `String` | `costCenter` |
| `List<MatchedGR>` | `grData` |

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `String` | `toString` | `-` |

---

### SystemConstant

**Type:** `enum`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `SystemConstant` | `getValue` | `String value` |

---

### SystemSettings

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `id` |

---

### WithHoldingTax

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `companyCode` |
| `String` | `withHoldingTaxType` |
| `String` | `withHoldingTax` |
| `String` | `withHoldingTaxDesc` |
| `String` | `withHoldingTaxTypeDesc` |

---

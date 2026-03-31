# Package: `com.smartdocs.socr.dto`

_SOCR OCR data transfer objects_

**Classes:** 93

## Class Index

| # | Class | Type | Methods | Dependencies | Fields |
|---|-------|------|---------|-------------|--------|
| 1 | [`AddDocumentDto`](#adddocumentdto) | class | 0 | 0 | 2 |
| 2 | [`Amount`](#amount) | class | 0 | 0 | 7 |
| 3 | [`AmountDue`](#amountdue) | class | 0 | 0 | 7 |
| 4 | [`Barcodes`](#barcodes) | class | 0 | 0 | 2 |
| 5 | [`BillingAddress`](#billingaddress) | class | 0 | 0 | 7 |
| 6 | [`BillingAddressRecipient`](#billingaddressrecipient) | class | 0 | 0 | 6 |
| 7 | [`BoundingRegionBox`](#boundingregionbox) | class | 0 | 0 | 2 |
| 8 | [`CGST`](#cgst) | class | 0 | 0 | 2 |
| 9 | [`Cell`](#cell) | class | 0 | 0 | 6 |
| 10 | [`CompanyGSTNumbersDto`](#companygstnumbersdto) | class | 0 | 0 | 2 |
| 11 | [`CompanyGSTValidateDTO`](#companygstvalidatedto) | class | 0 | 0 | 2 |
| 12 | [`CurrencyCode`](#currencycode) | class | 0 | 0 | 6 |
| 13 | [`CustomFieldDto`](#customfielddto) | class | 0 | 0 | 3 |
| 14 | [`CustomerAddress`](#customeraddress) | class | 0 | 0 | 7 |
| 15 | [`CustomerAddressRecipient`](#customeraddressrecipient) | class | 0 | 0 | 7 |
| 16 | [`CustomerId`](#customerid) | class | 0 | 0 | 6 |
| 17 | [`CustomerName`](#customername) | class | 0 | 0 | 6 |
| 18 | [`CustomerTaxId`](#customertaxid) | class | 0 | 0 | 6 |
| 19 | [`Data`](#data) | class | 0 | 0 | 2 |
| 20 | [`Date`](#date) | class | 0 | 0 | 7 |
| 21 | [`Description`](#description) | class | 0 | 0 | 6 |
| 22 | [`DigitalSignDto`](#digitalsigndto) | class | 0 | 0 | 1 |
| 23 | [`DocumentDto`](#documentdto) | class | 0 | 0 | 5 |
| 24 | [`DueDate`](#duedate) | class | 0 | 0 | 7 |
| 25 | [`Field`](#field) | class | 26 | 0 | 13 |
| 26 | [`FieldValues`](#fieldvalues) | class | 10 | 0 | 5 |
| 27 | [`Fields`](#fields) | class | 0 | 0 | 30 |
| 28 | [`FinalResponse`](#finalresponse) | class | 0 | 0 | 4 |
| 29 | [`FormField`](#formfield) | class | 12 | 0 | 6 |
| 30 | [`GSTDto`](#gstdto) | class | 0 | 0 | 3 |
| 31 | [`IGST`](#igst) | class | 0 | 0 | 2 |
| 32 | [`InvoiceDate`](#invoicedate) | class | 0 | 0 | 7 |
| 33 | [`InvoiceId`](#invoiceid) | class | 0 | 0 | 6 |
| 34 | [`InvoiceNumValDto`](#invoicenumvaldto) | class | 0 | 0 | 3 |
| 35 | [`InvoiceTotal`](#invoicetotal) | class | 0 | 0 | 7 |
| 36 | [`Items`](#items) | class | 0 | 0 | 2 |
| 37 | [`Key`](#key) | class | 0 | 0 | 3 |
| 38 | [`KeyValuePair`](#keyvaluepair) | class | 0 | 0 | 3 |
| 39 | [`Line`](#line) | class | 0 | 0 | 3 |
| 40 | [`LlmRuleRequestDto`](#llmrulerequestdto) | class | 0 | 0 | 7 |
| 41 | [`MappedCurrency`](#mappedcurrency) | class | 0 | 0 | 2 |
| 42 | [`MdiGaVersionDto`](#mdigaversiondto) | class | 0 | 0 | 3 |
| 43 | [`OCRProjectFieldMappingDto`](#ocrprojectfieldmappingdto) | class | 0 | 0 | 23 |
| 44 | [`OCRRequestJobDetailsDto`](#ocrrequestjobdetailsdto) | class | 0 | 0 | 3 |
| 45 | [`OcrProjectDto`](#ocrprojectdto) | class | 0 | 0 | 30 |
| 46 | [`OcrRequestDataDetail`](#ocrrequestdatadetail) | class | 4 | 0 | 7 |
| 47 | [`PageDto`](#pagedto) | class | 0 | 0 | 7 |
| 48 | [`Paragraphs`](#paragraphs) | class | 0 | 0 | 1 |
| 49 | [`PaymentTerm`](#paymentterm) | class | 0 | 0 | 6 |
| 50 | [`PoNumberValidationDto`](#ponumbervalidationdto) | class | 0 | 0 | 2 |
| 51 | [`PreviousUnpaidBalance`](#previousunpaidbalance) | class | 0 | 0 | 7 |
| 52 | [`ProductCode`](#productcode) | class | 0 | 0 | 6 |
| 53 | [`PurchaseOrder`](#purchaseorder) | class | 0 | 0 | 6 |
| 54 | [`PurchaseOrderDto`](#purchaseorderdto) | class | 0 | 0 | 16 |
| 55 | [`QRAndBarCodeDto`](#qrandbarcodedto) | class | 0 | 0 | 2 |
| 56 | [`QRCodes`](#qrcodes) | class | 0 | 0 | 2 |
| 57 | [`Quantity`](#quantity) | class | 0 | 0 | 6 |
| 58 | [`Rate`](#rate) | class | 0 | 0 | 6 |
| 59 | [`RemittanceAddress`](#remittanceaddress) | class | 0 | 0 | 7 |
| 60 | [`RemittanceAddressRecipient`](#remittanceaddressrecipient) | class | 0 | 0 | 7 |
| 61 | [`RulesDto`](#rulesdto) | class | 0 | 0 | 12 |
| 62 | [`SGST`](#sgst) | class | 0 | 0 | 2 |
| 63 | [`ServiceAddress`](#serviceaddress) | class | 0 | 0 | 7 |
| 64 | [`ServiceEndDate`](#serviceenddate) | class | 0 | 0 | 7 |
| 65 | [`ServiceStartDate`](#servicestartdate) | class | 0 | 0 | 7 |
| 66 | [`ShippingAddress`](#shippingaddress) | class | 0 | 0 | 6 |
| 67 | [`ShippingAddressRecipient`](#shippingaddressrecipient) | class | 0 | 0 | 6 |
| 68 | [`Span`](#span) | class | 0 | 0 | 2 |
| 69 | [`StampDto`](#stampdto) | class | 0 | 0 | 2 |
| 70 | [`SubTotal`](#subtotal) | class | 0 | 0 | 7 |
| 71 | [`Table`](#table) | class | 0 | 0 | 5 |
| 72 | [`Tax`](#tax) | class | 0 | 0 | 6 |
| 73 | [`TaxDetails`](#taxdetails) | class | 0 | 0 | 2 |
| 74 | [`TaxRate`](#taxrate) | class | 0 | 0 | 6 |
| 75 | [`TestRuleRequest`](#testrulerequest) | class | 0 | 0 | 2 |
| 76 | [`TotalDiscount`](#totaldiscount) | class | 0 | 0 | 7 |
| 77 | [`TotalTax`](#totaltax) | class | 0 | 0 | 7 |
| 78 | [`Unit`](#unit) | class | 0 | 0 | 6 |
| 79 | [`UnitPrice`](#unitprice) | class | 0 | 0 | 7 |
| 80 | [`ValueAddress`](#valueaddress) | class | 0 | 0 | 6 |
| 81 | [`ValueArray`](#valuearray) | class | 0 | 0 | 2 |
| 82 | [`ValueArrayTax`](#valuearraytax) | class | 0 | 0 | 4 |
| 83 | [`ValueCurrency`](#valuecurrency) | class | 0 | 0 | 3 |
| 84 | [`ValueDto`](#valuedto) | class | 0 | 0 | 3 |
| 85 | [`ValueObject`](#valueobject) | class | 0 | 0 | 9 |
| 86 | [`ValueObjectTax`](#valueobjecttax) | class | 0 | 0 | 2 |
| 87 | [`VendorAddress`](#vendoraddress) | class | 0 | 0 | 7 |
| 88 | [`VendorAddressRecipient`](#vendoraddressrecipient) | class | 0 | 0 | 6 |
| 89 | [`VendorDeterminationDto`](#vendordeterminationdto) | class | 0 | 0 | 4 |
| 90 | [`VendorDto`](#vendordto) | class | 0 | 0 | 12 |
| 91 | [`VendorName`](#vendorname) | class | 0 | 0 | 6 |
| 92 | [`VendorTaxId`](#vendortaxid) | class | 0 | 0 | 6 |
| 93 | [`Word`](#word) | class | 0 | 0 | 4 |

---

## Class Details

### AddDocumentDto

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `OcrProject` | `ocrProject` |
| `SOCRRequestData` | `socrRequestData` |

---

### Amount

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `type` |
| `ValueCurrency` | `valueCurrency` |
| `String` | `content` |
| `String` | `valueString` |
| `List<BoundingRegionBox>` | `boundingRegions` |
| `double` | `confidence` |
| `List<Span>` | `spans` |

---

### AmountDue

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `type` |
| `ValueCurrency` | `valueCurrency` |
| `String` | `content` |
| `String` | `valueString` |
| `List<BoundingRegionBox>` | `boundingRegions` |
| `double` | `confidence` |
| `List<Span>` | `spans` |

---

### Barcodes

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `List<Data>` | `data` |
| `boolean` | `found` |

---

### BillingAddress

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `type` |
| `String` | `content` |
| `String` | `valueString` |
| `List<BoundingRegionBox>` | `boundingRegions` |
| `double` | `confidence` |
| `List<Span>` | `spans` |
| `ValueAddress` | `valueAddress` |

---

### BillingAddressRecipient

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `type` |
| `String` | `valueString` |
| `String` | `content` |
| `List<BoundingRegionBox>` | `boundingRegions` |
| `double` | `confidence` |
| `List<Span>` | `spans` |

---

### BoundingRegionBox

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `int` | `pageNumber` |
| `List<Point>` | `polygon` |

---

### CGST

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `Rate` | `rate` |
| `Amount` | `amount` |

---

### Cell

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `kind` |
| `int` | `rowIndex` |
| `int` | `columnIndex` |
| `String` | `content` |
| `List<BoundingRegion>` | `boundingRegions` |
| `List<Span>` | `spans` |

---

### CompanyGSTNumbersDto

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `gstNo` |
| `String` | `logicalSystem` |

---

### CompanyGSTValidateDTO

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `companyGST` |
| `String` | `vendorGST` |

---

### CurrencyCode

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `type` |
| `String` | `valueString` |
| `String` | `content` |
| `List<BoundingRegionBox>` | `boundingRegions` |
| `double` | `confidence` |
| `List<Span>` | `spans` |

---

### CustomFieldDto

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `fieldName` |
| `String` | `customType` |
| `String` | `stringValue` |

---

### CustomerAddress

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `type` |
| `String` | `content` |
| `String` | `valueString` |
| `List<BoundingRegionBox>` | `boundingRegions` |
| `double` | `confidence` |
| `List<Span>` | `spans` |
| `ValueAddress` | `valueAddress` |

---

### CustomerAddressRecipient

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `type` |
| `String` | `content` |
| `String` | `valueString` |
| `List<BoundingRegionBox>` | `boundingRegions` |
| `double` | `confidence` |
| `List<Span>` | `spans` |
| `ValueAddress` | `valueAddress` |

---

### CustomerId

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `type` |
| `String` | `valueString` |
| `String` | `content` |
| `List<BoundingRegionBox>` | `boundingRegions` |
| `double` | `confidence` |
| `List<Span>` | `spans` |

---

### CustomerName

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `type` |
| `String` | `valueString` |
| `String` | `content` |
| `List<BoundingRegionBox>` | `boundingRegions` |
| `double` | `confidence` |
| `List<Span>` | `spans` |

---

### CustomerTaxId

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `type` |
| `String` | `valueString` |
| `String` | `content` |
| `List<BoundingRegionBox>` | `boundingRegions` |
| `double` | `confidence` |
| `List<Span>` | `spans` |

---

### Data

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `data` |
| `int` | `page` |

---

### Date

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `type` |
| `String` | `valueDate` |
| `String` | `valueString` |
| `LocalDate` | `content` |
| `List<BoundingRegionBox>` | `boundingRegions` |
| `double` | `confidence` |
| `List<Span>` | `spans` |

---

### Description

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `type` |
| `String` | `valueString` |
| `String` | `content` |
| `List<BoundingRegionBox>` | `boundingRegions` |
| `double` | `confidence` |
| `List<Span>` | `spans` |

---

### DigitalSignDto

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `status` |

---

### DocumentDto

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `docType` |
| `List<BoundingRegion>` | `boundingRegions` |
| `Fields` | `fields` |
| `float` | `confidence` |
| `List<Span>` | `spans` |

---

### DueDate

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `type` |
| `String` | `valueDate` |
| `String` | `valueString` |
| `LocalDate` | `content` |
| `List<BoundingRegionBox>` | `boundingRegions` |
| `double` | `confidence` |
| `List<Span>` | `spans` |

---

### Field

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `identifier` |
| `String` | `name` |
| `String` | `title` |
| `String` | `fieldType` |
| `boolean` | `required` |
| `boolean` | `hidden` |
| `String` | `defaultValue` |
| `boolean` | `readOnly` |
| `String` | `formElementHint` |
| `boolean` | `isSystemDefined` |
| `String` | `description` |
| `String` | `regexPattern` |
| `String` | `group` |

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `String` | `getIdentifier` | `-` |
| `String` | `getName` | `-` |
| `String` | `getTitle` | `-` |
| `String` | `getFieldType` | `-` |
| `boolean` | `isRequired` | `-` |
| `boolean` | `isHidden` | `-` |
| `String` | `getDefaultValue` | `-` |
| `boolean` | `isReadOnly` | `-` |
| `String` | `getFormElementHint` | `-` |
| `boolean` | `isSystemDefined` | `-` |
| `String` | `getDescription` | `-` |
| `String` | `getRegexPattern` | `-` |
| `String` | `getGroup` | `-` |
| `void` | `setIdentifier` | `String identifier` |
| `void` | `setName` | `String name` |
| `void` | `setTitle` | `String title` |
| `void` | `setFieldType` | `String fieldType` |
| `void` | `setRequired` | `boolean required` |
| `void` | `setHidden` | `boolean hidden` |
| `void` | `setDefaultValue` | `String defaultValue` |
| `void` | `setReadOnly` | `boolean readOnly` |
| `void` | `setFormElementHint` | `String formElementHint` |
| `void` | `setSystemDefined` | `boolean isSystemDefined` |
| `void` | `setDescription` | `String description` |
| `void` | `setRegexPattern` | `String regexPattern` |
| `void` | `setGroup` | `String group` |

---

### FieldValues

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `identifier` |
| `String` | `name` |
| `String` | `title` |
| `String` | `fieldType` |
| `String` | `value` |

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `String` | `getIdentifier` | `-` |
| `String` | `getName` | `-` |
| `String` | `getTitle` | `-` |
| `String` | `getFieldType` | `-` |
| `String` | `getValue` | `-` |
| `void` | `setIdentifier` | `String identifier` |
| `void` | `setName` | `String name` |
| `void` | `setTitle` | `String title` |
| `void` | `setFieldType` | `String fieldType` |
| `void` | `setValue` | `String value` |

---

### Fields

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `BillingAddress` | `billingAddress` |
| `BillingAddressRecipient` | `billingAddressRecipient` |
| `CustomerName` | `customerName` |
| `InvoiceDate` | `invoiceDate` |
| `InvoiceId` | `invoiceId` |
| `InvoiceTotal` | `invoiceTotal` |
| `Items` | `items` |
| `PaymentTerm` | `paymentTerm` |
| `ShippingAddress` | `shippingAddress` |
| `ShippingAddressRecipient` | `shippingAddressRecipient` |
| `SubTotal` | `subTotal` |
| `TotalTax` | `totalTax` |
| `VendorAddress` | `vendorAddress` |
| `VendorAddressRecipient` | `vendorAddressRecipient` |
| `VendorName` | `vendorName` |
| `VendorTaxId` | `vendorTaxId` |
| `CustomerTaxId` | `customerTaxId` |
| `CustomerId` | `customerId` |
| `PurchaseOrder` | `purchaseOrder` |
| `AmountDue` | `amountDue` |
| `PreviousUnpaidBalance` | `previousUnpaidBalance` |
| `TotalDiscount` | `totalDiscount` |
| `Map<String, Object>` | `lineItemMatchDataMap` |
| `TaxDetails` | `taxDetails` |
| `CGST` | `cgst` |
| `SGST` | `sgst` |
| `IGST` | `igst` |
| `DueDate` | `dueDate` |
| `CustomerAddress` | `customerAddress` |
| `CustomerAddressRecipient` | `customerAddressRecipient` |

---

### FinalResponse

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `List<String>` | `positionSignature` |
| `List<Object>` | `positionStamp` |
| `boolean` | `signature` |
| `boolean` | `stamp` |

---

### FormField

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `fieldId` |
| `String` | `fieldTitle` |
| `Boolean` | `isRequired` |
| `String` | `type` |
| `Boolean` | `isEnabled` |
| `Boolean` | `isConfigurable` |

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `String` | `getFieldId` | `-` |
| `void` | `setFieldId` | `String fieldId` |
| `String` | `getFieldTitle` | `-` |
| `void` | `setFieldTitle` | `String fieldTitle` |
| `Boolean` | `getIsEnabled` | `-` |
| `void` | `setIsEnabled` | `Boolean isEnabled` |
| `String` | `getType` | `-` |
| `void` | `setType` | `String type` |
| `Boolean` | `getIsConfigurable` | `-` |
| `void` | `setIsConfigurable` | `Boolean isConfigurable` |
| `Boolean` | `getIsRequired` | `-` |
| `void` | `setIsRequired` | `Boolean isRequired` |

---

### GSTDto

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `SGST` | `sgst` |
| `CGST` | `cgst` |
| `IGST` | `igst` |

---

### IGST

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `Rate` | `rate` |
| `Amount` | `amount` |

---

### InvoiceDate

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `type` |
| `String` | `valueDate` |
| `String` | `valueString` |
| `LocalDate` | `content` |
| `List<BoundingRegionBox>` | `boundingRegions` |
| `double` | `confidence` |
| `List<Span>` | `spans` |

---

### InvoiceId

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `type` |
| `String` | `valueString` |
| `String` | `content` |
| `List<BoundingRegionBox>` | `boundingRegions` |
| `double` | `confidence` |
| `List<Span>` | `spans` |

---

### InvoiceNumValDto

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `firstInvNum` |
| `String` | `secondInvNum` |
| `String` | `finalInvNum` |

---

### InvoiceTotal

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `type` |
| `ValueCurrency` | `valueCurrency` |
| `String` | `content` |
| `String` | `valueString` |
| `List<BoundingRegionBox>` | `boundingRegions` |
| `double` | `confidence` |
| `List<Span>` | `spans` |

---

### Items

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `type` |
| `List<ValueArray>` | `valueArray` |

---

### Key

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `content` |
| `List<BoundingRegion>` | `boundingRegions` |
| `List<Span>` | `spans` |

---

### KeyValuePair

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `Key` | `key` |
| `ValueDto` | `value` |
| `double` | `confidence` |

---

### Line

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `content` |
| `List<Point>` | `polygon` |
| `List<Span>` | `spans` |

---

### LlmRuleRequestDto

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `id` |
| `String` | `projectId` |
| `String` | `vendorId` |
| `List<String>` | `userPrompts` |
| `String` | `ruleName` |
| `String` | `vendorName` |
| `boolean` | `lineEnabled` |

---

### MappedCurrency

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `name` |
| `String` | `value` |

---

### MdiGaVersionDto

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `MDIResponse` | `mdiResponse` |
| `AnalyzeResult` | `finalResult` |
| `File` | `file` |

---

### OCRProjectFieldMappingDto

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

### OCRRequestJobDetailsDto

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `description` |
| `String` | `pettern` |
| `boolean` | `isEnable` |

---

### OcrProjectDto

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `id` |
| `String` | `name` |
| `String` | `url` |
| `String` | `auth` |
| `String` | `host` |
| `String` | `projectId` |
| `String` | `ownerId` |
| `String` | `projectNameOrGuid` |
| `String` | `logicalSystem` |
| `String` | `roleType` |
| `String` | `stationType` |
| `String` | `region` |
| `String` | `appId` |
| `String` | `appSecret` |
| `int` | `pageSize` |
| `boolean` | `isAuto` |
| `List<OCRProjectFieldMapping>` | `items` |
| `List<DataDerivaion>` | `dataDerivation` |
| `boolean` | `digitalSignature` |
| `boolean` | `stamp` |
| `boolean` | `mandatoryFieldsCheck` |
| `List<String>` | `poStartsWith` |
| `List<String>` | `grnStartsWith` |
| `boolean` | `fraudDetectionEnable` |
| `String` | `defaultCurrency` |
| `POLineMatchConfig` | `poLineConfig` |
| `List<MappedCurrency>` | `mappedCountryCurrency` |
| `String` | `mdiModelType` |
| `String` | `mdiModelVersion` |
| `boolean` | `checkVendorGSTIn` |

---

### OcrRequestDataDetail

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `SOCRRequestData` | `request` |
| `SOCRResponse` | `socrResponse` |
| `MDIResponse` | `mdiResponse` |
| `List<OCRReqExecutionLog>` | `logs` |
| `SOCRRequestData` | `request` |
| `SOCRResponse` | `socrResponse` |
| `MDIResponse` | `mdiResponse` |

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `OcrRequestDataDetailBuilder` | `request` | `SOCRRequestData request` |
| `OcrRequestDataDetailBuilder` | `socrResponse` | `SOCRResponse socrResponse` |
| `OcrRequestDataDetailBuilder` | `mdiResponse` | `MDIResponse mdiResponse` |
| `OcrRequestDataDetail` | `build` | `-` |

---

### PageDto

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `int` | `pageNumber` |
| `float` | `angle` |
| `double` | `width` |
| `float` | `height` |
| `List<Word>` | `words` |
| `List<Line>` | `lines` |
| `List<Span>` | `spans` |

---

### Paragraphs

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `content` |

---

### PaymentTerm

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `type` |
| `String` | `valueString` |
| `String` | `content` |
| `List<BoundingRegionBox>` | `boundingRegions` |
| `double` | `confidence` |
| `List<Span>` | `spans` |

---

### PoNumberValidationDto

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `poNumber` |
| `boolean` | `isProcessedInvoice` |

---

### PreviousUnpaidBalance

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `type` |
| `ValueCurrency` | `valueCurrency` |
| `String` | `content` |
| `String` | `valueString` |
| `List<BoundingRegionBox>` | `boundingRegions` |
| `double` | `confidence` |
| `List<Span>` | `spans` |

---

### ProductCode

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `type` |
| `String` | `valueString` |
| `String` | `content` |
| `List<BoundingRegionBox>` | `boundingRegions` |
| `double` | `confidence` |
| `List<Span>` | `spans` |

---

### PurchaseOrder

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `type` |
| `String` | `valueString` |
| `String` | `content` |
| `List<BoundingRegionBox>` | `boundingRegions` |
| `double` | `confidence` |
| `List<Span>` | `spans` |

---

### PurchaseOrderDto

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `purchaseOrderNumber` |
| `String` | `PODesc` |
| `String` | `companyCode` |
| `Amount` | `amount` |
| `String` | `purchasingOrg` |
| `String` | `purchasingGroup` |
| `String` | `poType` |
| `String` | `paymentTerms` |
| `String` | `logicalSystem` |
| `String` | `contractNo` |
| `String` | `buyer` |
| `String` | `status` |
| `String` | `supplierId` |
| `String` | `supplierName` |
| `String` | `notes` |
| `List<POitmHelper>` | `poitms` |

---

### QRAndBarCodeDto

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `Barcodes` | `barcodes` |
| `QRCodes` | `qrCode` |

---

### QRCodes

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `List<Data>` | `data` |
| `boolean` | `found` |

---

### Quantity

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `type` |
| `String` | `content` |
| `String` | `valueString` |
| `List<BoundingRegionBox>` | `boundingRegions` |
| `double` | `confidence` |
| `List<Span>` | `spans` |

---

### Rate

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `type` |
| `String` | `valueString` |
| `String` | `content` |
| `List<BoundingRegionBox>` | `boundingRegions` |
| `double` | `confidence` |
| `List<Span>` | `spans` |

---

### RemittanceAddress

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `type` |
| `String` | `content` |
| `String` | `valueString` |
| `List<BoundingRegionBox>` | `boundingRegions` |
| `double` | `confidence` |
| `List<Span>` | `spans` |
| `ValueAddress` | `valueAddress` |

---

### RemittanceAddressRecipient

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `type` |
| `String` | `content` |
| `String` | `valueString` |
| `List<BoundingRegionBox>` | `boundingRegions` |
| `double` | `confidence` |
| `List<Span>` | `spans` |
| `ValueAddress` | `valueAddress` |

---

### RulesDto

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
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

### SGST

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `Rate` | `rate` |
| `Amount` | `amount` |

---

### ServiceAddress

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `type` |
| `String` | `content` |
| `String` | `valueString` |
| `List<BoundingRegionBox>` | `boundingRegions` |
| `double` | `confidence` |
| `List<Span>` | `spans` |
| `ValueAddress` | `valueAddress` |

---

### ServiceEndDate

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `type` |
| `String` | `valueDate` |
| `String` | `valueString` |
| `LocalDate` | `content` |
| `List<BoundingRegionBox>` | `boundingRegions` |
| `double` | `confidence` |
| `List<Span>` | `spans` |

---

### ServiceStartDate

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `type` |
| `String` | `valueDate` |
| `String` | `valueString` |
| `LocalDate` | `content` |
| `List<BoundingRegionBox>` | `boundingRegions` |
| `double` | `confidence` |
| `List<Span>` | `spans` |

---

### ShippingAddress

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `type` |
| `String` | `content` |
| `List<BoundingRegionBox>` | `boundingRegions` |
| `double` | `confidence` |
| `List<Span>` | `spans` |
| `ValueAddress` | `valueAddress` |

---

### ShippingAddressRecipient

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `type` |
| `String` | `valueString` |
| `String` | `content` |
| `List<BoundingRegionBox>` | `boundingRegions` |
| `double` | `confidence` |
| `List<Span>` | `spans` |

---

### Span

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `int` | `offset` |
| `int` | `length` |

---

### StampDto

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `status` |
| `FinalResponse` | `final_response` |

---

### SubTotal

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `type` |
| `ValueCurrency` | `valueCurrency` |
| `String` | `content` |
| `String` | `valueString` |
| `List<BoundingRegionBox>` | `boundingRegions` |
| `double` | `confidence` |
| `List<Span>` | `spans` |

---

### Table

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `int` | `rowCount` |
| `int` | `columnCount` |
| `List<Cell>` | `cells` |
| `List<BoundingRegionBox>` | `boundingRegions` |
| `List<Span>` | `spans` |

---

### Tax

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `type` |
| `String` | `valueString` |
| `String` | `content` |
| `List<BoundingRegionBox>` | `boundingRegions` |
| `double` | `confidence` |
| `List<Span>` | `spans` |

---

### TaxDetails

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `type` |
| `List<ValueArrayTax>` | `valueArrayTax` |

---

### TaxRate

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `type` |
| `String` | `valueString` |
| `String` | `content` |
| `List<BoundingRegionBox>` | `boundingRegions` |
| `double` | `confidence` |
| `List<Span>` | `spans` |

---

### TestRuleRequest

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `value` |
| `String` | `response` |

---

### TotalDiscount

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `type` |
| `ValueCurrency` | `valueCurrency` |
| `String` | `content` |
| `String` | `valueString` |
| `List<BoundingRegionBox>` | `boundingRegions` |
| `double` | `confidence` |
| `List<Span>` | `spans` |

---

### TotalTax

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `type` |
| `ValueCurrency` | `valueCurrency` |
| `String` | `content` |
| `String` | `valueString` |
| `List<BoundingRegionBox>` | `boundingRegions` |
| `double` | `confidence` |
| `List<Span>` | `spans` |

---

### Unit

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `type` |
| `String` | `valueString` |
| `String` | `content` |
| `List<BoundingRegionBox>` | `boundingRegions` |
| `double` | `confidence` |
| `List<Span>` | `spans` |

---

### UnitPrice

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `type` |
| `ValueCurrency` | `valueCurrency` |
| `String` | `content` |
| `String` | `valueString` |
| `List<BoundingRegionBox>` | `boundingRegions` |
| `double` | `confidence` |
| `List<Span>` | `spans` |

---

### ValueAddress

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `postalCode` |
| `String` | `city` |
| `String` | `streetAddress` |
| `String` | `house` |
| `String` | `houseNumber` |
| `String` | `state` |

---

### ValueArray

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `type` |
| `ValueObject` | `valueObject` |

---

### ValueArrayTax

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `ValueObjectTax` | `valueObject` |
| `String` | `content` |
| `List<BoundingRegion>` | `boundingRegions` |
| `List<Span>` | `spans` |

---

### ValueCurrency

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `double` | `amount` |
| `String` | `currencyCode` |
| `String` | `symbol` |

---

### ValueDto

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `content` |
| `List<BoundingRegion>` | `boundingRegions` |
| `List<Span>` | `spans` |

---

### ValueObject

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `Amount` | `amount` |
| `Description` | `description` |
| `Quantity` | `quantity` |
| `Unit` | `unit` |
| `UnitPrice` | `unitPrice` |
| `Tax` | `tax` |
| `TaxRate` | `taxRate` |
| `Date` | `date` |
| `ProductCode` | `productCode` |

---

### ValueObjectTax

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `Amount` | `amount` |
| `Rate` | `rate` |

---

### VendorAddress

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `type` |
| `String` | `content` |
| `String` | `valueString` |
| `List<BoundingRegionBox>` | `boundingRegions` |
| `double` | `confidence` |
| `List<Span>` | `spans` |
| `ValueAddress` | `valueAddress` |

---

### VendorAddressRecipient

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `type` |
| `String` | `valueString` |
| `String` | `content` |
| `List<BoundingRegionBox>` | `boundingRegions` |
| `double` | `confidence` |
| `List<Span>` | `spans` |

---

### VendorDeterminationDto

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `invoiceContent` |
| `String` | `vendorNameByMdi` |
| `String` | `VendorAddressByMdi` |
| `String` | `VendorGstByMdi` |

---

### VendorDto

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `supplierId` |
| `String` | `name` |
| `String` | `primaryEmail` |
| `String` | `phone` |
| `String` | `phoneCntryCode` |
| `String` | `phoneExtension` |
| `Address` | `address` |
| `String` | `accountingGroup` |
| `String` | `logicalSystem` |
| `String` | `gstNo` |
| `String` | `panNo` |
| `String` | `name2` |

---

### VendorName

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `type` |
| `String` | `valueString` |
| `String` | `content` |
| `List<BoundingRegionBox>` | `boundingRegions` |
| `double` | `confidence` |
| `List<Span>` | `spans` |

---

### VendorTaxId

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `type` |
| `String` | `valueString` |
| `String` | `content` |
| `List<BoundingRegionBox>` | `boundingRegions` |
| `double` | `confidence` |
| `List<Span>` | `spans` |

---

### Word

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `content` |
| `List<Point>` | `polygon` |
| `double` | `confidence` |
| `Span` | `span` |

---

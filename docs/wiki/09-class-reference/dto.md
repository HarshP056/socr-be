# Package: `com.smartdocs.dto`

_General data transfer objects_

**Classes:** 11

## Class Index

| # | Class | Type | Methods | Dependencies | Fields |
|---|-------|------|---------|-------------|--------|
| 1 | [`AdminEmailConfigDto`](#adminemailconfigdto) | class | 0 | 0 | 2 |
| 2 | [`AggregationResult`](#aggregationresult) | class | 0 | 0 | 1 |
| 3 | [`ChannelEmailCountDto`](#channelemailcountdto) | class | 4 | 0 | 2 |
| 4 | [`ContentDTO`](#contentdto) | class | 0 | 0 | 2 |
| 5 | [`CustomDTO`](#customdto) | class | 0 | 0 | 28 |
| 6 | [`DashboardDto`](#dashboarddto) | class | 0 | 0 | 12 |
| 7 | [`InvoiceCount`](#invoicecount) | class | 2 | 0 | 1 |
| 8 | [`SmartkeyDTO`](#smartkeydto) | class | 0 | 0 | 26 |
| 9 | [`StlNavigationDTO`](#stlnavigationdto) | class | 1 | 0 | 7 |
| 10 | [`StlNavigationL2DTO`](#stlnavigationl2dto) | class | 0 | 0 | 7 |
| 11 | [`WorkflowConditionsDto`](#workflowconditionsdto) | class | 0 | 0 | 2 |

---

## Class Details

### AdminEmailConfigDto

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `username` |
| `String` | `password` |

---

### AggregationResult

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `long` | `totalPageCount` |

---

### ChannelEmailCountDto

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `channelEmail` |
| `long` | `count` |

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `String` | `getChannelEmail` | `-` |
| `void` | `setChannelEmail` | `String channelEmail` |
| `long` | `getCount` | `-` |
| `void` | `setCount` | `long count` |

---

### ContentDTO

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `emailBody` |
| `String` | `htmlBody` |

---

### CustomDTO

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `name` |
| `String` | `email` |
| `String` | `data` |
| `MultipartFile` | `file` |
| `List<MultipartFile>` | `supportingDoc` |
| `String` | `invoiceCategory` |
| `String` | `companyCode` |
| `String` | `pONumber` |
| `String` | `invoiceNumber` |
| `String` | `profileId` |
| `String` | `vehicleNumber` |
| `String` | `remarks` |
| `String` | `deliveryChallanNumb` |
| `String` | `plant` |
| `String` | `fiscalYear` |
| `String` | `vehicleEntryDate` |
| `String` | `vehicleEntryTime` |
| `String` | `challanDate` |
| `String` | `poChecked` |
| `String` | `vehicleRcChecked` |
| `String` | `invEwayBillsChecked` |
| `String` | `vehicleRoadWorthy` |
| `String` | `safetyInstructionGiven` |
| `String` | `vehiclePucChecked` |
| `String` | `vehicleInsuranceChecked` |
| `String` | `driverLicenseChecked` |
| `Long` | `docId` |
| `String` | `workStationName` |

---

### DashboardDto

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `long` | `totalInvoiceCount` |
| `long` | `totalConsumedPagesCount` |
| `long` | `totalRemainingPagesCount` |
| `long` | `totalLicensePagesCount` |
| `long` | `newCount` |
| `long` | `pageSeparationCount` |
| `long` | `dataRecognizationCount` |
| `long` | `ruleEngineCount` |
| `long` | `dataDerivationCount` |
| `long` | `verificationCount` |
| `long` | `processedCount` |
| `long` | `exceptionCount` |

---

### InvoiceCount

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `long` | `processedInvoiceCount` |

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `long` | `getProcessedInvoiceCount` | `-` |
| `void` | `setProcessedInvoiceCount` | `long processedInvoiceCount` |

---

### SmartkeyDTO

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `name` |
| `String` | `email` |
| `String` | `data` |
| `String` | `invoiceCategory` |
| `String` | `companyCode` |
| `String` | `pONumber` |
| `String` | `invoiceNumber` |
| `String` | `profileId` |
| `String` | `vehicleNumber` |
| `String` | `remarks` |
| `String` | `deliveryChallanNumb` |
| `String` | `plant` |
| `String` | `fiscalYear` |
| `String` | `vehicleEntryDate` |
| `String` | `vehicleEntryTime` |
| `String` | `challanDate` |
| `String` | `poChecked` |
| `String` | `vehicleRcChecked` |
| `String` | `invEwayBillsChecked` |
| `String` | `vehicleRoadWorthy` |
| `String` | `safetyInstructionGiven` |
| `String` | `vehiclePucChecked` |
| `String` | `vehicleInsuranceChecked` |
| `String` | `driverLicenseChecked` |
| `String` | `docId` |
| `String` | `workStationName` |

---

### StlNavigationDTO

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `long` | `newCount` |
| `long` | `initCount` |
| `long` | `ocrCount` |
| `long` | `ocrCompletedCount` |
| `long` | `junkCount` |
| `long` | `processedCount` |
| `List<StlNavigationL2DTO>` | `level2` |

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `List<StlNavigationL2DTO>` | `getLevel2` | `-` |

---

### StlNavigationL2DTO

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `title` |
| `long` | `newCount` |
| `long` | `initCount` |
| `long` | `ocrCount` |
| `long` | `ocrCompletedCount` |
| `long` | `junkCount` |
| `long` | `processedCount` |

---

### WorkflowConditionsDto

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `name` |
| `String` | `type` |

---

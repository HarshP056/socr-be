# Package: `com.smartdocs.s1.helper`

_S1 module helper classes_

**Classes:** 6

## Class Index

| # | Class | Type | Methods | Dependencies | Fields |
|---|-------|------|---------|-------------|--------|
| 1 | [`CommentLog`](#commentlog) | class | 0 | 0 | 6 |
| 2 | [`DocumentHelper`](#documenthelper) | class | 0 | 0 | 19 |
| 3 | [`GLAccount`](#glaccount) | class | 0 | 0 | 6 |
| 4 | [`GRItemTable`](#gritemtable) | class | 1 | 0 | 9 |
| 5 | [`GRItm`](#gritm) | class | 1 | 0 | 30 |
| 6 | [`GlAccountNumber`](#glaccountnumber) | class | 0 | 0 | 0 |

---

## Class Details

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

---

### DocumentHelper

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `documentid` |
| `String` | `filename` |
| `String` | `filetype` |
| `String` | `attid` |
| `String` | `arid` |
| `String` | `upload` |
| `String` | `uploadedBy` |
| `boolean` | `uploadedByVendor` |
| `int` | `usrUploaded` |
| `ZonedDateTime` | `uploadedDate` |
| `String` | `documentType` |
| `String` | `documentTypeDesc` |
| `ZonedDateTime` | `validFromDate` |
| `ZonedDateTime` | `expiryDate` |
| `Integer` | `versionNo` |
| `String` | `versionType` |
| `boolean` | `restricted` |
| `boolean` | `primaryDoc` |
| `String` | `fileSize` |

---

### GLAccount

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `GL_ACC_NO` |
| `String` | `AMT` |
| `String` | `SEQ` |
| `String` | `TEXT` |
| `String` | `DIV_CODE` |
| `String` | `DIV_DESC` |

---

### GRItemTable

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `ponumber` |
| `String` | `supplierId` |
| `String` | `createdBy` |
| `String` | `notes` |
| `String` | `grNo` |
| `String` | `fYear` |
| `String` | `creator` |
| `String` | `grRefNo` |
| `GRItm` | `items` |

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `String` | `toString` | `-` |

---

### GRItm

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `Integer` | `PO_LNE` |
| `String` | `MAT_CODE` |
| `String` | `MAT_DES` |
| `Double` | `QTY` |
| `String` | `UOM` |
| `String` | `PLANT` |
| `String` | `SPARTNO` |
| `String` | `SLOCATION` |
| `ZonedDateTime` | `GR_DATE` |
| `String` | `MAT_CODE` |
| `String` | `MAT_DES` |
| `Double` | `QTY` |
| `String` | `UOM` |
| `String` | `PLANT` |
| `String` | `SPARTNO` |
| `String` | `SLOCATION` |
| `String` | `GR_DATE` |
| `String` | `PO_NO` |
| `String` | `PO_ITEM` |
| `String` | `STATUS` |
| `String` | `AMNT` |
| `String` | `CURRENCY` |
| `String` | `GR_ITEM_NO` |
| `String` | `GR_ITEM_DES` |
| `boolean` | `isConsumed` |
| `String` | `plantDesc` |
| `String` | `storageLocationDesc` |
| `String` | `uomDesc` |
| `String` | `MVT_TYPE` |
| `boolean` | `isReturn` |

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `String` | `toString` | `-` |

---

### GlAccountNumber

**Type:** `class`

---

# Package: `com.smartdocs.log.model`

_Logging MongoDB document models_

**Classes:** 13

## Class Index

| # | Class | Type | Methods | Dependencies | Fields |
|---|-------|------|---------|-------------|--------|
| 1 | [`ApplicationLog`](#applicationlog) | class | 0 | 0 | 9 |
| 2 | [`ChannelExecutionLog`](#channelexecutionlog) | class | 0 | 0 | 8 |
| 3 | [`ChannelLog`](#channellog) | class | 0 | 0 | 12 |
| 4 | [`DocIdLog`](#docidlog) | class | 0 | 0 | 8 |
| 5 | [`ERPSyncData`](#erpsyncdata) | class | 0 | 0 | 6 |
| 6 | [`ERPSyncStatus`](#erpsyncstatus) | class | 0 | 0 | 11 |
| 7 | [`ExceptionLog`](#exceptionlog) | class | 0 | 0 | 13 |
| 8 | [`ExceptionLogDetail`](#exceptionlogdetail) | class | 0 | 0 | 5 |
| 9 | [`FileLogs`](#filelogs) | class | 0 | 0 | 13 |
| 10 | [`InitToOCRCronLog`](#inittoocrcronlog) | class | 0 | 0 | 7 |
| 11 | [`NotificationLog`](#notificationlog) | class | 0 | 0 | 9 |
| 12 | [`OCRStatusLog`](#ocrstatuslog) | class | 0 | 0 | 7 |
| 13 | [`SpringJobLog`](#springjoblog) | class | 0 | 0 | 11 |

---

## Class Details

### ApplicationLog

**Type:** `class` | **Implements:** `Serializable`

**Fields:**

| Type | Name |
|------|------|
| `String` | `id` |
| `String` | `ip` |
| `ZonedDateTime` | `dateTime` |
| `String` | `type` |
| `String` | `name` |
| `String` | `title` |
| `String` | `logSource` |
| `String` | `apiPath` |
| `String` | `description` |

---

### ChannelExecutionLog

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `id` |
| `String` | `txId` |
| `String` | `channeld` |
| `ZonedDateTime` | `startTime` |
| `int` | `count` |
| `ZonedDateTime` | `completionTime` |
| `int` | `exType` |
| `String` | `status` |

---

### ChannelLog

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `id` |
| `String` | `username` |
| `ZonedDateTime` | `date` |
| `ZonedDateTime` | `completionDate` |
| `ZonedDateTime` | `emlFileUpload` |
| `String` | `latestEmailFrom` |
| `String` | `latestEmailSubject` |
| `String` | `message` |
| `String` | `status` |
| `String` | `channelExLogId` |
| `String` | `jobName` |
| `String` | `failedReason` |

---

### DocIdLog

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `id` |
| `String` | `region` |
| `String` | `processMode` |
| `ZonedDateTime` | `createdDateTime` |
| `String` | `docId` |
| `String` | `status` |
| `String` | `type` |
| `String` | `logicalSystem` |

---

### ERPSyncData

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `id` |
| `String` | `data` |
| `String` | `uuid` |
| `String` | `errorLog` |
| `ZonedDateTime` | `lastUpdated` |
| `String` | `logicalSystem` |

---

### ERPSyncStatus

**Type:** `class`

**MongoDB Collection:** `erpSyncStatus`

**Fields:**

| Type | Name |
|------|------|
| `String` | `id` |
| `String` | `logicalSystem` |
| `String` | `type` |
| `String` | `subType` |
| `String` | `uuid` |
| `String` | `status` |
| `String` | `activity` |
| `String` | `response` |
| `Long` | `createdatetime` |
| `String` | `error` |
| `ZonedDateTime` | `lastUpdated` |

---

### ExceptionLog

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `id` |
| `String` | `ip` |
| `ZonedDateTime` | `dateTime` |
| `String` | `type` |
| `String` | `uri` |
| `String` | `title` |
| `String` | `txId` |
| `String` | `app` |
| `String` | `errorCode` |
| `String` | `status` |
| `String` | `resolvedBy` |
| `ZonedDateTime` | `resolvedDateTime` |
| `String` | `comment` |

---

### ExceptionLogDetail

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `id` |
| `String` | `txId` |
| `String` | `requestBody` |
| `String` | `errorLog` |
| `ZonedDateTime` | `lastUpdated` |

---

### FileLogs

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `id` |
| `String` | `folder` |
| `String` | `dirName` |
| `String` | `path` |
| `boolean` | `fileExists` |
| `String` | `parentFile` |
| `boolean` | `message` |
| `List<String>` | `inputFileNames` |
| `List<String>` | `metaFileNames` |
| `List<String>` | `supportFileNames` |
| `ZonedDateTime` | `createdDate` |
| `int` | `totalFile` |
| `List<String>` | `newInputFileNames` |

---

### InitToOCRCronLog

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `id` |
| `ZonedDateTime` | `startTime` |
| `ZonedDateTime` | `endTime` |
| `int` | `invoiceBuffersCount` |
| `int` | `ocrStatus` |
| `int` | `errorStatus` |
| `String` | `jobExecution` |

---

### NotificationLog

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `id` |
| `boolean` | `emailSend` |
| `String` | `emailTo` |
| `String` | `emailFrom` |
| `String` | `status` |
| `String` | `notificationType` |
| `String` | `channelId` |
| `String` | `bufferId` |
| `ZonedDateTime` | `createdDate` |

---

### OCRStatusLog

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `id` |
| `String` | `message` |
| `String` | `invoiceDocId` |
| `ZonedDateTime` | `createdDate` |
| `String` | `sender` |
| `String` | `receiver` |
| `String` | `subject` |

---

### SpringJobLog

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `id` |
| `ZonedDateTime` | `dateTime` |
| `String` | `description` |
| `String` | `direction` |
| `ZonedDateTime` | `startTime` |
| `ZonedDateTime` | `endTime` |
| `String` | `jobId` |
| `String` | `name` |
| `String` | `status` |
| `String` | `type` |
| `String` | `cronExpr` |

---

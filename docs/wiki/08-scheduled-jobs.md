# Scheduled Jobs & Background Processing

## Overview

SOCR-BE uses Spring's `@Scheduled` annotation for background document processing. The system runs several scheduled jobs that form the backbone of the automated document processing pipeline.

## Job Configuration

Jobs are configured via application properties with configurable delays:

| Property | Used By | Purpose |
|----------|---------|---------|
| `readMail.fixedDelay` | `ChannelProcessor.process()` | Email/channel reading interval |
| `splitPage.fixedDelay` | `ChannelProcessor.updateNewInvoices()` | NEW invoice processing interval |
| `sendToOCR.fixedDelay` | `ChannelProcessor.updateInitInvoices()` | INIT to OCR submission interval |
| `ocrRecognition.fixedDelay` | `ChannelProcessor.updateOCRInvoices()` | OCR result checking interval |

## Scheduled Jobs

### ChannelProcessor (SmartKey Engine)

**Class:** `com.smartdocs.smartkey.service.ChannelProcessor`

| Job | Schedule | Description |
|-----|----------|-------------|
| `process()` | `@Scheduled(fixedDelay=${readMail.fixedDelay})` | **Read Email Job** -- Iterates all enabled auto-mode channels and reads new documents. Dispatches to appropriate channel processor (Email/FTP/Local/Network). |
| `updateNewInvoices()` | `@Scheduled(fixedDelay=${splitPage.fixedDelay})` | **Update NEW Job** -- Processes documents in NEW status. Splits pages, uploads to SmartStore, prepares for OCR. |
| `updateInitInvoices()` | `@Scheduled(fixedDelay=${sendToOCR.fixedDelay})` | **Update INIT Job** -- Submits INIT-status documents to the OCR engine (FCI or SOCR). Transitions to OCR status. |
| `updateOCRInvoices()` | `@Scheduled(fixedDelay=${ocrRecognition.fixedDelay})` | **Update OCR Job** -- Checks OCR processing results. Maps OCR response to InvoiceBuffer fields. Handles S1 sync. |
| `getS1Ack()` | `@Scheduled(fixedDelay=30000)` | **S1 Acknowledgment** -- Every 30s, checks S1 for processed invoice acknowledgments and updates local status. |

### SchedularService

**Class:** `com.smartdocs.smartkey.service.SchedularService`

| Job | Schedule | Description |
|-----|----------|-------------|
| Job 1 | `@Scheduled(fixedDelay=60000)` | Runs every 60s -- Additional scheduled processing |
| Job 2 | `@Scheduled(fixedDelay=60000)` | Runs every 60s -- Additional scheduled processing |

## Job Execution Flow

```
+----------------------------------------------------------------------+
|                    Document Processing Pipeline                       |
+----------------------------------------------------------------------+
|                                                                      |
|  [Read Email Job]                                                    |
|  Interval: readMail.fixedDelay                                       |
|  ChannelProcessor.process()                                          |
|  +--------+  +--------+  +--------+  +--------+  +--------+         |
|  | Email  |  |  FTP   |  | Local  |  |Network |  |  REST  |         |
|  |Channel |  |Channel |  | File   |  | File   |  | Based  |         |
|  +---+----+  +---+----+  +---+----+  +---+----+  +---+----+         |
|      |           |           |           |           |               |
|      +-----------+-----------+-----------+-----------+               |
|                              |                                       |
|                              v                                       |
|                     InvoiceBuffer (NEW)                               |
|                              |                                       |
|  [Update NEW Job]            |                                       |
|  Interval: splitPage.fixedDelay                                      |
|  ChannelProcessor.updateNewInvoices()                                |
|                              |                                       |
|                              v                                       |
|                     InvoiceBuffer (INIT)                              |
|                              |                                       |
|  [Update INIT Job]           |                                       |
|  Interval: sendToOCR.fixedDelay                                      |
|  ChannelProcessor.updateInitInvoices()                               |
|                              |                                       |
|                     +--------+--------+                              |
|                     |   OCR Engine    |                               |
|                     |  FCI or SOCR    |                               |
|                     +--------+--------+                              |
|                              |                                       |
|                              v                                       |
|                     InvoiceBuffer (OCR)                               |
|                              |                                       |
|  [Update OCR Job]            |                                       |
|  Interval: ocrRecognition.fixedDelay                                 |
|  ChannelProcessor.updateOCRInvoices()                                |
|                              |                                       |
|                              v                                       |
|                  InvoiceBuffer (OCR_COMPLETED)                        |
|                              |                                       |
|  [S1 Ack Job]                |                                       |
|  Interval: 30s               v                                       |
|                        ERP / S1 Sync                                 |
|                              |                                       |
|                              v                                       |
|                  InvoiceBuffer (PROCESSED)                            |
+----------------------------------------------------------------------+
```

## Job Logging

All scheduled jobs log their execution details to the `SpringJobLog` collection:
- Start time, end time
- Status (SUCCESS/FAILED)
- Cron expression
- Job type and name

**Model:** `SpringJobLog` (`log.model`)
**Repository:** `SpringJobLogRepository`

## Job Management REST API

**Controller:** `SpringJobController` (`/springJob`)

| Endpoint | Description |
|----------|-------------|
| `POST /springJob/schedule` | Schedule a new job |
| `GET /springJob/jobs` | List all jobs |
| `GET /springJob/logs/{jobName}` | Get logs for a specific job |

**Model:** `SpringJobDetail` -- Stores job configuration including:
- `jobName` -- Job identifier (READ_EMAIL, RECOGNIZE_OCR, SEND_TO_OCR, SPLIT_PAGE)
- `cronExpession` -- Cron expression
- `cronType` -- Job type

# Architecture Overview

## System Description

SOCR-BE (SmartDocs OCR Backend) is a **Spring Boot 3.2.0** application built with **Java 17** that provides an intelligent document processing pipeline. The system ingests documents from multiple channels (email, FTP, local/network file systems, REST APIs), performs OCR using Azure Form Recognizer (MDI), applies business rules and data derivation, and synchronizes processed data with ERP systems (primarily SAP).

## High-Level Architecture

```
+---------------------------------------------------------------------+
|                        SOCR-BE Application                          |
+---------------------------------------------------------------------+
|                                                                     |
|  +--------------+  +--------------+  +--------------+               |
|  |  Auth Layer  |  |  REST API    |  |  Scheduled   |               |
|  |  (JWT/SSO/   |  |  Controllers |  |  Jobs        |               |
|  |   OAuth2)    |  |  (34+)       |  |  (Cron)      |               |
|  +------+-------+  +------+-------+  +------+-------+               |
|         |                 |                  |                        |
|  +------+-----------------+------------------+-------+               |
|  |                  Service Layer                     |               |
|  |  +---------+ +----------+ +----------+            |               |
|  |  | Channel | |  SOCR    | |   ERP    |            |               |
|  |  | Process | |  OCR     | |  Sync    |            |               |
|  |  |(SmartKey)| | Pipeline | | Service  |            |               |
|  |  +----+----+ +----+-----+ +----+-----+            |               |
|  +-------+------------+------------+-----------------+               |
|          |             |            |                                 |
|  +-------+-------------+------------+----------------+               |
|  |              Data Access Layer                     |               |
|  |  +-----------+  +----------+  +------------+      |               |
|  |  |Repositories|  |  DAOs    |  |MongoTemplate|     |               |
|  |  +-----------+  +----------+  +------------+      |               |
|  +------------------------+---------------------------+               |
|                           |                                          |
+---------------------------+------------------------------------------+
                            |
               +------------+------------+
               |     MongoDB Databases    |
               |  +--------+ +--------+  |
               |  | SOCR DB| | S1 DB  |  |
               |  +--------+ +--------+  |
               +-------------------------+
```

## Core Modules

### 1. SmartKey -- Channel Processing Engine
**Package:** `com.smartdocs.smartkey`

The SmartKey module is the **document ingestion engine**. It manages multiple input channels and coordinates the flow of documents into the OCR pipeline.

- **ChannelProcessor** -- Master scheduler with 4 scheduled jobs:
  - `process()` -- Reads emails/files from all enabled channels (`@Scheduled`)
  - `updateOCRInvoices()` -- Processes OCR results for completed documents
  - `updateInitInvoices()` -- Sends INIT-status invoices to OCR
  - `updateNewInvoices()` -- Processes newly arrived documents
- **Channel Types:** Email (IMAP/OAuth/Graph API), FTP/SFTP, Local File, Network File (SMB), REST-based
- **ProcessDocumentService** -- Orchestrates document lifecycle from ingestion to OCR completion

### 2. SOCR -- OCR Processing Pipeline
**Package:** `com.smartdocs.socr`

The SOCR module handles the core OCR processing pipeline using Azure Form Recognizer.

**Processing Stages (in order):**
1. **New** -- Document uploaded and registered
2. **PageSeperation** -- PDF split into individual page images
3. **DataReconization** -- Azure MDI processes images and extracts data
4. **RuleEngine** -- Business rules applied to extracted fields
5. **DataDerive** -- Vendor determination, PO matching, field derivation
6. **Verification** -- Manual verification stage (human review)
7. **Processed** -- Document fully processed
8. **Exception** -- Error state for failed documents

**Key Services:**
- **SOCRService** -- Core pipeline orchestrator, handles stage transitions
- **FormRecognizerService** -- Azure Form Recognizer integration, document management
- **InvoiceFieldRulesService** -- Rule engine for field validation/transformation
- **DataDerivationService** -- Vendor ID detection, PO matching, conditional mapping
- **OpenAIService** -- AI-powered line item matching and field identification

### 3. ERP Integration
**Package:** `com.smartdocs.erp`

Handles bidirectional synchronization with SAP/ERP systems via XML.

- **ERPService** -- Converts processed invoices to ERP-compatible XML format
- **ERPDataController** -- REST endpoints for ERP sync, document ID generation, vendor/PO sync
- Supports header, line, custom, and derived data field mapping

### 4. Azure OpenAI Integration
**Package:** `com.smartdocs.azureopenai`

Provides AI capabilities for intelligent document processing.

- **AzureOpenAiService** -- Embeddings and completion API calls
- **AzureConfigService** -- Manages Azure OpenAI configuration
- **RfpAiPromptConfigService** -- Manages AI prompt templates

### 5. S1 Integration Module
**Package:** `com.smartdocs.s1`

Integration with the S1 system for invoice management and data synchronization.

- Separate MongoDB database (`s1MongoTemplate`)
- Models: Invoice, Supplier, PurchaseOrder, CompanyCode, CostCenter, GLAccount, etc.

## Dual MongoDB Configuration

The application uses **two separate MongoDB databases**:

| Database | Configuration Class | Template Bean | Repositories |
|----------|-------------------|---------------|--------------|
| **SOCR** | `SOCR_MongoConfiguration` | `socrMongoTemplate` | `com.smartdocs.repository`, `com.smartdocs.socr.repository`, `com.smartdocs.azureopenai.repository` |
| **S1** | `S1_MongoConfiguration` | `s1MongoTemplate` | `com.smartdocs.s1.repository` |

## Authentication & Security

- **JWT-based authentication** with `JwtProvider` and `JwtAuthTokenFilter`
- **SSO support**: Google Sign-In, Microsoft Sign-In
- **OAuth2 support**: Configurable OAuth2 client integration
- **Role-based access control**: `ROLE_SUPER_ADMIN`, `ROLE_SYSTEM_ADMIN`, `ROLE_BUSINESS_ADMIN`, `ROLE_COMPANY_USER`

## Document Processing Flow

```
Channel Input -> InvoiceBuffer (NEW) -> Split/Process (INIT) -> OCR Engine
    |                                                            |
    |  Email/FTP/Local/Network/REST                              |
    |                                                            v
    |                                              SOCR Pipeline (if SOCR engine)
    |                                              +---------------------+
    |                                              | PageSeperation      |
    |                                              | DataReconization    |
    |                                              | RuleEngine          |
    |                                              | DataDerive          |
    |                                              | Verification        |
    |                                              | Processed           |
    |                                              +---------+-----------+
    |                                                        |
    v                                                        v
InvoiceBuffer (OCR_COMPLETED) <------------- SOCRResponse mapped back
    |
    v
ERP Sync (XML) -> SAP / S1 System
```

## Core Service Dependency Graph

```
ChannelProcessor
+-- EmailChannelProcessor
|   +-- BasicEmailProcessor
|   +-- OauthEmailProcessor
|   +-- GraphEmailProcessor
+-- FTPChannelProcessor
|   +-- FtpScannerService
|   +-- FtpNonScannerService
+-- LocalFileProcessor
|   +-- LocalScannerService
|   +-- LocalNonScannerService
+-- NetworkFileProcessor
|   +-- NetworkScannerService
|   +-- NetworkNonScannerService
+-- RestBasedProcessor
+-- ProcessDocumentService
    +-- AbbyService (FCI engine)
    +-- FormRecognizerService (SOCR engine)
    |   +-- SOCRService
    |   |   +-- InvoiceFieldRulesService
    |   |   +-- DataDerivationService
    |   |   +-- MdiGaVersionService
    |   |   +-- MdiPreviewVersionService
    |   |   +-- ReadModelService
    |   +-- OpenAIService
    |   +-- AzureOpenAiService
    |   +-- XMLDownloadService
    +-- SplitFunctionalityService
    +-- UploadFilesToSmartStoreService
    +-- DocumentUploadService

ERPService
+-- InvoiceBufferRepository
+-- ChannelRepository
+-- ProcessDocumentService
+-- SequenceDao
+-- OcrProjectRepository
```

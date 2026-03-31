# SOCR Backend - Code Wiki

> **Auto-generated code-level documentation** for the SOCR Backend (`socr-be`) repository.
> Covers class-level documentation, service maps, and component inventories.

---

## Table of Contents

1. [Architecture Overview](#1-architecture-overview)
2. [Technology Stack](#2-technology-stack)
3. [Package Structure](#3-package-structure)
4. [Component Inventory](#4-component-inventory)
   - 4.1 [Controllers](#41-controllers)
   - 4.2 [Services](#42-services)
   - 4.3 [Repositories](#43-repositories)
   - 4.4 [DAOs (Data Access Objects)](#44-daos-data-access-objects)
   - 4.5 [Models / Entities](#45-models--entities)
   - 4.6 [DTOs (Data Transfer Objects)](#46-dtos-data-transfer-objects)
   - 4.7 [Security](#47-security)
   - 4.8 [Configuration](#48-configuration)
   - 4.9 [Scheduled Jobs & Processors](#49-scheduled-jobs--processors)
   - 4.10 [Utilities](#410-utilities)
   - 4.11 [XML / ERP Integration](#411-xml--erp-integration)
   - 4.12 [Logging Models](#412-logging-models)
   - 4.13 [Constants](#413-constants)
5. [Service Dependency Maps](#5-service-dependency-maps)
6. [OCR Processing Pipeline](#6-ocr-processing-pipeline)
7. [Authentication & Authorization Flow](#7-authentication--authorization-flow)
8. [Database Architecture](#8-database-architecture)
9. [External Integrations](#9-external-integrations)
10. [Scheduled Tasks](#10-scheduled-tasks)
11. [API Endpoint Reference](#11-api-endpoint-reference)

---

## 1. Architecture Overview

SOCR Backend is a **Spring Boot 3.2.0** application built with **Java 17** that provides an intelligent document processing platform. The system ingests documents (invoices, purchase orders, etc.) through multiple channels (email, FTP, REST API, local/network file systems), processes them through an OCR pipeline using Azure Document Intelligence (formerly Form Recognizer), applies business rules and AI-powered data extraction, and synchronizes results with ERP systems.

### High-Level Architecture

```
                         +-------------------+
                         |   Frontend (UI)   |
                         +--------+----------+
                                  |
                         REST API (JWT Auth)
                                  |
                    +-------------v--------------+
                    |    Spring Boot Application  |
                    |    (SkeyWebApplication)     |
                    +----+------+------+---------+
                         |      |      |
              +----------+  +---+---+  +-----------+
              |             |       |               |
     +--------v---+  +-----v--+  +-v--------+  +---v--------+
     | SmartKey    |  | SOCR   |  | Azure    |  | S1 (ERP)   |
     | (Ingestion) |  | (OCR)  |  | OpenAI   |  | Integration|
     +--------+---+  +-----+--+  +-+--------+  +---+--------+
              |             |       |               |
              +------+------+-------+-------+-------+
                     |                      |
              +------v------+        +------v------+
              | MongoDB     |        | External    |
              | (SOCR DB)   |        | Services    |
              | (S1 DB)     |        | (Azure, MS  |
              +-------------+        |  Graph, etc)|
                                     +-------------+
```

### Key Functional Domains

| Domain | Package | Purpose |
|--------|---------|---------|
| **Core** | `com.smartdocs` | Base models, repositories, DAOs, security, config |
| **SOCR** | `com.smartdocs.socr` | OCR processing pipeline, rules engine, AI services |
| **SmartKey** | `com.smartdocs.smartkey` | Document ingestion channels (email, FTP, REST, file) |
| **Azure OpenAI** | `com.smartdocs.azureopenai` | LLM integration for intelligent extraction |
| **S1 (ERP)** | `com.smartdocs.s1` | ERP data models and repositories |
| **ERP Integration** | `com.smartdocs.erp` | XML-based ERP synchronization |
| **Document** | `com.smartdocs.document` | Document upload and storage services |
| **REST Services** | `com.smartdocs.rest` | Business-level REST controllers and services |
| **Logging** | `com.smartdocs.log` | Application and process logging models |

---

## 2. Technology Stack

| Component | Technology | Version |
|-----------|-----------|---------|
| Language | Java | 17 |
| Framework | Spring Boot | 3.2.0 |
| Security | Spring Security + JWT (jjwt) | - |
| Database | MongoDB | - |
| Build Tool | Maven | - |
| API Docs | OpenAPI 3 / Swagger (springdoc) | - |
| PDF Processing | Apache PDFBox | - |
| AI/ML | Azure OpenAI, Azure Document Intelligence | - |
| Email | Jakarta Mail (IMAP) | - |
| FTP | Apache Commons Net / JSch (SFTP) | - |
| HTTP Client | Apache HttpClient, Spring RestTemplate | - |
| JSON | Jackson, Alibaba FastJSON, org.json | - |
| Script Engine | GraalVM Polyglot (JavaScript) | - |
| XML | JAXB (Jakarta XML Binding) | - |
| Caching | Spring Cache (@EnableCaching) | - |
| Scheduling | Spring Scheduling (@EnableScheduling) | - |
| Async | Spring Async (@EnableAsync) | - |
| Logging | SLF4J + Logback (via Lombok @Slf4j) | - |
| OAuth | Google OAuth, Microsoft OAuth | - |
| Cloud | Microsoft Graph API | - |

---

## 3. Package Structure

```
com.smartdocs
+-- SkeyWebApplication.java              # Main entry point
+-- config/                               # Framework configuration
|   +-- WebSecurityConfig.java
|   +-- OpenApiConfig.java
|   +-- RestTemplateConfig.java
|   +-- CappedCollectionConfig.java
|   +-- MdcFilter.java
+-- constant/                             # Constants and enums
|   +-- RoleName.java
|   +-- SOCRConstants.java
|   +-- OAuthConstants.java
|   +-- CollectionRegistry.java
+-- controller/                           # Core auth controllers
|   +-- AuthController.java
|   +-- Oauth2SignInController.java
|   +-- SingleSignOnController.java
+-- dao/                                  # Core data access objects
+-- dto/                                  # Core data transfer objects
+-- document/                             # Document storage services
|   +-- service/
+-- erp/                                  # ERP integration
|   +-- controllers/
|   +-- service/
|   +-- xml/
+-- log/                                  # Logging models
|   +-- model/
+-- model/                                # Core domain models
|   +-- helper/
+-- mongo/                                # MongoDB configuration
|   +-- S1_MongoConfiguration.java
|   +-- SOCR_MongoConfiguration.java
|   +-- MongoDBConfigurator.java
+-- repository/                           # Core Spring Data repositories
+-- rest/                                 # Business REST layer
|   +-- controllers/
|   +-- service/
+-- s1/                                   # S1 ERP domain
|   +-- dao/
|   +-- dto/
|   +-- helper/
|   +-- model/
|   +-- repository/
+-- security/                             # Security components
|   +-- jwt/
|   +-- service/
+-- service/                              # Core services
|   +-- util/
+-- smartkey/                             # Document ingestion
|   +-- component/
|   +-- service/
+-- socr/                                 # OCR processing domain
|   +-- controllers/
|   +-- dao/
|   +-- dto/
|   +-- model/
|   +-- preview/
|   +-- repository/
|   +-- services/
|   +-- xml/
+-- azureopenai/                          # Azure OpenAI integration
    +-- controller/
    +-- dto/
    +-- model/
    +-- repository/
    +-- service/
```

---

## 4. Component Inventory

### 4.1 Controllers

#### Core Auth Controllers (`com.smartdocs.controller`)

| Class | Endpoint Prefix | Purpose | Key Methods |
|-------|----------------|---------|-------------|
| `AuthController` | `/auth` | Username/password authentication, JWT token generation | `authenticateUser()` (POST `/signin`), `logout()` (GET `/signout`) |
| `Oauth2SignInController` | `/auth2` | OAuth2-based sign-in flow | `oauth2SignIn()` (GET `/signin/{clientId}`), `redirect()` (GET `/redirect`) |
| `SingleSignOnController` | `/sso` | Google and Microsoft SSO | `newToGoogleAuthSignin()`, `redirect()`, `newToMSAuthSignin()`, `authenticateUserMSA()` |

#### SOCR OCR Controllers (`com.smartdocs.socr.controllers`)

| Class | Endpoint Prefix | Purpose | Key Methods |
|-------|----------------|---------|-------------|
| `FormRecognizerController` | `/socr` | Main OCR operations - upload, process, view results | `uploadFile()`, `getAll()`, `getDetail()`, `getSOCRResponse()`, `updateHeaderAndLineFields()` |
| `OCRProjectController` | `/ocrProject` | OCR project CRUD and configuration | `getAll()`, `save()`, `update()`, `delete()` |
| `RulesController` | `/rules` | OCR field processing rules management | `getAll()`, `save()`, `update()`, `delete()` |
| `LlmRuleController` | `/llmRules` | LLM-based rule management | CRUD for LLM rule configurations |
| `OCRReqJobDetailsController` | `/ocrReqJobDetails` | OCR job execution history | `getAll()`, `getDetail()` |
| `DataBroweserController` | `/dataBrowser` | Data browsing and search | Query and browse OCR results |
| `DataMigrationController` | `/dataMigration` | Data migration utilities | Vendor/data migration operations |
| `SystemSettingController` | `/systemSetting` | System-level settings | System configuration management |
| `CompanyGSTController` | `/companyGst` | Company GST number management | GST number CRUD |
| `PropertiesFileController` | `/properties` | Application properties viewer | View runtime properties |
| `OpenAiPromptConfigController` | `/openAiPromptConfig` | OpenAI prompt template management | Prompt config CRUD |

#### Azure OpenAI Controllers (`com.smartdocs.azureopenai.controller`)

| Class | Endpoint Prefix | Purpose | Key Methods |
|-------|----------------|---------|-------------|
| `AzureOpenAiController` | `/azure/openai` | Azure OpenAI API proxy | `generateCompletion()`, `generateEmbedding()` |
| `AzureConfigController` | `/azure/config` | Azure service configuration | Config CRUD |
| `RfpAiPromptConfigController` | `/rfpAiPromptConfig` | RFP AI prompt management | Prompt config CRUD |

#### ERP Controllers (`com.smartdocs.erp.controllers`)

| Class | Endpoint Prefix | Purpose | Key Methods |
|-------|----------------|---------|-------------|
| `ERPDataController` | `/erp` | ERP data sync and document exchange | `getAllDocuments()`, `updateAckStatus()`, `generateDocId()` |

#### Business REST Controllers (`com.smartdocs.rest.controllers`)

| Class | Endpoint Prefix | Purpose |
|-------|----------------|---------|
| `UserController` | `/user` | User CRUD, password management, role assignment |
| `InvoiceBufferController` | `/invoiceBuffer` | Invoice buffer management, status updates, search |
| `ChannelConfigController` | `/channelConfig` | Channel configuration CRUD |
| `ReadEmailController` | `/readEmail` | Manual email reading trigger, test mail read |
| `ApplicationController` | `/application` | Application registration and API key management |
| `LogicalSystemController` | `/logicalSystem` | Logical system (tenant) management |
| `ERPController` | `/erpConfig` | ERP configuration and sync settings |
| `DataSyncController` | `/dataSync` | S1 data synchronization operations |
| `CommonController` | `/common` | Shared utility endpoints |
| `LicenseController` | `/license` | License management |
| `RegionController` | `/region` | Region/geography management |
| `DocIdRangeController` | `/docIdRange` | Document ID range configuration |
| `WorkflowConfigController` | `/workflowConfig` | Workflow configuration CRUD |
| `WfConditionsController` | `/wfConditions` | Workflow condition rules |
| `EmailTemplatesController` | `/emailTemplates` | Email template management |
| `SmartStoreConfigurationController` | `/smartStoreConfig` | Document storage configuration |
| `OAuthClientConfigController` | `/oauthClientConfig` | OAuth client configuration |
| `SSOClientConfigController` | `/ssoClientConfig` | SSO client configuration |
| `MetaDataConfigController` | `/metaDataConfig` | Metadata configuration |
| `AdminEmailConfigController` | `/adminEmailConfig` | Admin email notification config |
| `SKSystemConfigController` | `/skSystemConfig` | SmartKey system configuration |
| `AICriteriaController` | `/aiCriteria` | AI criteria configuration |
| `EmailClassificationConfigController` | `/emailClassificationConfig` | Email classification rules |
| `SpringJobController` | `/springJob` | Spring scheduled job management |
| `AlertLogController` | `/alertLog` | Alert log viewer |
| `ApplicationLogController` | `/applicationLog` | Application log viewer |
| `ChannelLogController` | `/channelLog` | Channel processing log viewer |
| `ChannelExecutionLogController` | `/channelExecutionLog` | Channel execution log viewer |
| `ExceptionLogController` | `/exceptionLog` | Exception log viewer |
| `NotificationLogController` | `/notificationLog` | Notification log viewer |
| `DocIdLogController` | `/docIdLog` | Document ID generation log viewer |
| `OCRRequestDataExceptionLogController` | `/ocrExceptionLog` | OCR processing exception logs |
| `LLMLogsController` | `/llmLogs` | LLM interaction logs viewer |
| `Test2Controller` | `/test` | Test/debug endpoints |

---

### 4.2 Services

#### SOCR OCR Services (`com.smartdocs.socr.services`)

| Class | Purpose | Key Dependencies |
|-------|---------|-----------------|
| **`SOCRService`** | Core OCR pipeline orchestrator. Manages stage transitions (New -> PageSeparation -> Recognition -> RuleEngine -> DataDerivation -> Verification -> Processed). 2048 lines. | `FormRecognizerService`, `InvoiceFieldRulesService`, `DataDerivationService`, `RuleEngineService`, `MdiGaVersionService`, `MdiPreviewVersionService`, `ReadModelService` |
| **`FormRecognizerService`** | Document upload, Azure Document Intelligence integration, OCR result management, AI-powered line item matching, vendor determination, GL account coding. 1466 lines. | `AzureOpenAiService`, `OpenAIService`, `SocrRequestDataRepository`, `OcrProjectRepository`, `MDIResponseRepository`, `SOCRResponseRepository` |
| **`RuleEngineService`** | Executes field processing rules: regex, replace text, remove special chars, character/digit limits, JavaScript scripts via GraalVM. | `JSEngineService` |
| **`OpenAIService`** | LLM-powered line item matching (invoice-to-PO) and GL account identification using Azure OpenAI. | `AzureOpenAiService`, `RfpAiPromptConfigRepository`, `S1PurchaseOrderRepository` |
| **`InvoiceFieldRulesService`** | Applies configured field rules to SOCR response fields (headers, lines, custom fields). | `RuleEngineService`, `OcrProjectRepository`, `RulesRepository` |
| **`DataDerivationService`** | Derives additional field values (vendor ID, fixed values, PO line data, key-value lookups, conditional mappings). | `VendorRepository`, `ConditionalMappingRepository` |
| **`MdiGaVersionService`** | Processes Azure Document Intelligence GA version responses. | `MDIResponseRepository`, `SOCRResponseRepository` |
| **`MdiPreviewVersionService`** | Processes Azure Document Intelligence Preview version responses. | `MdiResponsePreviewRepository`, `SOCRResponseRepository` |
| **`ReadModelService`** | Handles the "prebuilt-read" model type for general document reading. | `MDIResponseRepository` |
| **`RulesService`** | CRUD operations for OCR field processing rules. | `RulesRepository`, `RulesDao` |
| **`OcrProjectService`** | CRUD operations for OCR project configurations. | `OcrProjectRepository`, `OcrProjectDao` |
| **`VendorService`** | Vendor master data management. | `VendorRepository`, `VendorDao` |
| **`PurchaseOrderService`** | Purchase order data management. | `PurchaseOrderRepository`, `PurchaseOrderDao` |
| **`CronService`** | SOCR cron job management for automated OCR pipeline execution. | `SOCRService`, `SocrRequestDataRepository` |
| **`CompanyGSTService`** | Company GST number validation and management. | `CompanyGstRepository` |
| **`GSTIdentifyService`** | GST number identification from OCR results. | - |
| **`ConditionalMappingService`** | Conditional field mapping rule management. | `ConditionalMappingRepository` |
| **`DataMigrationService`** | Data migration utilities for vendor and document data. | `VendorRepository`, `AzureOpenAiService` |
| **`SystemSettingService`** | System-level settings management. | - |
| **`XMLDownloadService`** | XML export/download for OCR results. | `SOCRResponseRepository` |
| **`MDIImageService`** | Image processing for OCR document pages. | - |
| **`JSEngineService`** | JavaScript rule execution engine using GraalVM Polyglot. | - |
| **`LlmRulesService`** | LLM-based rule execution for intelligent field extraction. | `AzureOpenAiService`, `LlmRulesRepository` |
| **`SOCRStudioService`** | SOCR Studio integration service. | - |
| **`OCRReqJobDetailsService`** | OCR request job details management. | `OCRRequestJobDetailsRepository` |
| **`OCRRequestDataExceptionLogService`** | OCR processing exception logging. | `OCRRequestDataExceptionLogRepository` |
| **`OpenAiPromptConfigService`** | OpenAI prompt configuration management. | `OpenAiPromptConfigRepository` |

#### SmartKey Ingestion Services (`com.smartdocs.smartkey.service`)

| Class | Purpose | Key Dependencies |
|-------|---------|-----------------|
| **`ChannelProcessor`** | Main scheduled processor. Orchestrates document ingestion across all channel types. Contains `@Scheduled` methods for reading emails, splitting pages, OCR recognition, and S1 acknowledgment. | `EmailChannelProcessor`, `FTPChannelProcessor`, `LocalFileProcessor`, `NetworkFileProcessor`, `RestBasedProcessor`, `ProcessDocumentService` |
| **`EmailChannelProcessor`** | Processes email channels (IMAP-based). Reads emails, extracts attachments, creates InvoiceBuffer records. | `MultipartReadEmailService`, `BasicEmailProcessor`, `OauthEmailProcessor` |
| **`FTPChannelProcessor`** | Processes FTP/SFTP channel documents. | `FtpScannerService`, `FtpNonScannerService` |
| **`LocalFileProcessor`** | Processes documents from local file system paths. | `LocalScannerService`, `LocalNonScannerService` |
| **`NetworkFileProcessor`** | Processes documents from network file system paths. | `NetworkScannerService`, `NetworkNonScannerService` |
| **`RestBasedProcessor`** | Processes documents submitted via REST API. | `RestBasedAttachmentProcessor` |
| **`ProcessDocumentService`** | Core document processing - handles OCR submission, status updates, page splitting, line-level updates. | `InvoiceBufferRepository`, `ChannelRepository` |
| **`SchedularService`** | Scheduled tasks for S1 sync: invoice creation, vendor sync, PO sync, invoice training. | `S1InvoiceBufferRepository`, `VendorRepository`, `AzureOpenAiService` |
| **`EmailClassiferService`** | Email classification using AI for email channel processing. | `AzureOpenAiService` |
| **`ClassifierReadEmailService`** | Reads and classifies emails from channels. | `EmailClassiferService` |
| **`FtpScannerService`** | FTP scanner mode document processing. | - |
| **`FtpNonScannerService`** | FTP non-scanner mode document processing. | - |
| **`LocalScannerService`** | Local file scanner mode processing. | - |
| **`LocalNonScannerService`** | Local file non-scanner mode processing. | - |
| **`LocalFileBasedService`** | Base service for local file operations. | - |
| **`NetworkScannerService`** | Network file scanner mode processing. | - |
| **`NetworkNonScannerService`** | Network file non-scanner mode processing. | - |
| **`NetworkFileBasedService`** | Base service for network file operations. | - |
| **`NetworkFileAttachmentProcessor`** | Network file attachment processing. | - |

#### SmartKey Components (`com.smartdocs.smartkey.component`)

| Class | Purpose |
|-------|---------|
| `MultipartReadEmailService` | Reads email attachments as multipart data, handles data derivation |
| `MultipartGraphReadEmailService` | Microsoft Graph API email reading |
| `Base64ReadEmailService` | Base64-encoded email attachment processing |
| `BasicEmailProcessor` | Basic IMAP email processing |
| `OauthEmailProcessor` | OAuth-authenticated email processing |
| `GraphEmailProcessor` | Microsoft Graph API email processor |
| `FTPReadAttachmentProcessor` | FTP attachment reading and processing |
| `RestBasedAttachmentProcessor` | REST API attachment processing |
| `LocalFileAttachmentProcessor` | Local file system attachment processing |

#### Azure OpenAI Services (`com.smartdocs.azureopenai.service`)

| Class | Purpose | Key Methods |
|-------|---------|-------------|
| **`AzureOpenAiService`** | Core Azure OpenAI integration. Handles completions and embeddings via Azure-hosted models. | `generateCompletion()`, `generateEmbedding()` |
| `AzureConfigService` | Azure service configuration management | CRUD for Azure configs |
| `RfpAiPromptConfigService` | RFP AI prompt configuration management | CRUD for prompt configs |

#### Document Services (`com.smartdocs.document.service`)

| Class | Purpose |
|-------|---------|
| `DocumentUploadService` | Manages document upload/download to SmartStore, builds URLs |
| `UploadFilesToSmartStoreService` | Uploads files and multipart data to SmartStore |
| `SplitFunctionalityService` | PDF splitting functionality |
| `GraphAPIUrlService` | Microsoft Graph API URL construction for document operations |

#### ERP Services (`com.smartdocs.erp.service`)

| Class | Purpose |
|-------|---------|
| **`ERPService`** | Converts InvoiceBuffer data to ERP XML format, handles document ID generation, ERP sync acknowledgment |
| `ERPSyncLogService` | ERP synchronization logging |
| `TokenProviderService` | Token-based authentication for ERP endpoints |

#### Core REST Services (`com.smartdocs.rest.service`)

| Class | Purpose |
|-------|---------|
| `UserService` | User CRUD, password management, email lookup |
| `InvoiceBufferService` | Invoice buffer CRUD, search, status management |
| `ChannelService` | Channel CRUD and retrieval |
| `ChannelConfigService` | Channel configuration management |
| `ExceptionLogService` | Exception logging utility (used across the application) |
| `ApplicationService` | Application registration and API key management |
| `LogicalSystemService` | Logical system (multi-tenant) management |
| `OAuthClientService` | OAuth client sign-in URL generation and token validation |
| `OAuthClientConfigService` | OAuth client configuration CRUD |
| `SSOClientConfigService` | SSO client configuration CRUD |
| `SmartStoreConfigurationService` | Document storage configuration |
| `WorkflowConfigService` | Workflow configuration management |
| `WfConditionsService` | Workflow conditions management |
| `EmailTemplatesService` | Email template management |
| `EmailClassificationConfigService` | Email classification configuration |
| `ChannelLogService` | Channel log querying |
| `ChannelExecutionLogService` | Channel execution log querying |
| `ApplicationLogService` | Application log querying |
| `NotificationLogService` | Notification log management |
| `AlertLogService` | Alert log management |
| `DocIdLogService` | Document ID log querying |
| `DocIdRangeService` | Document ID range management |
| `RegionService` | Region management |
| `MetaDataConfigService` | Metadata configuration management |
| `AdminEmailConfigService` | Admin email configuration |
| `SKSystemConfigService` | SmartKey system configuration |
| `AICriteriaService` | AI criteria management |
| `LicenseService` | License management |
| `ERPConfigService` | ERP configuration |
| `SpringJobService` | Spring job management |
| `DataSyncService` | S1 data synchronization |
| `LLMLoggingService` | LLM interaction logging |
| `OauthUtils` | OAuth utility functions |

#### Core Utility Services (`com.smartdocs.service`)

| Class | Purpose |
|-------|---------|
| `OauthEmailService` | OAuth-authenticated email operations |
| `AbbyService` | ABBYY OCR integration (legacy) |
| `SendEmailService` | Email sending functionality |
| `TestService` | Test/debug service |

---

### 4.3 Repositories

All repositories extend Spring Data MongoDB's `MongoRepository` interface.

#### Core Repositories (`com.smartdocs.repository`)

| Repository | Entity | Collection | Purpose |
|-----------|--------|------------|---------|
| `UserRepository` | `User` | `user` | User account data |
| `InvoiceBufferRepository` | `InvoiceBuffer` | `invoiceBuffer` | Invoice processing buffer |
| `ChannelRepository` | `Channels` | `channels` | Ingestion channel configs |
| `ApplicationRepository` | `Application` | `application` | Registered applications |
| `LogicalSystemRepository` | `LogicalSystem` | `logicalSystem` | Multi-tenant logical systems |
| `SSOClientConfigRepository` | `SSOClientConfig` | `ssoClientConfig` | SSO configurations |
| `OAuthClientConfigRepository` | `OAuthClientConfig` | `oAuthClientConfig` | OAuth client configs |
| `SmartStoreConfigurationRepository` | `SmartStoreConfiguration` | `smartStoreConfiguration` | Document storage configs |
| `WorkFlowConfigRepository` | `WorkflowConfig` | `workflowConfig` | Workflow configs |
| `WfConditionsRepository` | `WorkflowConditions` | `workflowConditions` | Workflow condition rules |
| `EmailTemplatesRepository` | `EmailTemplates` | `emailTemplates` | Email templates |
| `EmailClassificationConfigRepository` | `EmailClassifications` | `emailClassifications` | Email classification rules |
| `MetaDataConfigRepository` | `MetaDataConfig` | `metaDataConfig` | Metadata configs |
| `AdminEmailConfigRepository` | `AdminEmailConfig` | `adminEmailConfig` | Admin notification configs |
| `SKSystemConfigRepository` | `SKSystemConfig` | `skSystemConfig` | System configs |
| `AICriteriaRepository` | `AICriteria` | `aiCriteria` | AI criteria configs |
| `LicenseConfigRepository` | `LicenseConfig` | `licenseConfig` | License data |
| `RegionRepository` | `Region` | `region` | Region definitions |
| `DocIdRangeRepository` | `DocIdRange` | `docIdRange` | Doc ID ranges |
| `SpringJobRepository` | `SpringJobDetail` | `springJobDetail` | Scheduled job configs |

#### Core Log Repositories (`com.smartdocs.repository`)

| Repository | Entity | Purpose |
|-----------|--------|---------|
| `ApplicationLogRepository` | `ApplicationLog` | Application-level logs |
| `ExceptionLogRepository` | `ExceptionLog` | Exception logs |
| `ExceptionLogDetailRepository` | `ExceptionLogDetail` | Detailed exception info |
| `ChannelLogRepository` | `ChannelLog` | Channel processing logs |
| `ChannelExecutionLogRepository` | `ChannelExecutionLog` | Channel execution logs |
| `SpringJobLogRepository` | `SpringJobLog` | Scheduled job execution logs |
| `NotificationLogRepository` | `NotificationLog` | Notification logs |
| `AlertLogRepository` | `AlertLog` | Alert logs |
| `DocIdLogRepository` | `DocIdLog` | Document ID generation logs |
| `FileLogsRepository` | `FileLogs` | File operation logs |
| `InvoiceBufferLogRepository` | `InvoiceBufferLog` | Invoice buffer change logs |
| `OCRStatusLogRepository` | `OCRStatusLog` | OCR processing status logs |
| `ERPSyncStatusRepository` | `ERPSyncStatus` | ERP sync status logs |
| `ERPSyncDataRepository` | `ERPSyncData` | ERP sync data logs |
| `InitToOCRCronLogRepository` | `InitToOCRCronLog` | INIT-to-OCR cron logs |
| `ConsumedInvoicePagesRepository` | `ConsumedInvoicesPages` | Invoice page consumption tracking |

#### SOCR Repositories (`com.smartdocs.socr.repository`)

| Repository | Entity | Collection | Purpose |
|-----------|--------|------------|---------|
| `SocrRequestDataRepository` | `SOCRRequestData` | `socrRequestData` | OCR request tracking |
| `SOCRResponseRepository` | `SOCRResponse` | `socrResponse` | OCR processed results |
| `MDIResponseRepository` | `MDIResponse` | `mdiResponse` | Azure DI GA responses |
| `MdiResponsePreviewRepository` | `MdiResponsePreview` | `mdiResponsePreview` | Azure DI Preview responses |
| `OcrProjectRepository` | `OcrProject` | `ocrProject` | OCR project configs |
| `RulesRepository` | `Rules` | `rules` | OCR field rules |
| `VendorRepository` | `Vendor` | `supplier` | Vendor/supplier master |
| `PurchaseOrderRepository` | `PurchaseOrder` | `purchaseOrder` | Purchase order data |
| `OCRReqExecutionLogRepository` | `OCRReqExecutionLog` | `ocrReqExecutionLog` | OCR execution logs |
| `OCRRequestDataExceptionLogRepository` | `OCRRequestDataExceptionLog` | `ocrRequestDataExceptionLog` | OCR exception logs |
| `OCRRequestJobDetailsRepository` | `OCRRequestJobDetails` | `ocrRequestJobDetails` | OCR job details |
| `OCRRuleEngineLogRepository` | `OCRRuleEngineLog` | `ocrRuleEngineLog` | Rule engine execution logs |
| `CompanyGstRepository` | `CompanyGSTNumbers` | `companyGSTNumbers` | Company GST numbers |
| `ConditionalMappingRepository` | `ConditionalMapping` | `conditionalMapping` | Conditional mapping rules |
| `VectorDocumentsRepository` | `VectorDocuments` | `vectorDocuments` | Vector embeddings for semantic search |
| `CronServiceLogRepository` | `CronServiceLog` | `cronServiceLog` | Cron execution logs |
| `LlmRulesRepository` | `LlmRules` | `llmRules` | LLM rule configs |
| `LLMDataRepository` | `LLMData` | `llmData` | LLM interaction data |
| `OpenAiPromptConfigRepository` | `OpenAiPromptConfig` | `openAiPromptConfig` | OpenAI prompt configs |

#### Azure OpenAI Repositories (`com.smartdocs.azureopenai.repository`)

| Repository | Entity | Purpose |
|-----------|--------|---------|
| `AzureConfigRepository` | `AzureConfig` | Azure service configuration |
| `RfpAiPromptConfigRepository` | `RfpAiPromptConfig` | AI prompt configurations |

#### S1 ERP Repositories (`com.smartdocs.s1.repository`)

| Repository | Entity | Purpose |
|-----------|--------|---------|
| `S1InvoiceBufferRepository` | `InvoiceBuffer` (S1) | S1 invoice buffer |
| `S1InvoiceRepository` | `Invoice` | S1 invoices |
| `S1PurchaseOrderRepository` | `PurchaseOrder` (S1) | S1 purchase orders |
| `S1SupplierRepository` | `Supplier` | S1 suppliers |
| `S1CompanyCodeRepository` | `CompanyCode` | S1 company codes |
| `S1InvoiceTypeRepository` | `InvoiceType` | S1 invoice types |
| `S1LocationRepository` | `Location` | S1 locations/stores |
| `S1CostCenterRepository` | `CostCenter` | S1 cost centers |
| `S1GlAccountRepository` | `GLAccount` | S1 GL accounts |
| `S1ExpenseTypeRepository` | `ExpenseType` | S1 expense types |
| `S1RemitToAddressRepository` | `RemitToAddress` | S1 remit-to addresses |
| `GoodReceiptRepository` | `GoodReceipt` | S1 goods receipts |
| `S1UserRepository` | `User` (S1) | S1 users |

---

### 4.4 DAOs (Data Access Objects)

DAOs provide custom MongoDB query logic using `MongoTemplate` for complex queries not easily expressed through repository method naming.

#### Core DAOs (`com.smartdocs.dao`)

| Class | Purpose |
|-------|---------|
| `InvoiceBufferDao` | Complex invoice buffer queries, ERP ack updates |
| `SequenceDao` | Auto-incrementing sequence generation for document IDs |
| `UserDao` | Custom user queries |
| `ChannelDao` | Custom channel queries |
| `ExceptionLogDao` | Complex exception log queries |
| `NotificationLogDao` | Custom notification log queries |
| `MetaDataConfigDao` | Custom metadata config queries |
| `CommonDao` | Shared DAO utilities |
| `DocIdLogDao` | Custom doc ID log queries |
| `ErpSyncStatusDao` | ERP sync status queries |
| `EmailTemplatesDao` | Custom email template queries |

#### SOCR DAOs (`com.smartdocs.socr.dao`)

| Class | Purpose |
|-------|---------|
| `SocrRequestDataDao` | Complex SOCR request data queries with filtering and pagination |
| `OCRReqExecutionLogDao` | OCR execution log queries |
| `OcrProjectDao` | Custom OCR project queries |
| `RulesDao` | Custom rules queries |
| `VendorDao` | Custom vendor queries |
| `PurchaseOrderDao` | Custom purchase order queries |
| `ConditionalMappingDao` | Custom conditional mapping queries |

#### S1 DAOs (`com.smartdocs.s1.dao`)

| Class | Purpose |
|-------|---------|
| `S1CommonDao` | Common S1 operations (update sync status) |
| `S1PurchaseOrderDao` | Custom S1 purchase order queries |
| `GoodRecieptDao` | Custom goods receipt queries |

---

### 4.5 Models / Entities

#### Core Models (`com.smartdocs.model`)

| Class | Collection | Purpose | Key Fields |
|-------|------------|---------|------------|
| **`User`** | `user` | User account | `email`, `firstName`, `lastName`, `password`, `role`, `accessToken`, `channel`, `ocrProject` |
| **`InvoiceBuffer`** | `invoiceBuffer` | Central invoice processing record | `status`, `channelId`, `fromEmail`, `subject`, `invoiceNumber`, `supplierId`, `totalAmount`, `poNumber`, `ocrXML`, `attachments` |
| **`Channels`** | `channels` | Ingestion channel configuration | `type` (email/ftp/rest/local/network), `mode` (auto/manual), `enabled`, `channelImapConfig`, `channelOAuthConfig`, `channelFtpConfig` |
| **`Application`** | `application` | Registered API application | `appName`, `appId`, `appSecret`, `scope`, `logicalSystem` |
| **`LogicalSystem`** | `logicalSystem` | Multi-tenant system | Tenant identification |
| **`SSOClientConfig`** | `ssoClientConfig` | SSO configuration | `type` (Google/Microsoft), `clientId`, `clientSecret`, `redirectURI` |
| **`OAuthClientConfig`** | `oAuthClientConfig` | OAuth client config | Client credentials and scopes |
| **`SmartStoreConfiguration`** | `smartStoreConfiguration` | Document storage config | Storage service URLs and credentials |
| **`WorkflowConfig`** | `workflowConfig` | Workflow rules | Workflow steps and conditions |
| **`WorkflowConditions`** | `workflowConditions` | Workflow condition rules | Condition expressions |
| **`EmailTemplates`** | `emailTemplates` | Email templates | Template body and variables |
| **`EmailClassifications`** | `emailClassifications` | Email classification rules | Classification criteria |
| **`MetaDataConfig`** | `metaDataConfig` | Metadata mapping config | Field mappings |
| **`SKSystemConfig`** | `skSystemConfig` | System configuration | Key-value system settings |
| **`AICriteria`** | `aiCriteria` | AI processing criteria | AI model parameters |
| **`Region`** | `region` | Geographic region | Region name and doc ID range |
| **`DocIdRange`** | `docIdRange` | Document ID range | Start/end range for doc IDs |
| **`SpringJobDetail`** | `springJobDetail` | Scheduled job config | Job name, cron expression, type |
| **`LicenseConfig`** | `licenseConfig` | License information | License key and limits |
| **`POLineMatchConfig`** | - | PO line matching config (embedded) | Matching rules and thresholds |
| **`AlertLog`** | `alertLog` | Alert records | Alert type and details |
| **`EmailBuffer`** | `emailBuffer` | Email processing buffer | Email metadata |
| **`InvoiceBufferLog`** | `invoiceBufferLog` | Invoice change log | Change history |
| **`ConsumedInvoicesPages`** | `consumedInvoicesPages` | Page consumption tracking | Page counts |
| **`CronServiceLog`** | `cronServiceLog` | Cron execution log | Execution status |

#### Core Model Helpers (`com.smartdocs.model.helper`)

| Class | Purpose |
|-------|---------|
| `DocumentHelper` | Document metadata (ID, name, category, URL) |
| `ChannelImapConfig` | IMAP email channel settings (host, port, credentials) |
| `ChannelOauthConfig` | OAuth email channel settings |
| `ChannelFtpConfig` | FTP/SFTP channel settings |
| `ChannelRestAPIConfig` | REST API channel settings |
| `ChannelNotificationConfig` | Channel notification settings |
| `ChannelFieldConfig` | Channel field mapping configuration |
| `DocIdConfigField` | Document ID configuration fields |
| `Address` | Address structure (name, address lines, city, state, country, zip) |
| `LineItems` | Invoice line item data |
| `MetaData` | Document metadata |
| `OCRProcessLog` | OCR processing log entry |
| `InvoiceBufferHField` | Invoice buffer header field |
| `InvoiceBufferLField` | Invoice buffer line field |
| `InvoiceBufferDField` | Invoice buffer derived field |
| `GlobalConfig` | Global configuration settings |

#### SOCR Models (`com.smartdocs.socr.model`)

| Class | Collection | Purpose | Key Fields |
|-------|------------|---------|------------|
| **`SOCRRequestData`** | `socrRequestData` | OCR processing request | `projectId`, `requestId`, `stage`, `state`, `fileName`, `attachment`, `images` |
| **`SOCRResponse`** | `socrResponse` | OCR processed result | `headerFields`, `lineFields`, `customFields`, `signaturesAndStamps`, `fraudDetection` |
| **`MDIResponse`** | `mdiResponse` | Azure DI GA response | `content`, `pages`, `tables`, `keyValuePairs`, `documents` |
| **`MdiResponsePreview`** | `mdiResponsePreview` | Azure DI Preview response | Similar to MDIResponse with preview fields |
| **`OcrProject`** | `ocrProject` | OCR project configuration | `items` (field mappings), `dataDerivation`, `mdiModelType`, `mdiModelVersion`, `engineType` |
| **`Rules`** | `rules` | Field processing rules | `type` (removeSpecialChar/replaceText/regex/Script), `items`, `scriptValue` |
| **`Vendor`** | `supplier` | Vendor/supplier master | `supplierId`, `name`, `address`, `gstNo`, `panNo`, `bankaccounts` |
| **`PurchaseOrder`** | `purchaseOrder` | Purchase order data | PO number, items, supplier |
| **`RemitToAddress`** | `remitToAddress` | Vendor remit-to addresses | Address fields |
| **`OCRReqExecutionLog`** | `ocrReqExecutionLog` | OCR stage execution log | `requestId`, `stage`, `status`, `startTime`, `endTime` |
| **`OCRRequestDataExceptionLog`** | `ocrRequestDataExceptionLog` | OCR exception log | Exception details per request |
| **`OCRRuleEngineLog`** | `ocrRuleEngineLog` | Rule engine execution log | Rule execution results |
| **`OCRRequestJobDetails`** | `ocrRequestJobDetails` | OCR job detail records | Job execution metadata |
| **`CompanyGSTNumbers`** | `companyGSTNumbers` | Company GST numbers | GST validation data |
| **`ConditionalMapping`** | `conditionalMapping` | Conditional field mappings | Condition-action pairs |
| **`VectorDocuments`** | `vectorDocuments` | Vector embeddings store | `documentContent`, `embeddings` (List<Double>) |
| **`LlmRules`** | `llmRules` | LLM-based rule configs | AI rule parameters |
| **`LLMData`** | `llmData` | LLM interaction data | Request/response data |
| **`OpenAIConfig`** | - | OpenAI configuration | API keys and endpoints |
| **`OpenAiPromptConfig`** | `openAiPromptConfig` | Prompt templates | System/user prompts |

#### SOCR Model Helpers (`com.smartdocs.socr.model.helper`)

| Class | Purpose |
|-------|---------|
| `SOCRResponseField` | Single OCR-extracted field (name, value, originalValue, confidence, type) |
| `SOCRResponseLineItem` | Line item with list of SOCRResponseField |
| `OCRProjectFieldMapping` | Field mapping config (dataField, erp, category H/L/C, type, rules) |
| `DataDerivaion` | Data derivation rule configuration |
| `RuleItems` | Individual rule item (match type, replace/with text) |
| `OpenAiLineItemDetermineConfig` | OpenAI line item matching configuration |
| `BankAccount` | Vendor bank account details |
| `Contact` | Vendor contact information |
| `CompanyEntitiy` | Vendor company entity data |
| `WithHoldingTax` | Withholding tax configuration |
| `DiverseBusinessClassifications` | Business diversity classifications |
| `POitmHelper` | Purchase order item helper |
| `LLMLogs` | LLM request/response log entry |

#### S1 ERP Models (`com.smartdocs.s1.model`)

| Class | Collection | Purpose |
|-------|------------|---------|
| `InvoiceBuffer` | S1 invoice buffer | S1 invoice processing buffer |
| `Invoice` | S1 invoices | Completed S1 invoices |
| `PurchaseOrder` | S1 purchase orders | S1 PO data with line items |
| `Supplier` | S1 suppliers | S1 vendor/supplier data |
| `CompanyCode` | S1 company codes | Company code master |
| `InvoiceType` | S1 invoice types | Invoice type definitions |
| `Location` | S1 locations | Store/location master |
| `CostCenter` | S1 cost centers | Cost center master |
| `GLAccount` | S1 GL accounts | GL account master |
| `ExpenseType` | S1 expense types | Expense type master |
| `GoodReceipt` | S1 goods receipts | GR data |
| `User` | S1 users | S1-specific user data |
| `UserView` | - | User view projection |

#### Azure OpenAI Models (`com.smartdocs.azureopenai.model`)

| Class | Collection | Purpose |
|-------|------------|---------|
| `AzureConfig` | `azureConfig` | Azure service configuration (endpoints, API keys) |
| `RfpAiPromptConfig` | `rfpAiPromptConfig` | AI prompt templates (metaPrompt, contextDetails, responseFormat) |

---

### 4.6 DTOs (Data Transfer Objects)

#### Core DTOs (`com.smartdocs.dto`)

| Category | Classes |
|----------|---------|
| **Request** | `AuthenticationRequest` (login credentials) |
| **Response** | `JsonResponse` (standard API response wrapper), `JwtResponse` (auth token response), `OCRConfigResponse` |
| **Model** | `UserDto`, `ChannelDto`, `ChannelHeaderDto`, `InvoiceBufferDto`, `ApplicationDto`, `LogicalSystemDto`, `EmailDto`, `RegionDto`, `DocIdRangeDto`, `WorkflowConfigDto`, `EmailTemplatesDto`, `SmartStoreConfigurationDto`, `OAuthClientConfigDto`, `OAuthClientConfigDetailDto`, `SSOClientConfigDto`, `MetaDataConfigDto`, `SKSystemConfigDto`, `AICriteriaDto`, `LicenseConfigDto`, `SpringJobDto`, `UpdatePasswordDto`, `ChannelOauthConfigDto`, `OauthState`, `OcrOptionValue`, `EmailClassificationsDto`, `AdminEmailConfigDto` |
| **OpenAI** | `MatchedItems`, `LineItems` (AI response DTOs) |
| **Custom** | `CustomDTO` (generic data container) |

#### SOCR DTOs (`com.smartdocs.socr.dto`)

Large collection of DTOs mapping Azure Document Intelligence response structures:

| Category | Key Classes |
|----------|-------------|
| **Document** | `DocumentDto`, `Fields`, `FormField`, `Key`, `PageDto`, `Table`, `Cell`, `Span`, `Word` |
| **Invoice Fields** | `InvoiceId`, `InvoiceDate`, `DueDate`, `Amount`, `AmountDue`, `UnitPrice`, `Quantity`, `ProductCode`, `Description` |
| **Addresses** | `VendorAddress`, `VendorAddressRecipient`, `CustomerAddress`, `CustomerAddressRecipient`, `BillingAddressRecipient`, `ShippingAddressRecipient`, `RemittanceAddress`, `RemittanceAddressRecipient`, `ServiceAddress` |
| **Tax** | `CustomerTaxId`, `SGST`, `CustomerId`, `CustomerName` |
| **OCR** | `OcrRequestDataDetail`, `MdiGaVersionDto`, `OcrProjectDto`, `VendorDto`, `PurchaseOrderDto`, `RulesDto`, `CustomFieldDto` |
| **Misc** | `Data`, `Date`, `Line`, `Barcodes`, `QRAndBarCodeDto`, `DigitalSignDto`, `StampDto`, `AddDocumentDto`, `KeyValuePair` |

#### SOCR Preview DTOs (`com.smartdocs.socr.preview.dto`)

Mirror of SOCR DTOs for the Azure DI Preview API version with additional fields:
`Field`, `FieldValues`, `ValueObject`, `ValueAddress`, `ValueCurrency`, `ValueArray`, `ValueArrayTax`, `ValueObjectTax`, `ValueDto`, `BoundingRegionBox`, `TaxDetails`, `SubTotal`, `InvoiceTotal`, etc.

#### Azure OpenAI DTOs (`com.smartdocs.azureopenai.dto`)

| Class | Purpose |
|-------|---------|
| `CompletionRequestDTO` | OpenAI completion request (messages, temperature, response_format) |
| `CompletionResponseDTO` | OpenAI completion response (choices, usage) |
| `EmbeddingRequestDTO` | Embedding generation request |
| `EmbeddingResponseDTO` | Embedding generation response |
| `ConfigDTO` | Azure config DTO |
| `RfpAiPromptConfigDto` | Prompt config DTO |

---

### 4.7 Security

#### JWT Components (`com.smartdocs.security.jwt`)

| Class | Type | Purpose |
|-------|------|---------|
| **`JwtProvider`** | `@Component` | JWT token generation and validation. Uses HS512 with IP-bound signing (`jwtSecret + "_" + ipAddress`). Methods: `generateJwtToken()`, `generateJwtTokenForMSAUser()`, `validateJwtToken()` |
| **`JwtAuthTokenFilter`** | `OncePerRequestFilter` | Intercepts every request, extracts Bearer token, validates JWT, sets SecurityContext. Returns `LOGGED_OUT` or `SESSION_EXPIRED` errors for invalid tokens. |
| **`JwtAuthEntryPoint`** | `@Component` | Handles unauthorized access (401). Implements `AuthenticationEntryPoint`. Differentiates `LockedException` (account locked) from other auth errors. |
| **`RestAccessDeniedHandler`** | `@Component` | Handles access denied (403). Implements `AccessDeniedHandler`. Returns `PERMISSION_DENIED`. |

#### Security Services (`com.smartdocs.security.service`)

| Class | Type | Purpose |
|-------|------|---------|
| **`UserDetailsServiceImpl`** | `@Service` | Implements Spring `UserDetailsService`. Loads users by email, enforces account locking after 7 failed attempts. Method: `loadUserByUsername()`, `logoutDeleteToken()` |
| **`UserPrincipal`** | POJO | Implements `UserDetails`. Holds authenticated user info (id, name, email, role, authorities). Factory method: `build(User)`. Role checks: `isSuperAdmin()`, `isSystemAdmin()`, `isBusinessAdmin()`, `isCompanyUser()` |
| **`GoogleHttpHelper`** | `@Component` | Google OAuth token exchange and user info retrieval |
| **`CustomAuthorityDeserializer`** | Deserializer | Jackson deserializer for GrantedAuthority collections |

#### Security Configuration (`com.smartdocs.config.WebSecurityConfig`)

| Feature | Configuration |
|---------|--------------|
| Password Encoding | BCrypt |
| Session Management | Stateless (no HTTP sessions) |
| CORS | Permit all origins, methods, headers |
| CSRF | Disabled |
| Auth Whitelist | Configurable URL patterns (Swagger, auth endpoints) |
| Filter Chain | `JwtAuthTokenFilter` -> `UsernamePasswordAuthenticationFilter` |

#### Role-Based Access Control

| Role | Constant | Purpose |
|------|----------|---------|
| `ROLE_SUPER_ADMIN` | `User.ROLE_SUPER_ADMIN` = "SuperAdmin" | Full system access |
| `ROLE_SYSTEM_ADMIN` | `User.ROLE_SYSTEM_ADMIN` = "SystemAdmin" | System administration |
| `ROLE_BUSINESS_ADMIN` | `User.ROLE_BUSINESS_ADMIN` = "BusinessAdmin" | Business configuration |
| `ROLE_COMPANY_USER` | `User.ROLE_COMPANY_USER` = "CompanyUser" | Standard user access |

---

### 4.8 Configuration

| Class | Package | Purpose |
|-------|---------|---------|
| **`SkeyWebApplication`** | `com.smartdocs` | Main entry point. Annotations: `@EnableCaching`, `@EnableScheduling`, `@EnableAsync`, `@SpringBootApplication`, `@OpenAPIDefinition` |
| **`WebSecurityConfig`** | `config` | Spring Security filter chain, CORS, JWT filter, BCrypt encoder |
| **`OpenApiConfig`** | `config` | Swagger/OpenAPI configuration with JWT bearer scheme |
| **`RestTemplateConfig`** | `config` | RestTemplate bean with custom timeouts |
| **`CappedCollectionConfig`** | `config` | MongoDB capped collections initialization (channelExecutionLog, channelLog, exceptionLog, fileLogs, springJobLog, etc.). Size: 524MB, Max docs: 50000 |
| **`MdcFilter`** | `config` | MDC (Mapped Diagnostic Context) filter for request tracking. Adds `requestId` (UUID), `userEmail`, `requestPath` to logging context. |
| **`S1_MongoConfiguration`** | `mongo` | S1 database MongoDB template and factory. Scans `com.smartdocs.s1.repository`. Primary template. |
| **`SOCR_MongoConfiguration`** | `mongo` | SOCR database MongoDB template and factory. Scans `com.smartdocs.repository`, `com.smartdocs.socr.repository`, `com.smartdocs.azureopenai.repository`. |
| **`MongoDBConfigurator`** | `mongo` | Additional MongoDB configuration and custom conversions |
| **`AdminEmailConfig`** | `mongo` | Admin email notification configuration bean |

#### Multi-Database Configuration

The application uses **two separate MongoDB databases**:

| Database | Template Bean | Repository Packages | Entity Registry |
|----------|--------------|-------------------|-----------------|
| **S1** | `s1MongoTemplate` (Primary) | `com.smartdocs.s1.repository` | `CollectionRegistry.getS1Entities()` |
| **SOCR** | `socrMongoTemplate` | `com.smartdocs.repository`, `com.smartdocs.socr.repository`, `com.smartdocs.azureopenai.repository` | `CollectionRegistry.getSOCREntities()` |

---

### 4.9 Scheduled Jobs & Processors

#### Scheduled Tasks

| Job | Class | Schedule | Purpose |
|-----|-------|----------|---------|
| **Read Email** | `ChannelProcessor.process()` | `${readMail.fixedDelay}` | Reads emails from all auto-mode channels |
| **Split Pages** | `ChannelProcessor.updateNewInvoices()` | `${splitPage.fixedDelay}` | Processes NEW invoice buffers (page splitting) |
| **Send to OCR** | `ChannelProcessor.updateInitInvoices()` | `${sendToOCR.fixedDelay}` | Sends INIT invoices to OCR processing |
| **OCR Recognition** | `ChannelProcessor.updateOCRInvoices()` | `${ocrRecognition.fixedDelay}` | Updates OCR-in-progress invoices |
| **S1 ACK** | `ChannelProcessor.getS1Ack()` | 30s fixed | Checks S1 acknowledgment status |
| **Invoice Creation** | `SchedularService.updateOCRCompletedInvoices()` | 60s fixed | Creates S1 invoices from OCR-completed buffers |
| **Vendor Sync** | `SchedularService.getVendorSync()` | 60s fixed | Syncs vendor data from S1, generates vector embeddings |
| **Invoice Training** | `SchedularService.trainInvoices()` | 120s fixed | Trains the system on historical invoices |
| **SOCR Cron** | `CronService` | Configurable | Processes SOCR pipeline stages automatically |

#### Channel Processors

```
ChannelProcessor (orchestrator)
+-- EmailChannelProcessor
|   +-- BasicEmailProcessor (IMAP basic auth)
|   +-- OauthEmailProcessor (OAuth email)
|   +-- GraphEmailProcessor (MS Graph API)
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
    +-- RestBasedAttachmentProcessor
```

---

### 4.10 Utilities

| Class | Package | Purpose |
|-------|---------|---------|
| `GeneralUtil` | `service.util` | Date formatting, pagination helpers, timezone conversion |
| `HttpReqRespUtils` | `service.util` | Extract client IP address from request |
| `OCRXmlUtil` | `service.util` | Parse OCR XML responses (legacy ABBYY format) |
| `ExcelGeneratorService` | `service.util` | Excel file generation from data |
| `OauthUtils` | `rest.service` | OAuth token exchange utilities (Microsoft) |
| `Site24By7` | `mongo` | Site24x7 monitoring integration model |
| `Site24By7repo` | `repository` | Site24x7 data repository |

---

### 4.11 XML / ERP Integration

#### ERP XML Classes (`com.smartdocs.erp.xml`)

| Class | Purpose |
|-------|---------|
| `DocumentRecv` | Root XML element for document exchange |
| `DocumentContainer` | Document container with header, line, custom, and derived data |
| `DataDynamicLinesContrainer` | Dynamic line item data container |
| `Attachment` | Document attachment reference |
| `DocIdGenerationRequest` | Document ID generation request |

#### SOCR XML Classes (`com.smartdocs.socr.xml`)

| Class | Purpose |
|-------|---------|
| `SOCRDocumentReceive` | SOCR document receipt XML structure |
| `SupplierData` | Vendor/supplier XML data structure |
| `VendorCompanyData` | Vendor company entity XML |
| `BnkDtls` | Bank details XML |
| `Cntcts` | Contact details XML |
| `SelectedDiverseBuisnessXML` | Diverse business classification XML |
| `WithHoldingTaxXml` | Withholding tax XML |

---

### 4.12 Logging Models

All log models are stored in MongoDB capped collections (configured in `CappedCollectionConfig`).

| Class | Collection | Purpose | Key Fields |
|-------|------------|---------|------------|
| `ApplicationLog` | `applicationLog` | User actions and system events | `type`, `userEmail`, `message`, `method`, `path` |
| `ExceptionLog` | `exceptionLog` | Application exceptions | `source`, `exception`, `method` |
| `ExceptionLogDetail` | `exceptionLogDetail` | Detailed exception info | Full stack trace |
| `ChannelLog` | `channelLog` | Channel processing events | Channel ID, event type, details |
| `ChannelExecutionLog` | `channelExecutionLog` | Channel execution tracking | Execution type (auto/manual), status, timing |
| `SpringJobLog` | `springJobLog` | Scheduled job executions | Job ID, status, start/end time, cron expression |
| `FileLogs` | `fileLogs` | File operation logs | File name, operation, status |
| `NotificationLog` | `notificationLog` | Notification delivery logs | Recipient, type, status |
| `DocIdLog` | `docIdLog` | Document ID generation logs | Region, process mode, generated ID |
| `ERPSyncStatus` | `erpSyncStatus` | ERP sync status tracking | Sync status, timestamps |
| `ERPSyncData` | `erpSyncData` | ERP sync data payloads | Sync data details |
| `OCRStatusLog` | `ocrStatusLog` | OCR processing status log | Request ID, stage, status |
| `InitToOCRCronLog` | `initToOCRCronLog` | INIT-to-OCR transition logs | Cron execution details |
| `AlertLog` | `alertLog` | System alerts | Alert type, severity, message |

---

### 4.13 Constants

#### `SOCRConstants`

| Category | Constants |
|----------|-----------|
| **OCR Stages** | `OCR_STAGE_NEW`, `OCR_STAGE_PAGE_SEPERATION`, `OCR_STAGE_DIGITAL_SIGNATURE`, `OCR_STAGE_STAMP_AND_PYSICAL_SIGNATURE`, `OCR_STAGE_DATA_RECONIZATION`, `OCR_STAGE_RULE_ENGINE`, `OCR_STAGE_DATA_DERIVE`, `OCR_STAGE_MANUAL_VERIFICATION`, `OCR_STAGE_PROCESSED`, `OCR_STAGE_EXCEPTION` |
| **Job Names** | `Job_1_MOVE_TO_PAGE_SEPERATION`, `Job_2_MOVE_TO_RECOGNIZING`, `Job_3_MOVE_TO_RULE_ENGINE`, `Job_4_MOVE_TO_DATA_DERIVE`, `Job_5_MOVE_TO_PROCESSED` |
| **OCR States** | `OCR_STATE_EXECUTING` (1), `OCR_STATE_EX_COMPLETED` (0) |
| **MDI Models** | `OCR_MDI_INOICE_MODEL_TYPE` = "prebuilt-invoice", `OCR_MDI_READ_MODEL_TYPE` = "prebuilt-read" |
| **MDI Versions** | `MDI_INVOICE_MODEL_PREVIEW_VERSION` = "2024-07-31-Preview", `MDI_INVOICE_MODEL_GA_VERSION` = "2023-07-31(GA)" |
| **Rule Types** | `RULE_TYPE_REMOVE_SPECIAL_CHAR`, `RULE_TYPE_REPLACE_TEXT`, `RULE_TYPE_REGEX`, `RULE_TYPE_CHARACTER_OR_DIGIT`, `RULE_TYPE_SCRIPT` |
| **Data Derivation** | `DATA_DERIVE_RULE_TYPE_VENDORID`, `DATA_DERIVE_RULE_TYPE_FIXED`, `DATA_DERIVE_RULE_TYPE_PO_LINE`, `DATA_DERIVE_RULE_TYPE_KEY_VALUE`, `DATA_DERIVE_RULE_TYPE_CONDITIONAL` |

#### `RoleName` (Enum)

`ROLE_SUPER_ADMIN`, `ROLE_SYSTEM_ADMIN`, `ROLE_BUSINESS_ADMIN`, `ROLE_COMPANY_USER`

#### Channel Constants (in `Channels` model)

| Category | Constants |
|----------|-----------|
| **Channel Types** | `CHANNEL_TYPE_EMAIL`, `CHANNEL_TYPE_THICK_CLIENT`, `CHANNEL_TYPE_FTP`, `CHANNEL_TYPE_REST_BASED`, `CHANNEL_TYPE_LOCAL_FILE`, `CHANNEL_TYPE_NETWORK_FILE` |
| **Auth Types** | `AUTH_TYPE_BASIC`, `AUTH_TYPE_OAUTH` |
| **Processor Types** | `PROCESSOR_TYPE_OCR`, `PROCESSOR_TYPE_MANUAL`, `PROCESSOR_TYPE_ERP`, `PROCESSOR_TYPE_THICK_CLIENT` |
| **Modes** | `MODE_AUTO`, `MODE_MANUAL` |
| **Output Types** | `OUTPUT_FILE_SYSTEM`, `OUTPUT_NETWORK_FILE_SYSTEM`, `OUTPUT_SFTP_FILE_SYSTEM`, `OUTPUT_SONE`, `OUTPUT_SAP` |

---

## 5. Service Dependency Maps

### 5.1 OCR Pipeline Service Dependencies

```
FormRecognizerController
  +-> FormRecognizerService
  |     +-> SocrRequestDataRepository
  |     +-> OcrProjectRepository
  |     +-> SequenceDao
  |     +-> UploadFilesToSmartStoreService
  |     +-> DocumentUploadService
  |     +-> MDIResponseRepository
  |     +-> MdiResponsePreviewRepository
  |     +-> SOCRResponseRepository
  |     +-> OCRReqExecutionLogRepository
  |     +-> OpenAIService ---+
  |     +-> AzureOpenAiService <---+
  |     +-> RfpAiPromptConfigRepository
  |     +-> LlmRulesService
  |     +-> S1PurchaseOrderRepository
  |     +-> S1InvoiceRepository
  |     +-> S1InvoiceBufferRepository
  |     +-> GoodReceiptRepository
  |     +-> LLMLoggingService
  +-> SOCRService
        +-> SocrRequestDataRepository
        +-> OcrProjectRepository
        +-> ExceptionLogService
        +-> OCRReqExecutionLogRepository
        +-> MDIResponseRepository
        +-> MdiResponsePreviewRepository
        +-> SOCRResponseRepository
        +-> InvoiceFieldRulesService
        |     +-> RuleEngineService
        |     |     +-> JSEngineService (GraalVM)
        |     +-> RulesRepository
        |     +-> OcrProjectRepository
        +-> DataDerivationService
        |     +-> VendorRepository
        |     +-> ConditionalMappingRepository
        +-> FormRecognizerService
        +-> InvoiceBufferRepository
        +-> MdiGaVersionService
        +-> MdiPreviewVersionService
        +-> ReadModelService
        +-> DocumentUploadService
        +-> UploadFilesToSmartStoreService
```

### 5.2 Channel Processing Dependencies

```
ChannelProcessor (Scheduled)
  +-> ChannelRepository
  +-> ChannelService
  +-> EmailChannelProcessor
  |     +-> MultipartReadEmailService
  |     +-> MultipartGraphReadEmailService
  |     +-> Base64ReadEmailService
  |     +-> BasicEmailProcessor
  |     +-> OauthEmailProcessor
  |     +-> GraphEmailProcessor
  +-> FTPChannelProcessor
  |     +-> FtpScannerService
  |     +-> FtpNonScannerService
  |     +-> FTPReadAttachmentProcessor
  +-> LocalFileProcessor
  |     +-> LocalScannerService
  |     +-> LocalNonScannerService
  |     +-> LocalFileAttachmentProcessor
  +-> NetworkFileProcessor
  |     +-> NetworkScannerService
  |     +-> NetworkNonScannerService
  |     +-> NetworkFileAttachmentProcessor
  +-> RestBasedProcessor
  |     +-> RestBasedAttachmentProcessor
  +-> ProcessDocumentService
  +-> InvoiceBufferRepository
  +-> S1InvoiceBufferRepository
  +-> ExceptionLogService
  +-> SpringJobRepository
  +-> SpringJobLogRepository
```

### 5.3 Authentication Dependencies

```
AuthController
  +-> JwtProvider
  +-> UserDetailsServiceImpl
  |     +-> UserRepository
  +-> AuthenticationManager
  +-> ApplicationLogRepository

SingleSignOnController
  +-> SSOClientConfigRepository
  +-> GoogleHttpHelper
  +-> JwtProvider
  +-> UserService
  +-> UserRepository

Oauth2SignInController
  +-> OAuthClientService
  +-> ExceptionLogService

JwtAuthTokenFilter (Filter)
  +-> JwtProvider
  +-> UserDetailsServiceImpl
  +-> UserRepository
```

### 5.4 ERP Integration Dependencies

```
ERPDataController
  +-> ERPService
  |     +-> InvoiceBufferRepository
  |     +-> ChannelRepository
  |     +-> OcrProjectRepository
  |     +-> ProcessDocumentService
  |     +-> SequenceDao
  |     +-> RegionRepository
  |     +-> DocIdRangeRepository
  +-> ERPSyncLogService
  +-> TokenProviderService

SchedularService (S1 Sync)
  +-> S1InvoiceBufferRepository
  +-> S1InvoiceRepository
  +-> S1PurchaseOrderRepository
  +-> S1SupplierRepository
  +-> VendorRepository
  +-> VectorDocumentsRepository
  +-> AzureOpenAiService
  +-> InvoiceBufferService
  +-> MultipartReadEmailService
```

---

## 6. OCR Processing Pipeline

The SOCR pipeline processes documents through a series of stages:

```
+--------+    +----------------+    +------------------+    +-------------+    +--------------+    +--------------+    +-----------+
|  NEW   | -> | PAGE           | -> | DATA             | -> | RULE        | -> | DATA         | -> | VERIFICATION | -> | PROCESSED |
|        |    | SEPARATION     |    | RECOGNITION      |    | ENGINE      |    | DERIVATION   |    |              |    |           |
+--------+    +----------------+    +------------------+    +-------------+    +--------------+    +--------------+    +-----------+
    |               |                       |                      |                  |                   |
    |         PDF to PNG            Azure Document          Apply field         Vendor ID,          Manual review
    |         conversion            Intelligence            processing         PO matching,        (if needed)
    |                               (prebuilt-invoice       rules (regex,      fixed values,
    |                                or prebuilt-read)       replace, script)   conditional maps
    |
    +-> Exception Stage (on any failure)
```

### Stage Details

| Stage | Constant | Method | Description |
|-------|----------|--------|-------------|
| **1. New** | `OCR_STAGE_NEW` | `proceedNewRequest()` | Initial document intake |
| **2. Page Separation** | `OCR_STAGE_PAGE_SEPERATION` | `pageSeperationAndImageProcessing()` | PDF -> PNG conversion (300 DPI), image upload to SmartStore |
| **3. Data Recognition** | `OCR_STAGE_DATA_RECONIZATION` | `reconizingProcessing()` | Azure Document Intelligence analysis. Routes to GA or Preview version service based on project config |
| **4. Rule Engine** | `OCR_STAGE_RULE_ENGINE` | `executeRules()` | Applies configured rules: removeSpecialChar, replaceText (exact/fuzzy), regex, character/digit limits, JavaScript scripts (GraalVM) |
| **5. Data Derivation** | `OCR_STAGE_DATA_DERIVE` | `executeDataDerivation()` | Vendor determination (by name/GST/address via vector search), PO line matching, fixed value derivation, conditional mappings |
| **6. Verification** | `OCR_STAGE_MANUAL_VERIFICATION` | `executeVerification()` | Manual review stage (optional) |
| **7. Processed** | `OCR_STAGE_PROCESSED` | - | Final stage, ready for ERP sync |
| **Exception** | `OCR_STAGE_EXCEPTION` | - | Error state with error stage tracking |

### AI-Powered Processing

| Feature | Service | AI Model | Description |
|---------|---------|----------|-------------|
| **Line Item Matching** | `OpenAIService` | gpt-4o-mini | Matches invoice line items to PO line items |
| **Vendor Determination** | `FormRecognizerService.detemineVendor()` | text-embedding-3-small | Vector similarity search against vendor embeddings in MongoDB |
| **GL Account Coding** | `FormRecognizerService.matchLineItemGLAccounts()` | gpt-4o-mini | Auto-assigns GL accounts to line items |
| **Cost Center Determination** | `FormRecognizerService.determineCostCenter()` | text-embedding-3-small | Vector search for cost center matching |
| **Fraud Detection** | `FormRecognizerService.fraudDetection()` | gpt-4o-mini | Detects potential invoice fraud by comparing against recent invoices |
| **GR Matching** | `FormRecognizerService.grMatchLineItems()` | gpt-4o-mini | Matches line items against goods receipts |
| **Email Classification** | `EmailClassiferService` | Azure OpenAI | Classifies incoming emails for routing |
| **LLM Rules** | `LlmRulesService` | Configurable | AI-based field extraction rules |

---

## 7. Authentication & Authorization Flow

### Login Flow (Username/Password)

```
Client -> POST /auth/signin {username, password}
  -> AuthController.authenticateUser()
    -> AuthenticationManager.authenticate()
      -> UserDetailsServiceImpl.loadUserByUsername()
        -> UserRepository.findFirstByEmail()
        -> Check invalidPasswordAttempts (lock after 7)
        -> Return UserPrincipal
    -> JwtProvider.generateJwtToken(auth, clientIP)
      -> HS512 sign with: jwtSecret + "_" + ipAddress
    -> Save accessToken to User document
    -> Return JwtResponse {token, user, loginType}
```

### SSO Flow (Google)

```
Client -> GET /sso/google/signin
  -> Redirect to Google OAuth consent
  -> Google callback -> GET /sso/google/redirect
    -> Redirect to frontend with code
  -> Frontend -> GET /sso/google/validate?code=...
    -> GoogleHttpHelper.getAccessToken()
    -> Generate JWT
    -> Return JwtResponse
```

### SSO Flow (Microsoft)

```
Client -> GET /sso/ms/signin
  -> Redirect to Microsoft OAuth
  -> Microsoft callback -> GET /sso/ms/redirect
    -> Redirect to frontend with code
  -> Frontend -> GET /sso/ms/validate?code=...
    -> OauthUtils.getAccessToken()
    -> MS Graph API /v1.0/me -> get userPrincipalName
    -> Generate JWT
    -> Return JwtResponse
```

### Request Authentication

```
Every Request -> JwtAuthTokenFilter.doFilterInternal()
  -> Extract Bearer token from Authorization header
  -> JwtProvider.validateJwtToken(token, clientIP)
  -> UserRepository.findOneByAccessToken(token)
  -> Set SecurityContext authentication
  -> Continue filter chain
```

---

## 8. Database Architecture

### MongoDB Collections (SOCR Database)

| Collection | Model | Capped | Purpose |
|-----------|-------|--------|---------|
| `user` | User | No | User accounts |
| `invoiceBuffer` | InvoiceBuffer | No | Invoice processing buffer |
| `channels` | Channels | No | Channel configurations |
| `application` | Application | No | Registered applications |
| `logicalSystem` | LogicalSystem | No | Multi-tenant systems |
| `socrRequestData` | SOCRRequestData | No | OCR request tracking |
| `socrResponse` | SOCRResponse | No | OCR processed results |
| `mdiResponse` | MDIResponse | No | Azure DI GA responses |
| `mdiResponsePreview` | MdiResponsePreview | No | Azure DI Preview responses |
| `ocrProject` | OcrProject | No | OCR project configurations |
| `rules` | Rules | No | Field processing rules |
| `supplier` | Vendor | No | Vendor/supplier master |
| `vectorDocuments` | VectorDocuments | No | Vector embeddings (Atlas Vector Search) |
| `channelExecutionLog` | ChannelExecutionLog | **Yes** (524MB, 50K docs) | Channel execution logs |
| `channelLog` | ChannelLog | **Yes** | Channel processing logs |
| `exceptionLog` | ExceptionLog | **Yes** | Exception logs |
| `fileLogs` | FileLogs | **Yes** | File operation logs |
| `springJobLog` | SpringJobLog | **Yes** | Job execution logs |
| `applicationLog` | ApplicationLog | **Yes** | Application event logs |
| `ocrStatusLog` | OCRStatusLog | **Yes** | OCR status logs |
| `initToOCRCronLog` | InitToOCRCronLog | **Yes** | Cron transition logs |

### MongoDB Collections (S1 Database)

| Collection | Model | Purpose |
|-----------|-------|---------|
| S1 InvoiceBuffer | InvoiceBuffer (S1) | S1 invoice processing |
| S1 Invoice | Invoice | Completed invoices |
| S1 PurchaseOrder | PurchaseOrder (S1) | Purchase orders |
| S1 Supplier | Supplier | Vendor/supplier data |
| S1 CompanyCode | CompanyCode | Company codes |
| S1 GLAccount | GLAccount | General ledger accounts |
| S1 CostCenter | CostCenter | Cost centers |
| S1 Location | Location | Store/location master |
| S1 ExpenseType | ExpenseType | Expense types |
| S1 InvoiceType | InvoiceType | Invoice type definitions |
| S1 GoodReceipt | GoodReceipt | Goods receipt data |

### Vector Search

The application uses **MongoDB Atlas Vector Search** for semantic matching:
- **Collection**: `vectorDocuments`
- **Embedding Model**: `text-embedding-3-small` (Azure OpenAI)
- **Use Cases**: Vendor determination, cost center matching
- **Index**: Vector search aggregation pipeline with `$vectorSearch` stage

---

## 9. External Integrations

| Integration | Service Class | Purpose |
|------------|--------------|---------|
| **Azure Document Intelligence** | `MdiGaVersionService`, `MdiPreviewVersionService`, `ReadModelService` | Document OCR and data extraction |
| **Azure OpenAI** | `AzureOpenAiService` | LLM completions (gpt-4o-mini) and embeddings (text-embedding-3-small) |
| **Microsoft Graph API** | `GraphEmailProcessor`, `MultipartGraphReadEmailService`, `GraphAPIUrlService` | Email reading via MS Graph, document operations |
| **Google OAuth** | `SingleSignOnController`, `GoogleHttpHelper` | Google SSO authentication |
| **Microsoft OAuth** | `SingleSignOnController`, `OauthUtils` | Microsoft SSO authentication |
| **S1 ERP** | `SchedularService`, `ERPService` | Invoice creation, vendor sync, PO sync via REST API |
| **IMAP Email** | `BasicEmailProcessor`, `OauthEmailProcessor` | Email channel reading |
| **FTP/SFTP** | `FtpScannerService`, `FtpNonScannerService` | FTP channel document retrieval |
| **SmartStore** | `DocumentUploadService`, `UploadFilesToSmartStoreService` | Document storage and retrieval |
| **Site24x7** | `Site24By7`, `Site24By7repo` | Application monitoring heartbeat |

---

## 10. Scheduled Tasks

| Task | Interval | Class | Method | Description |
|------|----------|-------|--------|-------------|
| Read Email | Configurable (`readMail.fixedDelay`) | `ChannelProcessor` | `process()` | Reads emails from auto-mode channels |
| Split Pages | Configurable (`splitPage.fixedDelay`) | `ChannelProcessor` | `updateNewInvoices()` | Splits NEW invoice PDFs |
| Send to OCR | Configurable (`sendToOCR.fixedDelay`) | `ChannelProcessor` | `updateInitInvoices()` | Submits INIT invoices for OCR |
| OCR Recognition | Configurable (`ocrRecognition.fixedDelay`) | `ChannelProcessor` | `updateOCRInvoices()` | Polls OCR completion |
| S1 ACK Check | 30 seconds | `ChannelProcessor` | `getS1Ack()` | Checks ERP acknowledgments |
| Invoice Creation | 60 seconds | `SchedularService` | `updateOCRCompletedInvoices()` | Creates S1 invoices |
| Vendor Sync | 60 seconds | `SchedularService` | `getVendorSync()` | Syncs vendors from S1 + generates embeddings |
| Invoice Training | 120 seconds | `SchedularService` | `trainInvoices()` | Trains on historical invoices |
| SOCR Cron | Configurable | `CronService` | Various | Automates OCR pipeline stages |

---

## 11. API Endpoint Reference

### Authentication (`/auth`)
| Method | Path | Description | Auth Required |
|--------|------|-------------|---------------|
| POST | `/auth/signin` | Username/password login | No |
| GET | `/auth/signout` | Logout (delete token) | Yes |

### SSO (`/sso`)
| Method | Path | Description |
|--------|------|-------------|
| GET | `/sso/google/signin` | Google SSO redirect |
| GET | `/sso/google/redirect` | Google OAuth callback |
| GET | `/sso/google/validate` | Validate Google auth code |
| GET | `/sso/ms/signin` | Microsoft SSO redirect |
| GET | `/sso/ms/redirect` | Microsoft OAuth callback |
| GET | `/sso/ms/validate` | Validate Microsoft auth code |

### OAuth2 (`/auth2`)
| Method | Path | Description |
|--------|------|-------------|
| GET | `/auth2/signin/{clientId}` | OAuth2 sign-in redirect |
| GET | `/auth2/redirect` | OAuth2 callback |

### SOCR OCR (`/socr`)
| Method | Path | Description |
|--------|------|-------------|
| POST | `/socr/upload` | Upload document for OCR |
| GET | `/socr/all` | List all OCR requests (paginated) |
| GET | `/socr/detail/{id}` | Get OCR request detail |
| GET | `/socr/response/{id}` | Get SOCR response |
| GET | `/socr/mdiResponse/{id}` | Get MDI response |
| PUT | `/socr/updateFields/{id}` | Update header/line fields |
| POST | `/socr/proceed/{id}` | Advance to next stage |
| POST | `/socr/lineItemMatch/{id}` | AI line item matching |
| GET | `/socr/stageCount` | Get document count by stage |

### OCR Projects (`/ocrProject`)
| Method | Path | Description |
|--------|------|-------------|
| GET | `/ocrProject/all` | List all projects |
| POST | `/ocrProject/save` | Create project |
| PUT | `/ocrProject/update` | Update project |
| DELETE | `/ocrProject/delete/{id}` | Delete project |

### Invoice Buffer (`/invoiceBuffer`)
| Method | Path | Description |
|--------|------|-------------|
| GET | `/invoiceBuffer/all` | List invoices (paginated, filtered) |
| GET | `/invoiceBuffer/{id}` | Get invoice detail |
| PUT | `/invoiceBuffer/update` | Update invoice |
| DELETE | `/invoiceBuffer/delete/{id}` | Delete invoice |

### Users (`/user`)
| Method | Path | Description |
|--------|------|-------------|
| GET | `/user/all` | List all users |
| POST | `/user/save` | Create user |
| PUT | `/user/update` | Update user |
| DELETE | `/user/delete/{id}` | Delete user |
| PUT | `/user/updatePassword` | Change password |

### Channels (`/channelConfig`)
| Method | Path | Description |
|--------|------|-------------|
| GET | `/channelConfig/all` | List all channels |
| POST | `/channelConfig/save` | Create channel |
| PUT | `/channelConfig/update` | Update channel |
| DELETE | `/channelConfig/delete/{id}` | Delete channel |

### ERP (`/erp`)
| Method | Path | Description |
|--------|------|-------------|
| GET | `/erp/documents` | Get documents for ERP sync |
| POST | `/erp/ack` | Update ERP acknowledgment |
| POST | `/erp/generateDocId` | Generate document ID |

### Azure OpenAI (`/azure/openai`)
| Method | Path | Description |
|--------|------|-------------|
| POST | `/azure/openai/completion` | Generate LLM completion |
| POST | `/azure/openai/embedding` | Generate text embedding |

---

> **Note**: This wiki was auto-generated from the codebase analysis. For the latest information, always refer to the source code directly.

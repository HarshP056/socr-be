# SOCR Backend - Code Wiki

> **SmartKey Web Application (SmartKeyWeb)** - An intelligent document processing platform built on Spring Boot 3.2 with MongoDB, providing OCR-based invoice processing, email channel ingestion, ERP synchronization, and AI-powered data extraction.

---

## Table of Contents

- [Architecture Overview](#architecture-overview)
- [Technology Stack](#technology-stack)
- [Package Structure](#package-structure)
- [Application Entry Point](#application-entry-point)
- [Configuration & Infrastructure](#configuration--infrastructure)
- [Security Layer](#security-layer)
- [Domain Model Inventory](#domain-model-inventory)
- [Repository (DAO) Layer](#repository-dao-layer)
- [Service Layer - Service Map](#service-layer---service-map)
- [REST Controller Inventory (API Surface)](#rest-controller-inventory-api-surface)
- [SOCR OCR Processing Pipeline](#socr-ocr-processing-pipeline)
- [SmartKey Channel Processing](#smartkey-channel-processing)
- [ERP Integration Module](#erp-integration-module)
- [Azure OpenAI Module](#azure-openai-module)
- [Document Services](#document-services)
- [Scheduled Jobs](#scheduled-jobs)
- [Utility Classes](#utility-classes)
- [Constants & Enumerations](#constants--enumerations)
- [Exception Handling](#exception-handling)
- [Data Flow Diagrams](#data-flow-diagrams)

---

## Architecture Overview

The backend follows a **layered architecture** with clear separation of concerns:

```
┌─────────────────────────────────────────────────────────────┐
│                    REST Controllers                         │
│   (AuthController, REST controllers, SOCR controllers,      │
│    ERP controllers, Azure AI controllers)                   │
├─────────────────────────────────────────────────────────────┤
│                     Service Layer                           │
│   (Business logic, OCR pipeline, Channel processing,        │
│    ERP sync, AI services, Email services)                   │
├─────────────────────────────────────────────────────────────┤
│               DAO / Repository Layer                        │
│   (Spring Data MongoDB repositories, custom DAOs)           │
├─────────────────────────────────────────────────────────────┤
│                   MongoDB (Dual DB)                         │
│   (SOCR Database + S1 Database)                             │
└─────────────────────────────────────────────────────────────┘
```

The system uses a **dual MongoDB configuration** (`SOCR_MongoConfiguration` and `S1_MongoConfiguration`) to separate SOCR processing data from S1 invoice/workflow data.

---

## Technology Stack

| Component | Technology | Version |
|---|---|---|
| Framework | Spring Boot | 3.2.0 |
| Language | Java | 17 |
| Database | MongoDB | (Spring Data MongoDB) |
| Security | Spring Security + JWT | jjwt 0.9.0 |
| OCR Engine | Azure AI Form Recognizer | 4.1.11 |
| AI | Azure AI Document Intelligence | 1.0.0-beta.4 |
| Email | JavaMail (IMAP) + Microsoft Graph API | 5.80.0 |
| PDF Processing | Apache PDFBox | 2.0.32 |
| Scheduling | Spring Quartz | (Boot starter) |
| API Docs | SpringDoc OpenAPI | 2.2.0 |
| Build Tool | Maven | - |
| Packaging | WAR | - |
| Other | Lombok, Jackson XML, GraalVM JS Engine, JSoup, Apache POI, JCIFS-NG | Various |

---

## Package Structure

```
com.smartdocs
├── SkeyWebApplication.java            # Main entry point
├── azureopenai/                        # Azure OpenAI integration
│   ├── controller/                     #   REST controllers for AI config & prompts
│   ├── dto/                            #   Data transfer objects
│   ├── model/                          #   MongoDB document models
│   ├── repository/                     #   Spring Data repositories
│   └── service/                        #   AI service layer
├── config/                             # Application configuration
│   ├── CappedCollectionConfig.java     #   MongoDB capped collections
│   ├── MdcFilter.java                  #   Logging MDC filter
│   ├── OpenApiConfig.java              #   Swagger/OpenAPI setup
│   ├── RestTemplateConfig.java         #   HTTP client configuration
│   └── WebSecurityConfig.java          #   Spring Security configuration
├── constant/                           # Application constants
│   ├── CollectionRegistry.java         #   MongoDB collection names
│   ├── EmailTemplatesConstants.java    #   Email template keys
│   ├── OAuthConstants.java             #   OAuth parameter names
│   ├── RoleName.java                   #   User role enumeration
│   └── SOCRConstants.java              #   OCR pipeline stage constants
├── controller/                         # Authentication controllers
│   ├── AuthController.java             #   JWT sign-in/sign-out
│   ├── Oauth2SignInController.java     #   OAuth2 authentication
│   └── SingleSignOnController.java     #   SSO authentication
├── dao/                                # Custom Data Access Objects
│   ├── ChannelDao.java
│   ├── CommonDao.java
│   ├── DocIdLogDao.java
│   ├── EmailTemplatesDao.java
│   ├── ErpSyncStatusDao.java
│   ├── ExceptionLogDao.java
│   ├── InvoiceBufferDao.java
│   ├── MetaDataConfigDao.java
│   ├── NotificationLogDao.java
│   ├── SequenceDao.java
│   └── UserDao.java
├── document/service/                   # Document upload & processing
│   ├── DocumentUploadService.java      #   Core document upload logic
│   ├── GraphAPIUrlService.java         #   Microsoft Graph URL builder
│   ├── SplitFunctionalityService.java  #   PDF page splitting
│   └── UploadFilesToSmartStoreService.java  # SmartStore file upload
├── dto/                                # Data Transfer Objects
│   ├── model/                          #   Domain-specific DTOs
│   ├── openai/                         #   OpenAI-related DTOs
│   ├── request/                        #   Request DTOs
│   └── response/                       #   Response DTOs (JsonResponse, JwtResponse)
├── erp/                                # ERP Integration Module
│   ├── controllers/ERPDataController.java
│   ├── service/                        #   ERP sync, token provider
│   └── xml/                            #   XML serialization models
├── exception/                          # Exception handling
│   ├── CustomExceptionHandler.java
│   └── ResourceNotFoundException.java
├── log/model/                          # Log document models
│   ├── ApplicationLog.java
│   ├── ChannelExecutionLog.java
│   ├── ChannelLog.java
│   ├── DocIdLog.java
│   ├── ERPSyncData.java / ERPSyncStatus.java
│   ├── ExceptionLog.java / ExceptionLogDetail.java
│   ├── FileLogs.java
│   ├── InitToOCRCronLog.java
│   ├── NotificationLog.java
│   ├── OCRStatusLog.java
│   └── SpringJobLog.java
├── model/                              # Core domain models
│   ├── helper/                         #   Embedded document helpers
│   ├── AICriteria.java ... WorkflowConfig.java
├── mongo/                              # MongoDB configuration
│   ├── MongoDBConfigurator.java        #   Custom date converters
│   ├── S1_MongoConfiguration.java      #   S1 database config
│   ├── SOCR_MongoConfiguration.java    #   SOCR database config
│   ├── AdminEmailConfig.java
│   ├── FailedFileLogs.java
│   └── Site24By7.java
├── repository/                         # Spring Data MongoDB repositories
├── rest/                               # REST API layer
│   ├── controllers/                    #   All REST controllers
│   └── service/                        #   Service layer for REST operations
├── s1/                                 # S1 Invoice Processing Module
│   ├── dao/                            #   S1-specific DAOs
│   ├── dto/                            #   S1-specific DTOs
│   ├── helper/                         #   S1 helper classes
│   ├── model/                          #   S1 domain models
│   └── repository/                     #   S1 repositories
├── security/                           # Security components
│   ├── jwt/                            #   JWT token filter, provider, entry point
│   └── service/                        #   UserDetailsService, email service
├── service/                            # Shared services
│   ├── util/                           #   Utility classes
│   ├── AbbyService.java
│   ├── OauthEmailService.java
│   ├── SendEmailService.java
│   └── TestService.java
├── smartkey/                           # SmartKey Channel Processing
│   ├── component/                      #   Email/FTP/file processors
│   └── service/                        #   Channel orchestration services
└── socr/                               # SOCR OCR Processing Core
    ├── controllers/                    #   SOCR-specific controllers
    ├── dao/                            #   SOCR DAOs
    ├── dto/                            #   SOCR DTOs (invoice fields, etc.)
    ├── model/                          #   SOCR domain models
    ├── preview/dto/                    #   MDI Preview version DTOs
    ├── repository/                     #   SOCR repositories
    ├── services/                       #   SOCR service layer
    └── xml/                            #   XML serialization models
```

---

## Application Entry Point

### `SkeyWebApplication`
**Path:** `com.smartdocs.SkeyWebApplication`

The main Spring Boot application class that bootstraps the entire system.

**Key Annotations:**
- `@SpringBootApplication` - Auto-configuration and component scanning
- `@EnableCaching` - Enables Spring Cache abstraction
- `@EnableScheduling` - Enables scheduled task execution (cron jobs)
- `@EnableAsync` - Enables asynchronous method execution
- `@OpenAPIDefinition` - Configures Swagger/OpenAPI documentation

Extends `SpringBootServletInitializer` for WAR deployment to external servlet containers.

---

## Configuration & Infrastructure

### `WebSecurityConfig`
**Path:** `com.smartdocs.config.WebSecurityConfig`

Spring Security configuration using the new `SecurityFilterChain` approach (Spring Security 6.x).

| Feature | Detail |
|---|---|
| Authentication | JWT-based stateless authentication |
| Password Encoding | BCrypt |
| Session Management | Stateless (no HTTP sessions) |
| CORS | Permissive (all origins, methods, headers) |
| CSRF | Disabled (stateless API) |
| Auth Whitelist | `/auth/**`, `/swagger-ui/**`, `/v3/api-docs/**` |
| JWT Filter | `JwtAuthTokenFilter` added before `UsernamePasswordAuthenticationFilter` |

### `MongoDBConfigurator`
**Path:** `com.smartdocs.mongo.MongoDBConfigurator`

Custom MongoDB converters for `ZonedDateTime` <-> `Date` conversion.

### `SOCR_MongoConfiguration` / `S1_MongoConfiguration`
**Path:** `com.smartdocs.mongo`

Dual MongoDB database configuration allowing the application to connect to two separate MongoDB databases:
- **SOCR Database** - Primary OCR processing data
- **S1 Database** - S1 invoice/workflow processing data

### `RestTemplateConfig`
**Path:** `com.smartdocs.config.RestTemplateConfig`

Configures the `RestTemplate` bean for outbound HTTP calls (ERP sync, Azure AI, etc.).

### `CappedCollectionConfig`
**Path:** `com.smartdocs.config.CappedCollectionConfig`

Creates capped MongoDB collections for high-throughput logging.

### `OpenApiConfig`
**Path:** `com.smartdocs.config.OpenApiConfig`

SpringDoc OpenAPI configuration for Swagger UI generation.

### `MdcFilter`
**Path:** `com.smartdocs.config.MdcFilter`

Servlet filter that populates the Mapped Diagnostic Context (MDC) for structured logging.

---

## Security Layer

### JWT Authentication Flow

```
Client                        Server
  │                              │
  │  POST /auth/signin           │
  │  {username, password}        │
  │─────────────────────────────>│
  │                              │  AuthController.authenticateUser()
  │                              │  -> AuthenticationManager.authenticate()
  │                              │  -> JwtProvider.generateJwtToken()
  │  {token, user, loginType}   │
  │<─────────────────────────────│
  │                              │
  │  GET /api/* (Bearer token)   │
  │─────────────────────────────>│
  │                              │  JwtAuthTokenFilter.doFilterInternal()
  │                              │  -> JwtProvider.validateJwtToken()
  │                              │  -> UserDetailsServiceImpl.loadUserByUsername()
  │  Response                    │
  │<─────────────────────────────│
```

### Security Classes

| Class | Path | Description |
|---|---|---|
| `JwtProvider` | `security.jwt` | JWT token generation and validation |
| `JwtAuthTokenFilter` | `security.jwt` | Servlet filter extracting JWT from Authorization header |
| `JwtAuthEntryPoint` | `security.jwt` | Handles unauthorized access (401) |
| `RestAccessDeniedHandler` | `security.jwt` | Handles forbidden access (403) |
| `UserDetailsServiceImpl` | `security.service` | Loads user details from MongoDB for Spring Security |
| `UserPrincipal` | `security.service` | Implements `UserDetails` with SOCR-specific user info |
| `CustomAuthorityDeserializer` | `security.service` | Custom Jackson deserializer for granted authorities |
| `GoogleHttpHelper` | `security.service` | Helper for Google OAuth token validation |
| `SendingMailThroughSMTPServer` | `security.service` | SMTP email sending utility |

### Authentication Controllers

| Controller | Path | Endpoints |
|---|---|---|
| `AuthController` | `/auth` | `POST /signin`, `GET /signout` |
| `Oauth2SignInController` | - | OAuth2-based sign-in flow |
| `SingleSignOnController` | - | SSO-based sign-in flow |

### Role-Based Access Control

```java
public enum RoleName {
    ROLE_SUPER_ADMIN,    // Full system access
    ROLE_SYSTEM_ADMIN,   // System configuration access
    ROLE_BUSINESS_ADMIN, // Business operations access
    ROLE_COMPANY_USER    // Standard user access
}
```

---

## Domain Model Inventory

### Core Models (`com.smartdocs.model`)

| Model | Description |
|---|---|
| `User` | System user with email, password, roles, access tokens, invalid attempt tracking |
| `Application` | Registered application/tenant configuration |
| `Channels` | Document ingestion channel (Email, FTP, Local File, Network File, REST) |
| `InvoiceBuffer` | Buffered invoice data awaiting ERP synchronization |
| `InvoiceBufferLog` | Log of invoice buffer operations |
| `EmailBuffer` | Buffered emails pending processing |
| `EmailClassifications` | Email classification rules configuration |
| `EmailTemplates` | Configurable email templates |
| `WorkflowConfig` | Workflow configuration definitions |
| `WorkflowConditions` | Workflow condition rules |
| `MetaDataConfig` | Metadata field configuration |
| `DocIdRange` | Document ID number range configuration |
| `Region` | Geographic region configuration |
| `LogicalSystem` | Logical system (ERP target) configuration |
| `OAuthClientConfig` | OAuth client configuration for external integrations |
| `SSOClientConfig` | Single sign-on client configuration |
| `SKSystemConfig` | SmartKey system-level configuration |
| `SmartStoreConfiguration` | SmartStore document storage configuration |
| `LicenseConfig` | Application license configuration |
| `SpringJobDetail` | Scheduled job configuration |
| `AICriteria` | AI processing criteria/rules |
| `AlertLog` | System alert log entries |
| `CronServiceLog` | Cron job execution log |
| `ConsumedInvoicesPages` | Tracks consumed invoice page counts |
| `POLineMatchConfig` | Purchase order line matching configuration |

### Model Helpers (`com.smartdocs.model.helper`)

| Helper | Description |
|---|---|
| `ChannelFieldConfig` | Per-channel field configuration |
| `ChannelFtpConfig` | FTP channel connection settings |
| `ChannelImapConfig` | IMAP email channel settings |
| `ChannelNotificationConfig` | Channel notification rules |
| `ChannelOauthConfig` | Channel OAuth settings |
| `ChannelRestAPIConfig` | REST API channel settings |
| `CustomUser` | Nested user reference |
| `DocumentHelper` | Document metadata (ID, URL, filename) |
| `LineItems` | Invoice line item data |
| `InvoiceBufferHField` / `InvoiceBufferLField` / `InvoiceBufferDField` | Invoice buffer field containers (header/line/detail) |
| `InvoiceGSTDetails` | GST tax detail fields |
| `InvoiceDuplicateRuleResult` | Duplicate detection result |
| `InvoieValidationResult` | Invoice validation result |
| `MetaData` / `MetaDataMapping` | Metadata mapping configuration |
| `OCRProcessLog` | OCR processing step log |
| `DocIdConfigField` | Document ID configuration field |
| `GRLines` | Goods receipt line items |
| `WorkFlowState` / `GeneralState` | Workflow state tracking |
| `WFConditions` | Workflow condition definition |
| `ActivityLog` / `CommentLog` | Activity and comment tracking |
| `AdhocApprover` | Ad-hoc approval configuration |
| `ConfirmationCheckList` | Confirmation checklist items |
| `GlobalConfig` | Global configuration parameters |
| `Address` / `BankDetail` | Address and bank detail embedded documents |
| `UtilityInvoiceData` | Utility invoice-specific fields |

### SOCR Models (`com.smartdocs.socr.model`)

| Model | Description |
|---|---|
| `SOCRRequestData` | Master OCR request document tracking the entire processing lifecycle |
| `SOCRResponse` | Final processed OCR response with header fields and line items |
| `MDIResponse` | Raw Azure Document Intelligence response (GA version) |
| `MdiResponsePreview` | Raw Azure Document Intelligence response (Preview version) |
| `OcrProject` | OCR project configuration (model type, version, field mappings) |
| `Rules` | Invoice field processing rules |
| `LlmRules` | LLM-based processing rules |
| `LLMData` | LLM processing data and results |
| `Vendor` | Vendor master data |
| `PurchaseOrder` | Purchase order master data |
| `CompanyGSTNumbers` | Company GST number registry |
| `ConditionalMapping` | Conditional field mapping rules |
| `OpenAiPromptConfig` | OpenAI prompt configuration |
| `OpenAIConfig` | OpenAI API configuration |
| `OCRRequestJobDetails` | OCR job execution details |
| `OCRReqExecutionLog` | OCR request execution log |
| `OCRRuleEngineLog` | Rule engine execution log |
| `OCRRequestDataExceptionLog` | OCR processing exception log |
| `VectorDocuments` | Vector embeddings for document similarity |
| `RemitToAddress` | Remit-to address data |

### SOCR Model Helpers (`com.smartdocs.socr.model.helper`)

| Helper | Description |
|---|---|
| `SOCRResponseField` | Individual extracted field (name, value, confidence, bounding box) |
| `SOCRResponseLineItem` | Extracted line item with field list |
| `OCRProjectFieldMapping` | Field mapping configuration (source -> target, formatting) |
| `DataDerivaion` | Data derivation rule definition |
| `RuleItems` | Rule engine item definition |
| `SystemSettings` / `SystemConstant` | System setting key-value pairs |
| `LLMLogs` | LLM processing log entry |
| `OpenAiLineItemDetermineConfig` | AI line item determination config |
| `POConditionalLine` / `POitmHelper` | PO conditional line matching |
| `Amount` / `BankAccount` / `Contact` / `Phone` | Vendor sub-documents |
| `CompanyEntitiy` | Company entity reference |
| `DiverseBusinessClassifications` | Diverse business classification data |
| `WithHoldingTax` | Withholding tax configuration |

### S1 Models (`com.smartdocs.s1.model`)

| Model | Description |
|---|---|
| `Invoice` | S1 invoice document |
| `InvoiceBuffer` | S1 invoice buffer |
| `PurchaseOrder` | S1 purchase order |
| `Supplier` | S1 supplier master |
| `User` / `UserView` | S1 user models |
| `CompanyCode` | S1 company code |
| `CostCenter` | S1 cost center |
| `ExpenseType` | S1 expense type |
| `GLAccount` | S1 general ledger account |
| `InvoiceType` | S1 invoice type |
| `Location` | S1 location |
| `GoodReceipt` | S1 goods receipt |

### Log Models (`com.smartdocs.log.model`)

| Model | Description |
|---|---|
| `ApplicationLog` | General application activity log (sign-in, CRUD operations) |
| `ChannelLog` | Channel processing log |
| `ChannelExecutionLog` | Channel execution log (auto vs manual) |
| `DocIdLog` | Document ID generation log |
| `ExceptionLog` / `ExceptionLogDetail` | Exception tracking with stack traces |
| `ERPSyncData` / `ERPSyncStatus` | ERP synchronization log |
| `FileLogs` | File processing log |
| `InitToOCRCronLog` | Init-to-OCR cron job log |
| `NotificationLog` | Notification delivery log |
| `OCRStatusLog` | OCR status change log |
| `SpringJobLog` | Spring scheduled job execution log |

---

## Repository (DAO) Layer

### Spring Data Repositories (`com.smartdocs.repository`)

| Repository | Entity | Key Queries |
|---|---|---|
| `UserRepository` | `User` | `findFirstByEmail()` |
| `ApplicationRepository` | `Application` | Standard CRUD |
| `ChannelRepository` | `Channels` | `findOneByUsernameId()` |
| `InvoiceBufferRepository` | `InvoiceBuffer` | `findByRequestId()` |
| `InvoiceBufferLogRepository` | `InvoiceBufferLog` | Standard CRUD |
| `EmailTemplatesRepository` | `EmailTemplates` | Standard CRUD |
| `EmailClassificationConfigRepository` | `EmailClassifications` | Standard CRUD |
| `WorkFlowConfigRepository` | `WorkflowConfig` | Standard CRUD |
| `WfConditionsRepository` | `WorkflowConditions` | Standard CRUD |
| `MetaDataConfigRepository` | `MetaDataConfig` | Standard CRUD |
| `DocIdRangeRepository` | `DocIdRange` | Standard CRUD |
| `DocIdLogRepository` | `DocIdLog` | Standard CRUD |
| `RegionRepository` | `Region` | Standard CRUD |
| `LogicalSystemRepository` | `LogicalSystem` | Standard CRUD |
| `OAuthClientConfigRepository` | `OAuthClientConfig` | Standard CRUD |
| `SSOClientConfigRepository` | `SSOClientConfig` | Standard CRUD |
| `SKSystemConfigRepository` | `SKSystemConfig` | Standard CRUD |
| `SmartStoreConfigurationRepository` | `SmartStoreConfiguration` | Standard CRUD |
| `LicenseConfigRepository` | `LicenseConfig` | Standard CRUD |
| `SpringJobRepository` | `SpringJobDetail` | `findByJob()` |
| `SpringJobLogRepository` | `SpringJobLog` | Standard CRUD |
| `AICriteriaRepository` | `AICriteria` | Standard CRUD |
| `AlertLogRepository` | `AlertLog` | Standard CRUD |
| `ApplicationLogRepository` | `ApplicationLog` | Standard CRUD |
| `ChannelLogRepository` | `ChannelLog` | Standard CRUD |
| `ChannelExecutionLogRepository` | `ChannelExecutionLog` | Standard CRUD |
| `ExceptionLogRepository` | `ExceptionLog` | Standard CRUD |
| `ExceptionLogDetailRepository` | `ExceptionLogDetail` | Standard CRUD |
| `ERPSyncDataRepository` | `ERPSyncData` | Standard CRUD |
| `ERPSyncStatusRepository` | `ERPSyncStatus` | Standard CRUD |
| `NotificationLogRepository` | `NotificationLog` | Standard CRUD |
| `FileLogsRepository` | `FileLogs` | Standard CRUD |
| `FailedFileRepo` | `FailedFileLogs` | Standard CRUD |
| `InitToOCRCronLogRepository` | `InitToOCRCronLog` | Standard CRUD |
| `OCRStatusLogRepository` | `OCRStatusLog` | Standard CRUD |
| `ConsumedInvoicePagesRepository` | `ConsumedInvoicesPages` | Standard CRUD |
| `AdminEmailConfigRepository` | `AdminEmailConfig` | Standard CRUD |
| `Site24By7repo` | `Site24By7` | Health check data |

### SOCR Repositories (`com.smartdocs.socr.repository`)

| Repository | Entity |
|---|---|
| `SocrRequestDataRepository` | `SOCRRequestData` |
| `SOCRResponseRepository` | `SOCRResponse` |
| `MDIResponseRepository` | `MDIResponse` |
| `MdiResponsePreviewRepository` | `MdiResponsePreview` |
| `OcrProjectRepository` | `OcrProject` |
| `RulesRepository` | `Rules` |
| `LlmRulesRepository` | `LlmRules` |
| `LLMDataRepository` | `LLMData` |
| `VendorRepository` | `Vendor` |
| `PurchaseOrderRepository` | `PurchaseOrder` |
| `CompanyGstRepository` | `CompanyGSTNumbers` |
| `ConditionalMappingRepository` | `ConditionalMapping` |
| `OpenAiPromptConfigRepository` | `OpenAiPromptConfig` |
| `OCRRequestJobDetailsRepository` | `OCRRequestJobDetails` |
| `OCRReqExecutionLogRepository` | `OCRReqExecutionLog` |
| `OCRRuleEngineLogRepository` | `OCRRuleEngineLog` |
| `OCRRequestDataExceptionLogRepository` | `OCRRequestDataExceptionLog` |
| `VectorDocumentsRepository` | `VectorDocuments` |
| `CronServiceLogRepository` | `CronServiceLog` |

### S1 Repositories (`com.smartdocs.s1.repository`)

| Repository | Entity |
|---|---|
| `S1InvoiceRepository` | `Invoice` |
| `S1InvoiceBufferRepository` | `InvoiceBuffer` |
| `S1PurchaseOrderRepository` | `PurchaseOrder` |
| `S1SupplierRepository` | `Supplier` |
| `S1UserRepository` | `User` |
| `S1CompanyCodeRepository` | `CompanyCode` |
| `S1CostCenterRepository` | `CostCenter` |
| `S1ExpenseTypeRepository` | `ExpenseType` |
| `S1GlAccountRepository` | `GLAccount` |
| `S1InvoiceTypeRepository` | `InvoiceType` |
| `S1LocationRepository` | `Location` |
| `GoodReceiptRepository` | `GoodReceipt` |
| `S1RemitToAddressRepository` | `RemitToAddress` |

### Custom DAOs (`com.smartdocs.dao`)

Custom DAO classes using `MongoTemplate` for complex aggregation queries and updates that go beyond Spring Data repository capabilities:

| DAO | Responsibility |
|---|---|
| `CommonDao` | Shared MongoDB template operations |
| `ChannelDao` | Complex channel queries |
| `UserDao` | Complex user queries and updates |
| `InvoiceBufferDao` | Invoice buffer aggregations |
| `ExceptionLogDao` | Exception log queries |
| `DocIdLogDao` | Document ID log operations |
| `EmailTemplatesDao` | Email template queries |
| `ErpSyncStatusDao` | ERP sync status aggregations |
| `MetaDataConfigDao` | Metadata config queries |
| `NotificationLogDao` | Notification log queries |
| `SequenceDao` | Auto-increment sequence generation |

---

## Service Layer - Service Map

### REST Services (`com.smartdocs.rest.service`)

| Service | Responsibility | Key Methods |
|---|---|---|
| `UserService` | User CRUD, password management | create, update, delete, change password |
| `ApplicationService` | Application/tenant management | CRUD operations |
| `ChannelService` | Channel configuration management | CRUD, `getChannel(mode, active)` |
| `ChannelConfigService` | Channel config details | Configuration updates |
| `ChannelLogService` | Channel log retrieval | Query channel logs |
| `ChannelExecutionLogService` | Channel execution log retrieval | Query execution logs |
| `InvoiceBufferService` | Invoice buffer management | CRUD, status updates |
| `ExceptionLogService` | Exception logging | `addLog()` methods |
| `AlertLogService` | Alert log management | CRUD |
| `ApplicationLogService` | Application log management | Query logs |
| `DocIdRangeService` | Document ID range management | CRUD |
| `DocIdLogService` | Document ID log retrieval | Query logs |
| `EmailTemplatesService` | Email template management | CRUD |
| `EmailClassificationConfigService` | Email classification config | CRUD |
| `WorkflowConfigService` | Workflow config management | CRUD |
| `WfConditionsService` | Workflow conditions management | CRUD |
| `MetaDataConfigService` | Metadata config management | CRUD |
| `RegionService` | Region management | CRUD |
| `LogicalSystemService` | Logical system management | CRUD |
| `OAuthClientConfigService` | OAuth client config management | CRUD |
| `OAuthClientService` | OAuth client operations | Token management |
| `SSOClientConfigService` | SSO config management | CRUD |
| `SKSystemConfigService` | SmartKey system config | CRUD |
| `SmartStoreConfigurationService` | SmartStore config management | CRUD |
| `LicenseService` | License management | CRUD, validation |
| `SpringJobService` | Scheduled job management | CRUD, trigger |
| `AICriteriaService` | AI criteria management | CRUD |
| `AdminEmailConfigService` | Admin email config | CRUD |
| `NotificationLogService` | Notification log management | CRUD |
| `LLMLoggingService` | LLM logging operations | Query LLM logs |
| `DataSyncService` | Data synchronization | Sync operations |
| `ERPConfigService` | ERP configuration | CRUD |
| `OauthUtils` | OAuth utility methods | Token helpers |

### SOCR Services (`com.smartdocs.socr.services`)

| Service | Responsibility |
|---|---|
| **`SOCRService`** | **Core OCR processing orchestrator** - manages the complete document processing pipeline from new request through page separation, recognition, rule engine, data derivation, vendor determination, and verification |
| `FormRecognizerService` | Azure AI Form Recognizer integration - sends documents to Azure for OCR recognition |
| `MdiGaVersionService` | MDI GA version recognition processing |
| `MdiPreviewVersionService` | MDI Preview version recognition processing |
| `ReadModelService` | MDI Read model processing |
| `InvoiceFieldRulesService` | Executes field-level rules on extracted invoice data |
| `RuleEngineService` | Core rule engine execution |
| `RulesService` | Rule CRUD operations |
| `LlmRulesService` | LLM-based rules management |
| `DataDerivationService` | Derives additional data fields from OCR results |
| `VendorService` | Vendor master data operations |
| `PurchaseOrderService` | Purchase order operations |
| `CompanyGSTService` | Company GST number management |
| `ConditionalMappingService` | Conditional field mapping operations |
| `OcrProjectService` | OCR project configuration management |
| `OpenAIService` | OpenAI API integration for AI-powered extraction |
| `OpenAiPromptConfigService` | OpenAI prompt configuration management |
| `OCRReqJobDetailsService` | OCR job details management |
| `OCRRequestDataExceptionLogService` | OCR exception logging |
| `CronService` | SOCR cron job operations |
| `SOCRStudioService` | SOCR Studio (interactive OCR review) |
| `SystemSettingService` | SOCR system settings |
| `JSEngineService` | GraalVM JavaScript engine for custom script rules |
| `GSTIdentifyService` | GST number identification and validation |
| `MDIImageService` | MDI image processing |
| `XMLDownloadService` | XML response download generation |
| `DataMigrationService` | Data migration utilities |

### SmartKey Services (`com.smartdocs.smartkey.service`)

| Service | Responsibility |
|---|---|
| **`ChannelProcessor`** | **Main scheduling orchestrator** - runs scheduled jobs for email reading, OCR processing, page splitting |
| `EmailChannelProcessor` | Processes email-type channels |
| `FTPChannelProcessor` | Processes FTP-type channels |
| `LocalFileProcessor` | Processes local file-type channels |
| `NetworkFileProcessor` | Processes network file-type channels |
| `RestBasedProcessor` | Processes REST API-type channels |
| `ProcessDocumentService` | Core document processing (split, OCR, update) |
| `SchedularService` | Additional scheduling service |
| `EmailClassiferService` | Email classification using AI |
| `ClassifierReadEmailService` | Reads and classifies emails |
| `FtpScannerService` / `FtpNonScannerService` | FTP file scanning |
| `LocalScannerService` / `LocalNonScannerService` | Local file scanning |
| `LocalFileBasedService` | Local file operations |
| `NetworkFileBasedService` | Network file operations |
| `NetworkScannerService` / `NetworkNonScannerService` | Network file scanning |

### SmartKey Components (`com.smartdocs.smartkey.component`)

| Component | Responsibility |
|---|---|
| `BasicEmailProcessor` | Basic IMAP email reading |
| `GraphEmailProcessor` | Microsoft Graph API email reading |
| `OauthEmailProcessor` | OAuth-authenticated email reading |
| `MultipartReadEmailService` | Multipart email attachment extraction |
| `MultipartGraphReadEmailService` | Graph API multipart email processing |
| `Base64ReadEmailService` | Base64-encoded email attachment processing |
| `FTPReadAttachmentProcessor` | FTP file download processor |
| `LocalFileAttachmentProcessor` | Local file attachment processor |
| `RestBasedAttachmentProcessor` | REST API attachment processor |
| `NetworkFileAttachmentProcessor` | Network file attachment processor |

### ERP Services (`com.smartdocs.erp.service`)

| Service | Responsibility |
|---|---|
| `ERPService` | ERP synchronization - sends processed invoices to ERP systems |
| `ERPSyncLogService` | ERP sync logging |
| `TokenProviderService` | ERP authentication token management |

### Azure OpenAI Services (`com.smartdocs.azureopenai.service`)

| Service | Responsibility |
|---|---|
| `AzureOpenAiService` | Azure OpenAI API integration (completions, embeddings) |
| `AzureConfigService` | Azure AI configuration management |
| `RfpAiPromptConfigService` | RFP AI prompt configuration management |

### Document Services (`com.smartdocs.document.service`)

| Service | Responsibility |
|---|---|
| `DocumentUploadService` | Core document upload to SmartStore |
| `GraphAPIUrlService` | Microsoft Graph API URL construction |
| `SplitFunctionalityService` | PDF page splitting functionality |
| `UploadFilesToSmartStoreService` | SmartStore file upload operations |

### Shared Services (`com.smartdocs.service`)

| Service | Responsibility |
|---|---|
| `SendEmailService` | Email sending via configured SMTP |
| `OauthEmailService` | OAuth-authenticated email operations |
| `AbbyService` | ABBY OCR integration (legacy) |
| `TestService` | Test/debug service |

---

## REST Controller Inventory (API Surface)

### Authentication (`/auth`)

| Controller | Base Path | Endpoints |
|---|---|---|
| `AuthController` | `/auth` | `POST /signin` - JWT authentication; `GET /signout` - Logout |
| `Oauth2SignInController` | - | OAuth2 sign-in endpoints |
| `SingleSignOnController` | - | SSO sign-in endpoints |

### Core REST Controllers (`com.smartdocs.rest.controllers`)

| Controller | Endpoints | Description |
|---|---|---|
| `UserController` | `/api/user/**` | User CRUD, password management |
| `ApplicationController` | `/api/application/**` | Application/tenant management |
| `ChannelConfigController` | `/api/channel-config/**` | Channel configuration |
| `ChannelLogController` | `/api/channel-log/**` | Channel log retrieval |
| `ChannelExecutionLogController` | `/api/channel-execution-log/**` | Channel execution logs |
| `CommonController` | `/api/common/**` | Common/shared operations |
| `InvoiceBufferController` | `/api/invoice-buffer/**` | Invoice buffer management |
| `ExceptionLogController` | `/api/exception-log/**` | Exception log retrieval |
| `AlertLogController` | `/api/alert-log/**` | Alert log management |
| `ApplicationLogController` | `/api/application-log/**` | Application log retrieval |
| `DocIdRangeController` | `/api/docid-range/**` | Document ID range management |
| `DocIdLogController` | `/api/docid-log/**` | Document ID log retrieval |
| `EmailTemplatesController` | `/api/email-templates/**` | Email template CRUD |
| `EmailClassificationConfigController` | `/api/email-classification/**` | Email classification config |
| `WorkflowConfigController` | `/api/workflow-config/**` | Workflow configuration |
| `WfConditionsController` | `/api/wf-conditions/**` | Workflow conditions |
| `MetaDataConfigController` | `/api/metadata-config/**` | Metadata configuration |
| `RegionController` | `/api/region/**` | Region management |
| `LogicalSystemController` | `/api/logical-system/**` | Logical system management |
| `OAuthClientConfigController` | `/api/oauth-client-config/**` | OAuth client config |
| `SSOClientConfigController` | `/api/sso-client-config/**` | SSO client config |
| `SKSystemConfigController` | `/api/sk-system-config/**` | SmartKey system config |
| `SmartStoreConfigurationController` | `/api/smartstore-config/**` | SmartStore configuration |
| `LicenseController` | `/api/license/**` | License management |
| `SpringJobController` | `/api/spring-job/**` | Scheduled job management |
| `AICriteriaController` | `/api/ai-criteria/**` | AI criteria management |
| `AdminEmailConfigController` | `/api/admin-email-config/**` | Admin email config |
| `NotificationLogController` | `/api/notification-log/**` | Notification logs |
| `LLMLogsController` | `/api/llm-logs/**` | LLM logging endpoints |
| `DataSyncController` | `/api/data-sync/**` | Data synchronization |
| `ERPController` | `/api/erp/**` | ERP configuration |
| `ReadEmailController` | `/api/read-email/**` | Email read operations |
| `OCRRequestDataExceptionLogController` | `/api/ocr-exception-log/**` | OCR exception logs |
| `Test2Controller` | `/api/test/**` | Test/debug endpoints |

### SOCR Controllers (`com.smartdocs.socr.controllers`)

| Controller | Description |
|---|---|
| `FormRecognizerController` | Azure Form Recognizer operations (submit documents, get results) |
| `OCRProjectController` | OCR project configuration CRUD |
| `OCRReqJobDetailsController` | OCR request job details and status |
| `RulesController` | OCR rules management |
| `LlmRuleController` | LLM-based rules management |
| `CompanyGSTController` | Company GST number management |
| `DataBroweserController` | Data browser for vendors and POs |
| `DataMigrationController` | Data migration endpoints |
| `OpenAiPromptConfigController` | OpenAI prompt configuration |
| `PropertiesFileController` | System properties file management |
| `SystemSettingController` | SOCR system settings |

### ERP Controllers (`com.smartdocs.erp.controllers`)

| Controller | Description |
|---|---|
| `ERPDataController` | ERP data synchronization endpoints (send invoices, receive acknowledgments) |

### Azure OpenAI Controllers (`com.smartdocs.azureopenai.controller`)

| Controller | Description |
|---|---|
| `AzureOpenAiController` | Azure OpenAI completion and embedding endpoints |
| `AzureConfigController` | Azure AI configuration management |
| `RfpAiPromptConfigController` | RFP AI prompt configuration management |

---

## SOCR OCR Processing Pipeline

The core OCR processing pipeline is managed by `SOCRService` and follows a staged workflow:

```
┌─────────┐    ┌──────────────┐    ┌─────────────────┐    ┌────────────┐    ┌─────────────┐    ┌──────────────┐    ┌───────────┐
│   New    │───>│    Page      │───>│      Data       │───>│   Rule     │───>│    Data      │───>│  Manual      │───>│ Processed │
│ Request  │    │ Separation   │    │  Recognition    │    │  Engine    │    │ Derivation   │    │ Verification │    │           │
└─────────┘    └──────────────┘    └─────────────────┘    └────────────┘    └─────────────┘    └──────────────┘    └───────────┘
                      │                     │                    │                  │                   │
                      v                     v                    v                  v                   v
               PDF -> PNG          Azure Form         Field rules        Vendor ID          Human review
               image split         Recognizer         (regex, script,    determination,     and approval
                                   (GA/Preview)       replace, etc.)     PO matching,
                                                                         cost center
```

### Pipeline Stages (from `SOCRConstants`)

| Stage | Constant | Description |
|---|---|---|
| **New** | `OCR_STAGE_NEW` | Initial request received |
| **Page Separation** | `OCR_STAGE_PAGE_SEPERATION` | PDF split into individual page images |
| **Digital Signature** | `OCR_STAGE_DIGITAL_SIGNATURE` | Digital signature detection (optional) |
| **Stamp & Physical Signature** | `OCR_STAGE_STAMP_AND_PYSICAL_SIGNATURE` | Physical signature/stamp detection (optional) |
| **Data Recognition** | `OCR_STAGE_DATA_RECONIZATION` | Azure AI Form Recognizer processes document |
| **Rule Engine** | `OCR_STAGE_RULE_ENGINE` | Field-level rules applied to extracted data |
| **Data Derivation** | `OCR_STAGE_DATA_DERIVE` | Additional data derived (vendor ID, PO, cost center) |
| **Manual Verification** | `OCR_STAGE_MANUAL_VERIFICATION` | Human review and correction |
| **Processed** | `OCR_STAGE_PROCESSED` | Processing complete |
| **Exception** | `OCR_STAGE_EXCEPTION` | Error occurred during processing |

### Rule Types

| Rule Type | Constant | Description |
|---|---|---|
| Remove Special Characters | `RULE_TYPE_REMOVE_SPECIAL_CHAR` | Strip special characters from field values |
| Replace Text | `RULE_TYPE_REPLACE_TEXT` | Find and replace text patterns |
| Regex | `RULE_TYPE_REGEX` | Regular expression-based extraction |
| Character/Digit Limit | `RULE_TYPE_CHARACTER_OR_DIGIT` | Limit field to N characters or digits |
| Script | `RULE_TYPE_SCRIPT` | Custom JavaScript rules (GraalVM engine) |

### Data Derivation Types

| Derivation Type | Constant | Description |
|---|---|---|
| Vendor ID | `DATA_DERIVE_RULE_TYPE_VENDORID` | Derive vendor ID from vendor name/address/GST |
| Fixed Value | `DATA_DERIVE_RULE_TYPE_FIXED` | Assign a fixed/constant value |
| PO Line | `DATA_DERIVE_RULE_TYPE_PO_LINE` | Derive from purchase order line items |
| Key-Value | `DATA_DERIVE_RULE_TYPE_KEY_VALUE` | Key-value lookup derivation |
| Conditional Mapping | `DATA_DERIVE_RULE_TYPE_CONDITIONAL` | Conditional logic-based derivation |

### MDI Model Types

| Model | Constant | Description |
|---|---|---|
| Invoice Model | `OCR_MDI_INOICE_MODEL_TYPE` (`prebuilt-invoice`) | Azure prebuilt invoice extraction |
| Read Model | `OCR_MDI_READ_MODEL_TYPE` (`prebuilt-read`) | Azure general document reading |

### MDI Model Versions

| Version | Constant |
|---|---|
| Preview | `MDI_INVOICE_MODEL_PREVIEW_VERSION` (`2024-07-31-Preview`) |
| GA | `MDI_INVOICE_MODEL_GA_VERSION` (`2023-07-31(GA)`) |

---

## SmartKey Channel Processing

The SmartKey module handles document ingestion from multiple channel types:

```
                    ┌─────────────────────┐
                    │  ChannelProcessor   │
                    │  (Scheduled Jobs)   │
                    └─────────┬───────────┘
                              │
              ┌───────────────┼────────────────┐
              │               │                │
     ┌────────v──────┐ ┌─────v──────┐ ┌──────v────────┐
     │    Email      │ │    FTP     │ │  Local File   │ ...
     │   Channel     │ │  Channel   │ │   Channel     │
     │  Processor    │ │ Processor  │ │  Processor    │
     └───────┬───────┘ └─────┬──────┘ └──────┬────────┘
             │               │                │
     ┌───────v───────────────v────────────────v───────┐
     │              ProcessDocumentService             │
     │  (Split pages, Send to OCR, Update invoices)    │
     └─────────────────────┬──────────────────────────┘
                           │
                    ┌──────v──────┐
                    │ SOCRService │
                    │ (Pipeline)  │
                    └─────────────┘
```

### Channel Types

| Type | Processor | Components |
|---|---|---|
| **Email** | `EmailChannelProcessor` | `BasicEmailProcessor`, `GraphEmailProcessor`, `OauthEmailProcessor` |
| **FTP** | `FTPChannelProcessor` | `FtpScannerService`, `FtpNonScannerService`, `FTPReadAttachmentProcessor` |
| **Local File** | `LocalFileProcessor` | `LocalScannerService`, `LocalNonScannerService`, `LocalFileBasedService` |
| **Network File** | `NetworkFileProcessor` | `NetworkScannerService`, `NetworkNonScannerService`, `NetworkFileBasedService` |
| **REST API** | `RestBasedProcessor` | `RestBasedAttachmentProcessor` |

---

## ERP Integration Module

### XML Data Models (`com.smartdocs.erp.xml`)

| Class | Description |
|---|---|
| `DocumentContainer` | Root XML container for ERP documents |
| `DocumentRecv` | Received document data |
| `DocumentAck` / `DocumentAckDataXml` | ERP acknowledgment response |
| `InvoiceHeaderData` | Invoice header XML fields |
| `InvoiceLineItem` | Invoice line item XML fields |
| `DocIdGenerationRequest` | Document ID generation request |
| `Attachment` | Document attachment reference |
| `DataDynamicLinesContrainer` | Dynamic line data container |
| `MapAdapter` / `MapWrapper` | XML map serialization adapters |

### SOCR XML Models (`com.smartdocs.socr.xml`)

| Class | Description |
|---|---|
| `SOCRDocumentContainer` | SOCR-specific XML document container |
| `SOCRDocumentReceive` | SOCR document receive structure |
| `SupplierData` / `SupplierDispatch` | Supplier/vendor XML data |
| `VendorMasterDocument` / `VendorCompanyData` | Vendor master XML data |
| `PurchaseOrderData` / `PurchaseOrderHeaderData` | PO XML data |
| `PODataDispatch` / `POItm` / `POConditionalLines` | PO item dispatch data |
| `FieldValuesXML` | Field value XML wrapper |
| `ErrorResponse` | Error response XML |
| Various address/payment models | `ADDRESS`, `BnkDtls`, `Cntcts`, `PayeeRemitetance`, etc. |

---

## Azure OpenAI Module

### Models

| Model | Description |
|---|---|
| `AzureConfig` | Azure OpenAI configuration (endpoint, key, deployment) |
| `RfpAiPromptConfig` | RFP AI prompt configuration |

### DTOs

| DTO | Description |
|---|---|
| `CompletionRequestDTO` / `CompletionResponseDTO` | Chat completion request/response |
| `EmbeddingRequestDTO` / `EmbeddingResponseDTO` / `EmbeddingInputDTO` | Text embedding request/response |
| `ConfigDTO` | Configuration DTO |
| `RfpAiPromptConfigDto` | RFP prompt config DTO |

---

## Scheduled Jobs

The application uses Spring's `@Scheduled` annotation for recurring tasks:

| Job | Trigger | Service | Description |
|---|---|---|---|
| Read Emails | `${readMail.fixedDelay}` | `ChannelProcessor.process()` | Reads emails from all active auto-mode channels |
| Split Pages | `${splitPage.fixedDelay}` | `ChannelProcessor.updateNewInvoices()` | Splits new invoice PDFs into pages |
| Send to OCR | `${sendToOCR.fixedDelay}` | `ChannelProcessor.updateInitInvoices()` | Sends init-stage invoices to OCR |
| OCR Recognition | `${ocrRecognition.fixedDelay}` | `ChannelProcessor.updateOCRInvoices()` | Processes OCR recognition results |
| S1 Acknowledgment | 30000ms (fixed) | `ChannelProcessor.getS1Ack()` | Checks for S1 ERP acknowledgments |
| SOCR Cron | Configurable | `CronService` | SOCR-specific scheduled processing |

---

## Utility Classes

### `com.smartdocs.service.util`

| Utility | Description |
|---|---|
| `GeneralUtil` | General-purpose utility methods |
| `EncryptionDecryption` | AES encryption/decryption for sensitive data |
| `RSAUtil` | RSA encryption utility |
| `HttpClientUtil` | HTTP client helper methods |
| `HttpReqRespUtils` | HTTP request/response utilities (e.g., get client IP) |
| `DocIdGenerationLogicUtil` | Document ID auto-generation logic |
| `ExcelGeneratorService` | Excel file generation (Apache POI) |
| `FileMovingUtil` | File move operations |
| `LocalFileMovingUtil` | Local file system operations |
| `Mapper` | Object mapping utilities |
| `OCRXmlUtil` | OCR XML generation utilities |

---

## Constants & Enumerations

### `RoleName` (Enum)
Defines the four user roles: `ROLE_SUPER_ADMIN`, `ROLE_SYSTEM_ADMIN`, `ROLE_BUSINESS_ADMIN`, `ROLE_COMPANY_USER`

### `SOCRConstants`
OCR pipeline stage constants, rule types, data derivation types, MDI model types and versions.

### `CollectionRegistry`
MongoDB collection name constants for consistent collection references.

### `EmailTemplatesConstants`
Email template key constants.

### `OAuthConstants`
OAuth parameter name constants.

---

## Exception Handling

### `CustomExceptionHandler`
Global exception handler using `@ControllerAdvice` for consistent error responses.

### `ResourceNotFoundException`
Custom exception for 404 resource-not-found scenarios.

### Exception Logging
The `ExceptionLogService` persists exceptions to MongoDB with:
- Error message
- Source component
- Stack trace
- Timestamp

OCR-specific exceptions are logged via `OCRRequestDataExceptionLogService` with request ID and stage information.

---

## Data Flow Diagrams

### Invoice Processing End-to-End

```
Email/FTP/File ──> Channel ──> InvoiceBuffer ──> SOCRRequestData
                   Processor       (New)              (New)
                                                       │
                                                       v
                                              Page Separation
                                              (PDF -> PNG images)
                                                       │
                                                       v
                                              Azure Form Recognizer
                                              (MDI GA or Preview)
                                                       │
                                                       v
                                              MDIResponse stored
                                              SOCRResponse created
                                                       │
                                                       v
                                              Rule Engine
                                              (field rules applied)
                                                       │
                                                       v
                                              Data Derivation
                                              (vendor ID, PO match,
                                               cost center, currency)
                                                       │
                                                       v
                                              Manual Verification
                                              (human review in UI)
                                                       │
                                                       v
                                              Processed
                                              (ready for ERP sync)
                                                       │
                                                       v
                                              ERP Sync
                                              (XML to SAP/ERP)
```

### Authentication Flow

```
Frontend ──> POST /auth/signin ──> AuthController
                                       │
                                       v
                              AuthenticationManager
                              (BCrypt password check)
                                       │
                                       v
                              JwtProvider.generateJwtToken()
                                       │
                                       v
                              JwtResponse {token, user, loginType}
                                       │
                                       v
                              Frontend stores token in localStorage
                                       │
                                       v
                              Subsequent requests include
                              Authorization: Bearer <token>
                                       │
                                       v
                              JwtAuthTokenFilter validates token
                              on every request
```

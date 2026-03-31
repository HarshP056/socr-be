# Component Inventory

Complete inventory of all components organized by type and functional area.

## Controllers

| # | Controller | Package | Methods |
|---|-----------|---------|---------|
| 1 | `AICriteriaController` | `rest.controllers` | 2 |
| 2 | `AdminEmailConfigController` | `rest.controllers` | 4 |
| 3 | `AlertLogController` | `rest.controllers` | 3 |
| 4 | `ApplicationController` | `rest.controllers` | 5 |
| 5 | `ApplicationLogController` | `rest.controllers` | 1 |
| 6 | `AuthController` | `controller` | 2 |
| 7 | `AzureConfigController` | `azureopenai.controller` | 5 |
| 8 | `AzureOpenAiController` | `azureopenai.controller` | 1 |
| 9 | `ChannelConfigController` | `rest.controllers` | 7 |
| 10 | `ChannelExecutionLogController` | `rest.controllers` | 1 |
| 11 | `ChannelLogController` | `rest.controllers` | 1 |
| 12 | `CommonController` | `rest.controllers` | 14 |
| 13 | `CompanyGSTController` | `socr.controllers` | 5 |
| 14 | `DataBroweserController` | `socr.controllers` | 20 |
| 15 | `DataMigrationController` | `socr.controllers` | 3 |
| 16 | `DataSyncController` | `rest.controllers` | 6 |
| 17 | `DocIdLogController` | `rest.controllers` | 2 |
| 18 | `DocIdRangeController` | `rest.controllers` | 5 |
| 19 | `ERPController` | `rest.controllers` | 4 |
| 20 | `ERPDataController` | `erp.controllers` | 7 |
| 21 | `EmailClassificationConfigController` | `rest.controllers` | 6 |
| 22 | `EmailTemplatesController` | `rest.controllers` | 8 |
| 23 | `ExceptionLogController` | `rest.controllers` | 3 |
| 24 | `FormRecognizerController` | `socr.controllers` | 21 |
| 25 | `InvoiceBufferController` | `rest.controllers` | 8 |
| 26 | `LLMLogsController` | `rest.controllers` | 1 |
| 27 | `LicenseController` | `rest.controllers` | 4 |
| 28 | `LlmRuleController` | `socr.controllers` | 4 |
| 29 | `LogicalSystemController` | `rest.controllers` | 5 |
| 30 | `MetaDataConfigController` | `rest.controllers` | 8 |
| 31 | `NotificationLogController` | `rest.controllers` | 1 |
| 32 | `OAuthClientConfigController` | `rest.controllers` | 6 |
| 33 | `OCRProjectController` | `socr.controllers` | 11 |
| 34 | `OCRReqJobDetailsController` | `socr.controllers` | 4 |
| 35 | `OCRRequestDataExceptionLogController` | `rest.controllers` | 1 |
| 36 | `Oauth2SignInController` | `controller` | 2 |
| 37 | `OpenAiPromptConfigController` | `socr.controllers` | 4 |
| 38 | `PropertiesFileController` | `socr.controllers` | 0 |
| 39 | `ReadEmailController` | `rest.controllers` | 12 |
| 40 | `RegionController` | `rest.controllers` | 5 |
| 41 | `RfpAiPromptConfigController` | `azureopenai.controller` | 5 |
| 42 | `RulesController` | `socr.controllers` | 8 |
| 43 | `SKSystemConfigController` | `rest.controllers` | 4 |
| 44 | `SSOClientConfigController` | `rest.controllers` | 5 |
| 45 | `SingleSignOnController` | `controller` | 7 |
| 46 | `SmartStoreConfigurationController` | `rest.controllers` | 4 |
| 47 | `SpringJobController` | `rest.controllers` | 3 |
| 48 | `SystemSettingController` | `socr.controllers` | 2 |
| 49 | `Test2Controller` | `rest.controllers` | 9 |
| 50 | `UserController` | `rest.controllers` | 7 |
| 51 | `WfConditionsController` | `rest.controllers` | 6 |
| 52 | `WorkflowConfigController` | `rest.controllers` | 6 |

## Services

| # | Service | Package | Dependencies | Methods |
|---|---------|---------|-------------|---------|
| 1 | `AICriteriaService` | `rest.service` | 1 | 2 |
| 2 | `AbbyService` | `service` | 2 | 11 |
| 3 | `AdminEmailConfigService` | `rest.service` | 1 | 4 |
| 4 | `AlertLogService` | `rest.service` | 1 | 2 |
| 5 | `ApplicationLogService` | `rest.service` | 1 | 1 |
| 6 | `ApplicationService` | `rest.service` | 1 | 5 |
| 7 | `AzureConfigService` | `azureopenai.service` | 0 | 6 |
| 8 | `AzureOpenAiService` | `azureopenai.service` | 0 | 2 |
| 9 | `ChannelConfigService` | `rest.service` | 4 | 16 |
| 10 | `ChannelExecutionLogService` | `rest.service` | 1 | 1 |
| 11 | `ChannelLogService` | `rest.service` | 1 | 1 |
| 12 | `ChannelProcessor` | `smartkey.service` | 15 | 11 |
| 13 | `ChannelService` | `rest.service` | 1 | 1 |
| 14 | `ClassifierReadEmailService` | `smartkey.service` | 1 | 2 |
| 15 | `CompanyGSTService` | `socr.services` | 2 | 5 |
| 16 | `ConditionalMappingService` | `socr.services` | 0 | 5 |
| 17 | `CronService` | `socr.services` | 3 | 10 |
| 18 | `CustomAuthorityDeserializer` | `security.service` | 0 | 1 |
| 19 | `DataDerivationService` | `socr.services` | 0 | 1 |
| 20 | `DataMigrationService` | `socr.services` | 4 | 4 |
| 21 | `DataSyncService` | `rest.service` | 2 | 1 |
| 22 | `DocIdGenerationLogicUtil` | `service.util` | 2 | 2 |
| 23 | `DocIdLogService` | `rest.service` | 2 | 2 |
| 24 | `DocIdRangeService` | `rest.service` | 1 | 5 |
| 25 | `DocumentUploadService` | `document.service` | 1 | 5 |
| 26 | `ERPConfigService` | `rest.service` | 2 | 4 |
| 27 | `ERPService` | `erp.service` | 9 | 5 |
| 28 | `ERPSyncLogService` | `erp.service` | 2 | 1 |
| 29 | `EmailChannelProcessor` | `smartkey.service` | 6 | 2 |
| 30 | `EmailClassiferService` | `smartkey.service` | 7 | 1 |
| 31 | `EmailClassificationConfigService` | `rest.service` | 2 | 6 |
| 32 | `EmailTemplatesService` | `rest.service` | 3 | 6 |
| 33 | `EncryptionDecryption` | `service.util` | 0 | 4 |
| 34 | `ExcelGeneratorService` | `service.util` | 6 | 2 |
| 35 | `ExceptionLogService` | `rest.service` | 3 | 6 |
| 36 | `FTPChannelProcessor` | `smartkey.service` | 2 | 1 |
| 37 | `FileMovingUtil` | `service.util` | 1 | 12 |
| 38 | `FormRecognizerService` | `socr.services` | 0 | 26 |
| 39 | `FtpNonScannerService` | `smartkey.service` | 2 | 1 |
| 40 | `FtpScannerService` | `smartkey.service` | 2 | 1 |
| 41 | `GSTIdentifyService` | `socr.services` | 0 | 2 |
| 42 | `GeneralUtil` | `service.util` | 0 | 19 |
| 43 | `GoogleHttpHelper` | `security.service` | 4 | 1 |
| 44 | `GraphAPIUrlService` | `document.service` | 1 | 3 |
| 45 | `HttpClientUtil` | `service.util` | 0 | 2 |
| 46 | `HttpReqRespUtils` | `service.util` | 0 | 1 |
| 47 | `InvoiceBufferService` | `rest.service` | 8 | 14 |
| 48 | `InvoiceFieldRulesService` | `socr.services` | 0 | 1 |
| 49 | `JSEngineService` | `socr.services` | 0 | 6 |
| 50 | `LLMLoggingService` | `rest.service` | 1 | 2 |
| 51 | `LicenseService` | `rest.service` | 1 | 4 |
| 52 | `LlmRulesService` | `socr.services` | 1 | 4 |
| 53 | `LocalFileBasedService` | `smartkey.service` | 11 | 3 |
| 54 | `LocalFileMovingUtil` | `service.util` | 1 | 7 |
| 55 | `LocalFileProcessor` | `smartkey.service` | 2 | 1 |
| 56 | `LocalNonScannerService` | `smartkey.service` | 3 | 1 |
| 57 | `LocalScannerService` | `smartkey.service` | 3 | 1 |
| 58 | `LogicalSystemService` | `rest.service` | 1 | 6 |
| 59 | `MDIImageService` | `socr.services` | 3 | 3 |
| 60 | `Mapper` | `service.util` | 0 | 4 |
| 61 | `MdiGaVersionService` | `socr.services` | 0 | 5 |
| 62 | `MdiPreviewVersionService` | `socr.services` | 0 | 6 |
| 63 | `MetaDataConfigService` | `rest.service` | 4 | 7 |
| 64 | `NetworkFileAttachmentProcessor` | `smartkey.service` | 7 | 1 |
| 65 | `NetworkFileBasedService` | `smartkey.service` | 11 | 3 |
| 66 | `NetworkFileProcessor` | `smartkey.service` | 2 | 1 |
| 67 | `NetworkNonScannerService` | `smartkey.service` | 2 | 1 |
| 68 | `NetworkScannerService` | `smartkey.service` | 3 | 1 |
| 69 | `NotificationLogService` | `rest.service` | 1 | 1 |
| 70 | `OAuthClientConfigService` | `rest.service` | 3 | 6 |
| 71 | `OAuthClientService` | `rest.service` | 3 | 4 |
| 72 | `OCRReqJobDetailsService` | `socr.services` | 2 | 4 |
| 73 | `OCRRequestDataExceptionLogService` | `socr.services` | 1 | 2 |
| 74 | `OCRXmlUtil` | `service.util` | 0 | 3 |
| 75 | `OauthEmailService` | `service` | 2 | 1 |
| 76 | `OauthUtils` | `rest.service` | 1 | 10 |
| 77 | `OcrProjectService` | `socr.services` | 4 | 10 |
| 78 | `OpenAIService` | `socr.services` | 5 | 1 |
| 79 | `OpenAiPromptConfigService` | `socr.services` | 0 | 4 |
| 80 | `ProcessDocumentService` | `smartkey.service` | 25 | 6 |
| 81 | `PurchaseOrderService` | `socr.services` | 5 | 9 |
| 82 | `RSAUtil` | `service.util` | 0 | 2 |
| 83 | `ReadModelService` | `socr.services` | 0 | 3 |
| 84 | `RegionService` | `rest.service` | 1 | 5 |
| 85 | `RestBasedProcessor` | `smartkey.service` | 2 | 2 |
| 86 | `RfpAiPromptConfigService` | `azureopenai.service` | 0 | 5 |
| 87 | `RuleEngineService` | `socr.services` | 1 | 3 |
| 88 | `RulesService` | `socr.services` | 0 | 8 |
| 89 | `SKSystemConfigService` | `rest.service` | 1 | 4 |
| 90 | `SOCRService` | `socr.services` | 0 | 16 |
| 91 | `SOCRStudioService` | `socr.services` | 0 | 5 |
| 92 | `SSOClientConfigService` | `rest.service` | 1 | 5 |
| 93 | `SchedularService` | `smartkey.service` | 15 | 5 |
| 94 | `SendEmailService` | `service` | 5 | 14 |
| 95 | `SendingMailThroughSMTPServer` | `security.service` | 0 | 0 |
| 96 | `SmartStoreConfigurationService` | `rest.service` | 1 | 4 |
| 97 | `SplitFunctionalityService` | `document.service` | 1 | 1 |
| 98 | `SpringJobService` | `rest.service` | 2 | 3 |
| 99 | `SystemSettingService` | `socr.services` | 0 | 2 |
| 100 | `TestService` | `service` | 1 | 9 |
| 101 | `TokenProviderService` | `erp.service` | 3 | 9 |
| 102 | `UploadFilesToSmartStoreService` | `document.service` | 7 | 15 |
| 103 | `UserDetailsServiceImpl` | `security.service` | 1 | 2 |
| 104 | `UserPrincipal` | `security.service` | 0 | 25 |
| 105 | `UserService` | `rest.service` | 4 | 8 |
| 106 | `VendorService` | `socr.services` | 3 | 8 |
| 107 | `WfConditionsService` | `rest.service` | 2 | 6 |
| 108 | `WorkflowConfigService` | `rest.service` | 2 | 6 |
| 109 | `XMLDownloadService` | `socr.services` | 4 | 2 |

## Repositories

| # | Repository | Package | Extends | Methods |
|---|-----------|---------|---------|---------|
| 1 | `AICriteriaRepository` | `repository` | `MongoRepository` | 0 |
| 2 | `AdminEmailConfigRepository` | `repository` | `MongoRepository` | 0 |
| 3 | `AlertLogRepository` | `repository` | `MongoRepository` | 0 |
| 4 | `ApplicationLogRepository` | `repository` | `MongoRepository` | 0 |
| 5 | `ApplicationRepository` | `repository` | `MongoRepository` | 0 |
| 6 | `AzureConfigRepository` | `azureopenai.repository` | `MongoRepository` | 0 |
| 7 | `ChannelExecutionLogRepository` | `repository` | `MongoRepository` | 0 |
| 8 | `ChannelLogRepository` | `repository` | `MongoRepository` | 0 |
| 9 | `ChannelRepository` | `repository` | `MongoRepository` | 0 |
| 10 | `CompanyGstRepository` | `socr.repository` | `MongoRepository` | 0 |
| 11 | `ConditionalMappingRepository` | `socr.repository` | `MongoRepository` | 0 |
| 12 | `ConsumedInvoicePagesRepository` | `repository` | `MongoRepository` | 0 |
| 13 | `CronServiceLogRepository` | `socr.repository` | `MongoRepository` | 0 |
| 14 | `DocIdLogRepository` | `repository` | `MongoRepository` | 0 |
| 15 | `DocIdRangeRepository` | `repository` | `MongoRepository` | 0 |
| 16 | `ERPSyncDataRepository` | `repository` | `MongoRepository` | 0 |
| 17 | `ERPSyncStatusRepository` | `repository` | `MongoRepository` | 0 |
| 18 | `EmailClassificationConfigRepository` | `repository` | `MongoRepository` | 0 |
| 19 | `EmailTemplatesRepository` | `repository` | `MongoRepository` | 0 |
| 20 | `ExceptionLogDetailRepository` | `repository` | `MongoRepository` | 0 |
| 21 | `ExceptionLogRepository` | `repository` | `MongoRepository` | 0 |
| 22 | `FailedFileRepo` | `repository` | `MongoRepository` | 0 |
| 23 | `FileLogsRepository` | `repository` | `MongoRepository` | 0 |
| 24 | `GoodReceiptRepository` | `s1.repository` | `MongoRepository` | 0 |
| 25 | `InitToOCRCronLogRepository` | `repository` | `MongoRepository` | 0 |
| 26 | `InvoiceBufferLogRepository` | `repository` | `MongoRepository` | 0 |
| 27 | `InvoiceBufferRepository` | `repository` | `MongoRepository` | 0 |
| 28 | `LLMDataRepository` | `socr.repository` | `MongoRepository` | 0 |
| 29 | `LicenseConfigRepository` | `repository` | `MongoRepository` | 0 |
| 30 | `LlmRulesRepository` | `socr.repository` | `MongoRepository` | 0 |
| 31 | `LogicalSystemRepository` | `repository` | `MongoRepository` | 0 |
| 32 | `MDIResponseRepository` | `socr.repository` | `MongoRepository` | 0 |
| 33 | `MdiResponsePreviewRepository` | `socr.repository` | `MongoRepository` | 0 |
| 34 | `MetaDataConfigRepository` | `repository` | `MongoRepository` | 0 |
| 35 | `NotificationLogRepository` | `repository` | `MongoRepository` | 0 |
| 36 | `OAuthClientConfigRepository` | `repository` | `MongoRepository` | 0 |
| 37 | `OCRReqExecutionLogRepository` | `socr.repository` | `MongoRepository` | 0 |
| 38 | `OCRRequestDataExceptionLogRepository` | `socr.repository` | `MongoRepository` | 0 |
| 39 | `OCRRequestJobDetailsRepository` | `socr.repository` | `MongoRepository` | 0 |
| 40 | `OCRRuleEngineLogRepository` | `socr.repository` | `MongoRepository` | 0 |
| 41 | `OCRStatusLogRepository` | `repository` | `MongoRepository` | 0 |
| 42 | `OcrProjectRepository` | `socr.repository` | `MongoRepository` | 0 |
| 43 | `OpenAiPromptConfigRepository` | `socr.repository` | `MongoRepository` | 0 |
| 44 | `PurchaseOrderRepository` | `socr.repository` | `MongoRepository` | 0 |
| 45 | `RegionRepository` | `repository` | `MongoRepository` | 0 |
| 46 | `RfpAiPromptConfigRepository` | `azureopenai.repository` | `MongoRepository` | 0 |
| 47 | `RulesRepository` | `socr.repository` | `MongoRepository` | 0 |
| 48 | `S1CompanyCodeRepository` | `s1.repository` | `MongoRepository` | 0 |
| 49 | `S1CostCenterRepository` | `s1.repository` | `MongoRepository` | 0 |
| 50 | `S1ExpenseTypeRepository` | `s1.repository` | `MongoRepository` | 0 |
| 51 | `S1GlAccountRepository` | `s1.repository` | `MongoRepository` | 0 |
| 52 | `S1InvoiceBufferRepository` | `s1.repository` | `MongoRepository` | 0 |
| 53 | `S1InvoiceRepository` | `s1.repository` | `MongoRepository` | 0 |
| 54 | `S1InvoiceTypeRepository` | `s1.repository` | `MongoRepository` | 0 |
| 55 | `S1LocationRepository` | `s1.repository` | `MongoRepository` | 0 |
| 56 | `S1PurchaseOrderRepository` | `s1.repository` | `MongoRepository` | 0 |
| 57 | `S1RemitToAddressRepository` | `s1.repository` | `MongoRepository` | 0 |
| 58 | `S1SupplierRepository` | `s1.repository` | `MongoRepository` | 0 |
| 59 | `S1UserRepository` | `s1.repository` | `MongoRepository` | 0 |
| 60 | `SKSystemConfigRepository` | `repository` | `MongoRepository` | 0 |
| 61 | `SOCRResponseRepository` | `socr.repository` | `MongoRepository` | 0 |
| 62 | `SSOClientConfigRepository` | `repository` | `MongoRepository` | 0 |
| 63 | `Site24By7repo` | `repository` | `MongoRepository` | 0 |
| 64 | `SmartStoreConfigurationRepository` | `repository` | `MongoRepository` | 0 |
| 65 | `SocrRequestDataRepository` | `socr.repository` | `MongoRepository` | 0 |
| 66 | `SpringJobLogRepository` | `repository` | `MongoRepository` | 0 |
| 67 | `SpringJobRepository` | `repository` | `MongoRepository` | 0 |
| 68 | `UserRepository` | `repository` | `MongoRepository` | 0 |
| 69 | `VectorDocumentsRepository` | `socr.repository` | `MongoRepository` | 0 |
| 70 | `VendorRepository` | `socr.repository` | `MongoRepository` | 0 |
| 71 | `WfConditionsRepository` | `repository` | `MongoRepository` | 0 |
| 72 | `WorkFlowConfigRepository` | `repository` | `MongoRepository` | 0 |

## Data Access Objects (DAOs)

| # | DAO | Package | Dependencies | Methods |
|---|-----|---------|-------------|---------|
| 1 | `ChannelDao` | `dao` | 1 | 3 |
| 2 | `CommonDao` | `dao` | 1 | 7 |
| 3 | `ConditionalMappingDao` | `socr.dao` | 0 | 1 |
| 4 | `DocIdLogDao` | `dao` | 1 | 1 |
| 5 | `EmailTemplatesDao` | `dao` | 1 | 3 |
| 6 | `ErpSyncStatusDao` | `dao` | 1 | 2 |
| 7 | `ExceptionLogDao` | `dao` | 1 | 1 |
| 8 | `GoodRecieptDao` | `s1.dao` | 0 | 1 |
| 9 | `InvoiceBufferDao` | `dao` | 1 | 6 |
| 10 | `MetaDataConfigDao` | `dao` | 1 | 3 |
| 11 | `NotificationLogDao` | `dao` | 0 | 1 |
| 12 | `OCRReqExecutionLogDao` | `socr.dao` | 0 | 1 |
| 13 | `OcrProjectDao` | `socr.dao` | 0 | 3 |
| 14 | `PurchaseOrderDao` | `socr.dao` | 0 | 2 |
| 15 | `RulesDao` | `socr.dao` | 0 | 1 |
| 16 | `S1CommonDao` | `s1.dao` | 0 | 2 |
| 17 | `S1PurchaseOrderDao` | `s1.dao` | 0 | 1 |
| 18 | `SequenceDao` | `dao` | 2 | 4 |
| 19 | `SocrRequestDataDao` | `socr.dao` | 0 | 1 |
| 20 | `UserDao` | `dao` | 1 | 1 |
| 21 | `VendorDao` | `socr.dao` | 0 | 5 |

## Document Models

| # | Model | Package | Collection | Fields |
|---|-------|---------|-----------|--------|
| 1 | `AICriteria` | `model` | `-` | 3 |
| 2 | `AICriteriaDto` | `dto.model` | `-` | 2 |
| 3 | `AlertLog` | `model` | `-` | 5 |
| 4 | `Application` | `model` | `-` | 10 |
| 5 | `ApplicationDto` | `dto.model` | `-` | 7 |
| 6 | `ApplicationLog` | `log.model` | `-` | 9 |
| 7 | `AzureConfig` | `azureopenai.model` | `-` | 5 |
| 8 | `ChannelDto` | `dto.model` | `-` | 30 |
| 9 | `ChannelExecutionLog` | `log.model` | `-` | 8 |
| 10 | `ChannelHeaderDto` | `dto.model` | `-` | 13 |
| 11 | `ChannelLog` | `log.model` | `-` | 12 |
| 12 | `ChannelOauthConfigDto` | `dto.model` | `-` | 8 |
| 13 | `Channels` | `model` | `-` | 30 |
| 14 | `CompanyCode` | `s1.model` | `companycode` | 8 |
| 15 | `CompanyGSTNumbers` | `socr.model` | `companyGST` | 3 |
| 16 | `ConditionalMapping` | `socr.model` | `conditionalMapping` | 7 |
| 17 | `ConsumedInvoicesPages` | `model` | `-` | 5 |
| 18 | `CostCenter` | `s1.model` | `CostCenter` | 9 |
| 19 | `CronServiceLog` | `model` | `-` | 11 |
| 20 | `DocIdLog` | `log.model` | `-` | 8 |
| 21 | `DocIdRange` | `model` | `-` | 4 |
| 22 | `DocIdRangeDto` | `dto.model` | `-` | 4 |
| 23 | `ERPSyncData` | `log.model` | `-` | 6 |
| 24 | `ERPSyncStatus` | `log.model` | `erpSyncStatus` | 11 |
| 25 | `EmailBuffer` | `model` | `-` | 5 |
| 26 | `EmailClassifications` | `model` | `-` | 5 |
| 27 | `EmailClassificationsDto` | `dto.model` | `-` | 4 |
| 28 | `EmailDto` | `dto.model` | `-` | 11 |
| 29 | `EmailTemplates` | `model` | `-` | 7 |
| 30 | `EmailTemplatesDto` | `dto.model` | `-` | 6 |
| 31 | `ExceptionLog` | `log.model` | `-` | 13 |
| 32 | `ExceptionLogDetail` | `log.model` | `-` | 5 |
| 33 | `ExpenseType` | `s1.model` | `ExpenseType` | 8 |
| 34 | `FileLogs` | `log.model` | `-` | 13 |
| 35 | `GLAccount` | `s1.model` | `GLAccount` | 10 |
| 36 | `GoodReceipt` | `s1.model` | `goodsReceipt` | 26 |
| 37 | `InitToOCRCronLog` | `log.model` | `-` | 7 |
| 38 | `Invoice` | `s1.model` | `invoice` | 30 |
| 39 | `InvoiceBuffer` | `s1.model` | `InvoiceBuffer` | 30 |
| 40 | `InvoiceBuffer` | `model` | `-` | 30 |
| 41 | `InvoiceBufferDto` | `dto.model` | `-` | 30 |
| 42 | `InvoiceBufferLog` | `model` | `-` | 8 |
| 43 | `InvoiceType` | `s1.model` | `invoiceType` | 30 |
| 44 | `LLMData` | `socr.model` | `llmData` | 2 |
| 45 | `LicenseConfig` | `model` | `-` | 8 |
| 46 | `LicenseConfigDto` | `dto.model` | `-` | 5 |
| 47 | `LlmRules` | `socr.model` | `llmRules` | 9 |
| 48 | `Location` | `s1.model` | `Location` | 7 |
| 49 | `LogicalSystem` | `model` | `-` | 8 |
| 50 | `LogicalSystemDto` | `dto.model` | `-` | 8 |
| 51 | `MDIResponse` | `socr.model` | `mdiResponse` | 13 |
| 52 | `MdiResponsePreview` | `socr.model` | `mdiResponsePreview` | 15 |
| 53 | `MetaDataConfig` | `model` | `-` | 4 |
| 54 | `MetaDataConfigDto` | `dto.model` | `-` | 3 |
| 55 | `NotificationLog` | `log.model` | `-` | 9 |
| 56 | `OAuthClientConfig` | `model` | `oauthClientConfig` | 10 |
| 57 | `OAuthClientConfigDetailDto` | `dto.model` | `-` | 3 |
| 58 | `OAuthClientConfigDto` | `dto.model` | `-` | 9 |
| 59 | `OCRReqExecutionLog` | `socr.model` | `ocrReqExecutionLog` | 9 |
| 60 | `OCRRequestDataExceptionLog` | `socr.model` | `ocrRequestDataExceptionLog` | 8 |
| 61 | `OCRRequestJobDetails` | `socr.model` | `ocrRequestJobDetails` | 5 |
| 62 | `OCRRuleEngineLog` | `socr.model` | `ruleEngineLog` | 8 |
| 63 | `OCRStatusLog` | `log.model` | `-` | 7 |
| 64 | `OauthState` | `dto.model` | `-` | 2 |
| 65 | `OcrOptionValue` | `dto.model` | `-` | 2 |
| 66 | `OcrProject` | `socr.model` | `ocrProject` | 30 |
| 67 | `OpenAIConfig` | `socr.model` | `systemSettings` | 4 |
| 68 | `OpenAiPromptConfig` | `socr.model` | `openAIPrompts` | 7 |
| 69 | `POLineMatchConfig` | `model` | `-` | 5 |
| 70 | `PurchaseOrder` | `s1.model` | `purchaseorder` | 30 |
| 71 | `PurchaseOrder` | `socr.model` | `purchaseorder` | 30 |
| 72 | `Region` | `model` | `-` | 3 |
| 73 | `RegionDto` | `dto.model` | `-` | 2 |
| 74 | `RemitToAddress` | `socr.model` | `remitToAddress` | 13 |
| 75 | `RfpAiPromptConfig` | `azureopenai.model` | `-` | 6 |
| 76 | `Rules` | `socr.model` | `rules` | 13 |
| 77 | `SKSystemConfig` | `model` | `skSystemConfig` | 5 |
| 78 | `SKSystemConfigDto` | `dto.model` | `-` | 4 |
| 79 | `SOCRRequestData` | `socr.model` | `socrRequestData` | 19 |
| 80 | `SOCRResponse` | `socr.model` | `socrResponse` | 8 |
| 81 | `SSOClientConfig` | `model` | `ssoClientConfig` | 11 |
| 82 | `SSOClientConfigDto` | `dto.model` | `-` | 10 |
| 83 | `SmartStoreConfiguration` | `model` | `-` | 9 |
| 84 | `SmartStoreConfigurationDto` | `dto.model` | `-` | 8 |
| 85 | `SpringJobDetail` | `model` | `-` | 13 |
| 86 | `SpringJobDto` | `dto.model` | `-` | 9 |
| 87 | `SpringJobLog` | `log.model` | `-` | 11 |
| 88 | `Supplier` | `s1.model` | `supplier` | 30 |
| 89 | `UpdatePasswordDto` | `dto.model` | `-` | 2 |
| 90 | `User` | `s1.model` | `user` | 30 |
| 91 | `User` | `model` | `-` | 10 |
| 92 | `UserDto` | `dto.model` | `-` | 8 |
| 93 | `UserView` | `s1.model` | `user` | 6 |
| 94 | `VectorDocuments` | `socr.model` | `VectorDocuments` | 7 |
| 95 | `Vendor` | `socr.model` | `supplier` | 30 |
| 96 | `WorkflowConditions` | `model` | `-` | 3 |
| 97 | `WorkflowConfig` | `model` | `-` | 8 |
| 98 | `WorkflowConfigDto` | `dto.model` | `-` | 6 |

## Data Transfer Objects (DTOs)

| # | DTO | Package | Type | Fields |
|---|-----|---------|------|--------|
| 1 | `AICriteriaDto` | `dto.model` | `class` | 2 |
| 2 | `AddDocumentDto` | `socr.dto` | `class` | 2 |
| 3 | `AddDocumentDto` | `socr.preview.dto` | `class` | 2 |
| 4 | `AdminEmailConfigDto` | `dto` | `class` | 2 |
| 5 | `AggregationResult` | `dto` | `class` | 1 |
| 6 | `Amount` | `socr.dto` | `class` | 7 |
| 7 | `Amount` | `socr.preview.dto` | `class` | 7 |
| 8 | `AmountDue` | `socr.dto` | `class` | 7 |
| 9 | `AmountDue` | `socr.preview.dto` | `class` | 7 |
| 10 | `ApplicationDto` | `dto.model` | `class` | 7 |
| 11 | `AuthenticationRequest` | `dto.request` | `class` | 2 |
| 12 | `Barcodes` | `socr.dto` | `class` | 2 |
| 13 | `Barcodes` | `socr.preview.dto` | `class` | 2 |
| 14 | `BillingAddress` | `socr.dto` | `class` | 7 |
| 15 | `BillingAddress` | `socr.preview.dto` | `class` | 7 |
| 16 | `BillingAddressRecipient` | `socr.dto` | `class` | 6 |
| 17 | `BillingAddressRecipient` | `socr.preview.dto` | `class` | 6 |
| 18 | `BoundingRegionBox` | `socr.dto` | `class` | 2 |
| 19 | `BoundingRegionBox` | `socr.preview.dto` | `class` | 2 |
| 20 | `BusinessRule` | `s1.dto` | `class` | 17 |
| 21 | `BusinessRules` | `s1.dto` | `class` | 9 |
| 22 | `BusinessRulesActivities` | `s1.dto` | `class` | 4 |
| 23 | `BusinessRulesConfiguration` | `s1.dto` | `class` | 4 |
| 24 | `CGST` | `socr.dto` | `class` | 2 |
| 25 | `CGST` | `socr.preview.dto` | `class` | 2 |
| 26 | `Cell` | `socr.dto` | `class` | 6 |
| 27 | `Cell` | `socr.preview.dto` | `class` | 4 |
| 28 | `ChannelDto` | `dto.model` | `class` | 30 |
| 29 | `ChannelEmailCountDto` | `dto` | `class` | 2 |
| 30 | `ChannelHeaderDto` | `dto.model` | `class` | 13 |
| 31 | `ChannelOauthConfigDto` | `dto.model` | `class` | 8 |
| 32 | `CompanyGSTNumbersDto` | `socr.dto` | `class` | 2 |
| 33 | `CompanyGSTNumbersDto` | `socr.preview.dto` | `class` | 2 |
| 34 | `CompanyGSTValidateDTO` | `socr.dto` | `class` | 2 |
| 35 | `CompanyGSTValidateDTO` | `socr.preview.dto` | `class` | 2 |
| 36 | `CompletionRequestDTO` | `azureopenai.dto` | `class` | 6 |
| 37 | `CompletionResponseDTO` | `azureopenai.dto` | `class` | 29 |
| 38 | `ConfigDTO` | `azureopenai.dto` | `class` | 4 |
| 39 | `ContentDTO` | `dto` | `class` | 2 |
| 40 | `CurrencyCode` | `socr.dto` | `class` | 6 |
| 41 | `CurrencyCode` | `socr.preview.dto` | `class` | 6 |
| 42 | `CustomDTO` | `dto` | `class` | 28 |
| 43 | `CustomFieldDto` | `socr.dto` | `class` | 3 |
| 44 | `CustomFieldDto` | `socr.preview.dto` | `class` | 3 |
| 45 | `CustomRoles` | `s1.dto` | `class` | 3 |
| 46 | `CustomerAddress` | `socr.dto` | `class` | 7 |
| 47 | `CustomerAddress` | `socr.preview.dto` | `class` | 7 |
| 48 | `CustomerAddressRecipient` | `socr.dto` | `class` | 7 |
| 49 | `CustomerAddressRecipient` | `socr.preview.dto` | `class` | 7 |
| 50 | `CustomerId` | `socr.dto` | `class` | 6 |
| 51 | `CustomerId` | `socr.preview.dto` | `class` | 6 |
| 52 | `CustomerName` | `socr.dto` | `class` | 6 |
| 53 | `CustomerName` | `socr.preview.dto` | `class` | 6 |
| 54 | `CustomerTaxId` | `socr.dto` | `class` | 6 |
| 55 | `CustomerTaxId` | `socr.preview.dto` | `class` | 6 |
| 56 | `DashboardDto` | `dto` | `class` | 12 |
| 57 | `Data` | `socr.dto` | `class` | 2 |
| 58 | `Data` | `socr.preview.dto` | `class` | 2 |
| 59 | `Date` | `socr.dto` | `class` | 7 |
| 60 | `Date` | `socr.preview.dto` | `class` | 7 |
| 61 | `Description` | `socr.dto` | `class` | 6 |
| 62 | `Description` | `socr.preview.dto` | `class` | 6 |
| 63 | `DigitalSignDto` | `socr.dto` | `class` | 1 |
| 64 | `DiverseBusinessStatus` | `s1.dto` | `class` | 10 |
| 65 | `DocIdRangeDto` | `dto.model` | `class` | 4 |
| 66 | `DocumentDto` | `socr.dto` | `class` | 5 |
| 67 | `DocumentDto` | `socr.preview.dto` | `class` | 5 |
| 68 | `DueDate` | `socr.dto` | `class` | 7 |
| 69 | `DueDate` | `socr.preview.dto` | `class` | 7 |
| 70 | `EmailClassificationsDto` | `dto.model` | `class` | 4 |
| 71 | `EmailDto` | `dto.model` | `class` | 11 |
| 72 | `EmailTemplatesDto` | `dto.model` | `class` | 6 |
| 73 | `EmbeddingInputDTO` | `azureopenai.dto` | `class` | 1 |
| 74 | `EmbeddingRequestDTO` | `azureopenai.dto` | `class` | 1 |
| 75 | `EmbeddingResponseDTO` | `azureopenai.dto` | `class` | 9 |
| 76 | `Field` | `socr.dto` | `class` | 13 |
| 77 | `Field` | `socr.preview.dto` | `class` | 13 |
| 78 | `FieldValues` | `socr.dto` | `class` | 5 |
| 79 | `FieldValues` | `socr.preview.dto` | `class` | 5 |
| 80 | `Fields` | `socr.dto` | `class` | 30 |
| 81 | `Fields` | `socr.preview.dto` | `class` | 30 |
| 82 | `FinalResponse` | `socr.dto` | `class` | 4 |
| 83 | `FinalResponse` | `socr.preview.dto` | `class` | 4 |
| 84 | `FormField` | `socr.dto` | `class` | 6 |
| 85 | `FormField` | `socr.preview.dto` | `class` | 6 |
| 86 | `GRData` | `dto.openai` | `class` | 5 |
| 87 | `GSTDto` | `socr.dto` | `class` | 3 |
| 88 | `GSTDto` | `socr.preview.dto` | `class` | 3 |
| 89 | `HesqManagement` | `s1.dto` | `class` | 18 |
| 90 | `IGST` | `socr.dto` | `class` | 2 |
| 91 | `IGST` | `socr.preview.dto` | `class` | 2 |
| 92 | `InvoiceBufferDto` | `dto.model` | `class` | 30 |
| 93 | `InvoiceCount` | `dto` | `class` | 1 |
| 94 | `InvoiceDate` | `socr.dto` | `class` | 7 |
| 95 | `InvoiceDate` | `socr.preview.dto` | `class` | 7 |
| 96 | `InvoiceId` | `socr.dto` | `class` | 6 |
| 97 | `InvoiceId` | `socr.preview.dto` | `class` | 6 |
| 98 | `InvoiceNumValDto` | `socr.dto` | `class` | 3 |
| 99 | `InvoiceTotal` | `socr.dto` | `class` | 7 |
| 100 | `InvoiceTotal` | `socr.preview.dto` | `class` | 7 |
| 101 | `Items` | `socr.dto` | `class` | 2 |
| 102 | `Items` | `socr.preview.dto` | `class` | 2 |
| 103 | `JsonData` | `dto.response` | `class` | 7 |
| 104 | `JsonResponse` | `dto.response` | `class` | 6 |
| 105 | `JwtResponse` | `dto.response` | `class` | 4 |
| 106 | `Key` | `socr.dto` | `class` | 3 |
| 107 | `Key` | `socr.preview.dto` | `class` | 3 |
| 108 | `KeyValuePair` | `socr.dto` | `class` | 3 |
| 109 | `KeyValuePair` | `socr.preview.dto` | `class` | 3 |
| 110 | `LicenseConfigDto` | `dto.model` | `class` | 5 |
| 111 | `Line` | `socr.dto` | `class` | 3 |
| 112 | `Line` | `socr.preview.dto` | `class` | 3 |
| 113 | `LineItem` | `dto.openai` | `class` | 7 |
| 114 | `LineItems` | `dto.openai` | `class` | 9 |
| 115 | `LineItemsWrapper` | `dto.openai` | `class` | 1 |
| 116 | `LlmRuleRequestDto` | `socr.dto` | `class` | 7 |
| 117 | `LogicalSystemDto` | `dto.model` | `class` | 8 |
| 118 | `MappedCurrency` | `socr.dto` | `class` | 2 |
| 119 | `MatchedGR` | `dto.openai` | `class` | 3 |
| 120 | `MatchedGRItems` | `dto.openai` | `class` | 1 |
| 121 | `MatchedItems` | `dto.openai` | `class` | 1 |
| 122 | `MdiGaVersionDto` | `socr.dto` | `class` | 3 |
| 123 | `MdiPreviewVersionDto` | `socr.preview.dto` | `class` | 3 |
| 124 | `MetaDataConfigDto` | `dto.model` | `class` | 3 |
| 125 | `OAuthClientConfigDetailDto` | `dto.model` | `class` | 3 |
| 126 | `OAuthClientConfigDto` | `dto.model` | `class` | 9 |
| 127 | `OCRConfigResponse` | `dto.response` | `interface` | 0 |
| 128 | `OCRFieldResponse` | `dto.response` | `interface` | 0 |
| 129 | `OCRProjectFieldMappingDto` | `socr.dto` | `class` | 23 |
| 130 | `OCRRequestJobDetailsDto` | `socr.dto` | `class` | 3 |
| 131 | `OauthState` | `dto.model` | `class` | 2 |
| 132 | `OcrOptionValue` | `dto.model` | `class` | 2 |
| 133 | `OcrProjectDto` | `socr.dto` | `class` | 30 |
| 134 | `OcrRequestDataDetail` | `socr.dto` | `class` | 7 |
| 135 | `PageDto` | `socr.dto` | `class` | 7 |
| 136 | `PageDto` | `socr.preview.dto` | `class` | 7 |
| 137 | `Paragraphs` | `socr.dto` | `class` | 1 |
| 138 | `PaymentTerm` | `socr.dto` | `class` | 6 |
| 139 | `PaymentTerm` | `socr.preview.dto` | `class` | 6 |
| 140 | `PoNumberValidationDto` | `socr.dto` | `class` | 2 |
| 141 | `PoNumberValidationDto` | `socr.preview.dto` | `class` | 2 |
| 142 | `PreviousUnpaidBalance` | `socr.dto` | `class` | 7 |
| 143 | `PreviousUnpaidBalance` | `socr.preview.dto` | `class` | 7 |
| 144 | `ProductCode` | `socr.dto` | `class` | 6 |
| 145 | `ProductCode` | `socr.preview.dto` | `class` | 6 |
| 146 | `PurchaseOrder` | `socr.dto` | `class` | 6 |
| 147 | `PurchaseOrder` | `socr.preview.dto` | `class` | 6 |
| 148 | `PurchaseOrderDto` | `socr.dto` | `class` | 16 |
| 149 | `PurchaseOrderDto` | `socr.preview.dto` | `class` | 16 |
| 150 | `PurchasingOrgDetail` | `s1.dto` | `class` | 2 |
| 151 | `QRAndBarCodeDto` | `socr.dto` | `class` | 2 |
| 152 | `QRCodes` | `socr.dto` | `class` | 2 |
| 153 | `Quantity` | `socr.dto` | `class` | 6 |
| 154 | `Quantity` | `socr.preview.dto` | `class` | 6 |
| 155 | `Rate` | `socr.dto` | `class` | 6 |
| 156 | `Rate` | `socr.preview.dto` | `class` | 6 |
| 157 | `Rating` | `s1.dto` | `class` | 3 |
| 158 | `RegionDto` | `dto.model` | `class` | 2 |
| 159 | `RemittanceAddress` | `socr.dto` | `class` | 7 |
| 160 | `RemittanceAddress` | `socr.preview.dto` | `class` | 7 |
| 161 | `RemittanceAddressRecipient` | `socr.dto` | `class` | 7 |
| 162 | `RemittanceAddressRecipient` | `socr.preview.dto` | `class` | 7 |
| 163 | `RfpAiPromptConfigDto` | `azureopenai.dto` | `class` | 5 |
| 164 | `RulesDto` | `socr.dto` | `class` | 12 |
| 165 | `RulesDto` | `socr.preview.dto` | `class` | 11 |
| 166 | `SGST` | `socr.dto` | `class` | 2 |
| 167 | `SGST` | `socr.preview.dto` | `class` | 2 |
| 168 | `SKSystemConfigDto` | `dto.model` | `class` | 4 |
| 169 | `SSOClientConfigDto` | `dto.model` | `class` | 10 |
| 170 | `ServiceAddress` | `socr.dto` | `class` | 7 |
| 171 | `ServiceAddress` | `socr.preview.dto` | `class` | 7 |
| 172 | `ServiceEndDate` | `socr.dto` | `class` | 7 |
| 173 | `ServiceEndDate` | `socr.preview.dto` | `class` | 7 |
| 174 | `ServiceStartDate` | `socr.dto` | `class` | 7 |
| 175 | `ServiceStartDate` | `socr.preview.dto` | `class` | 7 |
| 176 | `ShippingAddress` | `socr.dto` | `class` | 6 |
| 177 | `ShippingAddress` | `socr.preview.dto` | `class` | 6 |
| 178 | `ShippingAddressRecipient` | `socr.dto` | `class` | 6 |
| 179 | `ShippingAddressRecipient` | `socr.preview.dto` | `class` | 6 |
| 180 | `SmartStoreConfigurationDto` | `dto.model` | `class` | 8 |
| 181 | `SmartkeyDTO` | `dto` | `class` | 26 |
| 182 | `Span` | `socr.dto` | `class` | 2 |
| 183 | `Span` | `socr.preview.dto` | `class` | 2 |
| 184 | `SpringJobDto` | `dto.model` | `class` | 9 |
| 185 | `StageActivities` | `s1.dto` | `class` | 6 |
| 186 | `StampDto` | `socr.dto` | `class` | 2 |
| 187 | `StlNavigationDTO` | `dto` | `class` | 7 |
| 188 | `StlNavigationL2DTO` | `dto` | `class` | 7 |
| 189 | `SubTotal` | `socr.dto` | `class` | 7 |
| 190 | `SubTotal` | `socr.preview.dto` | `class` | 7 |
| 191 | `Table` | `socr.dto` | `class` | 5 |
| 192 | `Table` | `socr.preview.dto` | `class` | 5 |
| 193 | `Tax` | `socr.dto` | `class` | 6 |
| 194 | `Tax` | `socr.preview.dto` | `class` | 6 |
| 195 | `TaxDetails` | `socr.dto` | `class` | 2 |
| 196 | `TaxDetails` | `socr.preview.dto` | `class` | 2 |
| 197 | `TaxRate` | `socr.dto` | `class` | 6 |
| 198 | `TaxRate` | `socr.preview.dto` | `class` | 6 |
| 199 | `TestRuleRequest` | `socr.dto` | `class` | 2 |
| 200 | `TestRuleRequest` | `socr.preview.dto` | `class` | 2 |
| 201 | `TotalDiscount` | `socr.dto` | `class` | 7 |
| 202 | `TotalDiscount` | `socr.preview.dto` | `class` | 7 |
| 203 | `TotalTax` | `socr.dto` | `class` | 7 |
| 204 | `TotalTax` | `socr.preview.dto` | `class` | 7 |
| 205 | `Unit` | `socr.dto` | `class` | 6 |
| 206 | `Unit` | `socr.preview.dto` | `class` | 6 |
| 207 | `UnitPrice` | `socr.dto` | `class` | 7 |
| 208 | `UnitPrice` | `socr.preview.dto` | `class` | 7 |
| 209 | `UpdatePasswordDto` | `dto.model` | `class` | 2 |
| 210 | `UserDto` | `dto.model` | `class` | 8 |
| 211 | `ValueAddress` | `socr.dto` | `class` | 6 |
| 212 | `ValueAddress` | `socr.preview.dto` | `class` | 6 |
| 213 | `ValueArray` | `socr.dto` | `class` | 2 |
| 214 | `ValueArray` | `socr.preview.dto` | `class` | 2 |
| 215 | `ValueArrayTax` | `socr.dto` | `class` | 4 |
| 216 | `ValueArrayTax` | `socr.preview.dto` | `class` | 4 |
| 217 | `ValueCurrency` | `socr.dto` | `class` | 3 |
| 218 | `ValueCurrency` | `socr.preview.dto` | `class` | 3 |
| 219 | `ValueDto` | `socr.dto` | `class` | 3 |
| 220 | `ValueDto` | `socr.preview.dto` | `class` | 3 |
| 221 | `ValueObject` | `socr.dto` | `class` | 9 |
| 222 | `ValueObject` | `socr.preview.dto` | `class` | 9 |
| 223 | `ValueObjectTax` | `socr.dto` | `class` | 2 |
| 224 | `ValueObjectTax` | `socr.preview.dto` | `class` | 2 |
| 225 | `VendorAddress` | `socr.dto` | `class` | 7 |
| 226 | `VendorAddress` | `socr.preview.dto` | `class` | 7 |
| 227 | `VendorAddressRecipient` | `socr.dto` | `class` | 6 |
| 228 | `VendorAddressRecipient` | `socr.preview.dto` | `class` | 6 |
| 229 | `VendorDeterminationDto` | `socr.dto` | `class` | 4 |
| 230 | `VendorDeterminationDto` | `socr.preview.dto` | `class` | 4 |
| 231 | `VendorDto` | `socr.dto` | `class` | 12 |
| 232 | `VendorDto` | `socr.preview.dto` | `class` | 11 |
| 233 | `VendorName` | `socr.dto` | `class` | 6 |
| 234 | `VendorName` | `socr.preview.dto` | `class` | 6 |
| 235 | `VendorTaxId` | `socr.dto` | `class` | 6 |
| 236 | `VendorTaxId` | `socr.preview.dto` | `class` | 6 |
| 237 | `WFStage` | `s1.dto` | `class` | 25 |
| 238 | `Word` | `socr.dto` | `class` | 4 |
| 239 | `Word` | `socr.preview.dto` | `class` | 4 |
| 240 | `WorkflowConditionsDto` | `dto` | `class` | 2 |
| 241 | `WorkflowConfigDto` | `dto.model` | `class` | 6 |

## Helper / Embedded Classes

| # | Helper | Package | Type | Fields |
|---|--------|---------|------|--------|
| 1 | `ActivityLog` | `model.helper` | `class` | 22 |
| 2 | `Address` | `model.helper` | `class` | 10 |
| 3 | `AdhocApprover` | `model.helper` | `class` | 2 |
| 4 | `Amount` | `socr.model.helper` | `class` | 2 |
| 5 | `BankAccount` | `socr.model.helper` | `class` | 5 |
| 6 | `BankDetail` | `model.helper` | `class` | 10 |
| 7 | `ChannelFieldConfig` | `model.helper` | `class` | 5 |
| 8 | `ChannelFtpConfig` | `model.helper` | `class` | 11 |
| 9 | `ChannelImapConfig` | `model.helper` | `class` | 10 |
| 10 | `ChannelNotificationConfig` | `model.helper` | `class` | 9 |
| 11 | `ChannelOauthConfig` | `model.helper` | `class` | 8 |
| 12 | `ChannelRestAPIConfig` | `model.helper` | `class` | 4 |
| 13 | `CommentLog` | `s1.helper` | `class` | 6 |
| 14 | `CommentLog` | `model.helper` | `class` | 6 |
| 15 | `CompanyEntitiy` | `socr.model.helper` | `class` | 3 |
| 16 | `ConfirmationCheckList` | `model.helper` | `class` | 5 |
| 17 | `Contact` | `socr.model.helper` | `class` | 13 |
| 18 | `CustomUser` | `model.helper` | `class` | 2 |
| 19 | `DataDerivaion` | `socr.model.helper` | `class` | 6 |
| 20 | `DiverseBusinessClassifications` | `socr.model.helper` | `class` | 4 |
| 21 | `DocIdConfigField` | `model.helper` | `class` | 5 |
| 22 | `DocumentHelper` | `s1.helper` | `class` | 19 |
| 23 | `DocumentHelper` | `model.helper` | `class` | 15 |
| 24 | `GLAccount` | `s1.helper` | `class` | 6 |
| 25 | `GRItemTable` | `s1.helper` | `class` | 9 |
| 26 | `GRItm` | `s1.helper` | `class` | 30 |
| 27 | `GRLines` | `model.helper` | `class` | 4 |
| 28 | `GeneralState` | `model.helper` | `class` | 4 |
| 29 | `GlAccountNumber` | `s1.helper` | `class` | 0 |
| 30 | `GlobalConfig` | `model.helper` | `class` | 0 |
| 31 | `InvoiceBufferDField` | `model.helper` | `class` | 2 |
| 32 | `InvoiceBufferHField` | `model.helper` | `class` | 2 |
| 33 | `InvoiceBufferLField` | `model.helper` | `class` | 2 |
| 34 | `InvoiceDuplicateRuleResult` | `model.helper` | `class` | 7 |
| 35 | `InvoiceGSTDetails` | `model.helper` | `class` | 10 |
| 36 | `InvoieValidationResult` | `model.helper` | `class` | 9 |
| 37 | `LLMLogs` | `socr.model.helper` | `class` | 3 |
| 38 | `LineItems` | `model.helper` | `class` | 30 |
| 39 | `MetaData` | `model.helper` | `class` | 20 |
| 40 | `MetaDataMapping` | `model.helper` | `class` | 6 |
| 41 | `OCRProcessLog` | `model.helper` | `class` | 6 |
| 42 | `OCRProjectFieldMapping` | `socr.model.helper` | `class` | 23 |
| 43 | `OpenAiLineItemDetermineConfig` | `socr.model.helper` | `class` | 7 |
| 44 | `POConditionalLine` | `socr.model.helper` | `class` | 7 |
| 45 | `POitmHelper` | `socr.model.helper` | `class` | 30 |
| 46 | `Phone` | `socr.model.helper` | `class` | 3 |
| 47 | `RuleItems` | `socr.model.helper` | `class` | 6 |
| 48 | `SOCRResponseField` | `socr.model.helper` | `class` | 8 |
| 49 | `SOCRResponseLineItem` | `socr.model.helper` | `class` | 8 |
| 50 | `SystemConstant` | `socr.model.helper` | `enum` | 0 |
| 51 | `SystemSettings` | `socr.model.helper` | `class` | 1 |
| 52 | `UtilityInvoiceData` | `model.helper` | `class` | 5 |
| 53 | `WFConditions` | `model.helper` | `class` | 3 |
| 54 | `WithHoldingTax` | `socr.model.helper` | `class` | 5 |
| 55 | `WorkFlowState` | `model.helper` | `class` | 10 |

## Enums

| # | Enum | Package | Constants |
|---|------|---------|-----------|
| 1 | `CollectionRegistry` | `constant` | 0 |
| 2 | `SystemConstant` | `socr.model.helper` | 0 |
| 3 | `class` | `constant` | 0 |

## Interfaces

| # | Interface | Package | Methods |
|---|-----------|---------|---------|
| 1 | `OCRConfigResponse` | `dto.response` | 0 |
| 2 | `OCRFieldResponse` | `dto.response` | 0 |

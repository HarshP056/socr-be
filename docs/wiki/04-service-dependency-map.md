# Service Dependency Map

This document maps out the dependencies between services, showing which services depend on which repositories, DAOs, and other services.


## SmartKey Channel Processing

### ChannelProcessor

**Package:** `com.smartdocs.smartkey.service`

**Dependencies:**

- `ChannelRepository` (`channelRepository`)

- `EmailChannelProcessor` (`emailChannelProcessor`)

- `FTPChannelProcessor` (`ftpChannelProcessor`)

- `ProcessDocumentService` (`processDocumentService`)

- `ExceptionLogService` (`exceptionLogService`)

- `SpringJobRepository` (`springJobRepository`)

- `SpringJobLogRepository` (`springJobLogRepository`)

- `ChannelService` (`channelService`)

- `RestBasedProcessor` (`restBasedProcessor`)

- `LocalFileProcessor` (`localFileProcessor`)

- `NetworkFileProcessor` (`networkFileProcessor`)

- `InvoiceBufferRepository` (`invoiceBufferRepository`)

- `S1InvoiceBufferRepository` (`s1InvoiceBufferRepository`)

- `Site24By7repo` (`site24By7repo`)

- `ThreadPoolTaskScheduler` (`taskScheduler`)


**Key Methods:**

- `String process()`
- `void process(String channelId,int executionMode)`
- `void process(Channels channel,int executionMode)`
- `String updateOCRInvoices()`
- `String updateInitInvoices()`
- `String updateInvoicesLineLevel(Long id)`
- `String updateNewInvoices()`
- `void testMailRead(String channelId)`
- `void submitScannedDocument(CustomDTO data, Channels channels, int executionMode)`
- `String getS1Ack()`
- `JsonResponse submitDocument(MultipartFile invoice, MultipartFile metaFile, int exTypeManual)`

### EmailChannelProcessor

**Package:** `com.smartdocs.smartkey.service`

**Dependencies:**

- `OauthEmailProcessor` (`oauthEmailProcessor`)

- `GraphEmailProcessor` (`graphEmailProcessor`)

- `BasicEmailProcessor` (`basicEmailProcessor`)

- `ExceptionLogService` (`exceptionLogService`)

- `OAuthClientConfigRepository` (`authClientConfigRepository`)

- `EmailClassiferService` (`emailClassiferService`)


**Key Methods:**

- `void process(Channels channel, int mode)`
- `void testMailRead(Channels channel)`

### FTPChannelProcessor

**Package:** `com.smartdocs.smartkey.service`

**Dependencies:**

- `FTPReadAttachmentProcessor` (`fTPReadAttachmentProcessor`)

- `ExceptionLogService` (`exceptionLogService`)


**Key Methods:**

- `void process(Channels channel, int executionMode)`

### LocalFileProcessor

**Package:** `com.smartdocs.smartkey.service`

**Dependencies:**

- `LocalFileAttachmentProcessor` (`localFileAttachmentProcessor`)

- `ExceptionLogService` (`exceptionLogService`)


**Key Methods:**

- `void process(Channels channel, int executionMode)`

### NetworkFileProcessor

**Package:** `com.smartdocs.smartkey.service`

**Dependencies:**

- `NetworkFileAttachmentProcessor` (`networkFileAttachmentProcessor`)

- `ExceptionLogService` (`exceptionLogService`)


**Key Methods:**

- `void process(Channels channel, int executionMode)`

### RestBasedProcessor

**Package:** `com.smartdocs.smartkey.service`

**Dependencies:**

- `RestBasedAttachmentProcessor` (`restBasedAttachmentProcessor`)

- `ExceptionLogService` (`exceptionLogService`)


**Key Methods:**

- `JsonResponse processDocument(Channels channel, int executionMode, MultipartFile invoice, MultipartFile metaFile)`
- `void process(Channels channel, int executionMode, CustomDTO data)`

### ProcessDocumentService

**Package:** `com.smartdocs.smartkey.service`

**Dependencies:**

- `InvoiceBufferRepository` (`invoiceBufferRepository`)

- `AbbyService` (`abbyService`)

- `InitToOCRCronLogRepository` (`initToOCRCronLogRepository`)

- `ChannelRepository` (`channelRepository`)

- `InvoiceBufferLogRepository` (`invoiceBufferLogRepository`)

- `UploadFilesToSmartStoreService` (`uploadFilesToSmartStoreService`)

- `DocumentUploadService` (`documentUploadService`)

- `SmartStoreConfigurationRepository` (`smartStoreConfigurationRepository`)

- `SplitFunctionalityService` (`splitFunctionalityService`)

- `RestTemplate` (`restTemplate`)

- `SequenceDao` (`sequenceDao`)

- `OcrProjectRepository` (`ocrProjectRepository`)

- `SocrRequestDataRepository` (`socrRequestDataRepository`)

- `SOCRResponseRepository` (`socrResponseRepository`)

- `S1InvoiceBufferRepository` (`s1invoiceBufferRepository`)

- `S1PurchaseOrderRepository` (`s1purchaseOrderRepository`)

- `S1InvoiceTypeRepository` (`s1InvoiceTypeRepository`)

- `FormRecognizerService` (`formRecognizerService`)

- `S1CompanyCodeRepository` (`s1CompanyCodeRepository`)

- `S1RemitToAddressRepository` (`s1RemitToAddressRepository`)

- `LicenseConfigRepository` (`licenseConfigRepository`)

- `S1CostCenterRepository` (`s1CostCenterRepository`)

- `S1GlAccountRepository` (`s1GlAccountRepository`)

- `S1ExpenseTypeRepository` (`s1ExpenseTypeRepository`)

- `S1UserRepository` (`s1UserRepository`)


**Key Methods:**

- `String updateOCRInvoices()`
- `LineItems getLineItemWithHighestAmount(List<LineItems> invoiceItems)`
- `void mappingXMLTagsTOInvoiceFields(String invBuffId)`
- `void updateInitInvoices()`
- `void updateInvoicesLineLevel(Long id)`
- `void updateNewInvoices()`

### SchedularService

**Package:** `com.smartdocs.smartkey.service`

**Dependencies:**

- `ExceptionLogService` (`exceptionLogService`)

- `S1InvoiceBufferRepository` (`s1InvoiceBufferRepository`)

- `S1PurchaseOrderRepository` (`s1PurchaseOrderRepository`)

- `S1SupplierRepository` (`s1SupplierRepository`)

- `VendorRepository` (`vendorRepository`)

- `RestTemplate` (`restTemplate`)

- `VectorDocumentsRepository` (`vectorDocumentsRepository`)

- `AzureOpenAiService` (`azureOpenAiService`)

- `SpringJobRepository` (`springJobRepository`)

- `SpringJobLogRepository` (`springJobLogRepository`)

- `S1CommonDao` (`commonDao`)

- `S1InvoiceRepository` (`s1InvoiceRepository`)

- `ChannelRepository` (`channelRepository`)

- `MultipartReadEmailService` (`multipartReadEmailService`)

- `InvoiceBufferService` (`invoiceBufferService`)


**Key Methods:**

- `String updateOCRCompletedInvoices()`
- `JsonResponse getPoSync()`
- `JsonResponse getVendorSync()`
- `void migrateData(Vendor vendor)`
- `String trainInvoices()`


## Email Reading

### ClassifierReadEmailService

**Package:** `com.smartdocs.smartkey.service`

**Dependencies:**

- `EmailClassificationConfigRepository` (`emailClassificationConfigRepository`)


**Key Methods:**

- `void processMultipartAttachment(String txIda, Message msg, DocumentHelper email, Channels channel,
			String emailBody, String from, String to, int totalAttachments, int totalMultipart, String invoiceStatus,
			String subject, String htmlBody)`
- `void processBase64EmailAttachment(Message msg, Channels channel, String invoiceStatus, String emailBody,
			String from, String subject, int totalMultipart, String txId, DocumentHelper email, String htmlBody)`

### EmailClassiferService

**Package:** `com.smartdocs.smartkey.service`

**Dependencies:**

- `ChannelLogRepository` (`channelLogRepository`)

- `ClassifierReadEmailService` (`classifierReadEmailService`)

- `UploadFilesToSmartStoreService` (`uploadFilesToSmartStoreService`)

- `AlertLogRepository` (`alertLogRepository`)

- `ExceptionLogService` (`exceptionLogService`)

- `OauthEmailProcessor` (`oauthEmailProcessor`)

- `SendEmailService` (`sendEmailService`)


**Key Methods:**

- `boolean readEmail(Channels channel, OAuthClientConfig oauthClient, int mode)`

### BasicEmailProcessor

**Package:** `com.smartdocs.smartkey.component`

**Dependencies:**

- `ChannelLogRepository` (`channelLogRepository`)

- `UploadFilesToSmartStoreService` (`uploadFilesToSmartStoreService`)

- `MultipartReadEmailService` (`multipartReadEmailService`)

- `ChannelExecutionLogRepository` (`channelExLogRepository`)

- `ExceptionLogService` (`exceptionLogService`)

- `AlertLogRepository` (`alertLogRepository`)

- `ChannelRepository` (`channelRepository`)

- `SendEmailService` (`sendEmailService`)

- `Base64ReadEmailService` (`base64ReadEmailService`)


**Key Methods:**

- `boolean readEmail(Channels channel, int executionMode)`
- `Store authentication(ChannelImapConfig imapConfig)`

### OauthEmailProcessor

**Package:** `com.smartdocs.smartkey.component`

**Dependencies:**

- `ChannelLogRepository` (`channelLogRepository`)

- `ChannelRepository` (`channelRepository`)

- `MultipartReadEmailService` (`multipartReadEmailService`)

- `UploadFilesToSmartStoreService` (`uploadFilesToSmartStoreService`)

- `ChannelExecutionLogRepository` (`channelExLogRepository`)

- `SendEmailService` (`sendEmailService`)

- `AlertLogRepository` (`alertLogRepository`)

- `ExceptionLogService` (`exceptionLogService`)

- `Base64ReadEmailService` (`base64ReadEmailService`)


**Key Methods:**

- `boolean readEmail(Channels channel,OAuthClientConfig oauthClient,int executionMode)`
- `Store oauthAuthentication(Channels channel,ChannelImapConfig imapConfig,OAuthClientConfig oauthClient)`
- `boolean testMailRead(Channels channel, OAuthClientConfig oauthClient)`

### GraphEmailProcessor

**Package:** `com.smartdocs.smartkey.component`

**Dependencies:**

- `ChannelLogRepository` (`channelLogRepository`)

- `MultipartGraphReadEmailService` (`multipartGraphReadEmailService`)

- `ChannelRepository` (`channelRepository`)

- `ChannelExecutionLogRepository` (`channelExecutionLogRepository`)

- `AlertLogRepository` (`alertLogRepository`)

- `UploadFilesToSmartStoreService` (`uploadFilesToSmartStoreService`)

- `ExceptionLogService` (`exceptionLogService`)


**Key Methods:**

- `boolean readEmail(Channels channel,OAuthClientConfig oauthClient,int executionMode)`

### MultipartReadEmailService

**Package:** `com.smartdocs.smartkey.component`

**Dependencies:**

- `InvoiceBufferService` (`invoiceBufferService`)

- `UploadFilesToSmartStoreService` (`uploadFilesToSmartStoreService`)

- `InvoiceBufferLogRepository` (`invoiceBufferLogRepository`)

- `ChannelLogRepository` (`channelLogRepository`)

- `SequenceDao` (`sequenceDao`)

- `SendEmailService` (`sendEmailService`)

- `MetaDataConfigRepository` (`metaDataConfigRepository`)

- `DocIdGenerationLogicUtil` (`docIdGenerationLogicUtil`)

- `S1InvoiceBufferRepository` (`invoiceBufferRepository`)

- `ExceptionLogService` (`exceptionLogService`)

- `S1PurchaseOrderRepository` (`purchaseOrderRepository`)

- `ChannelExecutionLogRepository` (`channelExLogRepository`)

- `ConsumedInvoicePagesRepository` (`consumedInvoicePagesRepository`)


**Key Methods:**

- `void processMultipartAttachment(String txIda, Message msg, DocumentHelper email, Channels channel,
			String emailBody, String from, String to, int totalAttachments, int totalMultipart, String invoiceStatus,
			String subject, ChannelLog channelLog, ChannelExecutionLog exlog, String htmlBody)`
- `void dataDerivation(Channels channel, String emailBody, Message msg, String from, InvoiceBuffer invbuffer)`
- `int getPdfPageCount(String fileName, InputStream inputStream)`
- `void sendSucessEmailToInitiator(Channels channel, String from, String subject, String fileName,
			Long requestId, String bufferId, String msgId)`
- `JsonResponse processSftpAttachment(String targetFile, Map<String, String> listOfFiles, Channels channels,
			ChannelFtpConfig ftpConfig, String invoiceStatus, int totalAttachments,
			ChannelSftp channelSftp, boolean isJunk, String primaryDoc,
			String logTxId, List<String> metadataFiles, boolean isScanned, ChannelExecutionLog exlog)`
- `String convertInputStreamToString(InputStream inputStream)`

### MultipartGraphReadEmailService

**Package:** `com.smartdocs.smartkey.component`

**Dependencies:**

- `GraphAPIUrlService` (`graphAPIUrlService`)

- `InvoiceBufferRepository` (`invoiceBufferRepository`)

- `UploadFilesToSmartStoreService` (`uploadFilesToSmartStoreService`)

- `ChannelLogRepository` (`channelLogRepository`)

- `SequenceDao` (`sequenceDao`)

- `InvoiceBufferLogRepository` (`invoiceBufferLogRepository`)

- `ExceptionLogService` (`exceptionLogService`)


**Key Methods:**

- `void processMultipartAttachmentGraph(String txIda,String accessToken, com.microsoft.graph.models.Message message,
			List<Attachment> attachmnet, Channels channel, String invoiceStatus, String emailBody, String from,
			String primaryDoc, boolean isJunk, String subject, DocumentHelper email)`

### Base64ReadEmailService

**Package:** `com.smartdocs.smartkey.component`

**Dependencies:**

- `InvoiceBufferLogRepository` (`invoiceBufferLogRepository`)

- `InvoiceBufferService` (`invoiceBufferService`)

- `ChannelLogRepository` (`channelLogRepository`)

- `SendEmailService` (`sendEmailService`)

- `UploadFilesToSmartStoreService` (`uploadFilesToSmartStoreService`)

- `SequenceDao` (`sequenceDao`)

- `ChannelExecutionLogRepository` (`channelExLogRepository`)

- `S1InvoiceBufferRepository` (`invoiceBufferRepository`)

- `ExceptionLogService` (`exceptionLogService`)

- `ConsumedInvoicePagesRepository` (`consumedInvoicePagesRepository`)


**Key Methods:**

- `JsonResponse processBase64EmailAttachment(Message msg, Channels channel, String invoiceStatus, String emailBody,
			String from, String subject, int totalMultipart, String txIda, DocumentHelper email, ChannelLog channelLog, ChannelExecutionLog exlog, String htmlBody)`
- `void sendSucessEmailToInitiator(Channels channel, String from, String subject, String fileName, Long requestId, String bufferId,
			String msgId)`


## File Processing

### FtpScannerService

**Package:** `com.smartdocs.smartkey.service`

**Dependencies:**

- `MultipartReadEmailService` (`multipartReadEmailService`)

- `ExceptionLogService` (`exceptionLogService`)


**Key Methods:**

- `void scannedInvoices(List<String> metadataFiles, String targetFile, Map<String, String> listOfFiles,
			ChannelFtpConfig ftpConfig, int totalAttachments, String logTxId, Channels channels, String invoiceStatus, ChannelSftp channelSftp, List<String> targetSupportingFiles, ChannelExecutionLog exlog)`

### FtpNonScannerService

**Package:** `com.smartdocs.smartkey.service`

**Dependencies:**

- `ExceptionLogService` (`exceptionLogService`)

- `MultipartReadEmailService` (`multipartReadEmailService`)


**Key Methods:**

- `void nonScannedInvoices(List<String> metadataFiles, String targetFile, Map<String, String> listOfFiles,
			ChannelFtpConfig ftpConfig, int totalAttachments, String logTxId, Channels channels, String invoiceStatus,
			ChannelSftp channelSftp, ChannelExecutionLog exlog)`

### LocalScannerService

**Package:** `com.smartdocs.smartkey.service`

**Dependencies:**

- `LocalFileBasedService` (`localFileBasedService`)

- `ExceptionLogService` (`exceptionLogService`)

- `LocalFileMovingUtil` (`localFileMovingUtil`)


**Key Methods:**

- `void scannedInvoices(List<String> metadataFiles, String targetFile, Map<String, String> listOfFiles, ChannelFtpConfig ftpConfig, int totalAttachments, String logTxId, Channels channels, String invoiceStatus, List<String> targetSupportingFiles,
								ChannelExecutionLog exLog, String extension)`

### LocalNonScannerService

**Package:** `com.smartdocs.smartkey.service`

**Dependencies:**

- `LocalFileBasedService` (`localFileBasedService`)

- `ExceptionLogService` (`exceptionLogService`)

- `LocalFileMovingUtil` (`localFileMovingUtil`)


**Key Methods:**

- `void nonScannedInvoices(List<String> metadataFiles, String targetFile, Map<String, String> listOfFiles,
								   ChannelFtpConfig ftpConfig, int totalAttachments, String logTxId, Channels channels, String invoiceStatus,
								   List<String> targetSupportingFiles, ChannelExecutionLog exLog, String extension)`

### NetworkScannerService

**Package:** `com.smartdocs.smartkey.service`

**Dependencies:**

- `NetworkFileBasedService` (`networkFileBasedService`)

- `ExceptionLogService` (`exceptionLogService`)

- `FileMovingUtil` (`fileMovingUtil`)


**Key Methods:**

- `void scannedInvoices(List<String> metadataFiles, String targetFile, Map<String, String> listOfFiles, ChannelFtpConfig ftpConfig, int totalAttachments, String logTxId, Channels channels, String invoiceStatus, ChannelExecutionLog exlog,
								String extension)`

### NetworkNonScannerService

**Package:** `com.smartdocs.smartkey.service`

**Dependencies:**

- `NetworkFileBasedService` (`networkFileBasedService`)

- `ExceptionLogService` (`exceptionLogService`)


**Key Methods:**

- `void nonScannedInvoices(List<String> metadataFiles, String targetFile, Map<String, String> listOfFiles,
								   ChannelFtpConfig ftpConfig, int totalAttachments, String logTxId, Channels channels, String invoiceStatus, ChannelExecutionLog exlog, String extension)`

### LocalFileBasedService

**Package:** `com.smartdocs.smartkey.service`

**Dependencies:**

- `ChannelLogRepository` (`channelLogRepository`)

- `InvoiceBufferService` (`invoiceBufferService`)

- `InvoiceBufferLogRepository` (`invoiceBufferLogRepository`)

- `SequenceDao` (`sequenceDao`)

- `UploadFilesToSmartStoreService` (`uploadFilesToSmartStoreService`)

- `MetaDataConfigRepository` (`metaDataConfigRepository`)

- `ExceptionLogService` (`exceptionLogService`)

- `LocalFileMovingUtil` (`localFileMovingUtil`)

- `S1InvoiceBufferRepository` (`s1InvoiceBufferRepository`)

- `ChannelExecutionLogRepository` (`channelExLogRepository`)

- `ConsumedInvoicePagesRepository` (`consumedInvoicePagesRepository`)


**Key Methods:**

- `JsonResponse processLocalFileAttachment(String targetFile, Map<String, String> listOfFiles, Channels channels,
												   ChannelFtpConfig ftpConfig, String invoiceStatus, int totalAttachments, boolean isJunk,
												   String getPrimaryDoc, List<String> targetSupportingFiles, String logTxId, List<String> metadataFiles, boolean isScanned, ChannelExecutionLog exlog)`
- `int getPdfPageCount(String fileName, InputStream inputStream)`
- `String convertInputStreamToString(InputStream inputStream)`

### NetworkFileBasedService

**Package:** `com.smartdocs.smartkey.service`

**Dependencies:**

- `ChannelLogRepository` (`channelLogRepository`)

- `InvoiceBufferService` (`invoiceBufferService`)

- `InvoiceBufferLogRepository` (`invoiceBufferLogRepository`)

- `SequenceDao` (`sequenceDao`)

- `UploadFilesToSmartStoreService` (`uploadFilesToSmartStoreService`)

- `MetaDataConfigRepository` (`metaDataConfigRepository`)

- `ExceptionLogService` (`exceptionLogService`)

- `FileMovingUtil` (`fileMovingUtil`)

- `S1InvoiceBufferRepository` (`invoiceBufferRepository`)

- `ChannelExecutionLogRepository` (`channelExLogRepository`)

- `ConsumedInvoicePagesRepository` (`consumedInvoicePagesRepository`)


**Key Methods:**

- `JsonResponse processNetworkFileAttachment(String targetFile, Map<String, String> listOfFiles, Channels channels,
													 ChannelFtpConfig ftpConfig, String invoiceStatus, int totalAttachments, boolean isJunk,
													 String getPrimaryDoc, String logTxId, List<String> metadataFiles, boolean isScanned, ChannelExecutionLog exlog)`
- `int getPdfPageCount(String fileName, InputStream inputStream)`
- `String convertInputStreamToString(InputStream inputStream)`


## SOCR OCR Pipeline

### OpenAIService

**Package:** `com.smartdocs.socr.services`

**Dependencies:**

- `OcrProjectRepository` (`ocrProjectRepository`)

- `S1PurchaseOrderRepository` (`purchaseOrderRepository`)

- `AzureOpenAiService` (`azureOpenAiService`)

- `RfpAiPromptConfigRepository` (`rfpAiPromptConfigRepository`)

- `LLMLoggingService` (`llmLoggingService`)


**Key Methods:**

- `MatchedItems getLineItemMatchTestResponse(String invoiceData, List<String> purchaseOrderList, String projectId, String requestId, OcrProject ocrProject)`

### XMLDownloadService

**Package:** `com.smartdocs.socr.services`

**Dependencies:**

- `SOCRResponseRepository` (`socrResponseRepository`)

- `OcrProjectRepository` (`ocrProjectRepository`)

- `InvoiceBufferRepository` (`invoiceBufferRepository`)

- `ChannelRepository` (`channelRepository`)


**Key Methods:**

- `SOCRDocumentReceive getDocumentData(SOCRRequestData socrRequestData)`
- `SOCRDocumentReceive getSyncData(SOCRRequestData socrRequestData)`

### LlmRulesService

**Package:** `com.smartdocs.socr.services`

**Dependencies:**

- `LlmRulesRepository` (`llmRulesRepository`)


**Key Methods:**

- `JsonResponse saveOrUpdate(LlmRuleRequestDto llmRuleRequestDto)`
- `Page<LlmRules> listRules(String ruleName, int page, int size, String sortBy, String dir)`
- `List<LlmRules> getRuleByProjectAndVendor(String projectId, String vendorId)`
- `JsonResponse deleteRule(String id)`


## Admin Services

### ChannelConfigService

**Package:** `com.smartdocs.rest.service`

**Dependencies:**

- `ChannelRepository` (`channelRepository`)

- `ChannelDao` (`channelDao`)

- `ExceptionLogService` (`exceptionLogService`)

- `ApplicationLogRepository` (`applicationLogRepository`)


**Key Methods:**

- `JsonResponse create(ChannelDto channelDto)`
- `JsonResponse updateChannelConfig(ChannelDto channelDto, String id, UserPrincipal loggedInUser)`
- `List<Channels> getAllChannels()`
- `Optional<Channels> getById(String id)`
- `JsonResponse remove(String id)`
- `Page<Channels> getChannelPages(String username, String type, String orderBy, int pageIndex, int size)`
- `Channels getChannels(Channels channels)`
- `Page<ChannelHeaderDto> getChannelHeaderData(int pageIndex, int pageSize, String orderBy)`
- `ChannelHeaderDto getData(Channels channel)`
- `List<String> getChannel()`
- `List<String> getAuthType()`
- `List<String> getProcessorType()`
- `List<String> getAuth2Types()`
- `List<String> getSupportedFileTypes()`
- `List<String> getChannelModes()`
- `List<Channels> getAllChannel()`

### InvoiceBufferService

**Package:** `com.smartdocs.rest.service`

**Dependencies:**

- `InvoiceBufferRepository` (`invoiceBufferRepository`)

- `InvoiceBufferDao` (`invoiceBufferDao`)

- `OCRStatusLogRepository` (`ocrStatusLogRepository`)

- `ChannelDao` (`channelDao`)

- `LicenseConfigRepository` (`licenseConfigRepository`)

- `SocrRequestDataDao` (`socrRequestDataDao`)

- `ExceptionLogService` (`exceptionLogService`)

- `CommonDao` (`commonDao`)


**Key Methods:**

- `JsonResponse saveInvoiceBuffer(InvoiceBufferDto invoiceBufferDto)`
- `Optional<InvoiceBuffer> findById(String id)`
- `InvoiceBuffer save(InvoiceBuffer invoiceBuffer)`
- `List<InvoiceBuffer> findAllInvoiceBuffers()`
- `Page<InvoiceBuffer> getAll(String from, String to, String subject, String batchId, String docId,
			String status, String fromDate, String toDate, String orderBy, int page, int size, String clientTz,
			String channel, Boolean isScanned, String tagName,Boolean training)`
- `JsonResponse removeInvoiceBuffer(String id)`
- `JsonResponse statusUpdate(String id, String status)`
- `JsonResponse updateErpSyncFlag(String id, boolean sync)`
- `JsonResponse invoiceBufferStatusUpdateBulk(List<String> ids, String status)`
- `long findAllCountSTL(List<String> status, String channel, Boolean isScanned, String tagName,Boolean training)`
- `InvoiceBuffer findByJobId(String txId)`
- `void addLevel2Details(StlNavigationDTO nav, String channel, Boolean isScanned, String tagName)`
- `DashboardDto dashBoardCount(String channel,String ocrProject)`
- `ChannelEmailCountDto count(String emailChannel,String ocrProfileId)`

### ExceptionLogService

**Package:** `com.smartdocs.rest.service`

**Dependencies:**

- `ExceptionLogRepository` (`exceptionLogRepository`)

- `ExceptionLogDetailRepository` (`exceptionLogDetailRepository`)

- `ExceptionLogDao` (`exceptionLogDao`)


**Key Methods:**

- `void addLog(String errorCode, Exception ex,String uri)`
- `String addLog(String title, String uri, String request, String erorCode, String errorLog)`
- `ExceptionLogDetail getExceptionLogDetail(String txId)`
- `Page<ExceptionLog> getExceptionLogLogs(String title, String txId, String uri, String errorCode,
			String status, String fromDateStr, String toDateStr, String orderBy, int pageIndex, int size,
			String clientTz)`
- `JsonResponse deleteAllRecords()`
- `JsonResponse resolveException(String comment, String txId, String status)`

### EmailTemplatesService

**Package:** `com.smartdocs.rest.service`

**Dependencies:**

- `EmailTemplatesRepository` (`emailTemplatesRepository`)

- `EmailTemplatesDao` (`emailTemplatesDao`)

- `ExcelGeneratorService` (`excelGeneratorService`)


**Key Methods:**

- `JsonResponse createEmailTemplates(EmailTemplatesDto emailTemplatesDto)`
- `Page<EmailTemplates> getAll(String type, int pageIndex, int pageSize,
			String orderBy)`
- `JsonResponse getById(String id)`
- `JsonResponse updateEmailTemplates(String id, EmailTemplatesDto dto)`
- `JsonResponse deleteEmailTemplates(String id)`
- `List<EmailTemplates> getAllEmailTemplates()`

### EmailClassificationConfigService

**Package:** `com.smartdocs.rest.service`

**Dependencies:**

- `EmailClassificationConfigRepository` (`emailClassificationConfigRepository`)

- `CommonDao` (`commonDao`)


**Key Methods:**

- `JsonResponse createEmailClassificationConfig(EmailClassificationsDto dto)`
- `JsonResponse updateEmailClassificationConfig(String id, EmailClassificationsDto dto)`
- `JsonResponse getEmailClassificationConfigById(String id)`
- `List<EmailClassifications> getAllEmailClassfications()`
- `Page<EmailClassifications> getEmailClassificationPages(String query, String orderBy, int pageIndex, int size)`
- `JsonResponse deleteEmailClassificationConfig(String id)`

### ERPConfigService

**Package:** `com.smartdocs.rest.service`

**Dependencies:**

- `ERPSyncDataRepository` (`erpSyncDataRepository`)

- `ErpSyncStatusDao` (`erpSyncStatusDao`)


**Key Methods:**

- `Page<ERPSyncStatus> getPage(String logicalSystem, String uuId,String type, int pageIndex, int pageSize,
			String orderBy, String fromDate, String toDate, String clientTz, String subType)`
- `JsonResponse getERPSyncData(String uuId)`
- `ERPSyncData getERPSyncDataDownload(String uuid)`
- `Page<ERPSyncData> getSAPLogs(String logicalSystem, String query, String fromDate, String toDate,
			String orderBy, int pageIndex, int size, String clientTz)`

### DocIdLogService

**Package:** `com.smartdocs.rest.service`

**Dependencies:**

- `DocIdLogRepository` (`docIdLogRepository`)

- `DocIdLogDao` (`docIdLogDao`)


**Key Methods:**

- `Page<DocIdLog> findAll(String docId, String region, String status, String orderBy, int page, int size)`
- `JsonResponse deleteAll()`

### DocIdRangeService

**Package:** `com.smartdocs.rest.service`

**Dependencies:**

- `DocIdRangeRepository` (`docIdRangeRepository`)


**Key Methods:**

- `JsonResponse createDocId(DocIdRangeDto docIdRangeDto)`
- `List<DocIdRange> getAllDocIdRanges()`
- `DocIdRange getDocIdRangeById(String id)`
- `JsonResponse removeDocIdRange(String id)`
- `JsonResponse updateDocId(String id, DocIdRangeDto docIdRangeDto)`


## ERP Integration

### ERPService

**Package:** `com.smartdocs.erp.service`

**Dependencies:**

- `InvoiceBufferRepository` (`invoiceBufferRepository`)

- `ChannelRepository` (`channelRepository`)

- `DocIdLogRepository` (`docIdLogRepository`)

- `RegionRepository` (`regionRepository`)

- `InvoiceBufferDao` (`invoiceBufferDao`)

- `SequenceDao` (`sequenceDao`)

- `ProcessDocumentService` (`processDocumentService`)

- `DocIdRangeRepository` (`docIdRangeRepository`)

- `OcrProjectRepository` (`ocrProjectRepository`)


**Key Methods:**

- `DocumentRecv getAllDocumentsByLogicalSystem(String logicalSystem)`
- `void updateAckStatus(String refNo, String docId)`
- `DocumentRecv getAllDocuments(String status)`
- `void generateDocId(DocIdGenerationRequest docIdGenerationRequest, String logicalSystem)`
- `void scannerDocIds(DocIdGenerationRequest docIdGenerationRequest, String logicalSystem)`


## Azure OpenAI


## Document Services

### DocumentUploadService

**Package:** `com.smartdocs.document.service`

**Dependencies:**

- `ExceptionLogService` (`exceptionLogService`)


**Key Methods:**

- `String buildURL(SmartStoreConfiguration smartStoreConfiguration, String documentId, String method,
			String fileName)`
- `String convertLocalTimeToUTCPlus(int minuts)`
- `Date addHoursToJavaUtilDate(Date date, int minuts)`
- `String getFileExtension(String fileName)`
- `String buildURL(SmartStoreConfiguration smartStoreConfiguration, String documentId, String method)`

### UploadFilesToSmartStoreService

**Package:** `com.smartdocs.document.service`

**Dependencies:**

- `SmartStoreConfigurationRepository` (`smartStoreConfigurationRepository`)

- `DocumentUploadService` (`documentUploadService`)

- `SendEmailService` (`sendEmailService`)

- `LicenseConfigRepository` (`licenseConfigRepository`)

- `EmailTemplatesRepository` (`emailTemplatesRepository`)

- `ExceptionLogService` (`exceptionLogService`)

- `AdminEmailConfigRepository` (`adminEmailConfigRepository`)


**Key Methods:**

- `byte[] getOutlookMessage(String accessToken, String msgId)`
- `DocumentHelper uploadMimeBodyPartToSmartStore(String systemId,String fileId, String fileName, InputStream inputStream, Message msg)`
- `int uploadMimeBodyPartFile(String url, InputStream inputStream, String conenttype, Message msg)`
- `DocumentHelper uploadMimeBodyPartToSmartStore(String systemId,String fileId, String fileName, MimeBodyPart part, Message msg)`
- `int uploadMimeBodyPartFile(String url, MimeBodyPart part, String conenttype, Message msg)`
- `int uploadFile(String url, ByteArrayOutputStream in, String conenttype)`
- `DocumentHelper uploadFile(String systemId,MultipartFile file)`
- `DocumentHelper uploadHtmlFileBytesToSmartStore(String systemId,String fileId, String fileName, byte[] mimeByte)`
- `DocumentHelper uploadMimeBodyPartToSmartStore(String systemId,String fileName, byte[] b)`
- `DocumentHelper uploadEmlToSmartStore(String systemId,String fileId, Message msg, String fileName)`
- `DocumentHelper uploadIPtoSS(String systemId,String fileId, String fileName, byte[] bytes)`
- `DocumentHelper uploadSupportingDoctoSS(String systemId,String fileId, String fileName, byte[] bytes)`
- `DocumentHelper uploadSupportingMimeBodyPartToSmartStore(String systemId,String fileId, String fileName, MimeBodyPart part, Message msg)`
- `DocumentHelper uploadFile(String systemId,String fileName, MultipartFile file)`
- `DocumentHelper uploadMimeBodyPart(String systemId,String fileName, byte[] b)`

### SplitFunctionalityService

**Package:** `com.smartdocs.document.service`

**Dependencies:**

- `ExceptionLogService` (`exceptionLogService`)


**Key Methods:**

- `byte[] splitPDF(byte[] b, Long pageSplitCount)`

### GraphAPIUrlService

**Package:** `com.smartdocs.document.service`

**Dependencies:**

- `ExceptionLogService` (`exceptionLogService`)


**Key Methods:**

- `InputStream getAttachmentValue(String attachmentId, String accessToken, String mailId)`
- `void updateMessageAsRead(String accessToken, String messageId)`
- `void moveMessage(String accessToken, String messageId)`


## Utility Services

### SendEmailService

**Package:** `com.smartdocs.service`

**Dependencies:**

- `OauthEmailService` (`oauthEmailService`)

- `EmailTemplatesRepository` (`emailTemplatesRepository`)

- `NotificationLogRepository` (`notificationLogRepository`)

- `AdminEmailConfigRepository` (`adminEmailConfigRepository`)

- `InvoiceBufferDao` (`invoiceBufferDao`)


**Key Methods:**

- `void sendSuccessNotification(String docId, String toRecipient, String subject, Channels channel,
			OAuthClientConfig oauthClient)`
- `void sendNoAttachmentEmail(Channels channel, String id, String toReceipent, String subject, String bufferId, String msgId)`
- `void sendPOValidationEmail(Channels channel, String id, String toReceipent, String subject, String bufferId, String msgId)`
- `void sendNonSupportedFileEmail(Channels channel, String id, String toReceipent, String subject, String fileName, String bufferId,
			String msgId)`
- `void sendFileSizeExceededEmail(Channels channel, String id, String toReceipent, String subject, String filename,long filesize, 
			String bufferId, String msgId)`
- `void sendSucessEmailToInitiator(Channels channel, String id, String toReceipent, String subject, String filename, Long requestId,
			String bufferId, String msgId)`
- `PasswordAuthentication getPasswordAuthentication()`
- `void sendLicenseExhaustedEmail(String type, LicenseConfig licenseConfig, AdminEmailConfig adminEmailConfig)`
- `PasswordAuthentication getPasswordAuthentication()`
- `PasswordAuthentication getPasswordAuthentication()`
- `void sendAlertLicenseEmail(EmailTemplates emailTemplates, LicenseConfig licenseConfig, AdminEmailConfig adminEmailConfig)`
- `void notifyToSupportTeamIfAnyInvoiceGotStuck(List<InvoiceBuffer> invoiceBuffers)`
- `void sendSmartStoreFailedAlert(LicenseConfig licenseConfig, EmailTemplates emailTemplates, AdminEmailConfig adminEmailConfig)`
- `PasswordAuthentication getPasswordAuthentication()`

### OauthEmailService

**Package:** `com.smartdocs.service`

**Dependencies:**

- `ExceptionLogService` (`exceptionLogService`)

- `ChannelRepository` (`channelRepository`)


**Key Methods:**

- `boolean sendMail(String body, Channels channel, ChannelImapConfig imapConfig, EmailDto email, ChannelOauthConfig oAuthConfig,
			OAuthClientConfig oAuthClientConfig)`

### AbbyService

**Package:** `com.smartdocs.service`

**Dependencies:**

- `SequenceDao` (`sequenceDao`)

- `LicenseConfigRepository` (`licenseConfigRepository`)


**Key Methods:**

- `String opensession(OcrProject ocrProject, byte[] bytes, String fileName, InvoiceBuffer invbuffer)`
- `String openproject(OcrProject ocrProject, byte[] bytes, String fileName, String sessionId,
			InvoiceBuffer invbuffer)`
- `String addnewbatch(OcrProject ocrProject, byte[] bytes, String fileName, String sessionId,
			InvoiceBuffer invbuffer)`
- `String openbatch(String auth, String host, String serverUrl, byte[] bytes, String fileName, String sessionId,
			String batchId)`
- `String addNewImage(String auth, String host, String serverUrl, byte[] bytes, String fileName,
			String sessionId, String batchId)`
- `String closebatch(String auth, String host, String serverUrl, String sessionId, String batchId)`
- `String processbatch(String auth, String host, String serverUrl, String sessionId, String batchId)`
- `String getqueues(String auth, String host, String serverUrl, String sessionId, String batchId)`
- `String getbatch(String auth, String host, String serverUrl, String batchId)`
- `String getdocuments(String auth,String host,String serverUrl,String sessionId, String batchId)`
- `String loaddocumentresult(String auth,String host,String serverUrl,String sessionId, String batchId,String docId)`

### ExcelGeneratorService

**Package:** `com.smartdocs.service.util`

**Dependencies:**

- `OcrProjectDao` (`ocrProjectDao`)

- `EmailTemplatesDao` (`emailTemplatesDao`)

- `MetaDataConfigDao` (`metaDataConfigDao`)

- `SequenceDao` (`sequenceDao`)

- `OcrProjectRepository` (`ocrProjectRepository`)

- `EmailTemplatesRepository` (`emailTemplatesRepository`)


**Key Methods:**

- `JsonResponse convertExcelDataToOCRProject(InputStream inputStream)`
- `JsonResponse convertExcelDataToEmailTemplates(InputStream inputStream)`


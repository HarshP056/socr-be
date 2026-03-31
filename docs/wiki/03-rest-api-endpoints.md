# REST API Endpoints

Complete inventory of all REST endpoints exposed by the application.

**Total Endpoints: 250+**

## Authentication

### AuthController (`/auth`)

| Method | Path | Description |
|--------|------|-------------|
| `POST` | `/auth/signin` | User sign-in with JWT token generation |
| `GET` | `/auth/signout` | User sign-out |

### Oauth2SignInController (`/auth2`)

| Method | Path | Description |
|--------|------|-------------|
| `GET` | `/auth2/signin/{clientId}` | OAuth2 sign-in initiation |
| `GET` | `/auth2/redirect` | OAuth2 redirect callback |

### SingleSignOnController (`/sso`)

| Method | Path | Description |
|--------|------|-------------|
| `GET` | `/sso/google/signin` | Google SSO sign-in |
| `GET` | `/sso/google/redirect` | Google SSO redirect |
| `GET` | `/sso/google/validate` | Google SSO token validation |
| `GET` | `/sso/ms/signin` | Microsoft SSO sign-in |
| `GET` | `/sso/ms/redirect` | Microsoft SSO redirect |
| `GET` | `/sso/ms/validate` | Microsoft SSO token validation |

## SOCR OCR Pipeline

### FormRecognizerController (`/formRecognizer`)

| Method | Path | Description |
|--------|------|-------------|
| `GET` | `/formRecognizer/stages/count` | Get OCR stage counts |
| `GET` | `/formRecognizer/page` | Get OCR requests (paginated) |
| `POST` | `/formRecognizer/uploadFile/{projectId}` | Upload file for OCR |
| `GET` | `/formRecognizer/{txDocId}` | Get by transaction doc ID |
| `GET` | `/formRecognizer/getMDIResponse/{id}` | Get MDI response |
| `GET` | `/formRecognizer/showImage/{docId}/{pageNo}` | Show document image |
| `GET` | `/formRecognizer/getSOCRResponse/{id}` | Get SOCR response |
| `GET` | `/formRecognizer/downloadXML/{txDocId}` | Download OCR XML |
| `GET` | `/formRecognizer/sendNext/{requestId}` | Proceed to next stage |
| `GET` | `/formRecognizer/getJsonFile/{docId}` | Get JSON file |
| `GET` | `/formRecognizer/get/{txDocId}` | Get OCR request data |
| `GET` | `/formRecognizer/get/detail/{txDocId}` | Get detailed OCR data |
| `POST` | `/formRecognizer/studioUploadFile/{projectId}` | Upload file from studio |
| `GET` | `/formRecognizer/executeMDI/{projectId}/{txDocId}` | Execute MDI processing |
| `POST` | `/formRecognizer/verification/process/{requestId}` | Process verification |
| `POST` | `/formRecognizer/fields/{requestId}` | Update header/line fields |
| `GET` | `/formRecognizer/fraudDetection/{requestId}` | Run fraud detection |
| `GET` | `/formRecognizer/backToPreviousStage/{requestId}` | Revert to previous stage |
| `GET` | `/formRecognizer/getSyncData/{requestId}` | Get sync data (XML) |
| `GET` | `/formRecognizer/multiFieldIdentify/{requestId}` | Multi-field identification |
| `GET` | `/formRecognizer/testCustomField/{projectId}/{requestId}` | Test custom field |
| `GET` | `/formRecognizer/executeRulesInVerification/{requestId}` | Execute rules in verification |
| `GET` | `/formRecognizer/checkRule/{requstId}/{ruleId}` | Check specific rule |

### OCRProjectController (`/ocrProject`)

| Method | Path | Description |
|--------|------|-------------|
| `POST` | `/ocrProject/create` | Create OCR project |
| `GET` | `/ocrProject/findAll` | Get all OCR projects |
| `GET` | `/ocrProject/findById/{id}` | Get project by ID |
| `DELETE` | `/ocrProject/delete/{id}` | Delete project |
| `GET` | `/ocrProject/page` | Get projects (paginated) |
| `GET` | `/ocrProject/names` | Get project names |
| `PUT` | `/ocrProject/{id}` | Update project |
| `POST` | `/ocrProject/duplicate/{id}` | Duplicate project |
| `PUT` | `/ocrProject/createCustomRule/{projectId}` | Create custom rule |
| `POST` | `/ocrProject/export` | Export project |
| `POST` | `/ocrProject/upload` | Upload/import project |

### RulesController (`/rules`)

| Method | Path | Description |
|--------|------|-------------|
| `POST` | `/rules/create` | Create rule |
| `GET` | `/rules/findAll` | Get all rules |
| `GET` | `/rules/{id}` | Get rule by ID |
| `DELETE` | `/rules/{id}` | Delete rule |
| `PUT` | `/rules/{id}` | Update rule |
| `GET` | `/rules/getAll` | Get all rules (filtered) |
| `GET` | `/rules/ruleEngineLog/{requestId}` | Get rule engine logs |
| `POST` | `/rules/test/{id}` | Test rule |

### LlmRuleController (`/ocrProject/lm-rule`)

| Method | Path | Description |
|--------|------|-------------|
| `POST` | `/ocrProject/lm-rule/create` | Create LLM rule |
| `GET` | `/ocrProject/lm-rule/getByProject` | Get rules by project |
| `GET` | `/ocrProject/lm-rule/getRules` | Get rules (paginated) |
| `GET` | `/ocrProject/lm-rule/getRule` | Get specific rule |
| `DELETE` | `/ocrProject/lm-rule/deleteRule/{id}` | Delete rule |

### OCRReqJobDetailsController (`/cronJob`)

| Method | Path | Description |
|--------|------|-------------|
| `GET` | `/cronJob/page` | Get cron jobs (paginated) |
| `GET` | `/cronJob/executeLog/page` | Get execution logs (paginated) |
| `GET` | `/cronJob/runJob/{id}` | Run specific job |
| `PUT` | `/cronJob/{id}` | Update job |

### OpenAiPromptConfigController (`/api/prompt-configs`)

| Method | Path | Description |
|--------|------|-------------|
| `POST` | `/api/prompt-configs` | Create prompt config |
| `GET` | `/api/prompt-configs/{promptName}` | Get config by name |
| `PUT` | `/api/prompt-configs/{promptName}` | Update config |
| `DELETE` | `/api/prompt-configs/{promptName}` | Delete config |

### PropertiesFileController (`/propertiesFile`)

| Method | Path | Description |
|--------|------|-------------|
| `GET` | `/propertiesFile` | Get properties file |

### SystemSettingController (`/system-settings`)

| Method | Path | Description |
|--------|------|-------------|
| `PUT` | `/system-settings/{systemDefaultId}` | Update system setting |
| `GET` | `/system-settings/{systemDefaultId}` | Get system setting |

## Data Browser

### DataBroweserController (`/dataBrowser`)

| Method | Path | Description |
|--------|------|-------------|
| `POST` | `/dataBrowser/conditionalmapping` | Create conditional mapping |
| `PUT` | `/dataBrowser/conditionalmapping/{id}` | Update conditional mapping |
| `GET` | `/dataBrowser/conditionalmapping/{id}` | Get conditional mapping |
| `DELETE` | `/dataBrowser/conditionalmapping/{id}` | Delete conditional mapping |
| `GET` | `/dataBrowser/conditionalmapping` | Get all conditional mappings (paginated) |
| `POST` | `/dataBrowser/vendor` | Create vendor |
| `PUT` | `/dataBrowser/vendor/{id}` | Update vendor |
| `GET` | `/dataBrowser/vendor/{id}` | Get vendor |
| `GET` | `/dataBrowser/vendorById/{id}` | Get vendor by ID |
| `DELETE` | `/dataBrowser/vendor/{id}` | Delete vendor |
| `GET` | `/dataBrowser/vendor` | Get vendors (paginated) |
| `POST` | `/dataBrowser/upload/vendor/{logicalSystem}` | Upload vendor data |
| `POST` | `/dataBrowser/purchaseOrder` | Create purchase order |
| `PUT` | `/dataBrowser/purchaseOrder/{id}` | Update purchase order |
| `GET` | `/dataBrowser/purchaseOrder/{id}` | Get purchase order |
| `DELETE` | `/dataBrowser/purchaseOrder/{id}` | Delete purchase order |
| `GET` | `/dataBrowser/purchaseOrder` | Get purchase orders (paginated) |
| `POST` | `/dataBrowser/upload/purchaseOrder/{logicalSystem}` | Upload PO data |
| `GET` | `/dataBrowser/vendorSync` | Sync vendor data |

### CompanyGSTController (`/gst`)

| Method | Path | Description |
|--------|------|-------------|
| `POST` | `/gst/create` | Create company GST record |
| `PUT` | `/gst/{id}` | Update GST record |
| `GET` | `/gst/{id}` | Get GST record by ID |
| `DELETE` | `/gst/delete/{id}` | Delete GST record |
| `GET` | `/gst/page` | Get GST records (paginated) |

## Invoice & Channel Management

### InvoiceBufferController (`/invoiceBuffer`)

| Method | Path | Description |
|--------|------|-------------|
| `PUT` | `/invoiceBuffer/save` | Save invoice buffer |
| `GET` | `/invoiceBuffer/findById/{id}` | Get invoice buffer by ID |
| `GET` | `/invoiceBuffer/findAll` | Get all invoice buffers |
| `GET` | `/invoiceBuffer/page` | Get invoice buffers (paginated) |
| `DELETE` | `/invoiceBuffer/delete/{id}` | Delete invoice buffer |
| `GET` | `/invoiceBuffer/xml-field-mapping/{id}` | Get XML field mapping |
| `PUT` | `/invoiceBuffer/erpSync/{id}` | Update ERP sync flag |
| `GET` | `/invoiceBuffer/stl/count` | Get STL counts |
| `GET` | `/invoiceBuffer/stageCount` | Get stage counts |

### ChannelConfigController (`/channelConfig`)

| Method | Path | Description |
|--------|------|-------------|
| `POST` | `/channelConfig/save` | Create channel configuration |
| `PUT` | `/channelConfig/{id}` | Update channel configuration |
| `GET` | `/channelConfig/findAll` | Get all channel configurations |
| `GET` | `/channelConfig/findById/{id}` | Get channel config by ID |
| `DELETE` | `/channelConfig/deleteById/{id}` | Delete channel config |
| `GET` | `/channelConfig/page` | Get channel configs (paginated) |
| `GET` | `/channelConfig/channelHeaderData` | Get channel header data |

### ChannelExecutionLogController (`/channelExecutionLog`)

| Method | Path | Description |
|--------|------|-------------|
| `GET` | `/channelExecutionLog/getAll/{channelId}` | Get execution logs for channel |

### ChannelLogController (`/channelLog`)

| Method | Path | Description |
|--------|------|-------------|
| `GET` | `/channelLog/getAllChannelLog/{channelExLogId}` | Get channel logs |

### ReadEmailController (`/readEmail`)

| Method | Path | Description |
|--------|------|-------------|
| `GET` | `/readEmail/{channelId}` | Read emails for channel |
| `GET` | `/readEmail/processAll` | Process all channels |
| `GET` | `/readEmail/update/initInvoice` | Update init invoices |
| `GET` | `/readEmail/update/initInvoice/{id}` | Update specific init invoice |
| `GET` | `/readEmail/update/newInvoice` | Update new invoices |
| `GET` | `/readEmail/update/ocrInvoice` | Update OCR invoices |
| `GET` | `/readEmail/test/{channelId}` | Test mail read |
| `POST` | `/readEmail/upload` | Upload document (multipart) |
| `GET` | `/readEmail/s1Ack` | Get S1 acknowledgments |
| `GET` | `/readEmail/updateOCRCompletedInvoices` | Update OCR completed invoices |
| `GET` | `/readEmail/trainInvoices` | Train invoices |
| `POST` | `/readEmail/submitDocument` | Submit document (multipart) |

## Admin Configuration

### ApplicationController (`/application`)

| Method | Path | Description |
|--------|------|-------------|
| `POST` | `/application` | Create application |
| `PUT` | `/application/{id}` | Update application |
| `GET` | `/application/page` | Get applications (paginated) |
| `GET` | `/application/{id}` | Get application by ID |
| `DELETE` | `/application/{id}` | Delete application |

### ApplicationLogController (`/application-log`)

| Method | Path | Description |
|--------|------|-------------|
| `GET` | `/application-log/page` | Get application logs (paginated) |

### CommonController (`/common`)

| Method | Path | Description |
|--------|------|-------------|
| `GET` | `/common/buildDownloadDocURL/{systemId}/{docId}` | Build document download URL |
| `GET` | `/common/channel/types` | Get channel types |
| `GET` | `/common/channel/authtype` | Get auth types |
| `GET` | `/common/channel/processortypes` | Get processor types |
| `GET` | `/common/channel/supported-filetypes` | Get supported file types |
| `GET` | `/common/channel/modetypes` | Get channel modes |
| `GET` | `/common/auth2type` | Get OAuth2 types |
| `GET` | `/common/ocrConfig/engineTypes` | Get OCR engine types |
| `PUT` | `/common/status/change/{id}` | Change invoice status |
| `PUT` | `/common/status/change` | Bulk status change |
| `GET` | `/common/getAllChannels` | Get all channels |
| `GET` | `/common/dashboardcount` | Get dashboard counts |
| `GET` | `/common/count` | Get email/channel counts |
| `GET` | `/common/alertforSite24` | Site24x7 health check |

### UserController (`/users`)

| Method | Path | Description |
|--------|------|-------------|
| `POST` | `/users` | Create user |
| `GET` | `/users/{id}` | Get user by ID |
| `GET` | `/users/page` | Get users (paginated) |
| `PUT` | `/users/{id}` | Update user |
| `DELETE` | `/users/{id}` | Delete user |
| `GET` | `/users/getAllRoles` | Get all roles |
| `PUT` | `/users/update/password` | Update password |

### MetaDataConfigController (`/metaDataConfig`)

| Method | Path | Description |
|--------|------|-------------|
| `POST` | `/metaDataConfig/create` | Create metadata config |
| `GET` | `/metaDataConfig/findAll` | Get all metadata configs |
| `GET` | `/metaDataConfig/findById/{id}` | Get config by ID |
| `DELETE` | `/metaDataConfig/delete/{id}` | Delete config |
| `GET` | `/metaDataConfig/page` | Get configs (paginated) |
| `PUT` | `/metaDataConfig/{id}` | Update config |
| `GET` | `/metaDataConfig/findByName/{name}` | Get config by name |
| `POST` | `/metaDataConfig/export` | Export configs |

### EmailClassificationConfigController (`/email/classification`)

| Method | Path | Description |
|--------|------|-------------|
| `POST` | `/email/classification/create` | Create email classification config |
| `PUT` | `/email/classification/{id}` | Update email classification config |
| `GET` | `/email/classification/{id}` | Get config by ID |
| `GET` | `/email/classification/findAll` | Get all configurations |
| `GET` | `/email/classification/page` | Get configs (paginated) |
| `DELETE` | `/email/classification/delete/{id}` | Delete configuration |

### EmailTemplatesController (`/email-templates`)

| Method | Path | Description |
|--------|------|-------------|
| `POST` | `/email-templates` | Create email template |
| `PUT` | `/email-templates/{id}` | Update email template |
| `GET` | `/email-templates/page` | Get templates (paginated) |
| `GET` | `/email-templates/getAll` | Get all templates |
| `GET` | `/email-templates/{id}` | Get template by ID |
| `GET` | `/email-templates/getAllEmailTemplateTypes` | Get template types |
| `DELETE` | `/email-templates/{id}` | Delete template |
| `POST` | `/email-templates/export` | Export templates |

### LicenseController (`/licenseConfig`)

| Method | Path | Description |
|--------|------|-------------|
| `POST` | `/licenseConfig/create` | Create license config |
| `PUT` | `/licenseConfig/{id}` | Update license config |
| `GET` | `/licenseConfig/{id}` | Get license config by ID |
| `DELETE` | `/licenseConfig/delete/{id}` | Delete license config |

### LogicalSystemController (`/logicalSystem`)

| Method | Path | Description |
|--------|------|-------------|
| `POST` | `/logicalSystem/save` | Create logical system |
| `GET` | `/logicalSystem/findAll` | Get all logical systems |
| `GET` | `/logicalSystem/{id}` | Get logical system by ID |
| `DELETE` | `/logicalSystem/{id}` | Delete logical system |
| `PUT` | `/logicalSystem/{id}` | Update logical system |

### RegionController (`/region`)

| Method | Path | Description |
|--------|------|-------------|
| `POST` | `/region/save` | Create region |
| `GET` | `/region/findAll` | Get all regions |
| `GET` | `/region/{id}` | Get region by ID |
| `DELETE` | `/region/{id}` | Delete region |
| `PUT` | `/region/{id}` | Update region |

### SmartStoreConfigurationController (`/smart-store-configuration`)

| Method | Path | Description |
|--------|------|-------------|
| `GET` | `/smart-store-configuration/{systemId}` | Get SmartStore config by system ID |
| `PUT` | `/smart-store-configuration/{systemId}` | Update SmartStore config |
| `POST` | `/smart-store-configuration/create/{systemId}` | Create SmartStore config |
| `DELETE` | `/smart-store-configuration/delete/{systemId}` | Delete SmartStore config |

### OAuthClientConfigController (`/oauth-client-config`)

| Method | Path | Description |
|--------|------|-------------|
| `POST` | `/oauth-client-config` | Create OAuth client config |
| `GET` | `/oauth-client-config/getAll` | Get all configs |
| `PUT` | `/oauth-client-config/{id}` | Update config |
| `DELETE` | `/oauth-client-config/{id}` | Delete config |
| `GET` | `/oauth-client-config/{id}` | Get config by ID |
| `GET` | `/oauth-client-config/getdetail` | Get config detail |

### SSOClientConfigController (`/ssoClientConfig`)

| Method | Path | Description |
|--------|------|-------------|
| `POST` | `/ssoClientConfig/save` | Create SSO config |
| `GET` | `/ssoClientConfig/findAll` | Get all SSO configs |
| `GET` | `/ssoClientConfig/{id}` | Get SSO config by ID |
| `DELETE` | `/ssoClientConfig/{id}` | Delete SSO config |
| `PUT` | `/ssoClientConfig/{id}` | Update SSO config |

### SKSystemConfigController (`/sk/systemConfig`)

| Method | Path | Description |
|--------|------|-------------|
| `PUT` | `/sk/systemConfig/save/{id}` | Save system config |
| `GET` | `/sk/systemConfig/findAll` | Get all system configs |
| `GET` | `/sk/systemConfig/{id}` | Get system config by ID |
| `DELETE` | `/sk/systemConfig/{id}` | Delete system config |

### AdminEmailConfigController (`/admin/emailConfig`)

| Method | Path | Description |
|--------|------|-------------|
| `POST` | `/admin/emailConfig/create` | Create email configuration |
| `PUT` | `/admin/emailConfig/{id}` | Update email configuration |
| `GET` | `/admin/emailConfig/{id}` | Get email configuration by ID |
| `DELETE` | `/admin/emailConfig/delete/{id}` | Delete email configuration |

### NotificationLogController (`/notificationLog`)

| Method | Path | Description |
|--------|------|-------------|
| `GET` | `/notificationLog/findAll` | Get all notification logs |

### SpringJobController (`/springJob`)

| Method | Path | Description |
|--------|------|-------------|
| `POST` | `/springJob/schedule` | Schedule a Spring job |
| `GET` | `/springJob/jobs` | Get all jobs |
| `GET` | `/springJob/logs/{jobName}` | Get job logs |

### WfConditionsController (`/wfConditions`)

| Method | Path | Description |
|--------|------|-------------|
| `POST` | `/wfConditions/create` | Create workflow condition |
| `PUT` | `/wfConditions/{id}` | Update condition |
| `GET` | `/wfConditions/{id}` | Get condition by ID |
| `GET` | `/wfConditions/findAll` | Get all conditions |
| `GET` | `/wfConditions/page` | Get conditions (paginated) |
| `DELETE` | `/wfConditions/delete/{id}` | Delete condition |

### WorkflowConfigController (`/wf`)

| Method | Path | Description |
|--------|------|-------------|
| `POST` | `/wf/create` | Create workflow config |
| `PUT` | `/wf/{id}` | Update config |
| `GET` | `/wf/{id}` | Get config by ID |
| `GET` | `/wf/findAll` | Get all configs |
| `GET` | `/wf/page/{classifierId}` | Get configs by classifier (paginated) |
| `DELETE` | `/wf/delete/{id}` | Delete config |

### DocIdRangeController (`/docIdRange`)

| Method | Path | Description |
|--------|------|-------------|
| `POST` | `/docIdRange/save` | Create doc ID range |
| `GET` | `/docIdRange/findAll` | Get all doc ID ranges |
| `GET` | `/docIdRange/{id}` | Get doc ID range by ID |
| `DELETE` | `/docIdRange/{id}` | Delete doc ID range |
| `PUT` | `/docIdRange/{id}` | Update doc ID range |

## ERP Integration

### ERPController (`/erp`)

| Method | Path | Description |
|--------|------|-------------|
| `GET` | `/erp/ERPSyncStatus/page` | Get ERP sync status (paginated) |
| `GET` | `/erp/ERPSyncData/{uuid}` | Get ERP sync data |
| `GET` | `/erp/getERPxml/{uuid}` | Download ERP XML |
| `GET` | `/erp/erpSyncXMLLike` | Get SAP logs |

### ERPDataController (`/erp`)

| Method | Path | Description |
|--------|------|-------------|
| `GET` | `/erp/sync-invoice` | Sync invoice to ERP (XML) |
| `POST` | `/erp/sync/ack` | ERP sync acknowledgment (XML) |
| `POST` | `/erp/generate-docId` | Generate document ID (XML) |
| `POST` | `/erp/generate/docIds` | Generate multiple doc IDs (XML) |
| `POST` | `/erp/syncVendor` | Sync vendor data |
| `POST` | `/erp/syncPo` | Sync purchase order data |

## Data Sync

### DataSyncController (`/data/sync`)

| Method | Path | Description |
|--------|------|-------------|
| `GET` | `/data/sync/getAllChannels` | Get all channels for sync |
| `GET` | `/data/sync/invoiceBuffer/page` | Get invoice buffers (paginated) |
| `GET` | `/data/sync/stl/count` | Get STL counts |
| `GET` | `/data/sync/getToken` | Get sync token |
| `GET` | `/data/sync/socrProcess` | Trigger SOCR processing |
| `GET` | `/data/sync/ocrXml/{requestId}` | Get OCR XML by request ID |

## Logging & Monitoring

### ExceptionLogController (`/exception-log`)

| Method | Path | Description |
|--------|------|-------------|
| `GET` | `/exception-log/exceptionLog` | Get exception logs (paginated) |
| `GET` | `/exception-log/exceptionLog/{txId}` | Get exception detail |
| `DELETE` | `/exception-log/deleteAll` | Delete all exception logs |
| `PUT` | `/exception-log/resolver/{txId}` | Resolve exception |

### AlertLogController (`/alertLog`)

| Method | Path | Description |
|--------|------|-------------|
| `GET` | `/alertLog/getAll` | Get all alert logs (paginated) |
| `POST` | `/alertLog/{id}` | Resolve alert |
| `GET` | `/alertLog/count` | Get alert count |

### DocIdLogController (`/docIdLog`)

| Method | Path | Description |
|--------|------|-------------|
| `GET` | `/docIdLog/page` | Get doc ID logs (paginated) |
| `DELETE` | `/docIdLog/deleteAll` | Delete all doc ID logs |

### LLMLogsController (`/llmLogs`)

| Method | Path | Description |
|--------|------|-------------|
| `GET` | `/llmLogs/{requestId}` | Get LLM logs by request ID |

### OCRRequestDataExceptionLogController (`/ocrRequestDataExceptionLog`)

| Method | Path | Description |
|--------|------|-------------|
| `GET` | `/ocrRequestDataExceptionLog/{requestId}` | Get OCR exception logs by request |

## Azure OpenAI

### AzureConfigController (`/api/configs`)

| Method | Path | Description |
|--------|------|-------------|
| `POST` | `/api/configs` | Create Azure config |
| `PUT` | `/api/configs/{id}` | Update config |
| `GET` | `/api/configs/{id}` | Get config by ID |
| `GET` | `/api/configs` | Get all configs |
| `DELETE` | `/api/configs/{id}` | Delete config |

### AzureOpenAiController (`/api/openai`)

| Method | Path | Description |
|--------|------|-------------|
| `POST` | `/api/openai/embeddings` | Generate embeddings |

### RfpAiPromptConfigController (`/api/rfp-prompt`)

| Method | Path | Description |
|--------|------|-------------|
| `POST` | `/api/rfp-prompt` | Create RFP prompt config |
| `PUT` | `/api/rfp-prompt/{id}` | Update config |
| `GET` | `/api/rfp-prompt/{id}` | Get config by ID |
| `GET` | `/api/rfp-prompt` | Get all configs |
| `DELETE` | `/api/rfp-prompt/{id}` | Delete config |

## AI Criteria

### AICriteriaController (`/aiCriteria`)

| Method | Path | Description |
|--------|------|-------------|
| `GET` | `/aiCriteria/{id}` | Get AI criteria by ID |
| `PUT` | `/aiCriteria/{id}` | Save or update AI criteria |

## Data Migration

### DataMigrationController (`/migrate`)

| Method | Path | Description |
|--------|------|-------------|
| `GET` | `/migrate/start` | Start data migration |
| `GET` | `/migrate/location` | Migrate location data |
| `GET` | `/migrate/train/vendor/{supplierId}` | Train vendor model |

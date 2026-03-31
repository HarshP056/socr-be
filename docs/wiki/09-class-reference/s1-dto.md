# Package: `com.smartdocs.s1.dto`

**Classes:** 11

## Class Index

| # | Class | Type | Methods | Dependencies | Fields |
|---|-------|------|---------|-------------|--------|
| 1 | [`BusinessRule`](#businessrule) | class | 30 | 0 | 17 |
| 2 | [`BusinessRules`](#businessrules) | class | 18 | 0 | 9 |
| 3 | [`BusinessRulesActivities`](#businessrulesactivities) | class | 8 | 0 | 4 |
| 4 | [`BusinessRulesConfiguration`](#businessrulesconfiguration) | class | 9 | 0 | 4 |
| 5 | [`CustomRoles`](#customroles) | class | 6 | 0 | 3 |
| 6 | [`DiverseBusinessStatus`](#diversebusinessstatus) | class | 0 | 0 | 10 |
| 7 | [`HesqManagement`](#hesqmanagement) | class | 0 | 0 | 18 |
| 8 | [`PurchasingOrgDetail`](#purchasingorgdetail) | class | 0 | 0 | 2 |
| 9 | [`Rating`](#rating) | class | 0 | 0 | 3 |
| 10 | [`StageActivities`](#stageactivities) | class | 12 | 0 | 6 |
| 11 | [`WFStage`](#wfstage) | class | 30 | 0 | 25 |

---

## Class Details

### BusinessRule

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `ruleId` |
| `String` | `title` |
| `String` | `description` |
| `String` | `dataObject` |
| `String` | `version` |
| `String` | `type` |
| `String` | `predefinedFunction` |
| `boolean` | `ktSynch` |
| `Boolean` | `erpOnly` |
| `String` | `code` |
| `ZonedDateTime` | `lastUpdated` |
| `String` | `lastUpdatedBy` |
| `Boolean` | `passed` |
| `String` | `conditionalObject` |
| `String` | `conditionalExpression` |
| `String` | `category` |
| `boolean` | `clearableException` |

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `String` | `getRuleId` | `-` |
| `void` | `setRuleId` | `String ruleId` |
| `String` | `getTitle` | `-` |
| `void` | `setTitle` | `String title` |
| `String` | `getDescription` | `-` |
| `void` | `setDescription` | `String description` |
| `String` | `getDataObject` | `-` |
| `void` | `setDataObject` | `String dataObject` |
| `String` | `getVersion` | `-` |
| `void` | `setVersion` | `String version` |
| `String` | `getType` | `-` |
| `void` | `setType` | `String type` |
| `String` | `getPredefinedFunction` | `-` |
| `void` | `setPredefinedFunction` | `String predefinedFunction` |
| `boolean` | `isKtSynch` | `-` |
| `void` | `setKtSynch` | `boolean ktSynch` |
| `Boolean` | `getErpOnly` | `-` |
| `void` | `setErpOnly` | `Boolean erpOnly` |
| `String` | `getCode` | `-` |
| `void` | `setCode` | `String code` |
| `ZonedDateTime` | `getLastUpdated` | `-` |
| `void` | `setLastUpdated` | `ZonedDateTime lastUpdated` |
| `String` | `getLastUpdatedBy` | `-` |
| `void` | `setLastUpdatedBy` | `String lastUpdatedBy` |
| `Boolean` | `getPassed` | `-` |
| `void` | `setPassed` | `Boolean passed` |
| `String` | `getConditionalObject` | `-` |
| `void` | `setConditionalObject` | `String conditionalObject` |
| `String` | `getConditionalExpression` | `-` |
| `void` | `setConditionalExpression` | `String conditionalExpression` |

---

### BusinessRules

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `ruleId` |
| `String` | `exception` |
| `String` | `index` |
| `String` | `agentId` |
| `boolean` | `enabled` |
| `String` | `errorMessage` |
| `boolean` | `clearableException` |
| `List<BusinessRulesActivities>` | `activities` |
| `BusinessRulesConfiguration` | `config` |

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `boolean` | `isEnabled` | `-` |
| `void` | `setEnabled` | `boolean enabled` |
| `String` | `getRuleId` | `-` |
| `void` | `setRuleId` | `String ruleId` |
| `String` | `getException` | `-` |
| `void` | `setException` | `String exception` |
| `String` | `getIndex` | `-` |
| `void` | `setIndex` | `String index` |
| `String` | `getAgentId` | `-` |
| `void` | `setAgentId` | `String agentId` |
| `List<BusinessRulesActivities>` | `getActivities` | `-` |
| `void` | `setActivities` | `List<BusinessRulesActivities> activities` |
| `BusinessRulesConfiguration` | `getConfig` | `-` |
| `void` | `setConfig` | `BusinessRulesConfiguration config` |
| `String` | `getErrorMessage` | `-` |
| `void` | `setErrorMessage` | `String errorMessage` |
| `boolean` | `isClearableException` | `-` |
| `void` | `setClearableException` | `boolean clearableException` |

---

### BusinessRulesActivities

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `code` |
| `String` | `name` |
| `String` | `uiClass` |
| `String` | `displayName` |

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `String` | `getCode` | `-` |
| `void` | `setCode` | `String code` |
| `String` | `getName` | `-` |
| `void` | `setName` | `String name` |
| `String` | `getUiClass` | `-` |
| `void` | `setUiClass` | `String uiClass` |
| `String` | `getDisplayName` | `-` |
| `void` | `setDisplayName` | `String displayName` |

---

### BusinessRulesConfiguration

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `boolean` | `editable` |
| `String` | `tab` |
| `boolean` | `stl` |
| `boolean` | `sendEmail` |

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `boolean` | `isEditable` | `-` |
| `void` | `setEditable` | `boolean editable` |
| `void` | `setIsEditable` | `boolean editable` |
| `String` | `getTab` | `-` |
| `void` | `setTab` | `String tab` |
| `boolean` | `isStl` | `-` |
| `boolean` | `isSendEmail` | `-` |
| `void` | `setStl` | `boolean stl` |
| `void` | `setSendEmail` | `boolean sendEmail` |

---

### CustomRoles

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `systemId` |
| `String` | `supplierId` |
| `List<String>` | `roles` |

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `String` | `getSupplierId` | `-` |
| `void` | `setSupplierId` | `String supplierId` |
| `List<String>` | `getRoles` | `-` |
| `void` | `setRoles` | `List<String> roles` |
| `String` | `getSystemId` | `-` |
| `void` | `setSystemId` | `String systemId` |

---

### DiverseBusinessStatus

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `Boolean` | `isMinorityBusinessEnterprise` |
| `Long` | `minorityBusinessEnterpriseDate` |
| `Boolean` | `isWomenBusinessEnterprise` |
| `Long` | `womenBusinessEnterpriseDate` |
| `Boolean` | `isSmallBusinessEnterprise` |
| `Long` | `smallBusinessEnterpriseDate` |
| `Boolean` | `isVeteranBusinessEnterprise` |
| `Long` | `veteranBusinessEnterpriseDate` |
| `Boolean` | `isServiceBusinessEnterprise` |
| `Long` | `serviceBusinessEnterpriseDate` |

---

### HesqManagement

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `boolean` | `integratedMangamentSystem` |
| `boolean` | `hseqIsoCertified` |
| `boolean` | `hsePolicy` |
| `boolean` | `fatality` |
| `boolean` | `lostTimeInjury` |
| `boolean` | `restrictedWorkCase` |
| `boolean` | `medicalTreatmentCase` |
| `boolean` | `environmentalImpactIncident` |
| `boolean` | `assetDamage` |
| `boolean` | `legalIncidentProcess` |
| `String` | `legalIncidentProcessName` |
| `boolean` | `departmentSafetyMangement` |
| `String` | `departmentSafetyMangementName` |
| `boolean` | `healthImpactSystem` |
| `String` | `healthImpactSystemName` |
| `boolean` | `asbestosFreeCertificate` |
| `String` | `isoCertifiedDes` |
| `String` | `freeCertificateDesc` |

---

### PurchasingOrgDetail

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `purchaseOrg` |
| `String` | `purchaseOrgDesc` |

---

### Rating

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `int` | `score` |
| `String` | `lable` |
| `int` | `upTo` |

---

### StageActivities

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `code` |
| `String` | `name` |
| `String` | `uiClass` |
| `String` | `scope` |
| `boolean` | `commentRequired` |
| `String` | `displayName` |

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `String` | `getCode` | `-` |
| `void` | `setCode` | `String code` |
| `String` | `getName` | `-` |
| `void` | `setName` | `String name` |
| `String` | `getUiClass` | `-` |
| `void` | `setUiClass` | `String uiClass` |
| `boolean` | `isCommentRequired` | `-` |
| `void` | `setCommentRequired` | `boolean commentRequired` |
| `String` | `getScope` | `-` |
| `void` | `setScope` | `String scope` |
| `String` | `getDisplayName` | `-` |
| `void` | `setDisplayName` | `String displayName` |

---

### WFStage

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `stageName` |
| `int` | `sequence` |
| `int` | `stageNumber` |
| `String` | `internalStatus` |
| `String` | `externalStatus` |
| `String` | `stageType` |
| `String` | `comment` |
| `String` | `scope` |
| `List<StageActivities>` | `activities` |
| `List<BusinessRule>` | `businessRules` |
| `String` | `agent` |
| `boolean` | `erpStl` |
| `boolean` | `portalStl` |
| `String` | `exception` |
| `String` | `errorMessage` |
| `boolean` | `clearableStage` |
| `boolean` | `sendEmail` |
| `String` | `stlTab` |
| `String` | `ruleId` |
| `boolean` | `stageCleared` |
| `boolean` | `editable` |
| `boolean` | `conditional` |
| `String` | `conditionalObject` |
| `String` | `conditionalExpression` |
| `String` | `formTab` |

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `String` | `getStageName` | `-` |
| `void` | `setStageName` | `String stageName` |
| `int` | `getSequence` | `-` |
| `void` | `setSequence` | `int sequence` |
| `int` | `getStageNumber` | `-` |
| `void` | `setStageNumber` | `int stageNumber` |
| `String` | `getInternalStatus` | `-` |
| `void` | `setInternalStatus` | `String internalStatus` |
| `String` | `getExternalStatus` | `-` |
| `void` | `setExternalStatus` | `String externalStatus` |
| `String` | `getStageType` | `-` |
| `void` | `setStageType` | `String stageType` |
| `String` | `getComment` | `-` |
| `void` | `setComment` | `String comment` |
| `String` | `getScope` | `-` |
| `void` | `setScope` | `String scope` |
| `List<StageActivities>` | `getActivities` | `-` |
| `void` | `setActivities` | `List<StageActivities> activities` |
| `List<BusinessRule>` | `getBusinessRules` | `-` |
| `void` | `setBusinessRules` | `List<BusinessRule> businessRules` |
| `String` | `getAgent` | `-` |
| `void` | `setAgent` | `String agent` |
| `boolean` | `isErpStl` | `-` |
| `void` | `setErpStl` | `boolean erpStl` |
| `boolean` | `isPortalStl` | `-` |
| `void` | `setPortalStl` | `boolean portalStl` |
| `String` | `getException` | `-` |
| `void` | `setException` | `String exception` |
| `String` | `getErrorMessage` | `-` |
| `void` | `setErrorMessage` | `String errorMessage` |

---

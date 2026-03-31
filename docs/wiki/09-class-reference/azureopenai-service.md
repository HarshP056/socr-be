# Package: `com.smartdocs.azureopenai.service`

_Azure OpenAI service layer_

**Classes:** 3

## Class Index

| # | Class | Type | Methods | Dependencies | Fields |
|---|-------|------|---------|-------------|--------|
| 1 | [`AzureConfigService`](#azureconfigservice) | class | 6 | 0 | 0 |
| 2 | [`AzureOpenAiService`](#azureopenaiservice) | class | 2 | 0 | 0 |
| 3 | [`RfpAiPromptConfigService`](#rfpaipromptconfigservice) | class | 5 | 0 | 0 |

---

## Class Details

### AzureConfigService

**Type:** `class`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `JsonResponse` | `createConfig` | `ConfigDTO configDTO` |
| `JsonResponse` | `updateConfig` | `String id, ConfigDTO configDTO` |
| `JsonResponse` | `getConfigById` | `String id` |
| `List<AzureConfig>` | `getAllConfigs` | `-` |
| `Optional<AzureConfig>` | `getConfigByName` | `String name` |
| `JsonResponse` | `deleteConfig` | `String id` |

---

### AzureOpenAiService

**Type:** `class`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `CompletionResponseDTO` | `generateCompletion` | `String configName, CompletionRequestDTO completionRequestDTO` |
| `EmbeddingResponseDTO` | `generateEmbedding` | `String configName, String input` |

---

### RfpAiPromptConfigService

**Type:** `class`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `JsonResponse` | `createConfig` | `RfpAiPromptConfigDto configDto` |
| `JsonResponse` | `updateConfig` | `String id, RfpAiPromptConfigDto configDto` |
| `JsonResponse` | `getConfigById` | `String id` |
| `List<RfpAiPromptConfig>` | `getAllConfigs` | `-` |
| `JsonResponse` | `deleteConfig` | `String id` |

---

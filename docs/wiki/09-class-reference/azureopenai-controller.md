# Package: `com.smartdocs.azureopenai.controller`

_Azure OpenAI REST controllers_

**Classes:** 3

## Class Index

| # | Class | Type | Methods | Dependencies | Fields |
|---|-------|------|---------|-------------|--------|
| 1 | [`AzureConfigController`](#azureconfigcontroller) | class | 5 | 0 | 0 |
| 2 | [`AzureOpenAiController`](#azureopenaicontroller) | class | 1 | 0 | 0 |
| 3 | [`RfpAiPromptConfigController`](#rfpaipromptconfigcontroller) | class | 5 | 0 | 0 |

---

## Class Details

### AzureConfigController

**Type:** `class`

**REST Endpoints:**

| Method | Path |
|--------|------|
| `RequestMapping` | `"/api/configs"` |
| `PutMapping` | `"/{id}"` |
| `GetMapping` | `"/{id}"` |
| `DeleteMapping` | `"/{id}"` |

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `JsonResponse` | `createConfig` | `@RequestBody ConfigDTO configDTO` |
| `JsonResponse` | `updateConfig` | `@PathVariable(value = "id"` |
| `JsonResponse` | `getConfigById` | `@PathVariable(value = "id"` |
| `List<AzureConfig>` | `getAllConfigs` | `-` |
| `JsonResponse` | `deleteConfig` | `@PathVariable(value = "id"` |

---

### AzureOpenAiController

**Type:** `class`

**REST Endpoints:**

| Method | Path |
|--------|------|
| `RequestMapping` | `"/api/openai"` |
| `PostMapping` | `"/embeddings"` |

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `ResponseEntity<EmbeddingResponseDTO>` | `generateEmbedding` | `@RequestParam String configName,    @RequestBody EmbeddingInputDTO inputDTO` |

---

### RfpAiPromptConfigController

**Type:** `class`

**REST Endpoints:**

| Method | Path |
|--------|------|
| `RequestMapping` | `"/api/rfp-prompt"` |
| `PutMapping` | `"/{id}"` |
| `GetMapping` | `"/{id}"` |
| `DeleteMapping` | `"/{id}"` |

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `JsonResponse` | `createConfig` | `@RequestBody RfpAiPromptConfigDto configDto` |
| `JsonResponse` | `updateConfig` | `@PathVariable String id,    @RequestBody RfpAiPromptConfigDto configDto` |
| `JsonResponse` | `getConfigById` | `@PathVariable String id` |
| `List<RfpAiPromptConfig>` | `getAllConfigs` | `-` |
| `JsonResponse` | `deleteConfig` | `@PathVariable String id` |

---

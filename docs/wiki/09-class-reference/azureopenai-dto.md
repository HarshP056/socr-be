# Package: `com.smartdocs.azureopenai.dto`

_Azure OpenAI data transfer objects_

**Classes:** 7

## Class Index

| # | Class | Type | Methods | Dependencies | Fields |
|---|-------|------|---------|-------------|--------|
| 1 | [`CompletionRequestDTO`](#completionrequestdto) | class | 0 | 0 | 6 |
| 2 | [`CompletionResponseDTO`](#completionresponsedto) | class | 0 | 0 | 29 |
| 3 | [`ConfigDTO`](#configdto) | class | 0 | 0 | 4 |
| 4 | [`EmbeddingInputDTO`](#embeddinginputdto) | class | 0 | 0 | 1 |
| 5 | [`EmbeddingRequestDTO`](#embeddingrequestdto) | class | 0 | 0 | 1 |
| 6 | [`EmbeddingResponseDTO`](#embeddingresponsedto) | class | 0 | 0 | 9 |
| 7 | [`RfpAiPromptConfigDto`](#rfpaipromptconfigdto) | class | 0 | 0 | 5 |

---

## Class Details

### CompletionRequestDTO

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `List<Message>` | `messages` |
| `double` | `temperature` |
| `ResponseFormat` | `response_format` |
| `String` | `role` |
| `String` | `content` |
| `String` | `type` |

---

### CompletionResponseDTO

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `List<Choice>` | `choices` |
| `long` | `created` |
| `String` | `id` |
| `String` | `model` |
| `String` | `object` |
| `List<PromptFilterResult>` | `prompt_filter_results` |
| `String` | `system_fingerprint` |
| `Usage` | `usage` |
| `ContentFilterResults` | `content_filter_results` |
| `String` | `finish_reason` |
| `int` | `index` |
| `Object` | `logprobs` |
| `Message` | `message` |
| `FilterResult` | `hate` |
| `FilterResult` | `protected_material_code` |
| `FilterResult` | `protected_material_text` |
| `FilterResult` | `self_harm` |
| `FilterResult` | `sexual` |
| `FilterResult` | `violence` |
| `String` | `content` |
| `String` | `role` |
| `boolean` | `filtered` |
| `String` | `severity` |
| `boolean` | `detected` |
| `int` | `prompt_index` |
| `Choice.ContentFilterResults` | `content_filter_results` |
| `int` | `completion_tokens` |
| `int` | `prompt_tokens` |
| `int` | `total_tokens` |

---

### ConfigDTO

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `name` |
| `String` | `apiKey` |
| `String` | `endpoint` |
| `String` | `apiVersion` |

---

### EmbeddingInputDTO

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `input` |

---

### EmbeddingRequestDTO

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `List<String>` | `input` |

---

### EmbeddingResponseDTO

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `object` |
| `List<EmbeddingData>` | `data` |
| `String` | `model` |
| `Usage` | `usage` |
| `String` | `object` |
| `int` | `index` |
| `List<Double>` | `embedding` |
| `int` | `prompt_tokens` |
| `int` | `total_tokens` |

---

### RfpAiPromptConfigDto

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `name` |
| `double` | `temperature` |
| `int` | `maxTokens` |
| `String` | `responseFormat` |
| `String` | `role` |

---

# Package: `com.smartdocs.dto.openai`

_OpenAI-specific DTOs for AI responses_

**Classes:** 7

## Class Index

| # | Class | Type | Methods | Dependencies | Fields |
|---|-------|------|---------|-------------|--------|
| 1 | [`GRData`](#grdata) | class | 1 | 0 | 5 |
| 2 | [`LineItem`](#lineitem) | class | 0 | 0 | 7 |
| 3 | [`LineItems`](#lineitems) | class | 1 | 0 | 9 |
| 4 | [`LineItemsWrapper`](#lineitemswrapper) | class | 0 | 0 | 1 |
| 5 | [`MatchedGR`](#matchedgr) | class | 1 | 0 | 3 |
| 6 | [`MatchedGRItems`](#matchedgritems) | class | 1 | 0 | 1 |
| 7 | [`MatchedItems`](#matcheditems) | class | 1 | 0 | 1 |

---

## Class Details

### GRData

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `invLineId` |
| `String` | `poItem` |
| `String` | `matchType` |
| `List<MatchedGR>` | `matchedGRs` |
| `String` | `matchFailureReason` |

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `String` | `toString` | `-` |

---

### LineItem

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `amount` |
| `String` | `description` |
| `String` | `quantity` |
| `String` | `unit` |
| `String` | `unitPrice` |
| `String` | `glAccount` |
| `String` | `costCenter` |

---

### LineItems

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `amount` |
| `String` | `description` |
| `String` | `quantity` |
| `String` | `unit` |
| `String` | `unitPrice` |
| `String` | `poItem` |
| `String` | `poNo` |
| `String` | `grNo` |
| `String` | `grLine` |

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `String` | `toString` | `-` |

---

### LineItemsWrapper

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `List<LineItem>` | `lineItems` |

---

### MatchedGR

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `grNo` |
| `String` | `grItemNo` |
| `double` | `qty` |

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `String` | `toString` | `-` |

---

### MatchedGRItems

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `List<GRData>` | `matches` |

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `String` | `toString` | `-` |

---

### MatchedItems

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `List<LineItems>` | `lineItems` |

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `String` | `toString` | `-` |

---

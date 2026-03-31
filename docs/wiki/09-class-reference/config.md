# Package: `com.smartdocs.config`

_Spring configuration classes (security, web, scheduling)_

**Classes:** 5

## Class Index

| # | Class | Type | Methods | Dependencies | Fields |
|---|-------|------|---------|-------------|--------|
| 1 | [`CappedCollectionConfig`](#cappedcollectionconfig) | class | 1 | 1 | 2 |
| 2 | [`MdcFilter`](#mdcfilter) | class | 1 | 0 | 0 |
| 3 | [`OpenApiConfig`](#openapiconfig) | class | 0 | 0 | 0 |
| 4 | [`RestTemplateConfig`](#resttemplateconfig) | class | 0 | 0 | 0 |
| 5 | [`WebSecurityConfig`](#websecurityconfig) | class | 1 | 0 | 0 |

---

## Class Details

### CappedCollectionConfig

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `MongoTemplate` | `socrMongoTemplate` |
| `String` | `socrDb` |

**Dependencies (Injected):**

- `MongoTemplate` -> `socrMongoTemplate`

**Configuration Values:**

- `{'key': '${spring.data.mongodb.socr.database}', 'field': 'socrDb'}`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `void` | `initCappedCollections` | `-` |

---

### MdcFilter

**Type:** `class` | **Extends:** `HttpFilter`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `void` | `doFilter` | `HttpServletRequest request, HttpServletResponse response, FilterChain filterChain` |

---

### OpenApiConfig

**Type:** `class`

---

### RestTemplateConfig

**Type:** `class`

---

### WebSecurityConfig

**Type:** `class`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `SecurityFilterChain` | `securityFilterChain` | `HttpSecurity http` |

---

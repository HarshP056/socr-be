# Package: `com.smartdocs.mongo`

_MongoDB configuration and utilities_

**Classes:** 6

## Class Index

| # | Class | Type | Methods | Dependencies | Fields |
|---|-------|------|---------|-------------|--------|
| 1 | [`AdminEmailConfig`](#adminemailconfig) | class | 0 | 0 | 3 |
| 2 | [`FailedFileLogs`](#failedfilelogs) | class | 0 | 0 | 4 |
| 3 | [`MongoDBConfigurator`](#mongodbconfigurator) | class | 3 | 0 | 0 |
| 4 | [`S1_MongoConfiguration`](#s1_mongoconfiguration) | class | 0 | 0 | 0 |
| 5 | [`SOCR_MongoConfiguration`](#socr_mongoconfiguration) | class | 1 | 0 | 1 |
| 6 | [`Site24By7`](#site24by7) | class | 0 | 0 | 4 |

---

## Class Details

### AdminEmailConfig

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `id` |
| `String` | `username` |
| `String` | `password` |

---

### FailedFileLogs

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `id` |
| `String` | `fileName` |
| `ZonedDateTime` | `createdDate` |
| `String` | `note` |

---

### MongoDBConfigurator

**Type:** `class`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `ZonedDateTime` | `convert` | `Date source` |
| `Date` | `convert` | `ZonedDateTime source` |
| `ZonedDateTime` | `ofInstant` | `Instant instant, ZoneId systemDefault` |

---

### S1_MongoConfiguration

**Type:** `class`

---

### SOCR_MongoConfiguration

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `connectionstring` |

**Configuration Values:**

- `{'key': '${spring.data.mongodb.socr.uri}', 'field': 'connectionstring'}`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `MongoClient` | `mongoClient` | `-` |

---

### Site24By7

**Type:** `class`

**MongoDB Collection:** `site24By7`

**Fields:**

| Type | Name |
|------|------|
| `String` | `id` |
| `ZonedDateTime` | `lastExecutedDate` |
| `ZonedDateTime` | `nextExecutedDate` |
| `String` | `pattern` |

---

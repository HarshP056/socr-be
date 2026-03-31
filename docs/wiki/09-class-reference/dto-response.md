# Package: `com.smartdocs.dto.response`

_API response wrapper DTOs_

**Classes:** 5

## Class Index

| # | Class | Type | Methods | Dependencies | Fields |
|---|-------|------|---------|-------------|--------|
| 1 | [`JsonData`](#jsondata) | class | 0 | 0 | 7 |
| 2 | [`JsonResponse`](#jsonresponse) | class | 1 | 0 | 6 |
| 3 | [`JwtResponse`](#jwtresponse) | class | 0 | 0 | 4 |
| 4 | [`OCRConfigResponse`](#ocrconfigresponse) | interface | 0 | 0 | 0 |
| 5 | [`OCRFieldResponse`](#ocrfieldresponse) | interface | 0 | 0 | 0 |

---

## Class Details

### JsonData

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `type` |
| `String` | `xmlField` |
| `String` | `dataField` |
| `String` | `ddProcess` |
| `String` | `dateFormat` |
| `String` | `category` |
| `String` | `erp` |

---

### JsonResponse

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `HttpStatus` | `httpStatus` |
| `Object` | `result` |
| `String` | `status` |
| `String` | `message` |
| `long` | `count` |
| `String` | `statusCode` |

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `String` | `toString` | `-` |

---

### JwtResponse

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `token` |
| `String` | `type` |
| `String` | `loginType` |
| `UserPrincipal` | `user` |

---

### OCRConfigResponse

**Type:** `interface`

---

### OCRFieldResponse

**Type:** `interface`

---

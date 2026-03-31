# Package: `com.smartdocs.exception`

_Custom exception classes and handlers_

**Classes:** 2

## Class Index

| # | Class | Type | Methods | Dependencies | Fields |
|---|-------|------|---------|-------------|--------|
| 1 | [`CustomExceptionHandler`](#customexceptionhandler) | class | 8 | 1 | 1 |
| 2 | [`ResourceNotFoundException`](#resourcenotfoundexception) | class | 0 | 0 | 0 |

---

## Class Details

### CustomExceptionHandler

**Type:** `class` | **Extends:** `ResponseEntityExceptionHandler`

**Fields:**

| Type | Name |
|------|------|
| `ExceptionLogService` | `exceptionLogService` |

**Dependencies (Injected):**

- `ExceptionLogService` -> `exceptionLogService`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `ResponseEntity<Object>` | `handleHttpMessageNotReadable` | `HttpMessageNotReadableException ex,    HttpHeaders headers, HttpStatus status, WebRequest request` |
| `ResponseEntity<JsonResponse>` | `handleDataAccessResourceFailureException` | `DataAccessResourceFailureException ex, WebRequest request` |
| `ResponseEntity<JsonResponse>` | `handleNullPointerException` | `NullPointerException ex, WebRequest request` |
| `ResponseEntity<JsonResponse>` | `badCredentialsException` | `BadCredentialsException ex, WebRequest request` |
| `ResponseEntity<JsonResponse>` | `accessDeniedException` | `AccessDeniedException ex, WebRequest request` |
| `ResponseEntity<JsonResponse>` | `internalAuthenticationServiceException` | `InternalAuthenticationServiceException ex, WebRequest request` |
| `ResponseEntity<JsonResponse>` | `handleException1` | `Exception ex, WebRequest request` |
| `String` | `addLog` | `String errorCode, Exception ex, WebRequest request` |

---

### ResourceNotFoundException

**Type:** `class` | **Extends:** `RuntimeException`

---

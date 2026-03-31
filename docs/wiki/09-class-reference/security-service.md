# Package: `com.smartdocs.security.service`

_Security user details service_

**Classes:** 5

## Class Index

| # | Class | Type | Methods | Dependencies | Fields |
|---|-------|------|---------|-------------|--------|
| 1 | [`CustomAuthorityDeserializer`](#customauthoritydeserializer) | class | 1 | 0 | 0 |
| 2 | [`GoogleHttpHelper`](#googlehttphelper) | class | 1 | 4 | 4 |
| 3 | [`SendingMailThroughSMTPServer`](#sendingmailthroughsmtpserver) | class | 0 | 0 | 0 |
| 4 | [`UserDetailsServiceImpl`](#userdetailsserviceimpl) | class | 2 | 1 | 1 |
| 5 | [`UserPrincipal`](#userprincipal) | class | 25 | 0 | 10 |

---

## Class Details

### CustomAuthorityDeserializer

**Type:** `class` | **Extends:** `JsonDeserializer`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `Object` | `deserialize` | `JsonParser jp, DeserializationContext ctxt` |

---

### GoogleHttpHelper

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `UserService` | `userService` |
| `UserRepository` | `userRepository` |
| `JwtProvider` | `jwtProvider` |
| `ApplicationLogRepository` | `authLogRepository` |

**Dependencies (Injected):**

- `UserService` -> `userService`
- `UserRepository` -> `userRepository`
- `JwtProvider` -> `jwtProvider`
- `ApplicationLogRepository` -> `authLogRepository`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `ResponseEntity<JsonResponse>` | `getAccessToken` | `String callback, String authCode, SSOClientConfig googleSso` |

---

### SendingMailThroughSMTPServer

**Type:** `class`

---

### UserDetailsServiceImpl

**Type:** `class` | **Implements:** `UserDetailsService`

**Fields:**

| Type | Name |
|------|------|
| `UserRepository` | `userRepository` |

**Dependencies (Injected):**

- `UserRepository` -> `userRepository`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `boolean` | `logoutDeleteToken` | `String app, String email` |
| `UserDetails` | `loadUserByUsername` | `String username` |

---

### UserPrincipal

**Type:** `class` | **Implements:** `UserDetails`

**Fields:**

| Type | Name |
|------|------|
| `String` | `id` |
| `String` | `name` |
| `String` | `email` |
| `String` | `role` |
| `String` | `password` |
| `Collection<? extends SimpleGrantedAuthority>` | `authorities` |
| `String` | `dateformate` |
| `String` | `dateAndTimeFormate` |
| `List<String>` | `channel` |
| `List<String>` | `ocrProject` |

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `String` | `getDateformate` | `-` |
| `void` | `setDateformate` | `String dateformate` |
| `String` | `getDateAndTimeFormate` | `-` |
| `void` | `setDateAndTimeFormate` | `String dateAndTimeFormate` |
| `String` | `getId` | `-` |
| `String` | `getName` | `-` |
| `String` | `getEmail` | `-` |
| `String` | `getUsername` | `-` |
| `String` | `getPassword` | `-` |
| `boolean` | `isAccountNonExpired` | `-` |
| `boolean` | `isAccountNonLocked` | `-` |
| `boolean` | `isCredentialsNonExpired` | `-` |
| `boolean` | `isEnabled` | `-` |
| `boolean` | `equals` | `Object o` |
| `int` | `hashCode` | `-` |
| `String` | `getRole` | `-` |
| `boolean` | `isSuperAdmin` | `-` |
| `boolean` | `isSystemAdmin` | `-` |
| `boolean` | `isBusinessAdmin` | `-` |
| `boolean` | `isCompanyUser` | `-` |
| `UserPrincipal` | `build` | `User user` |
| `List<String>` | `getChannel` | `-` |
| `void` | `setChannel` | `List<String> channel` |
| `List<String>` | `getOcrProject` | `-` |
| `void` | `setOcrProject` | `List<String> ocrProject` |

---

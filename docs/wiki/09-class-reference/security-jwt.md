# Package: `com.smartdocs.security.jwt`

_JWT token generation and validation_

**Classes:** 4

## Class Index

| # | Class | Type | Methods | Dependencies | Fields |
|---|-------|------|---------|-------------|--------|
| 1 | [`JwtAuthEntryPoint`](#jwtauthentrypoint) | class | 1 | 0 | 0 |
| 2 | [`JwtAuthTokenFilter`](#jwtauthtokenfilter) | class | 1 | 3 | 4 |
| 3 | [`JwtProvider`](#jwtprovider) | class | 4 | 0 | 2 |
| 4 | [`RestAccessDeniedHandler`](#restaccessdeniedhandler) | class | 1 | 0 | 0 |

---

## Class Details

### JwtAuthEntryPoint

**Type:** `class` | **Implements:** `AuthenticationEntryPoint`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `void` | `commence` | `HttpServletRequest request,                          HttpServletResponse response,                          AuthenticationException e` |

---

### JwtAuthTokenFilter

**Type:** `class` | **Extends:** `OncePerRequestFilter`

**Fields:**

| Type | Name |
|------|------|
| `JwtProvider` | `tokenProvider` |
| `UserDetailsServiceImpl` | `userDetailsService` |
| `UserRepository` | `userRepository` |
| `int` | `sessionExpiration` |

**Dependencies (Injected):**

- `JwtProvider` -> `tokenProvider`
- `UserDetailsServiceImpl` -> `userDetailsService`
- `UserRepository` -> `userRepository`

**Configuration Values:**

- `{'key': '${com.smartdocs.sessionExpiration}', 'field': 'sessionExpiration'}`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `void` | `doFilterInternal` | `HttpServletRequest request, HttpServletResponse response, FilterChain filterChain` |

---

### JwtProvider

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `jwtSecret` |
| `int` | `jwtExpiration` |

**Configuration Values:**

- `{'key': '${com.smartdocs.jwtSecret}', 'field': 'jwtSecret'}`
- `{'key': '${com.smartdocs.jwtExpiration}', 'field': 'jwtExpiration'}`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `String` | `generateJwtToken` | `Authentication authentication, String ipAddress` |
| `String` | `generateJwtTokenForMSAUser` | `UserPrincipal userprinciple, String ipAddress` |
| `boolean` | `validateJwtToken` | `String authToken, String ipAddress` |
| `boolean` | `validateJwtTokens` | `String authToken` |

---

### RestAccessDeniedHandler

**Type:** `class` | **Implements:** `AccessDeniedHandler`

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `void` | `handle` | `HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse, AccessDeniedException e` |

---

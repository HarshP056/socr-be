# Package: `com.smartdocs.controller`

_Authentication controllers (JWT, SSO, OAuth2)_

**Classes:** 3

## Class Index

| # | Class | Type | Methods | Dependencies | Fields |
|---|-------|------|---------|-------------|--------|
| 1 | [`AuthController`](#authcontroller) | class | 2 | 5 | 7 |
| 2 | [`Oauth2SignInController`](#oauth2signincontroller) | class | 2 | 2 | 2 |
| 3 | [`SingleSignOnController`](#singlesignoncontroller) | class | 7 | 6 | 8 |

---

## Class Details

### AuthController

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `JwtProvider` | `jwtProvider` |
| `UserDetailsServiceImpl` | `userDetailService` |
| `UserRepository` | `userRepository` |
| `AuthenticationManager` | `authenticationManager` |
| `ApplicationLogRepository` | `applicationLogRepository` |
| `String` | `dateformate` |
| `String` | `dateAndTimeFormate` |

**Dependencies (Injected):**

- `JwtProvider` -> `jwtProvider`
- `UserDetailsServiceImpl` -> `userDetailService`
- `UserRepository` -> `userRepository`
- `AuthenticationManager` -> `authenticationManager`
- `ApplicationLogRepository` -> `applicationLogRepository`

**Configuration Values:**

- `{'key': '${dateformate}', 'field': 'dateformate'}`
- `{'key': '${dateAndTimeFormate}', 'field': 'dateAndTimeFormate'}`

**REST Endpoints:**

| Method | Path |
|--------|------|
| `RequestMapping` | `"/auth"` |
| `PostMapping` | `"/signin"` |
| `GetMapping` | `"/signout"` |

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `ResponseEntity<JwtResponse>` | `authenticateUser` | `@RequestBody AuthenticationRequest loginRequest` |
| `ResponseEntity<JsonResponse>` | `logout` | `HttpServletRequest request, @Parameter(hidden = true` |

---

### Oauth2SignInController

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `OAuthClientService` | `oauthClientService` |
| `ExceptionLogService` | `exceptionLogService` |

**Dependencies (Injected):**

- `OAuthClientService` -> `oauthClientService`
- `ExceptionLogService` -> `exceptionLogService`

**REST Endpoints:**

| Method | Path |
|--------|------|
| `RequestMapping` | `"/auth2"` |
| `GetMapping` | `"/signin/{clientId}"` |
| `GetMapping` | `"/redirect"` |

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `void` | `oauth2SignIn` | `HttpServletResponse httpServletResponse, @PathVariable("clientId"` |
| `ResponseEntity<?>` | `redirect` | `HttpServletRequest request, HttpServletResponse httpServletResponse` |

---

### SingleSignOnController

**Type:** `class`

**Fields:**

| Type | Name |
|------|------|
| `String` | `dateformat` |
| `String` | `dateAndTimeFormat` |
| `SSOClientConfigRepository` | `ssoClientConfigRepository` |
| `GoogleHttpHelper` | `googleHttpHelper` |
| `UserService` | `userService` |
| `JwtProvider` | `jwtProvider` |
| `UserRepository` | `userRepository` |
| `ExceptionLogService` | `exceptionLogService` |

**Dependencies (Injected):**

- `SSOClientConfigRepository` -> `ssoClientConfigRepository`
- `GoogleHttpHelper` -> `googleHttpHelper`
- `UserService` -> `userService`
- `JwtProvider` -> `jwtProvider`
- `UserRepository` -> `userRepository`
- `ExceptionLogService` -> `exceptionLogService`

**Configuration Values:**

- `{'key': '${dateformate}', 'field': 'dateformat'}`
- `{'key': '${dateAndTimeFormate}', 'field': 'dateAndTimeFormat'}`

**REST Endpoints:**

| Method | Path |
|--------|------|
| `RequestMapping` | `"/sso"` |
| `GetMapping` | `"/google/signin"` |
| `GetMapping` | `"/google/redirect"` |
| `GetMapping` | `"/google/validate"` |
| `GetMapping` | `"/ms/signin"` |
| `GetMapping` | `"/ms/redirect"` |
| `GetMapping` | `"/ms/validate"` |

**Methods:**

| Return Type | Method | Parameters |
|-------------|--------|------------|
| `void` | `newToGoogleAuthSignin` | `HttpServletResponse httpServletResponse` |
| `String` | `redirect` | `HttpServletRequest request, HttpServletResponse httpServletResponse` |
| `ResponseEntity<JsonResponse>` | `newToGoogleAuthSignin` | `HttpServletRequest request,HttpServletRequest response` |
| `void` | `newToMSAuthSignin` | `HttpServletResponse httpServletResponse` |
| `String` | `redirectMS` | `HttpServletRequest request, HttpServletResponse httpServletResponse` |
| `ResponseEntity<?>` | `authenticateUserMSA` | `HttpServletRequest request,HttpServletRequest response` |
| `String` | `getOutlookName` | `String accessToken` |

---

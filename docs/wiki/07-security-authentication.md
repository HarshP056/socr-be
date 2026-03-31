# Security & Authentication

## Overview

SOCR-BE implements a multi-layered security architecture supporting JWT-based authentication, Single Sign-On (SSO), and OAuth2 integration.

## Authentication Methods

### 1. JWT Authentication (Primary)

**Components:**
- `JwtProvider` (`security.jwt`) -- Generates and validates JWT tokens using JJWT library (v0.9.0)
- `JwtAuthTokenFilter` (`security.jwt`) -- HTTP request filter that extracts and validates JWT from Authorization header
- `JwtAuthEntryPoint` (`security.jwt`) -- Handles authentication failures (401 responses)

**Flow:**
```
Client -> POST /auth/signin (email + password)
       -> JwtProvider.generateJwtToken()
       -> JWT returned to client

Client -> GET /api/* (Authorization: Bearer <JWT>)
       -> JwtAuthTokenFilter.doFilterInternal()
       -> JwtProvider.validateJwtToken()
       -> UserDetailsServiceImpl.loadUserByUsername()
       -> Request authorized
```

### 2. Google SSO

**Controller:** `SingleSignOnController` (`/sso/google/*`)

**Endpoints:**
- `GET /sso/google/signin` -- Initiates Google OAuth flow
- `GET /sso/google/redirect` -- Handles Google OAuth callback
- `GET /sso/google/validate` -- Validates Google token

### 3. Microsoft SSO

**Controller:** `SingleSignOnController` (`/sso/ms/*`)

**Endpoints:**
- `GET /sso/ms/signin` -- Initiates Microsoft OAuth flow
- `GET /sso/ms/redirect` -- Handles Microsoft OAuth callback
- `GET /sso/ms/validate` -- Validates Microsoft token

### 4. OAuth2 Client Integration

**Controller:** `Oauth2SignInController` (`/auth2/*`)
**Configuration Model:** `OAuthClientConfig` (MongoDB collection: `oauthClientConfig`)

**Endpoints:**
- `GET /auth2/signin/{clientId}` -- Initiates OAuth2 flow for configured client
- `GET /auth2/redirect` -- Handles OAuth2 redirect callback

## Role-Based Access Control

### Roles

| Role | Constant | Description |
|------|----------|-------------|
| Super Admin | `ROLE_SUPER_ADMIN` | Full system access |
| System Admin | `ROLE_SYSTEM_ADMIN` | System configuration access |
| Business Admin | `ROLE_BUSINESS_ADMIN` | Business configuration access |
| Company User | `ROLE_COMPANY_USER` | Standard user access |

### Role Assignment
Users are assigned roles via the `User.role` field. Each user can also be assigned specific:
- **Channels** (`User.channel`) -- List of channel IDs the user can access
- **OCR Projects** (`User.ocrProject`) -- List of OCR project IDs the user can access

## Security Configuration

**Class:** `WebSecurityConfig` (`config` package)

Key configuration:
- JWT filter registered before `UsernamePasswordAuthenticationFilter`
- Password encoding via `PasswordEncoder` bean
- CORS configuration for cross-origin requests
- Session management: Stateless (no server-side sessions)

## User Management

**Controller:** `UserController` (`/users`)
**Service:** `UserService` (`rest.service`)

| Operation | Endpoint | Description |
|-----------|----------|-------------|
| Create User | `POST /users` | Creates new user with role assignment |
| Get User | `GET /users/{id}` | Retrieves user by ID |
| List Users | `GET /users/page` | Paginated user listing |
| Update User | `PUT /users/{id}` | Updates user details |
| Delete User | `DELETE /users/{id}` | Removes user |
| Get Roles | `GET /users/getAllRoles` | Lists available roles |
| Change Password | `PUT /users/update/password` | Password update |

## Security Utilities

- **RSAUtil** (`service.util`) -- RSA encryption/decryption for sensitive data
- **EncryptionDecryption** (`service.util`) -- General encryption utilities
- **UserPrincipal** (`security.service`) -- Spring Security principal implementation wrapping User model

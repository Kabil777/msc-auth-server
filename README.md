
---

#  Java Microservices Architecture with API Gateway & Auth Service

This project demonstrates a **production-grade microservices architecture** built using **Java & Spring Boot**, featuring a **dedicated Authentication Service**, a centralized **API Gateway**, and secure **JWT-based authorization**.

It is designed to be:

* Interview-ready
* Scalable
* Cloud-native friendly
* Cleanly separated by responsibility

---

## Architecture Overview

![Architecture Diagram](./src/auth.png)

### Components

| Component             | Responsibility                                         |
| --------------------- | ------------------------------------------------------ |
| **Frontend**          | User-facing UI (Web / Mobile)                          |
| **Auth Microservice** | Authentication, token issuance & refresh               |
| **API Gateway**       | Central entry point, JWT validation & routing          |
| **Backend Services**  | Domain-specific microservices (Blog, Post, User, etc.) |

---

##  Authentication Flow

### 1️⃣ Login / Signup

The frontend communicates **directly with the Auth Service** for authentication.

```http
POST /api/v1/login
POST /api/v1/signup
POST /api/v1/logout
POST /api/v1/refresh
```

The Auth Service:

* Validates credentials
* Issues **JWT Access Token**
* Issues **Refresh Token**

---

### 2️⃣ Secure API Access

All protected API requests flow through the **API Gateway**:

```http
GET /api/{service_name}/...
Authorization: Bearer <JWT>
```

The API Gateway:

* Validates JWT using **JWKS**
* Rejects invalid or expired tokens
* Forwards valid requests to backend services

---

### 3️⃣ Token Verification (JWKS)

The API Gateway fetches public keys from:

```http
GET /api/jwks
```

Provided by the **Auth Service** for JWT signature verification.

---

## Tech Stack

### Backend

* **Java 21+**
* **Spring Boot**
* **Spring Security**
* **Spring WebFlux (Gateway)**
* **Spring Data JPA**
* **Hibernate**
* **JWT (OAuth2 Resource Server)**

### Infrastructure

* API Gateway (Spring Cloud Gateway)
* Stateless authentication
* Microservices architecture

---

## Security Design

### Auth Service

* Issues JWTs
* Maintains refresh token lifecycle
* Exposes JWKS endpoint

### API Gateway

* Acts as **OAuth2 Resource Server**
* Validates JWTs before routing
* Handles:

  * `401 Unauthorized`
  * `403 Forbidden`

### Backend Services

* **Do NOT handle authentication**
* Trust API Gateway
* Receive authenticated user details via headers

Example propagated headers:

```
X-User-Id
X-User-Roles
```

---

##  API Gateway Routing

```http
/api/app1/**     → App1 Service
/api/app2/**     → App2 Service
```

All routes:

* Require valid JWT
* Are centrally secured
* Are easy to extend

---

## Error Handling

| Scenario          | HTTP Status |
| ----------------- | ----------- |
| Missing token     | 401         |
| Invalid token     | 401         |
| Expired token     | 401         |
| Insufficient role | 403         |

Handled centrally by API Gateway.

---

## Why This Architecture?

## Advantages

* Clear separation of concerns
* Single authentication authority
* Stateless and scalable
* Easy to add new services
* Industry-standard design (used in real systems)

### Interview-Ready

You can confidently explain:

* OAuth2 Resource Server
* JWT & JWKS
* API Gateway patterns
* Microservice security boundaries

---

# Possible Enhancements

* Rate limiting at API Gateway
* Circuit breaker (Resilience4j)
* Centralized logging (ELK / OpenTelemetry)
* Caching (Redis)
* Service discovery (Eureka / Consul)
* Role-based access control (RBAC)

---

## How to Run (Local)

1. Start **Auth Service**
2. Start **API Gateway**
3. Start backend services
4. Start frontend

Ensure:

* Gateway can reach `/api/jwks`
* Services trust gateway headers

---

# Bookstore Microservices 📚

A modern, scalable bookstore application built with a microservices architecture using **Java 21** and the **Spring Boot 3.4** ecosystem.

## 🏗 Architecture Overview

The system consists of several independent services coordinated by a central API Gateway:

* **API Gateway** (Port `80`): Built with **Spring Cloud Gateway (Reactive)**. Acts as the single entry point, handling routing and request transformation.
* **Bookstore API** (Port `8080`): Manages the book catalog, inventory, and business logic.
* **Auth Service** (Port `8081`): Handles user registration and JWT-based authentication.
* **PostgreSQL**: Reliable persistent storage for all microservices.



## 🛠 Tech Stack

* **Language:** Java 21
* **Framework:** Spring Boot 3.4.1
* **Microservices:** Spring Cloud 2024.0.0 (Moorgate)
* **Build Tool:** Gradle (Multi-module project)
* **Containerization:** Docker & Docker Compose
* **Database:** PostgreSQL

## 🚀 Getting Started

### Prerequisites
* Docker and Docker Compose installed
* JDK 21

### 1. Build the Project
Compile and package all modules into executable JAR files:
```bash
./gradlew clean bootJar
```

### 2. Launch with Docker
Spin up the entire infrastructure (Database + 3 Services):
```bash
docker-compose up -d --build
```

## 🔗 API Endpoints (via Gateway)

All requests should be sent to the API Gateway (port `80`). The Gateway handles routing, path stripping, and redirects as configured.

| Feature | Method | Gateway Path | Internal Target Path | Target Service |
| :--- | :---: | :--- | :--- | :--- |
| **Documentation** | `GET` | `/help` | `https://spring.io/guides` | **External (Redirect)** |
| **Get All Books** | `GET` | `/books` | `/books` | `bookstore-api` |
| **Add New Book** | `POST` | `/books` | `/books` | `bookstore-api` |
| **User Registration** | `POST` | `/registration` | `/auth` | `bookstore-auth` |
| **User Login** | `POST` | `/login` | `/auth/token` | `bookstore-auth` |

---

### 🛠 Testing with cURL

**1. Check Documentation Redirect:**
```bash
curl --location --request GET 'http://localhost/help'
```

**2. Register a New User:**
```bash
curl --location --request POST 'http://localhost/registration' \
--header 'Content-Type: application/json' \
--data-raw '{
    "clientId": "admin",
    "clientSecret": "password"
}'
```

**3. Login to Get JWT Token:**
```bash
curl --location --request POST 'http://localhost/login' \
--header 'Content-Type: application/json' \
--data-raw '{
    "clientId": "admin",
    "clientSecret": "password"
}'
```

**4.Access Secured Book API (using the Token):**
```bash
curl --location --request GET 'http://localhost/books' \
--header 'Authorization: Bearer YOUR_TOKEN'
```

---

## 🏗 System Architecture & Traffic Flow

The project follows a **Microservices Pattern** with a centralized entry point:

1. **Client Request**: Hit the `bookstore-gateway` on port `80`.
2. **Path Routing**: Gateway matches the path and applies filters (like `RewritePath`).
3. **Internal Forwarding**: Traffic is sent to `bookstore-api` or `bookstore-auth` via Docker internal network.
4. **Security**: Secured endpoints require a JWT Bearer token obtained from the Auth service.



## 📁 Project Structure

```text
.
├── bookstore-api/          # Business logic & Book management
├── bookstore-auth/         # User registration & JWT generation
├── bookstore-apigateway/   # Reactive Gateway & Request routing
├── docker-compose.yml      # Container orchestration
├── build.gradle            # Root Gradle build file
└── settings.gradle         # Multi-module project definitions
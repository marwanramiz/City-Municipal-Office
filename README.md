# 🏛️ City Municipal Office Tracking System

A Java-based backend system for managing municipal office operations — tracking citizen service requests, staff records, and project workflows through a clean, modular REST API.

---

## 📋 Table of Contents

- [Overview](#overview)
- [Features](#features)
- [Tech Stack](#tech-stack)
- [Project Structure](#project-structure)
- [Prerequisites](#prerequisites)
- [Getting Started](#getting-started)
- [Configuration](#configuration)
- [API Reference](#api-reference)
- [Data Models](#data-models)
- [Security Notes](#security-notes)
- [Roadmap](#roadmap)
- [Author](#author)

---

## Overview

**City Municipal Office Tracking System** is a Spring Boot REST API that streamlines municipal operations by managing users, projects, service tickets, and categories through a MySQL-backed data layer. It was built as a modular exercise in layered architecture (Controller → Service → Repository) using Spring Data JPA.

---

## Features

- 👤 **User Management** — create, update, and look up users by ID, email, or role, with paginated listing
- 📁 **Project Tracking** — create, update, and filter municipal projects by status
- 🎫 **Ticket Lookup** — retrieve service tickets by ID
- 🗂️ **Category Management** — organize requests/services into categories
- 🗄️ **MySQL Persistence** — relational storage via Spring Data JPA / Hibernate

---

## Tech Stack

| Layer | Technology |
|---|---|
| Language | Java 17 |
| Framework | Spring Boot 3.4.12 |
| Web | Spring Boot Starter Web |
| Data | Spring Data JPA (Hibernate) |
| Database | MySQL |
| Build Tool | Maven |
| Dev Tools | Spring Boot DevTools |

---

## Project Structure

```
City-Municipal-Office/
└── springapp/
    ├── src/main/java/com/examly/springapp/
    │   ├── controller/
    │   │   ├── UserController.java
    │   │   ├── ProjectController.java
    │   │   ├── TicketController.java
    │   │   ├── CategoryController.java
    │   │   └── CommentController.java
    │   ├── model/
    │   │   ├── User.java
    │   │   ├── Project.java
    │   │   ├── Ticket.java
    │   │   ├── Category.java
    │   │   └── Comment.java
    │   ├── repository/
    │   │   ├── UserRepo.java
    │   │   ├── ProjectRepo.java
    │   │   ├── TicketRepo.java
    │   │   └── CategoryRepo.java
    │   ├── service/
    │   │   ├── UserService.java
    │   │   ├── ProjectService.java
    │   │   ├── TicketService.java
    │   │   └── CategoryService.java
    │   ├── exception/
    │   │   └── GlobalExceptionHandler.java
    │   └── SpringappApplication.java
    ├── src/main/resources/
    │   └── application.properties
    └── pom.xml
```

---

## Prerequisites

- **Java 17** or later
- **Maven** (or use the included `mvnw` wrapper)
- A running **MySQL** server

---

## Getting Started

1. **Clone the repository**
   ```bash
   git clone https://github.com/marwanramiz/City-Municipal-Office.git
   cd City-Municipal-Office/springapp
   ```

2. **Configure your database**

   Update `src/main/resources/application.properties` with your own MySQL credentials (see [Configuration](#configuration) below).

3. **Build the project**
   ```bash
   ./mvnw clean package -DskipTests
   ```

4. **Run the application**
   ```bash
   ./mvnw spring-boot:run
   ```

   The API will start on `http://localhost:8080`.

---

## Configuration

All configuration lives in `application.properties`:

```properties
spring.jpa.hibernate.ddl-auto=create
spring.datasource.url=jdbc:mysql://localhost/appdb?createDatabaseIfNotExist=true
spring.datasource.username=<your-username>
spring.datasource.password=<your-password>
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver
spring.jpa.show-sql=true
spring.jpa.database-platform=org.hibernate.dialect.MySQL8Dialect
server.port=8080
```

| Property | Description |
|---|---|
| `spring.jpa.hibernate.ddl-auto` | Schema generation strategy (`create` rebuilds tables on every startup) |
| `spring.datasource.url` | JDBC URL, auto-creates the database if missing |
| `spring.datasource.username` / `password` | MySQL credentials |
| `server.port` | Port the application runs on |

> **⚠️ Security recommendation:** Do not commit real database credentials to version control. Move these values into environment variables or a `.env`/secrets manager, and switch `ddl-auto` to `update` or `validate` once the schema is stable — `create` wipes all data on every restart.

---

## API Reference

### Users — `/api/users`

| Method | Endpoint | Description |
|---|---|---|
| `POST` | `/api/users` | Create a new user |
| `GET` | `/api/users` | List all users |
| `GET` | `/api/users/{id}` | Get a user by ID |
| `PUT` | `/api/users/{id}` | Update a user |
| `GET` | `/api/users/page/{pageNumber}/{pageSize}` | Paginated user listing |
| `GET` | `/api/users/role/{role}` | Get users filtered by role |
| `GET` | `/api/users/email/{email}` | Get a user by email |

### Projects — `/api/projects`

| Method | Endpoint | Description |
|---|---|---|
| `POST` | `/api/projects` | Create a new project |
| `GET` | `/api/projects` | List all projects |
| `GET` | `/api/projects/{id}` | Get a project by ID |
| `PUT` | `/api/projects/{id}` | Update a project |
| `GET` | `/api/projects/status/{status}` | Filter projects by status |

### Tickets — `/api/tickets`

| Method | Endpoint | Description |
|---|---|---|
| `GET` | `/api/tickets/{id}` | Get a ticket by ID |

### Categories — `/api/categories`

| Method | Endpoint | Description |
|---|---|---|
| `POST` | `/api/categories` | Create a new category |
| `GET` | `/api/categories` | List all categories |
| `GET` | `/api/categories/{id}` | Get a category by ID |

**Example — Create a Project**
```http
POST /api/projects
Content-Type: application/json

{
  "projectName": "Road Repair - Sector 7",
  "description": "Pothole repairs on Main Street",
  "status": "PENDING"
}
```

---

## Data Models

**User**
```java
{
  userId: Long,
  username: String,
  email: String,
  role: String,
  fullName: String
}
```

**Project**
```java
{
  projectId: Long,
  projectName: String,
  description: String,
  status: String
}
```

**Ticket**
```java
{
  ticketId: Long,
  subject: String,
  description: String,
  status: String,
  assignedTo: String
}
```

**Category**
```java
{
  categoryId: Long,
  categoryName: String,
  description: String
}
```

---

## Security Notes

- There is currently no authentication/authorization layer — all endpoints are publicly accessible. **Do not deploy as-is to a public environment.**
- `CommentController` is a stub with no implemented endpoints yet.
- Input validation is minimal; malformed requests currently fall back to generic error responses via `GlobalExceptionHandler`.

---

## Roadmap

- [ ] Add authentication (Spring Security + JWT)
- [ ] Implement `CommentController` for ticket/project comments
- [ ] Add request validation (`spring-boot-starter-validation`)
- [ ] Add delete endpoints for all resources
- [ ] Switch `ddl-auto` to `update`/`validate` for production safety
- [ ] Add unit and integration tests

---

## Author

**Marwan Ramiz**
[GitHub](https://github.com/marwanramiz) · [LinkedIn](https://linkedin.com/in/marwan-ramiz-m-8584a9326)

# Spring Boot Asset Management

Enterprise-grade Asset Management REST API built with Java 21 and Spring Boot 3.

## Overview

This project demonstrates the implementation of a modern Spring Boot backend application using enterprise development practices.

The application manages technical assets and maintenance records with JWT-based authentication, role-based authorization, auditing, database migrations, Docker containerization, and automated testing.

## Features

- Asset Management
- Maintenance Management
- REST API
- JWT Authentication
- Role-Based Access Control (RBAC)
- Spring Security
- OpenAPI / Swagger Documentation
- Bean Validation
- Global Exception Handling
- DTO Layer
- Spring Data JPA
- Dynamic Filtering with Specifications
- Pagination and Sorting
- Flyway Database Migrations
- Auditing (createdAt, updatedAt, createdBy, updatedBy)
- H2 Profile for Development
- Oracle Profile for Production
- Docker Support
- Unit and Controller Tests

---

## Technology Stack

| Technology | Version |
|------------|----------|
| Java | 21 |
| Spring Boot | 3.x |
| Spring Security | 6.x |
| Spring Data JPA | 3.x |
| Hibernate | 6.x |
| Flyway | Current |
| H2 Database | Current |
| Oracle Database | 21c / 23c Compatible |
| Maven | 3.x |
| JUnit 5 | Current |
| Mockito | Current |
| Swagger / OpenAPI | Current |
| Docker | Latest |

---

## Architecture

```text
┌─────────────┐
│ Controller  │
└──────┬──────┘
       │
┌──────▼──────┐
│   Service   │
└──────┬──────┘
       │
┌──────▼──────┐
│ Repository  │
└──────┬──────┘
       │
┌──────▼──────┐
│  Database   │
└─────────────┘

JWT Filter
      │
      ▼
Spring Security
      │
      ▼
Role-Based Authorization
```

---

## Security

Authentication is implemented using JWT tokens.

### Login

```http
POST /api/auth/login
```

Request:

```json
{
  "username": "andreas",
  "password": "secret"
}
```

Response:

```json
{
  "token": "eyJ..."
}
```

Use the token in subsequent requests:

```http
Authorization: Bearer eyJ...
```

---

## Roles

### ADMIN

Can:

- Create Assets
- Update Assets
- Delete Assets
- Read Assets

### USER

Can:

- Read Assets
- Search Assets

---

## Asset Search

Filter by status:

```http
GET /api/assets/search?status=ACTIVE
```

Filter by name:

```http
GET /api/assets/search?name=Machine
```

Filter by location:

```http
GET /api/assets/search?location=Munich
```

Combined search:

```http
GET /api/assets/search?status=ACTIVE&location=Munich&page=0&size=10&sort=name,asc
```

---

## Auditing

The application automatically stores:

- createdAt
- updatedAt
- createdBy
- updatedBy

using Spring Data Auditing and Spring Security.

---

## Database Migrations

Database schema changes are managed with Flyway.

Example migrations:

```text
V1__create_asset_table.sql
V2__create_maintenance_table.sql
V3__add_audit_columns.sql
V4__asset_status_enum.sql
V5__add_maintenance_type.sql
V6__add_created_updated_by.sql
```

---

## Running the Application

### Build

```bash
mvn clean install
```

### Run locally

```bash
mvn spring-boot:run
```

---

## Docker

### Build Docker Image

```bash
docker build -t springboot-asset-management .
```

### Run Docker Container

```bash
docker run -p 8080:8080 springboot-asset-management
```

The application will be available at:

```text
http://localhost:8080
```

---

## API Documentation

Swagger UI:

```text
http://localhost:8080/swagger-ui/index.html
```

OpenAPI JSON:

```text
http://localhost:8080/v3/api-docs
```

---

## Testing

Run all tests:

```bash
mvn test
```

---

## Development Database

H2 Console:

```text
http://localhost:8080/h2-console
```

Example JDBC URL:

```text
jdbc:h2:mem:testdb
```

---

## Future Enhancements

- Refresh Token Support
- Docker Compose Setup
- PostgreSQL Profile
- Integration Tests with Testcontainers
- CI/CD Pipeline using GitHub Actions
- Cloud Deployment (Azure / AWS)

---

## Author

**Andreas Futschik**

Asset Management System created as a modern Spring Boot reference project for enterprise backend development.

---

## License

This project is intended for educational, portfolio, and demonstration purposes.
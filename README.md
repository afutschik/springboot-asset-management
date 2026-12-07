# Springboot Asset Management

Enterprise-grade Asset Management REST API built with Java 21 and Spring Boot 3.

## Overview

This project demonstrates the implementation of a modern Spring Boot backend application using enterprise development practices.

The application manages technical assets and maintenance records with JWT-based authentication, role-based authorization, auditing, database migrations and automated tests.

## Features

- Asset management
- Maintenance management
- REST API
- JWT authentication
- Role-based access control (RBAC)
- Spring Security
- OpenAPI / Swagger documentation
- Bean Validation
- Global Exception Handling
- DTO Layer
- Spring Data JPA
- Dynamic filtering with Specifications
- Paging and Sorting
- Flyway database migrations
- Auditing (createdAt, updatedAt, createdBy, updatedBy)
- H2 profile for development
- Oracle profile for production
- Unit and Controller Tests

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
| Oracle Database | 21c / 23c compatible |
| Maven | 3.x |
| JUnit 5 | Current |
| Mockito | Current |
| Swagger / OpenAPI | Current |

## Architecture

```text
Controller
    ↓
Service
    ↓
Repository
    ↓
Database

JWT Filter
    ↓
Spring Security
    ↓
Role-Based Authorization
```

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

## Asset Search

Examples:

```http
GET /api/assets/search?status=ACTIVE
```

```http
GET /api/assets/search?name=Machine
```

```http
GET /api/assets/search?location=Munich
```

Combined search:

```http
GET /api/assets/search?status=ACTIVE&location=Munich&page=0&size=10&sort=name,asc
```

## Auditing

The application automatically stores:

- createdAt
- updatedAt
- createdBy
- updatedBy

using Spring Data Auditing and Spring Security.

## Database Migrations

Database schema changes are managed with Flyway.

Example migrations:

```text
V1__create_asset_table.sql
V2__create_maintenance_table.sql
V3__add_audit_columns.sql
...
```

## Running the Application

Build:

```bash
mvn clean install
```

Run:

```bash
mvn spring-boot:run
```

## API Documentation

Swagger UI:

```text
http://localhost:8080/swagger-ui.html
```

## Testing

Run all tests:

```bash
mvn test
```

## Author

Andreas Futschik

Asset Management System created as a modern Spring Boot reference project for enterprise backend development.
=======
# springboot-asset-management
Enterprise Asset Management REST API built with Java 21, Spring Boot 3, JWT Security, Flyway and Oracle/H2.

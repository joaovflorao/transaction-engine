# Transaction Engine

A Spring Boot 3 and Java 21 REST API built to handle core banking transactions. 
It manages account-to-account transfers enforcing strict concurrency control, 
database validation, and transactional atomicity.

---

## Architecture and Key Features

The project is structured following clean architectural patterns, separating concerns across explicit layers: 
Controllers (REST APIs), DTOs (Data Transfer Objects), Services (Business Logic), and Repositories (Database Access).

* **Optimistic Locking**: Utilizes `@Version` control to handle concurrent modifications safely, 
preventing issues like race conditions or balance duplication during high-frequency API calls.
* **Database Transactions**: Implements `@Transactional` to guarantee atomicity, 
ensuring data consistency by performing structural rollbacks if any rule is broken mid-transfer.
* **Input Validation**: Uses Jakarta Validation constraints at the API threshold to block malformed 
or negative data payloads before they hit the database layer.

---

## Tech Stack

* **Java 21** (LTS)
* **Spring Boot 3.5.x** (Spring Web, Spring Data JPA, Jakarta Validation)
* **PostgreSQL 16**
* **Hibernate** (ORM Ecosystem)
* **Project Lombok** (Boilerplate abstraction)
* **Springdoc OpenAPI 3** (Swagger API Documentation)
* **Apache Maven** (Dependency Management)

---

## Prerequisites
* Java 21 JDK
* Docker and Docker Compose

---

## API Documentation and Testing

The application exposes a fully interactive documentation interface using OpenAPI 3 (Swagger UI). 
This allows you to inspect endpoint schemas, view validation constraints, 
and execute live HTTP requests directly from the browser.

### Accessing Swagger UI

With the application running locally, open your web browser and navigate to:
- http://localhost:8080/swagger-ui/index.html

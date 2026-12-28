
# Spring Boot Fundamentals

A collection of Java-based Spring Boot applications developed
during my PPA training and programming practice.

This repository demonstrates progressive learning in backend
development, from fundamental Spring Boot concepts to RESTful
APIs, dependency injection, layered architecture, and MongoDB
integration.

## Repository Structure

| Application | Concepts Demonstrated |
| --- | --- |
| 01-Spring-Boot-Basics | Application initialization and REST endpoints |
| 02-Dependency-Injection | Inversion of Control, components and dependency injection |
| 03-REST-API-CRUD | CRUD operations, search and filtering |
| 04-MongoDB-Integration | Layered architecture and database persistence |
| 05-ResponseEntity-and-Lombok | HTTP response handling, status codes and Lombok |

Each application maintains its own source code, Maven
configuration, and project dependencies.

## Concepts Covered

- Spring Boot application configuration
- Inversion of Control (IoC)
- Dependency Injection
- RESTful API development
- HTTP methods and status codes
- CRUD operations
- Controller, Service and Repository layers
- Spring Data MongoDB
- Database integration and persistence
- ResponseEntity and response handling
- Lombok annotations
- Maven dependency management

## Technology Stack

| Technology | Purpose |
| --- | --- |
| Java | Core programming language |
| Spring Boot | Backend application development |
| Spring Framework | Dependency injection and component management |
| Spring Data MongoDB | Database access and persistence |
| MongoDB | NoSQL database |
| Maven | Build and dependency management |
| Lombok | Reduction of boilerplate code |

## Application Architecture

The database-driven applications demonstrate a layered
architecture that separates request handling, application
logic, and data persistence.

```text
HTTP Client
     |
     v
REST Controller
     |
     v
Service Layer
     |
     v
Repository Layer
     |
     v
MongoDB Database
```

This separation of responsibilities provides a foundation
for modular and maintainable backend applications.

## Getting Started

### Prerequisites

- Java Development Kit (JDK)
- Apache Maven or Maven Wrapper
- MongoDB for database-driven applications
- IntelliJ IDEA or another Java-compatible IDE

Refer to each application's `pom.xml` for its specific
Java version and dependency requirements.

### Clone the Repository

```bash
git clone https://github.com/sejalrode/Spring-Boot-Fundamentals.git
cd Spring-Boot-Fundamentals
```

### Run an Application

Navigate to the desired application directory.

```bash
cd 01-Spring-Boot-Basics
mvn spring-boot:run
```

Alternatively, use the Maven Wrapper:

```bash
./mvnw spring-boot:run
```

For database-driven applications, ensure MongoDB is running
and configure the database connection in the corresponding
`application.properties` file before execution.

## Learning Outcomes

- Understanding Spring Boot application development.
- Implementing RESTful web services using Java.
- Applying dependency injection and inversion of control.
- Understanding layered backend architecture.
- Integrating applications with MongoDB.
- Handling HTTP requests, responses, and status codes.
- Managing project dependencies using Maven.
- Establishing a foundation for enterprise Java development.

## Project Scope

These applications are educational implementations intended
to demonstrate Spring Boot concepts and backend development
fundamentals rather than production-ready software.

## Acknowledgements

This repository contains applications and programming
exercises practiced during PPA training at Marvellous
Infosystems, along with personal learning and revision.

## Author

**Sejal Rode**

M.Sc. Computer Science | Software Engineering & Applied AI

[GitHub Profile](https://github.com/sejalrode)

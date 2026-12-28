
# Spring Boot Fundamentals

A collection of Spring Boot applications and implementations
developed during my PPA training and programming practice.

This repository explores Java-based backend development,
RESTful web services, dependency injection, layered
application architecture, and database integration.

## Concepts Covered

| Topic | Concepts |
| --- | --- |
| Spring Boot Fundamentals | Application setup and configuration |
| Dependency Injection | Spring IoC and component management |
| RESTful APIs | GET, POST, PUT and DELETE operations |
| Controller Layer | HTTP request handling and routing |
| Service Layer | Business logic implementation |
| Repository Layer | Database access and persistence |
| Database Integration | MongoDB and Spring Data MongoDB |
| Response Handling | ResponseEntity and HTTP status codes |
| Lombok | Reducing repetitive Java boilerplate code |
| Dependency Management | Maven and project dependencies |
| CRUD Operations | Creating, reading, updating and deleting records |
| Layered Architecture | Separation of application responsibilities |

## Technologies Used

- Java
- Spring Boot
- Spring Framework
- Spring Data MongoDB
- MongoDB
- Maven
- Lombok
- REST APIs

## Application Architecture

The database-driven applications demonstrate a layered
architecture that separates request handling, business
logic, and database operations.

```text
HTTP Client
     |
     v
Controller Layer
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

This architecture provides a foundation for maintainable
and modular backend application development.

## Repository Structure

The repository contains Spring Boot coursework applications
exploring individual framework concepts and database-driven
backend development.

Each application maintains its own source code, Maven
configuration, and required project dependencies.

## Getting Started

### Prerequisites

- Java Development Kit (JDK)
- Apache Maven or Maven Wrapper
- MongoDB for database-driven applications
- IDE such as IntelliJ IDEA or Visual Studio Code

Check the Java version specified in each application's
`pom.xml` before execution.

### Clone the Repository

```bash
git clone https://github.com/sejalrode/Spring-Boot-Fundamentals.git
cd Spring-Boot-Fundamentals
```

### Run an Application

Navigate to the required application directory and execute:

```bash
mvn spring-boot:run
```

Alternatively, use the Maven Wrapper:

```bash
./mvnw spring-boot:run
```

Configure the database connection where required before
starting the application.

## Learning Objectives

- Understand the Spring Boot application lifecycle.
- Develop RESTful web services using Java.
- Understand dependency injection and inversion of control.
- Implement layered backend application architecture.
- Perform database operations using Spring Data MongoDB.
- Understand HTTP methods and response handling.
- Manage project dependencies using Maven.
- Establish a foundation for enterprise Java development.

## Academic and Technical Relevance

The concepts explored in this repository provide a
foundation for backend software engineering, enterprise
application development, distributed systems, and
database-driven applications.

## Acknowledgements

This repository contains applications and programming
exercises practiced during PPA training at Marvellous
Infosystems, along with personal learning and revision.

## Author

**Sejal Rode**

M.Sc. Computer Science | Software Engineering & Applied AI

[GitHub Profile](https://github.com/sejalrode)

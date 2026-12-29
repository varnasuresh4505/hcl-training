# Student Management

A Spring Boot REST API for student management and grade calculation. This project also includes the Assignment 9 logging and monitoring implementation.

## Technology
- Java 21
- Spring Boot 4.2.1
- Spring Web MVC
- Spring Data JPA
- H2 database
- SLF4J with Spring Boot's default Logback implementation
- Spring Boot Actuator
- JUnit 5 and Mockito

## Run the application

On Windows PowerShell:

```powershell
.\mvnw.cmd spring-boot:run
```

On macOS/Linux:

```bash
./mvnw spring-boot:run
```

The application runs on port `8080` by default.

## Existing API

- `GET /api/students/{id}` - retrieve a student by ID.

## Assignment 9: Logging and Monitoring

### Logging
- SLF4J loggers are used in the application, controller, and service classes.
- INFO is used for normal application and operation events.
- DEBUG is used for diagnostic details such as record lookup.
- WARN is used for validation failures and missing student records.
- ERROR is used for unexpected service failures.

### Correlation ID
Every HTTP request receives an `X-Correlation-ID`. The application accepts a valid ID supplied in that header or generates a UUID when it is missing or invalid. The ID is returned in the response header and included in log lines through SLF4J MDC.

Example request header:

```http
X-Correlation-ID: req-1001
```

### Monitoring
Spring Boot Actuator exposes the following endpoints:
- `/actuator/health`
- `/actuator/info`
- `/actuator/metrics`

Only these endpoints are exposed by the application configuration. In a production deployment, protect the endpoints with authentication and network-level access controls.

### Sanitization
Do not log passwords, tokens, API keys, student names, email addresses, or complete request bodies. The sample log extract in `docs/assignment-9-sanitized-logs.txt` is illustrative and sanitized.

### Assignment deliverables
- `docs/assignment-9-sanitized-logs.txt`
- `docs/production-monitoring-checklist.md`

## Run tests

```bash
./mvnw test
```

On Windows PowerShell:

```powershell
.\mvnw.cmd test
```

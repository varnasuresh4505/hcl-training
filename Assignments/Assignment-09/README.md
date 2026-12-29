# Student Management System

## Assignment 9 – Logging and Monitoring

### Project Overview

The Student Management System is a Spring Boot REST API application that manages student information and performs student-related operations. This project implements logging and basic production monitoring using SLF4J and Spring Boot Actuator. It helps developers track application activities, identify errors, troubleshoot failures, and monitor application health.


## Assignment Requirements

### 1. SLF4J Logging

SLF4J logging is implemented to record important application events and track application behaviour.

Loggers are added to the application, controller, and service classes using `LoggerFactory`.

### 2. Log Levels

Appropriate logging levels are used based on application events.

| Log Level | Purpose |
|---|---|
| TRACE | Detailed execution information |
| DEBUG | Debugging information |
| INFO | Normal application activities |
| WARN | Validation failures and unexpected situations |
| ERROR | Application and service failures |

Examples:
- INFO – Application started successfully.
- WARN – Student validation failed.
- ERROR – Service operation failed.

### 3. Correlation ID

A request correlation ID is implemented using a Spring Boot filter and SLF4J MDC (Mapped Diagnostic Context).

Each incoming request receives a unique correlation ID if one is not supplied.

The correlation ID is included in diagnostic log messages to help track requests and troubleshoot issues.

The ID is also returned in the `X-Correlation-ID` response header.

### 4. Sensitive Information Protection

Sensitive information is excluded from application logs.

The following information should never be logged:
- Passwords
- JWT tokens
- API keys
- Database credentials
- Unnecessary personal information

### 5. Production Monitoring

Spring Boot Actuator is integrated to monitor application health and metrics.

Available monitoring endpoints:

| Endpoint | Purpose |
|---|---|
| `/actuator/health` | Checks application health |
| `/actuator/info` | Displays application information |
| `/actuator/metrics` | Provides application metrics |

## Testing Logging and Monitoring

After starting the application:

1. Send API requests to test student operations.
2. Check the console to observe application log messages.
3. Verify that each request contains a correlation ID.
4. Test invalid input to observe WARN-level messages.
5. Test service failures to observe ERROR-level messages.
6. Access the Actuator endpoints to check application health and metrics.


## Conclusion

This assignment demonstrates the implementation of SLF4J logging, appropriate log levels, request correlation IDs, sensitive information protection, and basic production monitoring in a Spring Boot application.

These features improve application observability, simplify debugging, and help developers maintain application reliability.
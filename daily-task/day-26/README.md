# Day 26 - Spring Boot Fundamentals

## Project: SpringBootFundamentals

### Objective
To understand and demonstrate Spring Boot fundamentals using a Spring Boot application.

### Concepts Covered
1. Spring Initializr
2. Spring Boot Starters
3. Auto-configuration
4. Layered Package Structure
5. External Configuration using YAML
6. `@ConfigurationProperties`
7. Profile-based Configuration
8. Spring Boot Actuator
9. Spring Boot DevTools

### Project Structure

```text
springbootfundamentals/
├── src/main/java/com/example/springbootfundamentals/
│   ├── config/
│   │   └── AppProperties.java
│   ├── controller/
│   │   └── HomeController.java
│   └── SpringbootfundamentalsApplication.java
├── src/main/resources/
│   ├── application.yml
│   ├── application-dev.yml
│   └── application-prod.yml
├── pom.xml
└── README.md
```

### External Configuration

Three settings are configured using `@ConfigurationProperties`:

- Application name
- Welcome message
- Maximum users

### Profiles

**Development Profile**
- Port: 8080
- Maximum users: 50

**Production Profile**
- Port: 8081
- Maximum users: 500

### Actuator Endpoints

- `/actuator/health`
- `/actuator/info`
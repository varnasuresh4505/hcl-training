# Day 25 - Spring Core Concepts

## Project: NotificationLab

### Objective
To understand and demonstrate Spring Core concepts using a Spring Boot application.

### Concepts Covered
1. Inversion of Control (IoC)
2. Dependency Injection using Constructor Injection
3. Spring Beans and Component Scanning
4. `@Component` and `@Service`
5. `@Primary` and `@Qualifier`
6. Bean Lifecycle using `@PostConstruct` and `@PreDestroy`
7. Singleton and Prototype Bean Scopes

### Project Structure
```text
notificationlab/
├── src/main/java/com/example/notificationlab/
│   ├── NotificationLabApplication.java
│   ├── NotificationSender.java
│   ├── EmailNotificationSender.java
│   ├── SmsNotificationSender.java
│   ├── NotificationService.java
│   ├── SingletonBean.java
│   ├── PrototypeBean.java
│   └── DemoRunner.java
├── pom.xml
└── README.md
```

### Implementation Details

- **NotificationSender:** Interface defining the notification method.
- **EmailNotificationSender:** Email implementation using `@Primary`.
- **SmsNotificationSender:** SMS implementation selected using `@Qualifier`.
- **NotificationService:** Uses constructor injection to receive the notification sender.
- **Bean Lifecycle:** Demonstrates initialization and destruction callbacks.
- **SingletonBean:** Demonstrates a single bean instance.
- **PrototypeBean:** Demonstrates creation of separate bean instances.
- **DemoRunner:** Uses `CommandLineRunner` to execute demonstrations when the application starts.

### Expected Results

- SMS notification is selected using `@Qualifier`.
- Email notification is selected by default using `@Primary`.
- Singleton beans return the same object instance.
- Prototype beans return different object instances.
- Bean initialization and destruction messages are displayed.
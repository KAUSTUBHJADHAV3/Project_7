# Spring Core & DI Notification Service

A small **Spring Core (not Spring Boot)** project demonstrating Inversion of Control (IoC),
Dependency Injection (DI), interfaces, and Java-based configuration.

## Features
- `NotificationChannel` interface keeps the service independent of a specific channel.
- `EmailNotification` and `SmsNotification` are interchangeable implementations.
- `NotificationService` receives its dependency through constructor injection.
- `AppConfig` creates and wires Spring beans using `@Configuration` and `@Bean`.
- Input validation for recipient and message.

## Requirements
- JDK 17 or later (JDK 23 is also fine)
- Maven 3.8+

## Run in VS Code terminal / PowerShell
Open the folder containing `pom.xml`, then run:

```powershell
mvn clean compile
mvn exec:java
```

Expected output includes:

```text
[EMAIL] To: kaustubh@example.com
[EMAIL] Message: Your Spring Core DI project is running successfully!
[EMAIL] Notification sent successfully.
```

## How Dependency Injection works
1. `AppConfig` is read by `AnnotationConfigApplicationContext`.
2. Spring creates the `EmailNotification` bean.
3. Spring creates `NotificationService` and passes the notification channel to its constructor.
4. The application gets `NotificationService` from the Spring container.
5. Calling `sendNotification()` delegates the work to the injected channel.

## Switch from Email to SMS
In `AppConfig.java`, replace the `EmailNotification` bean with an `SmsNotification` bean,
and update the `notificationService(...)` method parameter to `SmsNotification`.
The service class itself does not need to change.

## Important concepts
- **IoC:** Spring container controls object creation and lifecycle.
- **DI:** Required objects are provided to a class instead of the class creating them.
- **Bean:** An object managed by the Spring container.
- **Constructor Injection:** Dependency is supplied through a constructor; it makes required
  dependencies explicit and supports immutable fields.
- **Loose Coupling:** `NotificationService` depends on the `NotificationChannel` abstraction,
  not directly on email or SMS implementation.

Note: This is a console demonstration. It does not send real email or SMS messages and does
not require SMTP credentials or an SMS gateway.

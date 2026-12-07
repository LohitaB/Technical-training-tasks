# Orbit — Social Media Platform

A full-stack social media application built with Java 21, Spring Boot, Spring Security, Spring Data JPA, Thymeleaf, HTML/CSS and H2/MySQL.

## Features
- Registration, login, logout and BCrypt password hashing
- User profile, bio and profile editing
- Create posts with text and optional image URL
- Home feed from followed users and self
- Like/unlike and comments
- Follow/unfollow users and follower/following counts
- Search users by username or display name
- Notifications for follows, likes and comments
- Admin dashboard, role changes and member management
- Responsive editorial-style interface
- H2 file database by default; MySQL profile included

## Requirements
- JDK 21+
- Maven 3.9+ (or use the included Maven wrapper script)

## Run locally
```bash
mvn spring-boot:run
```
Open http://localhost:8080

Default admin account:
- Username: `admin`
- Password: `Admin@123`

Change the seeded admin password and configure secure credentials before deployment.

## MySQL
1. Create a MySQL database (or allow the JDBC URL to create it).
2. Edit `src/main/resources/application-mysql.properties` and set your database username/password.
3. Run:
```bash
mvn spring-boot:run -Dspring-boot.run.profiles=mysql
```

## Tests and packaging
```bash
mvn test
mvn clean package
java -jar target/social-media-platform-1.0.0.jar
```

## Important implementation notes
- Posts currently accept an externally hosted image URL. For production, replace this with validated multipart uploads and durable object storage.
- Add pagination, rate limiting, email verification, password reset, moderation/audit logs, privacy controls, and integration tests before production deployment.
- The H2 console is enabled for local development; disable it in production and use HTTPS.
- This project uses `ddl-auto=update` for development convenience. Use schema migrations (Flyway/Liquibase) for production.

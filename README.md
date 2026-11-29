# Spring Boot Security – DAY 03

A Spring Boot REST API demonstrating Spring Security, in-memory authentication, BCrypt password encoding, HTTP Basic authentication, and role-based authorization.

## Tech stack

- Java 17
- Spring Boot 3.5.6
- Spring Web
- Spring Security
- Bean Validation
- Maven

## Project structure

```text
spring-boot-security-day-03/
├── pom.xml
├── README.md
├── .gitignore
└── src/
    └── main/
        ├── java/com/example/securityday03/
        │   ├── SecurityDay03Application.java
        │   ├── config/SecurityConfig.java
        │   ├── controller/
        │   │   ├── AdminController.java
        │   │   ├── PublicController.java
        │   │   ├── StudentController.java
        │   │   └── UserController.java
        │   ├── model/Student.java
        │   └── service/StudentService.java
        └── resources/application.properties
```

## Demo users

| Username | Password | Roles |
|---|---|---|
| `user` | `user123` | USER |
| `admin` | `admin123` | ADMIN, USER |

Passwords are encoded with `BCryptPasswordEncoder` when the in-memory users are created. These credentials are for local demonstration only; do not use them in production.

## Authorization rules

| Endpoint | Permission |
|---|---|
| `/public/**` | Public |
| `GET /students/**` | USER or ADMIN |
| `POST /students/**` | ADMIN |
| `PUT /students/**` | ADMIN |
| `PATCH /students/**` | ADMIN |
| `DELETE /students/**` | ADMIN |
| `/user/**` | USER or ADMIN |
| `/admin/**` | ADMIN |
| Any other request | Authentication required |

HTTP Basic authentication is enabled. CSRF is disabled for this API demonstration. For a browser-based application or cookie/session authentication, review the CSRF configuration before deployment.

## Run the application

Prerequisites: Java 17+ and Maven 3.6+.

```bash
mvn clean spring-boot:run
```

The API starts at `http://localhost:8080`.

Alternatively, package and run:

```bash
mvn clean package
java -jar target/spring-boot-security-day-03-0.0.1-SNAPSHOT.jar
```

## Test the endpoints

### 1. Public endpoint – no credentials

```bash
curl http://localhost:8080/public/hello
```

### 2. Get students – USER allowed

```bash
curl -u user:user123 http://localhost:8080/students
```

### 3. Get a student by ID

```bash
curl -u user:user123 http://localhost:8080/students/1
```

### 4. Create a student – ADMIN only

```bash
curl -i -u admin:admin123 -X POST http://localhost:8080/students \
  -H "Content-Type: application/json" \
  -d '{"name":"Karthik","email":"karthik@example.com","age":23}'
```

### 5. Update a student – ADMIN only

```bash
curl -i -u admin:admin123 -X PUT http://localhost:8080/students/1 \
  -H "Content-Type: application/json" \
  -d '{"name":"Arun Updated","email":"arun.updated@example.com","age":22}'
```

### 6. Partially update a student – ADMIN only

```bash
curl -i -u admin:admin123 -X PATCH http://localhost:8080/students/1 \
  -H "Content-Type: application/json" \
  -d '{"name":"Arun Patched"}'
```

### 7. Delete a student – ADMIN only

```bash
curl -i -u admin:admin123 -X DELETE http://localhost:8080/students/1
```

### 8. User profile – USER or ADMIN

```bash
curl -u user:user123 http://localhost:8080/user/profile
```

### 9. Admin dashboard – ADMIN only

```bash
curl -u admin:admin123 http://localhost:8080/admin/dashboard
```

## Expected security responses

- `200 OK`: Request succeeded.
- `201 Created`: Student created.
- `204 No Content`: Student deleted.
- `401 Unauthorized`: Missing or invalid credentials.
- `403 Forbidden`: Authenticated user does not have the required role.
- `404 Not Found`: Requested student does not exist.

For example, trying to create a student with the USER account should return `403 Forbidden`.

## Notes

- Student data is stored in memory and resets when the application restarts.
- This project is intended for learning and demonstration, not production deployment.
- In Spring Security, `.roles("ADMIN", "USER")` automatically creates the authorities `ROLE_ADMIN` and `ROLE_USER`; therefore, `hasRole("ADMIN")` and `hasAnyRole("USER", "ADMIN")` are the appropriate matchers.

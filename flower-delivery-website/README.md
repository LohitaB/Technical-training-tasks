# Flower Delivery Website — Petal & Bloom

A Spring Boot web application for browsing flower bouquets, creating customer accounts, adding flowers to a shopping cart, placing delivery orders, and managing the flower catalogue through an admin dashboard.

## Technology used

- Java 21
- Spring Boot 4.2.0 (retained from the uploaded Maven project)
- Spring MVC and Thymeleaf
- Spring Data JPA / Hibernate
- Spring Security with BCrypt password hashing
- MySQL for persistent deployment
- H2 for local development
- Maven

## Project structure

```text
flower-delivery-website/
├── .mvn/wrapper/maven-wrapper.properties
├── mvnw
├── mvnw.cmd
├── pom.xml
├── README.md
└── src/
    └── main/
        ├── java/com/example/flowerdelivery/
        │   ├── FlowerDeliveryApplication.java
        │   ├── config/
        │   │   ├── DataInitializer.java
        │   │   └── SecurityConfig.java
        │   ├── controller/
        │   │   ├── AdminController.java
        │   │   ├── CartController.java
        │   │   ├── CheckoutController.java
        │   │   └── WebsiteController.java
        │   ├── model/
        │   │   ├── AppUser.java
        │   │   ├── CustomerOrder.java
        │   │   └── Flower.java
        │   ├── repository/
        │   │   ├── CustomerOrderRepository.java
        │   │   ├── FlowerRepository.java
        │   │   └── UserRepository.java
        │   └── service/
        │       ├── CustomUserDetailsService.java
        │       ├── FlowerService.java
        │       ├── OrderService.java
        │       └── RegistrationService.java
        └── resources/
            ├── application.properties
            ├── application-mysql.properties
            ├── static/css/style.css
            └── templates/
                ├── fragments/header.html
                ├── index.html
                ├── flowers.html
                ├── flower-details.html
                ├── login.html
                ├── register.html
                ├── cart.html
                ├── checkout.html
                ├── order-success.html
                ├── orders.html
                ├── admin.html
                └── flower-form.html
```

## Main features

1. Public home page and flower catalogue.
2. Flower search by name or category.
3. Flower detail page with price and stock.
4. Customer registration and login.
5. BCrypt password encoding.
6. Session-based shopping cart.
7. Checkout and order placement.
8. Customer order history.
9. Admin dashboard to add, edit and delete flowers.
10. Inventory stock reduction after successful order placement.
11. Role-based access: customers can shop; administrators can manage inventory and view all orders.

## Run locally

Prerequisites: JDK 21 and Maven (or use the included Maven Wrapper).

Linux/macOS:
```bash
./mvnw spring-boot:run
```

Windows:
```bat
mvnw.cmd spring-boot:run
```

Or:
```bash
mvn spring-boot:run
```

Open http://localhost:8080.

The default local profile uses an H2 file database stored in `./data`. H2 console is available at http://localhost:8080/h2-console while the app is running.

## Default administrator

- Username: `admin`
- Password: `Admin@123`

Change this demo password and implement a secure administrator provisioning process before deploying publicly. Customers can create their own accounts using the Register page.

## Use MySQL

1. Create a database named `flower_delivery_db` in MySQL (or allow the configured JDBC URL to create it).
2. Set environment variables:
   - `DB_URL=jdbc:mysql://localhost:3306/flower_delivery_db`
   - `DB_USERNAME=your_mysql_username`
   - `DB_PASSWORD=your_mysql_password`
3. Run with the MySQL profile:

```bash
./mvnw spring-boot:run -Dspring-boot.run.profiles=mysql
```

On Windows:
```bat
mvnw.cmd spring-boot:run -Dspring-boot.run.profiles=mysql
```

## Important notes

- The uploaded source set contained the Maven POM, Git ignore/attributes files and Maven wrapper scripts, but no existing CRM Java classes or HTML pages. This project therefore replaces the CRM Maven identity and supplies a complete Flower Delivery Website implementation.
- Product photos are loaded from Unsplash image URLs and require an internet connection. Replace these URLs with your own licensed product images for deployment.
- This is a starter academic project. Before production use, add payment gateway integration, email/SMS order notifications, delivery tracking, stronger validation, rate limiting, secure admin account setup, and deployment secrets.

# 🚖 TripEase — Cab Booking Backend

A RESTful backend service for a cab booking platform, built with **Spring Boot 3** and **Java 21**. The project exposes a full set of APIs for managing users, cabs, drivers and bookings, all documented and explorable via a Swagger UI dashboard.

---

## 🛠️ Tech Stack

| Layer | Technology |
|---|---|
| Language | Java 21 |
| Framework | Spring Boot 3.5.5 |
| ORM | Spring Data JPA (Hibernate) |
| Database | MySQL |
| API Docs | SpringDoc OpenAPI (Swagger UI) |
| Email | Spring Boot Mail |
| Boilerplate | Lombok |
| Build Tool | Maven (via Maven Wrapper) |

---

## 🚀 Getting Started

### Prerequisites

- Java 21+
- Maven 3.8+
- MySQL 8+ running locally

### 1. Clone the repository

```bash
git clone https://github.com/bhanug729/tripease.git
cd tripease
```

### 2. Configure the database

Create a MySQL database and update `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/cab_booking_db
spring.datasource.username=<your_mysql_username>
spring.datasource.password=<your_mysql_password>
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

### 3. Configure email (optional)

To enable email notifications, add to `application.properties`:

```properties
spring.mail.host=smtp.gmail.com
spring.mail.port=587
spring.mail.username=<your_email@gmail.com>
spring.mail.password=<your_app_password>
spring.mail.properties.mail.smtp.auth=true
spring.mail.properties.mail.smtp.starttls.enable=true
```

The application will start on **http://localhost:8080**.

---

## 📖 API Documentation

All APIs are available and explorable via the **Swagger UI** dashboard:

```
http://localhost:8080/swagger-ui/index.html
```

The OpenAPI JSON spec is available at:

```
http://localhost:8080/v3/api-docs
```

---

## 📁 Project Structure

```
Cab-Booking/
├── src/
│   ├── main/
│   │   ├── java/com/example/tripease/
│   │   │   ├── controller/      # REST API controllers
│   │   │   ├── service/         # Business logic
│   │   │   ├── repository/      # JPA repositories
│   │   │   ├── model/           # Entity classes
│   │   │   └── dto/             # Data Transfer Objects
│   │   └── resources/
│   │       └── application.properties
│   └── test/                    # Unit & integration tests
├── pom.xml
└── mvnw / mvnw.cmd
```

---

## 🔧 Dependencies

| Dependency | Purpose |
|---|---|
| `spring-boot-starter-web` | REST API layer |
| `spring-boot-starter-data-jpa` | ORM and database access |
| `mysql-connector-j` | MySQL JDBC driver |
| `springdoc-openapi-starter-webmvc-ui` | Swagger UI & OpenAPI docs |
| `spring-boot-starter-mail` | Email notification support |
| `lombok` | Reduces boilerplate (getters, setters, builders) |

---

## 🛣️ Roadmap

- [x] Project setup with Spring Boot 3
- [x] Database integration with MySQL
- [x] Swagger API documentation
- [x] Email notification support
- [x] Ride booking & status management
- [x] User, Cab & Driver management
- [x] Fare calculation engine
- [ ] User authentication & authorization (Spring Security / JWT)
- [ ] Real-time ride tracking
- [ ] Payment integration

> ⚠️ **Note:** This project is currently **in progress**. Some features may be incomplete or subject to change.

---

## 🤝 Contributing

Contributions are welcome! To contribute:

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/your-feature`)
3. Commit your changes (`git commit -m 'Add your feature'`)
4. Push to the branch (`git push origin feature/your-feature`)
5. Open a Pull Request

---

## 📄 License

This project is open source. Feel free to use and modify it for learning or personal projects.

---

## 👨‍💻 Author

**bhanug729** — [GitHub Profile](https://github.com/bhanug729)

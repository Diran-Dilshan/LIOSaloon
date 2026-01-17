# Lio Saloon - Booking Application

A Spring Boot application for managing saloon bookings.

## Project Structure

```
lio-saloon/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/liosaloon/
│   │   │       ├── LioSaloonApplication.java  (Main Spring Boot Application)
│   │   │       └── controller/               (Spring Controllers)
│   │   └── resources/
│   │       ├── templates/                    (HTML Templates)
│   │       ├── static/
│   │       │   ├── css/                     (CSS Stylesheets)
│   │       │   └── js/                      (JavaScript Files)
│   │       └── application.properties        (Configuration)
├── pom.xml                                    (Maven Configuration)
└── README.md                                  (This file)
```

## Prerequisites

- Java 17 or higher
- Maven 3.6 or higher

## Getting Started

### 1. Build the Application

```bash
mvn clean package
```

### 2. Run the Application

```bash
mvn spring-boot:run
```

Or using the packaged JAR:

```bash
java -jar target/lio-saloon-1.0.0.jar
```

### 3. Access the Application

Open your browser and navigate to:
- Home: http://localhost:8080
- Booking: http://localhost:8080/booking
- H2 Console: http://localhost:8080/h2-console (for development)

## Technologies Used

- **Spring Boot 3.2.0** - Web framework
- **Spring Data JPA** - ORM and database access
- **Thymeleaf** - Template engine
- **H2 Database** - Embedded database (development)
- **Lombok** - Reduce boilerplate code
- **Maven** - Build tool

## Development

### Add New Features

1. Create entity classes in `src/main/java/com/liosaloon/entity/`
2. Create repositories in `src/main/java/com/liosaloon/repository/`
3. Create services in `src/main/java/com/liosaloon/service/`
4. Create controllers in `src/main/java/com/liosaloon/controller/`
5. Add HTML templates in `src/main/resources/templates/`

### Database Configuration

To change from H2 to MySQL or PostgreSQL, update `application.properties`:

**MySQL Example:**
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/lio_saloon
spring.datasource.username=root
spring.datasource.password=your_password
spring.jpa.database-platform=org.hibernate.dialect.MySQLDialect
```

## Project Features

- Home page with saloon information
- Booking page for appointment reservation
- Responsive design with CSS styling
- Dynamic interactions with JavaScript

## License

MIT License

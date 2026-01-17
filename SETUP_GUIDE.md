# This document summarizes the Spring Boot application structure and setup

## Project Overview
Lio Saloon is a Spring Boot web application for managing salon appointments and services.

## Project Structure

### Directory Layout
```
lio-saloon/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/liosaloon/
│   │   │       ├── LioSaloonApplication.java         (Main entry point)
│   │   │       ├── controller/
│   │   │       │   ├── HomeController.java           (Web page routes)
│   │   │       │   └── BookingApiController.java     (REST API for bookings)
│   │   │       ├── model/
│   │   │       │   └── Booking.java                  (Booking entity)
│   │   │       ├── repository/
│   │   │       │   └── BookingRepository.java        (Database access)
│   │   │       └── service/
│   │   │           └── BookingService.java           (Business logic)
│   │   └── resources/
│   │       ├── templates/
│   │       │   ├── index.html                        (Home page)
│   │       │   └── booking.html                      (Booking page)
│   │       ├── static/
│   │       │   ├── css/
│   │       │   │   └── styles.css                    (Stylesheets)
│   │       │   └── js/
│   │       │       └── script.js                     (JavaScript)
│   │       └── application.properties                (Configuration)
├── pom.xml                                            (Maven dependencies)
├── README.md                                          (Project documentation)
└── .gitignore                                         (Git ignore rules)
```

## Key Features

### Frontend
- **Responsive Design**: Mobile-first approach with Tailwind-like styling
- **Interactive Components**: Testimonials slider, gallery, navigation
- **Booking Form**: Comprehensive appointment booking with time slot selection
- **Accessibility**: Font Awesome icons and semantic HTML

### Backend
- **Spring Boot 3.2.0**: Latest Spring Boot framework
- **Spring Data JPA**: Easy database operations
- **H2 Database**: Embedded database for development
- **REST API**: RESTful endpoints for booking management
- **Thymeleaf**: Server-side template rendering

### Controllers
1. **HomeController**
   - GET `/` → Home page
   - GET `/booking` → Booking page

2. **BookingApiController**
   - POST `/api/bookings` → Create new booking
   - GET `/api/bookings` → Get all bookings
   - GET `/api/bookings/{id}` → Get specific booking
   - GET `/api/bookings/email/{email}` → Get bookings by email
   - GET `/api/bookings/status/confirmed` → Get confirmed bookings
   - PUT `/api/bookings/{id}` → Update booking
   - DELETE `/api/bookings/{id}` → Cancel booking

## Database Schema

### Bookings Table
```sql
CREATE TABLE bookings (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(255) NOT NULL,
    phone VARCHAR(20) NOT NULL,
    email VARCHAR(255) NOT NULL,
    service VARCHAR(100) NOT NULL,
    date VARCHAR(20) NOT NULL,
    time VARCHAR(10) NOT NULL,
    stylist VARCHAR(100),
    notes TEXT,
    status VARCHAR(20) DEFAULT 'CONFIRMED',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
```

## Configuration (application.properties)

```properties
server.port=8080
spring.jpa.hibernate.ddl-auto=update
spring.datasource.url=jdbc:h2:mem:testdb
```

## Dependencies Used

- **Spring Boot Starter Web**: Web application support
- **Spring Boot Starter Thymeleaf**: Template engine
- **Spring Boot Starter Data JPA**: ORM framework
- **H2 Database**: Embedded relational database
- **Lombok**: Reduce boilerplate code
- **Font Awesome 6.4.0**: Icon library

## Building and Running

### Prerequisites
- Java 17+
- Maven 3.6+

### Build
```bash
cd c:\Users\2\Downloads\final_project\Lio_Saloon
mvn clean package
```

### Run
```bash
mvn spring-boot:run
```

### Access
- Home: http://localhost:8080
- Booking: http://localhost:8080/booking
- API Docs: Use Postman or similar tools for `/api/bookings` endpoints
- H2 Console: http://localhost:8080/h2-console (username: sa, password: empty)

## Development Notes

### Adding New Services
1. Modify `booking.html` to add service options
2. Update `application.properties` for pricing
3. Services are stored as strings in the Booking model

### Database
- Default uses H2 in-memory database
- To persist data, configure MySQL/PostgreSQL in `application.properties`

### Styling
- CSS variables defined in `:root`
- Responsive breakpoints at 768px
- Smooth animations and transitions throughout

### JavaScript
- Vanilla JS (no jQuery dependency)
- Time slot selection with validation
- Form submission with AJAX to REST API
- Mobile menu toggle for hamburger navigation

## Next Steps for Production

1. **Database**: Replace H2 with MySQL/PostgreSQL
2. **Authentication**: Add Spring Security for admin login
3. **Email**: Configure Spring Mail for booking confirmations
4. **Validation**: Add server-side validation using @Valid annotations
5. **Testing**: Add unit and integration tests
6. **Deployment**: Configure for AWS/Azure deployment

## File Organization

- **Templates**: Thymeleaf templates in `src/main/resources/templates/`
- **Static Assets**: CSS and JS in `src/main/resources/static/`
- **Java Classes**: Organized by feature (controller, service, repository, model)
- **Configuration**: `application.properties` in `src/main/resources/`

## API Response Format

### Successful Booking Creation
```json
{
    "id": 1,
    "name": "John Doe",
    "phone": "+94112345678",
    "email": "john@example.com",
    "service": "Haircut",
    "date": "2025-01-20",
    "time": "10:00",
    "stylist": "Emma Rodriguez",
    "notes": "Trim and fade",
    "status": "CONFIRMED",
    "createdAt": "2025-01-15T10:30:00"
}
```

## Troubleshooting

- **Port already in use**: Change `server.port` in `application.properties`
- **Database locked**: Clear H2 files in project directory
- **CSS not loading**: Ensure static files are in correct directory
- **API returning 404**: Check controller request mappings

---
Created: January 15, 2025
Version: 1.0.0

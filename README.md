# Travel Booking Platform

A comprehensive Spring Boot application for travel ticket booking with a modern web interface.

## Features

- **User Management**: Registration, login, and user profile management
- **Route Management**: Create and manage travel routes (Bus, Train, Flight, Ferry)
- **Booking System**: Complete booking workflow with seat management
- **Ticket Management**: Generate and manage tickets for bookings
- **Real-time Search**: Search for available routes with filters
- **Responsive UI**: Modern, mobile-friendly web interface
- **Security**: Spring Security integration with password encryption
- **Database**: MySQL integration with JPA/Hibernate

## Technology Stack

- **Backend**: Spring Boot 3.2.0, Spring Security, Spring Data JPA
- **Database**: MySQL 8.0
- **Frontend**: HTML5, CSS3, JavaScript, Bootstrap 5
- **Build Tool**: Maven
- **Java Version**: 17

## Prerequisites

- Java 17 or higher
- MySQL 8.0 or higher
- Maven 3.6 or higher

## Setup Instructions

### 1. Database Setup

1. Install MySQL 8.0
2. Create a database named `travel_booking`
3. Update the database credentials in `src/main/resources/application.properties`:
   ```properties
   spring.datasource.username=your_username
   spring.datasource.password=your_password
   ```

### 2. Application Configuration

Update the following in `src/main/resources/application.properties`:

```properties
# Database Configuration
spring.datasource.url=jdbc:mysql://localhost:3306/travel_booking?createDatabaseIfNotExist=true&useSSL=false&serverTimezone=UTC
spring.datasource.username=root
spring.datasource.password=your_mysql_password

# Mail Configuration (Optional - for booking confirmations)
spring.mail.host=smtp.gmail.com
spring.mail.port=587
spring.mail.username=your-email@gmail.com
spring.mail.password=your-app-password
```

### 3. Running the Application

1. Clone or download the project
2. Navigate to the project directory
3. Run the application:
   ```bash
   mvn spring-boot:run
   ```
4. Open your browser and navigate to `http://localhost:8080`

## API Endpoints

### User Management
- `POST /api/users/register` - Register a new user
- `POST /api/users/login` - User login
- `GET /api/users/{id}` - Get user by ID
- `PUT /api/users/{id}` - Update user
- `DELETE /api/users/{id}` - Delete user

### Route Management
- `GET /api/routes` - Get all routes
- `GET /api/routes/{id}` - Get route by ID
- `POST /api/routes` - Create new route
- `PUT /api/routes/{id}` - Update route
- `DELETE /api/routes/{id}` - Delete route
- `GET /api/routes/search` - Search routes by origin/destination
- `GET /api/routes/search-available` - Search available routes

### Booking Management
- `POST /api/bookings` - Create new booking
- `GET /api/bookings/{id}` - Get booking by ID
- `GET /api/bookings/reference/{reference}` - Get booking by reference
- `GET /api/bookings/user/{userId}` - Get user bookings
- `PUT /api/bookings/{id}/confirm` - Confirm booking
- `PUT /api/bookings/{id}/cancel` - Cancel booking

### Ticket Management
- `GET /api/tickets/{id}` - Get ticket by ID
- `GET /api/tickets/number/{ticketNumber}` - Get ticket by number
- `GET /api/tickets/user/{userId}` - Get user tickets
- `PUT /api/tickets/{id}/cancel` - Cancel ticket
- `PUT /api/tickets/{id}/use` - Mark ticket as used

## Default Admin Account

The application creates a default admin account:
- **Username**: admin
- **Email**: admin@travel.com
- **Password**: admin123

## Sample Data

The application automatically creates sample routes for different transport types:
- Bus routes (New York to Boston, Los Angeles to San Francisco)
- Train routes (Chicago to Detroit, Seattle to Portland)
- Flight routes (Miami to Orlando, Denver to Las Vegas)
- Ferry routes (Seattle to Victoria)

## Features Overview

### For Users
1. **Registration & Login**: Secure user authentication
2. **Route Search**: Search for available routes with filters
3. **Booking**: Book tickets with passenger details
4. **Ticket Management**: View and manage tickets
5. **Booking History**: View past and current bookings

### For Administrators
1. **Route Management**: Add, edit, and delete routes
2. **User Management**: Manage user accounts
3. **Booking Oversight**: Monitor all bookings
4. **System Analytics**: View booking statistics

## Security Features

- Password encryption using BCrypt
- CORS configuration for cross-origin requests
- Role-based access control
- Input validation and sanitization
- SQL injection protection through JPA

## Database Schema

The application uses the following main entities:
- **User**: User accounts with roles
- **Route**: Travel routes with transport types
- **Booking**: Booking records with status tracking
- **Ticket**: Individual tickets for passengers

## Troubleshooting

### Common Issues

1. **Database Connection Error**: Ensure MySQL is running and credentials are correct
2. **Port Already in Use**: Change the port in `application.properties`
3. **Java Version Error**: Ensure Java 17+ is installed
4. **Maven Build Error**: Run `mvn clean install` first

### Logs

Check the console output for detailed error messages and application logs.

## Contributing

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Test thoroughly
5. Submit a pull request

## License

This project is open source and available under the MIT License.

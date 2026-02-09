# Event Management Microservices Project

A beginner-friendly microservices architecture for an Event Registration Platform built with Spring Boot, Spring Cloud, and PostgreSQL.

## 🏗️ Architecture Overview

This project consists of 5 microservices:

1. **Eureka Server** (Port 8761) - Service Discovery Server
2. **API Gateway** (Port 8080) - Single entry point for all client requests
3. **User Service** (Port 8081) - Handles user registration and management
4. **Event Service** (Port 8082) - Manages events (create, read, update, delete)
5. **Booking Service** (Port 8083) - Handles ticket bookings and confirmations

## 📋 Prerequisites

Before you begin, ensure you have the following installed:

- **Java 17** or higher
- **Maven 3.6+**
- **PostgreSQL 12+** (or use Docker Compose)
- **Docker** (optional, for running PostgreSQL)
- **IDE** (IntelliJ IDEA, Eclipse, or VS Code)

## 🚀 Quick Start Guide

### Step 1: Start PostgreSQL Database

#### Option A: Using Docker Compose (Recommended)
```bash
docker-compose up -d
```

#### Option B: Manual PostgreSQL Setup
1. Install PostgreSQL on your machine
2. Create three separate databases:
   - `user_db` (for User Service)
   - `event_db` (for Event Service)
   - `booking_db` (for Booking Service)
3. Update database credentials in `application.properties` files if needed

### Step 2: Start Services in Order

**Important:** Start services in the following order:

#### 1. Start Eureka Server
```bash
cd eureka-server
mvn spring-boot:run
```
Wait for it to start completely. You can verify by visiting: http://localhost:8761

#### 2. Start API Gateway
```bash
cd api-gateway
mvn spring-boot:run
```

#### 3. Start User Service
```bash
cd user-service
mvn spring-boot:run
```

#### 4. Start Event Service
```bash
cd event-service
mvn spring-boot:run
```

#### 5. Start Booking Service
```bash
cd booking-service
mvn spring-boot:run
```

### Step 3: Verify Services

1. **Eureka Dashboard**: http://localhost:8761
   - You should see all services registered

2. **API Gateway**: http://localhost:8080
   - This is your main entry point

## 📡 API Endpoints

All requests should go through the API Gateway at `http://localhost:8080`

### User Service Endpoints
- `POST /api/users/register` - Register a new user
- `GET /api/users` - Get all users
- `GET /api/users/{id}` - Get user by ID
- `GET /api/users/email/{email}` - Get user by email
- `PUT /api/users/{id}` - Update user
- `DELETE /api/users/{id}` - Delete user

### Event Service Endpoints
- `POST /api/events` - Create a new event
- `GET /api/events` - Get all events
- `GET /api/events/available` - Get available events
- `GET /api/events/{id}` - Get event by ID
- `PUT /api/events/{id}` - Update event
- `DELETE /api/events/{id}` - Delete event

### Booking Service Endpoints
- `POST /api/bookings` - Create a new booking
- `GET /api/bookings` - Get all bookings
- `GET /api/bookings/{id}` - Get booking by ID
- `GET /api/bookings/user/{userId}` - Get bookings by user
- `GET /api/bookings/event/{eventId}` - Get bookings by event
- `PUT /api/bookings/{id}/cancel` - Cancel a booking
- `DELETE /api/bookings/{id}` - Delete booking

## 🧪 Testing the APIs

### Example: Register a User
```bash
curl -X POST http://localhost:8080/api/users/register \
  -H "Content-Type: application/json" \
  -d '{
    "email": "john.doe@example.com",
    "firstName": "John",
    "lastName": "Doe",
    "phoneNumber": "1234567890"
  }'
```

### Example: Create an Event
```bash
curl -X POST http://localhost:8080/api/events \
  -H "Content-Type: application/json" \
  -d '{
    "event_name": "Spring Boot Workshop",
    "event_description": "Learn Spring Boot from scratch",
    "event_date_time": "2024-12-25T10:00:00",
    "capacity": 50,
    "location": "Conference Hall A"
  }'
```

### Example: Create a Booking
```bash
curl -X POST http://localhost:8080/api/bookings \
  -H "Content-Type: application/json" \
  -d '{
    "userId": 1,
    "eventId": 1,
    "numberOfTickets": 2
  }'
```

## 📁 Project Structure

```
Event management/
├── eureka-server/          # Service Discovery
│   ├── src/
│   └── pom.xml
├── api-gateway/            # API Gateway
│   ├── src/
│   └── pom.xml
├── user-service/           # User Management
│   ├── src/
│   └── pom.xml
├── event-service/          # Event Management
│   ├── src/
│   └── pom.xml
├── booking-service/        # Booking Management
│   ├── src/
│   └── pom.xml
├── docker-compose.yml      # PostgreSQL setup
└── README.md              # This file
```

## 🔧 Configuration

### Database Configuration
Each microservice uses its own separate database (following microservices best practices):
- **User Service** → `user_db` database → `users` table
- **Event Service** → `event_db` database → `event` table
- **Booking Service** → `booking_db` database → `bookings` table

This ensures:
- **Data Isolation**: Each service owns its data
- **Independent Scaling**: Services can be scaled independently
- **Service Independence**: Changes to one database don't affect others

### Service Ports
- Eureka Server: 8761
- API Gateway: 8080
- User Service: 8081
- Event Service: 8082
- Booking Service: 8083

## 🎓 Learning Resources

### Key Concepts Used

1. **Microservices Architecture**: Breaking down the application into independent services
2. **Service Discovery (Eureka)**: Services register themselves and discover each other
3. **API Gateway**: Single entry point that routes requests to appropriate services
4. **Feign Client**: HTTP client for inter-service communication
5. **JPA/Hibernate**: Object-relational mapping for database operations

### Beginner Tips

1. **Start Simple**: Begin by understanding one service at a time
2. **Use Postman/Insomnia**: Easier than curl for testing APIs
3. **Check Logs**: Each service logs important information
4. **Eureka Dashboard**: Monitor which services are running
5. **Database**: Use a database client (pgAdmin, DBeaver) to see data

## 🐛 Troubleshooting

### Services not registering with Eureka
- Ensure Eureka Server is running first
- Check if ports are available
- Verify `eureka.client.service-url.defaultZone` in application.properties

### Database Connection Issues
- Verify PostgreSQL is running
- Check database credentials
- Ensure database `event_management` exists

### Port Already in Use
- Change the port in `application.properties`
- Or stop the service using that port

## 📝 Next Steps

1. Add authentication and authorization (Spring Security)
2. Implement API versioning
3. Add request/response validation
4. Implement circuit breakers (Resilience4j)
5. Add logging and monitoring
6. Create unit and integration tests
7. Add Docker containers for each service
8. Implement message queues (RabbitMQ/Kafka)

## 🤝 Contributing

This is a learning project. Feel free to:
- Add new features
- Improve documentation
- Fix bugs
- Add tests

## 📄 License

This project is for educational purposes.

## 💡 Tips for Beginners

1. **Read the code**: Start with one service and understand it completely
2. **Test incrementally**: Test each service as you start it
3. **Use IDE**: IntelliJ IDEA or VS Code with Java extensions
4. **Check Eureka**: Always verify services are registered
5. **Database**: Learn basic SQL to understand data flow

Happy Learning! 🎉
# EventMangementBackend

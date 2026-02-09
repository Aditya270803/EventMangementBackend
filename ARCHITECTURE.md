# Architecture Overview

## System Architecture Diagram

```
┌─────────────────────────────────────────────────────────────┐
│                        Client (Browser/Postman)              │
└────────────────────────────┬────────────────────────────────┘
                             │
                             │ HTTP Requests
                             ▼
┌─────────────────────────────────────────────────────────────┐
│                    API Gateway (Port 8080)                   │
│              - Routes requests to services                    │
│              - Single entry point                            │
└────────────────────────────┬────────────────────────────────┘
                             │
        ┌────────────────────┼────────────────────┐
        │                    │                    │
        ▼                    ▼                    ▼
┌──────────────┐    ┌──────────────┐    ┌──────────────┐
│ User Service │    │Event Service │    │Booking Service│
│  (Port 8081) │    │ (Port 8082)  │    │ (Port 8083)  │
└──────┬───────┘    └──────┬───────┘    └──────┬───────┘
       │                    │                   │
       │                    │                   │
       └────────────────────┼───────────────────┘
                           │
                           ▼
              ┌────────────────────────┐
              │   Eureka Server        │
              │   (Port 8761)          │
              │   Service Discovery    │
              └────────────────────────┘
                           │
        ┌──────────────────┼──────────────────┐
        │                  │                  │
        ▼                  ▼                  ▼
        ┌──────────────┐  ┌──────────────┐  ┌──────────────┐
│   PostgreSQL │  │   PostgreSQL │  │   PostgreSQL │
│   Database   │  │   Database   │  │   Database   │
│  (Port 5432) │  │  (Port 5432) │  │  (Port 5432) │
└──────────────┘  └──────────────┘  └──────────────┘
   user_db            event_db          booking_db
   (users table)      (event table)     (bookings table)
```

## Component Details

### 1. Eureka Server
- **Purpose**: Service Discovery and Registration
- **Port**: 8761
- **Function**: 
  - Services register themselves when they start
  - Services can discover other services by name
  - Provides a dashboard to monitor services

### 2. API Gateway
- **Purpose**: Single entry point for all client requests
- **Port**: 8080
- **Function**:
  - Routes requests to appropriate microservices
  - Load balancing between service instances
  - Can add cross-cutting concerns (logging, security)

### 3. User Service
- **Purpose**: User management
- **Port**: 8081
- **Database**: `user_db`
- **Database Table**: `users`
- **Responsibilities**:
  - User registration
  - User CRUD operations
  - User lookup by email/ID

### 4. Event Service
- **Purpose**: Event management
- **Port**: 8082
- **Database**: `event_db`
- **Database Table**: `event`
- **Responsibilities**:
  - Event creation and management
  - Event capacity tracking
  - Event availability checks

### 5. Booking Service
- **Purpose**: Ticket booking management
- **Port**: 8083
- **Database**: `booking_db`
- **Database Table**: `bookings`
- **Responsibilities**:
  - Create bookings
  - Manage booking status
  - Cancel bookings
  - Communicate with Event Service (via Feign)

## Data Flow Examples

### Example 1: User Registration
```
Client → API Gateway → User Service → PostgreSQL
                      ↓
                   Response → API Gateway → Client
```

### Example 2: Create Booking
```
Client → API Gateway → Booking Service
                      ↓
                   Feign Call → Event Service (check capacity)
                      ↓
                   Update Event Capacity
                      ↓
                   Save Booking → PostgreSQL
                      ↓
                   Response → API Gateway → Client
```

### Example 3: Service Discovery
```
1. Services start and register with Eureka
2. API Gateway queries Eureka for service locations
3. API Gateway routes requests using service names
```

## Technology Stack

| Component | Technology |
|-----------|-----------|
| Framework | Spring Boot 3.2.0 |
| Cloud | Spring Cloud 2023.0.0 |
| Service Discovery | Netflix Eureka |
| API Gateway | Spring Cloud Gateway |
| Database | PostgreSQL 15 |
| ORM | Spring Data JPA / Hibernate |
| Inter-Service Communication | OpenFeign |
| Build Tool | Maven |
| Language | Java 17 |

## Key Design Patterns

### 1. Microservices Architecture
- Each service is independent
- Services can be developed, deployed, and scaled independently
- Each service has its own database (Database per Service pattern)

### 2. Service Discovery
- Services register with Eureka
- Services discover each other by name
- No hardcoded URLs needed

### 3. API Gateway Pattern
- Single entry point
- Hides internal service structure
- Can implement cross-cutting concerns

### 4. Feign Client
- Declarative HTTP client
- Simplifies inter-service communication
- Used by Booking Service to call Event Service

## Scalability Considerations

### Current Setup (Single Instance)
- Each service runs as a single instance
- Suitable for development and learning

### Production Considerations
- Run multiple instances of each service
- Eureka handles load balancing
- API Gateway distributes requests
- Database connection pooling
- Caching layer (Redis)
- Message queues for async operations

## Security Considerations (Future Enhancements)

1. **Authentication**: JWT tokens
2. **Authorization**: Role-based access control
3. **API Security**: Rate limiting, CORS
4. **Data Encryption**: HTTPS, encrypted database connections
5. **Service-to-Service**: Mutual TLS

## Monitoring & Observability (Future Enhancements)

1. **Logging**: Centralized logging (ELK Stack)
2. **Metrics**: Prometheus + Grafana
3. **Tracing**: Distributed tracing (Zipkin/Jaeger)
4. **Health Checks**: Actuator endpoints
5. **Circuit Breakers**: Resilience4j

## Deployment Options

### Development
- Run services locally
- Use Docker Compose for database

### Production
- Containerize each service (Docker)
- Use Kubernetes for orchestration
- Use cloud services (AWS, Azure, GCP)

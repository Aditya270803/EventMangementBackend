# API Examples

Complete examples for testing all endpoints using curl and Postman.

## Base URL
All requests go through API Gateway: `http://localhost:8080`

---

## 👤 User Service APIs

### 1. Register a New User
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

**Response:**
```json
{
  "id": 1,
  "email": "john.doe@example.com",
  "firstName": "John",
  "lastName": "Doe",
  "phoneNumber": "1234567890",
  "createdAt": "2024-01-15T10:30:00"
}
```

### 2. Get All Users
```bash
curl -X GET http://localhost:8080/api/users
```

### 3. Get User by ID
```bash
curl -X GET http://localhost:8080/api/users/1
```

### 4. Get User by Email
```bash
curl -X GET http://localhost:8080/api/users/email/john.doe@example.com
```

### 5. Update User
```bash
curl -X PUT http://localhost:8080/api/users/1 \
  -H "Content-Type: application/json" \
  -d '{
    "firstName": "Jane",
    "lastName": "Doe",
    "phoneNumber": "9876543210"
  }'
```

### 6. Delete User
```bash
curl -X DELETE http://localhost:8080/api/users/1
```

---

## 🎉 Event Service APIs

### 1. Create an Event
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

**Response:**
```json
{
  "id": 1,
  "event_name": "Spring Boot Workshop",
  "event_description": "Learn Spring Boot from scratch",
  "event_date_time": "2024-12-25T10:00:00",
  "capacity": 50,
  "location": "Conference Hall A"
}
```

### 2. Get All Events
```bash
curl -X GET http://localhost:8080/api/events
```

### 3. Get Available Events
```bash
curl -X GET http://localhost:8080/api/events/available
```

### 4. Get Event by ID
```bash
curl -X GET http://localhost:8080/api/events/1
```

### 5. Update Event
```bash
curl -X PUT http://localhost:8080/api/events/1 \
  -H "Content-Type: application/json" \
  -d '{
    "event_name": "Advanced Spring Boot",
    "event_description": "Advanced topics in Spring Boot",
    "event_date_time": "2024-12-26T14:00:00",
    "capacity": 100,
    "location": "Conference Hall B"
  }'
```

### 6. Delete Event
```bash
curl -X DELETE http://localhost:8080/api/events/1
```

---

## 🎫 Booking Service APIs

### 1. Create a Booking
```bash
curl -X POST http://localhost:8080/api/bookings \
  -H "Content-Type: application/json" \
  -d '{
    "userId": 1,
    "eventId": 1,
    "numberOfTickets": 2
  }'
```

**Response:**
```json
{
  "id": 1,
  "userId": 1,
  "eventId": 1,
  "numberOfTickets": 2,
  "bookingStatus": "CONFIRMED",
  "bookingDate": "2024-01-15T11:00:00"
}
```

### 2. Get All Bookings
```bash
curl -X GET http://localhost:8080/api/bookings
```

### 3. Get Booking by ID
```bash
curl -X GET http://localhost:8080/api/bookings/1
```

### 4. Get Bookings by User
```bash
curl -X GET http://localhost:8080/api/bookings/user/1
```

### 5. Get Bookings by Event
```bash
curl -X GET http://localhost:8080/api/bookings/event/1
```

### 6. Cancel Booking
```bash
curl -X PUT http://localhost:8080/api/bookings/1/cancel
```

### 7. Delete Booking
```bash
curl -X DELETE http://localhost:8080/api/bookings/1
```

---

## 🔄 Complete Workflow Example

### Step 1: Register a User
```bash
curl -X POST http://localhost:8080/api/users/register \
  -H "Content-Type: application/json" \
  -d '{
    "email": "alice@example.com",
    "firstName": "Alice",
    "lastName": "Smith",
    "phoneNumber": "555-0100"
  }'
```
**Save the user ID from response (e.g., id: 1)**

### Step 2: Create an Event
```bash
curl -X POST http://localhost:8080/api/events \
  -H "Content-Type: application/json" \
  -d '{
    "event_name": "Java Conference 2024",
    "event_description": "Annual Java Developer Conference",
    "event_date_time": "2024-06-15T09:00:00",
    "capacity": 200,
    "location": "Convention Center"
  }'
```
**Save the event ID from response (e.g., id: 1)**

### Step 3: Create a Booking
```bash
curl -X POST http://localhost:8080/api/bookings \
  -H "Content-Type: application/json" \
  -d '{
    "userId": 1,
    "eventId": 1,
    "numberOfTickets": 3
  }'
```

### Step 4: Check Booking Status
```bash
curl -X GET http://localhost:8080/api/bookings/1
```

### Step 5: View User's Bookings
```bash
curl -X GET http://localhost:8080/api/bookings/user/1
```

---

## 📝 Postman Collection

You can import these into Postman:

### Environment Variables
- `base_url`: `http://localhost:8080`
- `user_id`: (set after creating user)
- `event_id`: (set after creating event)
- `booking_id`: (set after creating booking)

### Collection Structure
```
Event Management APIs
├── Users
│   ├── Register User
│   ├── Get All Users
│   ├── Get User by ID
│   ├── Get User by Email
│   ├── Update User
│   └── Delete User
├── Events
│   ├── Create Event
│   ├── Get All Events
│   ├── Get Available Events
│   ├── Get Event by ID
│   ├── Update Event
│   └── Delete Event
└── Bookings
    ├── Create Booking
    ├── Get All Bookings
    ├── Get Booking by ID
    ├── Get Bookings by User
    ├── Get Bookings by Event
    ├── Cancel Booking
    └── Delete Booking
```

---

## 🧪 Testing Tips

1. **Use Postman/Insomnia** for easier testing
2. **Check Eureka Dashboard** to see if services are up
3. **Check Database** to verify data is saved
4. **Check Service Logs** for debugging
5. **Test Error Cases**: Invalid IDs, duplicate emails, etc.

---

## ⚠️ Error Responses

### 400 Bad Request
```json
{
  "timestamp": "2024-01-15T10:30:00",
  "status": 400,
  "error": "Bad Request",
  "message": "Validation failed"
}
```

### 404 Not Found
```json
{
  "timestamp": "2024-01-15T10:30:00",
  "status": 404,
  "error": "Not Found",
  "message": "Resource not found"
}
```

### 500 Internal Server Error
Check service logs for details.

# 🚗 Uber Backend

A ride-sharing platform backend built with Spring Boot, MongoDB, and JWT authentication. This application provides a complete backend system for managing users, rides, and driver analytics in a ride-sharing ecosystem.

## ✨ Features

### 🔐 Authentication & Authorization
- **JWT-based authentication** for secure, stateless sessions
- **Role-based access control** with two user types:
  - `ROLE_USER` - Passengers who can request rides
  - `ROLE_DRIVER` - Drivers who can accept and complete rides
- **BCrypt password encryption** for secure credential storage

### 🚕 Ride Management
- **Request rides** - Passengers can create ride requests with pickup and drop locations
- **Accept rides** - Drivers can accept pending ride requests
- **Complete rides** - Mark rides as completed after drop-off
- **Ride tracking** - Monitor ride status (REQUESTED → ACCEPTED → COMPLETED)

### 📊 Analytics
- **Driver earnings** - Calculate total earnings per driver across all completed rides
- **MongoDB aggregation** - Efficient data processing using aggregation pipelines

## 🛠️ Technology Stack

- **Spring Boot 3.5.8** - Modern Java framework
- **MongoDB** - NoSQL database for flexible data storage
- **Spring Security** - Comprehensive security framework
- **JWT (jjwt 0.11.5)** - Token-based authentication
- **Lombok** - Reduces boilerplate code
- **Maven** - Dependency management and build tool

## 📁 Project Structure

```
src/main/java/com/sanaa/uberBackend/
├── config/              # Security and filter configurations
│   ├── JwtFilter.java           # JWT authentication filter
│   └── SecurityConfig.java      # Spring Security setup
├── controller/          # REST API endpoints
│   ├── AuthController.java      # /api/auth/** - Registration & login
│   ├── RideController.java      # /api/rides/** - Ride operations
│   └── AnalyticsController.java # /api/analytics/** - Driver stats
├── model/              # Data models
│   ├── User.java               # User entity
│   └── Ride.java               # Ride entity
├── repository/         # MongoDB repositories
│   ├── UserRepository.java
│   └── RideRepository.java
├── service/            # Business logic
│   ├── UserService.java        # User management
│   ├── RideService.java        # Ride operations
│   └── AnalyticsService.java   # Earnings calculations
└── util/               # Utilities
    └── JwtUtil.java            # JWT token operations
```

## 🚀 Getting Started

### Prerequisites
- Java 17 or higher
- MongoDB (local or Atlas)
- Maven 3.9+

### Configuration

Create `src/main/resources/application.properties`:

```properties
# MongoDB connection
spring.data.mongodb.uri={$MONGODB_URI}
spring.data.mongodb.database={$DATABASE_NAME}

# JWT secret (minimum 32 characters for HS256)
rideshare.jwt.secret=your-super-secret-key-here-at-least-32-characters-long

# Server port
server.port=8080
```

### Installation

1. **Clone the repository**
```bash
git clone <repository-url>
cd uberBackend
```

2. **Build the project**
```bash
./mvnw clean install
```

3. **Run the application**
```bash
./mvnw spring-boot:run
```

The server will start at `http://localhost:8080`

## 📡 API Endpoints

### Authentication (Public)

#### Register a new user
```http
POST /api/auth/register
Content-Type: application/json

{
  "username": "john_doe",
  "password": "securePassword123",
  "role": "ROLE_USER"
}
```

#### Login
```http
POST /api/auth/login
Content-Type: application/json

{
  "username": "john_doe",
  "password": "securePassword123"
}

Response:
{
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9..."
}
```

### Rides (Authenticated)

All ride endpoints require the `Authorization` header:
```
Authorization: Bearer <your-jwt-token>
```

#### Create a ride request
```http
POST /api/rides
Content-Type: application/json
Authorization: Bearer <token>

{
  "pickupLocation": "123 Main St",
  "dropLocation": "456 Park Ave",
  "fare": 25.50
}
```

#### Accept a ride (Drivers only)
```http
POST /api/rides/accept/{rideId}
Authorization: Bearer <driver-token>
```

#### Complete a ride
```http
POST /api/rides/complete/{rideId}
Authorization: Bearer <token>
```

### Analytics (Authenticated)

#### Get driver earnings
```http
GET /api/analytics/driver/{driverUsername}/earnings
Authorization: Bearer <token>

Response: 1250.75
```

## 🔒 Security Features

### JWT Filter Pipeline
1. Extracts JWT token from `Authorization` header
2. Validates token signature and expiration
3. Loads user details from database
4. Sets authentication in Spring Security context
5. Allows request to proceed to controller

### Password Security
- Passwords are hashed using BCrypt (10 rounds by default)
- Plain-text passwords are never stored
- Authentication manager validates credentials securely

### Session Management
- Stateless sessions using JWT tokens
- No server-side session storage
- 24-hour token expiration (configurable)

## 🗄️ Database Schema

### Users Collection
```json
{
  "_id": "ObjectId",
  "username": "string (unique)",
  "password": "string (bcrypt hash)",
  "role": "ROLE_USER | ROLE_DRIVER"
}
```

### Rides Collection
```json
{
  "_id": "ObjectId",
  "passengerUsername": "string",
  "driverUsername": "string (nullable)",
  "pickupLocation": "string",
  "dropLocation": "string",
  "fare": "number",
  "status": "REQUESTED | ACCEPTED | COMPLETED"
}
```

## 🧪 Testing

Run tests using:
```bash
./mvnw test
```

## 🔧 Development

### Using Spring Boot DevTools
The project includes DevTools for automatic restart during development:
- Save any file and the application will restart automatically
- Speeds up development feedback loop

### Build for Production
```bash
./mvnw clean package
java -jar target/uberBackend-0.0.1-SNAPSHOT.jar
```

## 📝 Common Workflows

### Complete Ride Flow
1. **Passenger** registers and logs in
2. **Passenger** creates a ride request
3. **Driver** registers and logs in
4. **Driver** accepts the ride
5. **Driver** completes the ride
6. **Driver** checks earnings via analytics endpoint

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/amazing-feature`)
3. Commit your changes (`git commit -m 'Add amazing feature'`)
4. Push to the branch (`git push origin feature/amazing-feature`)
5. Open a Pull Request

## 📄 License

This project is for educational/demonstration purposes.

Made with 💖 by Sanaa
- GitHub: [@sanaa-duhh](https://github.com/sanaa-duhh)
- Project: [MockUberBackend](https://github.com/sanaa-duhh/MockUberBackend)
---

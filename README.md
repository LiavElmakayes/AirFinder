# Flight Search Application

A full-stack flight search application built with **Java Spring Boot** backend and **React** frontend, using **MongoDB** as the database.

## 🚀 Tech Stack

### Backend
- **Java 17**
- **Spring Boot 3.5.5**
- **Spring Data MongoDB**
- **Spring Web** (REST APIs)
- **Spring Boot Validation**
- **Spring Boot Actuator**
- **Spring Boot DevTools**

### Database
- **MongoDB**

### Frontend (Coming Soon)
- **React**
- **TypeScript**
- **Material-UI**

## 📁 Project Structure

```
Flight Search/
├── backend/                 # Spring Boot application
│   ├── src/main/java/com/flightsearch/backend/
│   │   ├── model/          # Data models (Flight)
│   │   ├── repository/     # Data access layer
│   │   ├── service/        # Business logic
│   │   ├── controller/     # REST API endpoints
│   │   └── config/         # Configuration classes
│   ├── src/main/resources/
│   │   └── application.properties
│   └── pom.xml
└── frontend/               # React application (coming soon)
```

## 🎯 Features

### Backend API Endpoints
- **GET** `/api/flights` - Get all flights
- **GET** `/api/flights/{id}` - Get flight by ID
- **POST** `/api/flights` - Create new flight
- **PUT** `/api/flights/{id}` - Update flight
- **DELETE** `/api/flights/{id}` - Delete flight
- **GET** `/api/flights/search?origin=X&destination=Y` - Search flights
- **GET** `/api/flights/search/advanced` - Advanced search with dates and price
- **GET** `/api/flights/search/price?minPrice=X&maxPrice=Y` - Search by price range
- **GET** `/api/flights/search/airline?airline=X` - Search by airline

### Sample Data
The application automatically creates 5 sample flights on startup:
- New York → London (British Airways)
- London → Paris (Air France)
- Paris → Tokyo (Japan Airlines)
- Tokyo → New York (American Airlines)
- New York → Los Angeles (Delta Airlines)

## 🛠️ Setup Instructions

### Prerequisites
- **Java 17** or higher
- **MongoDB** running on localhost:27017
- **Maven** (or use the included Maven wrapper)

### Backend Setup
1. **Navigate to backend directory:**
   ```bash
   cd backend
   ```

2. **Run the application:**
   ```bash
   ./mvnw spring-boot:run
   ```
   (On Windows: `mvnw.cmd spring-boot:run`)

3. **Verify it's running:**
   - Open http://localhost:8080
   - Check health: http://localhost:8080/actuator/health
   - View all flights: http://localhost:8080/api/flights

### MongoDB Setup
1. **Install MongoDB** (if not already installed)
2. **Start MongoDB service**
3. **Verify connection** on localhost:27017

## 🧪 Testing the API

### Get All Flights
```bash
curl http://localhost:8080/api/flights
```

### Search Flights
```bash
curl "http://localhost:8080/api/flights/search?origin=New%20York&destination=London"
```

### Create a Flight
```bash
curl -X POST http://localhost:8080/api/flights \
  -H "Content-Type: application/json" \
  -d '{
    "origin": "San Francisco",
    "destination": "Seattle",
    "departureTime": "2024-01-15T08:00:00",
    "arrivalTime": "2024-01-15T10:30:00",
    "airline": "Alaska Airlines",
    "price": 280.0,
    "availableSeats": 180
  }'
```

## 🔧 Configuration

### MongoDB Settings
- **Host**: localhost
- **Port**: 27017
- **Database**: flightsearch
- **Auto-index creation**: enabled

### Server Settings
- **Port**: 8080
- **CORS**: Enabled for all origins (development)

## 📊 Monitoring

- **Health Check**: http://localhost:8080/actuator/health
- **Application Info**: http://localhost:8080/actuator/info
- **Metrics**: http://localhost:8080/actuator/metrics

## 🚧 Next Steps

1. **Frontend Development**: Create React application
2. **User Authentication**: Add Spring Security
3. **Booking System**: Implement flight booking functionality
4. **Payment Integration**: Add payment processing
5. **Email Notifications**: Send booking confirmations

## 🤝 Contributing

This is a learning project. Feel free to:
- Add new features
- Improve existing code
- Fix bugs
- Add tests

## 📝 License

This project is for educational purposes.

---

**Happy Coding! 🚀✈️**

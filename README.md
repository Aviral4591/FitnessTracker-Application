# Fitness Tracker Backend API

## Overview

The **Fitness Tracker Backend API** is a backend system developed using **Java and Spring Boot** that allows users to manage workout activities and track their fitness progress.

The system provides secure **JWT-based authentication**, allowing users to sign up, log in, and manage their workout activities. Additionally, the system includes a **recommendation service** that fetch suggestions based on the user's workout.

This project demonstrates key backend development concepts such as:

- REST API development
- JWT authentication and authorization
- Database schema design
- JSON data handling
- Global exception handling
- API documentation using OpenAPI
- Unit testing with JUnit

The application follows a **Monolithic Architecture** with a layered design using Spring Boot.

---

# Key Features

## User Authentication and Authorization

Users can securely interact with the system using JWT-based authentication.

Features include:

- User registration (Sign-Up)
- User login
- JWT token generation
- Secure API endpoints
- Authorization using Spring Security

Only authenticated users can perform operations such as creating, updating, or deleting workout activities.

---

## Activity Management

The system allows users to manage their workout sessions.

Supported operations:

- Create new activities
- track activities

Each activity stores details such as workout type, duration, calories burned, and additional metrics.

---

## Recommendation Service

The recommendation service generates suggestions based on a user's previous activities.

These recommendations help users:

- Improve workout performance
- Maintain workout consistency
- Follow safety precautions
- Optimize training routines

---

## Global Exception Handling

A centralized **Global Exception Handler** ensures consistent error responses across the API.

# Tech Stack

## Backend

- Java
- Spring Boot
- Spring Security
- Spring Data JPA
- Hibernate

## Database

- MySQL

## Tools

- Maven
- OpenAPI / Swagger
- Lombok

---

# System Architecture

The project follows a **Monolithic layered architecture**.

```
Client Application
        |
        v
 REST Controllers
        |
        v
  Service Layer
        |
        v
 Repository Layer
        |
        v
     MySQL Database
```

---

# Project Structure

```
src/main/java/com/project/fitnessTracker

config
    SecurityConfig.java
    JwtFilter.java
    OpenApiConfig.java

controller
    AuthController.java
    ActivityController.java
    RecommendationController.java

service
    ActivityService.java
    RecommendationService.java
    UserService.java

repository
    UserRepository.java
    ActivityRepository.java
    RecommendationRepository.java

model
    User.java
    Activity.java
    Recommendation.java

dto
    LoginRequest.java
    RgisterRequest.java
    ActivityRequest.java
    RecommendationResponse.java
    UserResponse.java

exception
    GlobalExceptionHandler.java

security
    CustomUserDetailService
    JwtAuthFilter
    JwtUtil.java
    SecurityConfig
```

---

# Activity Entity

The **Activity** entity represents a workout session performed by a user.

Each activity belongs to a specific **user** and can have multiple **recommendations** generated based on that activity.

## Key Fields

| Field | Type | Description |
|------|------|-------------|
| id | UUID | Unique identifier |
| user | User | User who performed the activity |
| type | Enum | Workout type |
| additionalMetrics | JSON | Flexible metrics (distance, pace, heart rate) |
| duration | Integer | Workout duration |
| caloriesBurned | Integer | Calories burned |
| startTime | LocalDateTime | Activity start time |
| createdAt | LocalDateTime | Creation timestamp |
| updatedAt | LocalDateTime | Update timestamp |

### Example Activity JSON

```json
{
  "type": "RUNNING",
  "duration": 30,
  "caloriesBurned": 250,
  "startTime": "2026-03-10T07:30:00",
  "additionalMetrics": {
    "distance": 5.2,
    "pace": "6:00/km",
    "avgHeartRate": 140
  }
}
```

---

# Recommendation Entity

The **Recommendation** entity stores workout suggestions generated from user activity data.

Each recommendation is linked to both:

- a **User**
- a specific **Activity**

## Key Fields

| Field | Type | Description |
|------|------|-------------|
| id | UUID | Unique identifier |
| user | User | User receiving recommendation |
| activity | Activity | Activity associated with recommendation |
| type | String | Recommendation type |
| recommendation | String | Main recommendation text |
| improvements | JSON | List of improvement suggestions |
| suggestions | JSON | Additional workout suggestions |
| safety | JSON | Safety precautions |
| createdAt | LocalDateTime | Creation timestamp |
| updatedAt | LocalDateTime | Update timestamp |

### Example Recommendation JSON

```json
{
  "type": "PERFORMANCE",
  "recommendation": "Increase your running pace gradually to improve endurance.",
  "improvements": [
    "Increase weekly running distance by 10%",
    "Maintain consistent pace during long runs"
  ],
  "suggestions": [
    "Include interval training",
    "Add strength training twice a week"
  ],
  "safety": [
    "Stretch before running",
    "Stay hydrated"
  ]
}
```

---

# Entity Relationships

```
User
  |
  | (1:N)
  v
Activity
  |
  | (1:N)
  v
Recommendation
```

Explanation:

- A **User** can perform multiple activities.
- An **Activity** can generate multiple recommendations.
- Each **Recommendation** is linked to a specific activity and user.

---

# JSON Data Storage

The system uses **MySQL JSON columns** to store flexible structured data such as:

- additional workout metrics
- improvement suggestions
- safety precautions

This approach allows the schema to remain flexible while supporting complex data structures.

---

# API Endpoints

## Authentication APIs

### Sign Up

POST `/api/users/register`

Request:

```json
{
  "username": "john",
  "email": "john@example.com",
  "password": "password123"
}
```

---

### Login

POST `/api/users/login`

Response:

```json
{
  "token": "JWT_TOKEN"
}
```

---

## Activity APIs

Create Activity

POST `/api/activities`

Get All Activities

GET `/api/activities`

---

## Recommendation APIs

Get Recommendations

GET `/api/recommendations/activityId`

Returns recommendations based on activity.

---

# Security Implementation

Authentication flow:

```
User Login
     |
     v
JWT Token Generated
     |
     v
Client sends JWT in Authorization Header
     |
     v
Spring Security Filter validates token
     |
     v
Access granted to protected APIs
```

Example header:

```
Authorization: Bearer <JWT_TOKEN>
```

---

# Running the Project

## Clone Repository

```
git clone https://github.com/yourusername/fitness-tracker-api.git
```

## Navigate to Project

```
cd fitness-tracker-api
```

## Configure Database

Update `application.properties`:

```
spring.datasource.url=jdbc:mysql://localhost:3306/fitnessdb
spring.datasource.username=root
spring.datasource.password=yourpassword
```

## Build Project

```
mvn clean install
```

## Run Application

```
mvn spring-boot:run
```

Application will run at:

```
http://localhost:8080
```

---

# API Documentation

Swagger UI is available at:

```
http://localhost:8080/swagger-ui.html
```

This allows developers to test API endpoints directly from the browser.

---

# Future Improvements

- AI-based recommendation generation
- Activity analytics dashboard
- Microservices architecture
- Integration with wearable fitness devices
- Docker containerization
- Redis caching

---

# Author

Aviral Srivastava  
Backend Developer | Java | Spring Boot


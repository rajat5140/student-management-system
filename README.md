# Student Management System - Spring Boot JPA Project

## Project Overview

This is an advanced backend application built using Spring Boot and Spring Data JPA.

The project demonstrates real-world backend development concepts such as:

* Layered Architecture
* DTO Pattern
* Validation
* Exception Handling
* JPA Relationships
* REST APIs
* Hibernate ORM
* MySQL Integration

This project is designed to simulate an industry-level backend application structure.

---

# Tech Stack

| Technology      | Used        |
| --------------- | ----------- |
| Java            | 21          |
| Spring Boot     | 3           |
| Spring Data JPA | Yes         |
| Hibernate       | Yes         |
| MySQL           | Yes         |
| Gradle          | Yes         |
| Lombok          | Yes         |
| ModelMapper     | Yes         |
| Postman         | API Testing |

---

# Features

## Student APIs

* Create Student
* Get All Students
* Get Student By ID
* Delete Student

---

# Advanced Features

* DTO Mapping
* Global Exception Handling
* Validation Handling
* Many-to-One Relationship
* Many-to-Many Relationship
* Nested JSON APIs
* JPQL Queries
* Native Queries

---

# Project Structure

```text id="0qg91i"
src
└── main
    └── java
        └── com.example.studentjpa
            ├── controller
            ├── dto
            ├── entity
            ├── repository
            ├── service
            │     └── impl
            ├── exception
            └── config
```

---

# Entity Relationships

## Student → Address

* Many students can belong to one address
* Implemented using `@ManyToOne`

## Student ↔ Course

* Many students can enroll in many courses
* Implemented using `@ManyToMany`

---

# Validation Used

* `@NotBlank`
* `@Email`
* `@Pattern`
* `@Min`
* `@Max`

---

# API Endpoints

| Method | Endpoint         | Description       |
| ------ | ---------------- | ----------------- |
| POST   | `/students`      | Create Student    |
| GET    | `/students`      | Get All Students  |
| GET    | `/students/{id}` | Get Student By ID |
| DELETE | `/students/{id}` | Delete Student    |

---

# Sample Request Body

```json id="2e7j4n"
{
  "name": "Rajat Sharma",
  "email": "rajat@gmail.com",
  "mobile": "9876543210",
  "age": 23,
  "status": "ACTIVE",

  "address": {
    "city": "Pune",
    "state": "Maharashtra",
    "country": "India"
  },

  "courses": [
    {
      "courseName": "Spring Boot",
      "durationInMonths": 6
    },
    {
      "courseName": "Microservices",
      "durationInMonths": 4
    }
  ]
}
```

---

# Database Tables

The following tables are automatically generated using Hibernate:

* students
* addresses
* courses
* student_courses

---

# Setup Instructions

## 1. Clone Repository

```bash id="5c93ho"
git clone https://github.com/your-username/student-management-system.git
```

---

## 2. Open Project

Open the project using:

* VS Code
* IntelliJ IDEA

---

## 3. Configure MySQL

Create database:

```sql id="1j6w0m"
CREATE DATABASE student_db;
```

---

## 4. Configure application.properties

```properties id="v51g0p"
spring.datasource.url=jdbc:mysql://localhost:3306/student_db
spring.datasource.username=root
spring.datasource.password=root
```

---

## 5. Run Application

```bash id="4tz6fc"
./gradlew bootRun
```

Windows:

```bash id="8wqyig"
gradlew.bat bootRun
```

---

# API Testing

Use:

* Postman
* Thunder Client

to test APIs.

---

# Future Improvements

* Update API
* Pagination
* Sorting
* Swagger/OpenAPI
* Spring Security
* JWT Authentication
* Docker
* Unit Testing
* Deployment

---

# Author

Rajat

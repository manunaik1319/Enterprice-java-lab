
# ☕ Enterprise Java Lab File

## 🎓 Submitted by Manohar Bhukya

| Student Details | Information |
|-----------------|-------------|
| 👤 Name | Manohar Bhukya |
| 🆔 Roll Number | 12411105 |
| 📚 Section | CSE-B |
| 🎓 Branch | Computer Science and Engineering |
| 🏫 Institution | IIIT Sonepat |
| 📖 Subject | Enterprise Java Laboratory |

---

# 🚀 Student Record Management System

![Java](https://img.shields.io/badge/Java-21-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-green)
![MySQL](https://img.shields.io/badge/MySQL-blue)
![Maven](https://img.shields.io/badge/Maven-red)
![REST API](https://img.shields.io/badge/REST-API-purple)

## 📖 Project Overview

The Student Record Management System is an Enterprise Java
application developed using Spring Boot, Spring Data JPA,
Hibernate and MySQL.

The project demonstrates REST API development, CRUD operations,
database relationships, input validation, exception handling,
automated testing and API authentication through a series of
laboratory experiments.

---

## 🛠️ Technology Stack

| Technology | Purpose |
|------------|---------|
| Java 21 | Core programming language |
| Spring Boot | Backend application development |
| Spring Data JPA | Repository and database operations |
| Hibernate | Object-relational mapping |
| MySQL | Persistent database storage |
| Maven | Dependency management and project builds |
| Jakarta Validation | Input validation |
| Spring Security | API authentication |
| JUnit | Automated testing |
| MockMvc | REST API testing |
| cURL | Manual API testing |
| IntelliJ IDEA / VS Code | Development environment |

---

## 🧪 List of Laboratory Experiments

| Exp. No. | Experiment Title |
|----------|-----------------|
| 01 | Introduction to Spring Boot |
| 02 | Student Model and REST API |
| 03 | CRUD Operations Using ArrayList |
| 04 | MySQL Database Integration Using JPA |
| 05 | Derived Queries, Pagination and Sorting |
| 06 | One-to-Many Relationship: Student–Course |
| 07 | Input Validation and Centralized Exception Handling |
| 08 | REST API Testing Using cURL and JUnit |
| 09 | Basic Authentication Using Spring Security |

---

## 📚 Experiment 01 — Introduction to Spring Boot

**Aim:** To create a basic Spring Boot application
and implement a REST endpoint.

**Theory:** Spring Boot simplifies Java application development
through automatic configuration, dependency management and
an embedded Tomcat server. A REST controller handles HTTP
requests and returns responses to the client.

**Key Concepts:** Spring Boot, Maven, REST Controller,
GET Mapping and embedded Tomcat.

**Expected Result:** Display "Hello, Spring Boot!"
through the browser.

---

## 📚 Experiment 02 — Student Model and REST API

**Aim:** To create a Student model and retrieve student
information using REST APIs.

**Theory:** A Java model class represents student information,
including ID, name and email. Spring Boot automatically
converts Java objects into JSON responses, enabling
communication between the client and server.

**Key Concepts:** Classes, objects, constructors,
getters, setters and JSON serialization.

**Expected Result:** Retrieve student details in JSON format.

---

## 📚 Experiment 03 — CRUD Operations Using ArrayList

**Aim:** To implement Create, Read, Update and Delete
operations using Java Collections.

**Theory:** CRUD represents the four fundamental operations
used to manage data. An ArrayList temporarily stores
student objects in memory. REST endpoints allow clients
to add, retrieve, modify and delete student records.

Data stored in an ArrayList is lost when the application
restarts.

**Key Concepts:** ArrayList, GET, POST, PUT, DELETE,
RequestBody, PathVariable and ResponseEntity.

**Expected Result:** Perform CRUD operations on student
records and return appropriate HTTP responses.

---

## 📚 Experiment 04 — MySQL Database Integration

**Aim:** To establish permanent database storage using
Spring Data JPA, Hibernate and MySQL.

**Theory:** Spring Data JPA simplifies database operations
through repository interfaces. Hibernate maps Java entities
to relational database tables. JpaRepository provides
built-in CRUD methods without requiring manual SQL queries.

**Key Concepts:** JPA, Hibernate, Entity, Table,
Primary Key, JpaRepository and Dependency Injection.

**Expected Result:** Store and retrieve student records
permanently using MySQL.

---

## 📚 Experiment 05 — Derived Queries, Pagination and Sorting

**Aim:** To implement efficient searching, pagination
and sorting using Spring Data JPA.

**Theory:** Derived query methods automatically generate
database queries based on repository method names.
Pagination divides large datasets into smaller pages,
while sorting organizes records in ascending or descending
order.

**Key Concepts:**

- findByName
- findByNameContaining
- findByEmail
- Pageable
- Page
- Sort

**Expected Result:** Search, paginate and sort student
records through REST endpoints.

---

## 📚 Experiment 06 — One-to-Many Relationship

**Aim:** To establish a relationship between Student
and Course entities.

**Theory:** A one-to-many relationship allows one student
to be associated with multiple course records.
The @OneToMany annotation defines the student-side
relationship, while @ManyToOne maintains the owning
side and foreign key in the course table.

Cascade operations and orphan removal help manage
associated records.

**Key Concepts:** OneToMany, ManyToOne, Foreign Key,
CascadeType, orphanRemoval and CourseRepository.

**Expected Result:** Associate multiple courses with
a student and retrieve related information through APIs.

---

## 📚 Experiment 07 — Validation and Exception Handling

**Aim:** To validate incoming student information and
handle exceptions centrally.

**Theory:** Jakarta Validation ensures that incoming
student data satisfies predefined constraints.
The @Valid annotation triggers request validation.
Centralized exception handling returns meaningful
error responses instead of exposing lengthy stack traces.

**Key Concepts:**

- @NotBlank
- @Email
- @Positive
- @Valid
- @ExceptionHandler
- @RestControllerAdvice
- GlobalExceptionHandler

**Expected Result:** Reject invalid student information
with HTTP 400 Bad Request and readable validation messages.

---

## 📚 Experiment 08 — REST API and Automated Testing

**Aim:** To test REST APIs manually and automatically
using cURL, JUnit and Spring Boot.

**Theory:** API testing verifies application functionality,
HTTP responses and database operations. cURL enables
manual HTTP request testing, while JUnit and MockMvc
support automated verification of application behavior.

This experiment also introduces automatic student ID
generation using MySQL AUTO_INCREMENT.

**Key Concepts:** cURL, JUnit, MockMvc, SpringBootTest,
HTTP status codes, JSON responses and automatic ID generation.

**Expected Result:** Verify CRUD operations, validation
responses and automated API tests.

---

## 📚 Experiment 09 — Spring Security

**Aim:** To protect REST APIs using HTTP Basic Authentication
with Spring Security.

**Theory:** Spring Security provides authentication and
authorization mechanisms to protect application resources.
HTTP Basic Authentication verifies user credentials before
allowing access to protected endpoints.

SecurityFilterChain defines which endpoints are publicly
accessible and which require authentication.

**Key Concepts:** Spring Security, Authentication,
HTTP Basic Authentication, SecurityFilterChain,
SecurityConfig and protected endpoints.

**Expected Result:** Allow authenticated users to access
protected APIs and reject unauthorized requests
with HTTP 401 Unauthorized.

---

## 🌐 REST API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | /hello | Public application test |
| GET | /student | Retrieve sample student |
| GET | /students | Retrieve all students |
| GET | /students/{id} | Retrieve student by ID |
| POST | /students | Create student |
| PUT | /students/{id} | Update student |
| DELETE | /students/{id} | Delete student |
| GET | /students/search/name/{name} | Search by name |
| GET | /students/search/name/contains/{keyword} | Search by keyword |
| GET | /students/search/email/{email} | Search by email |
| GET | /students/page | Retrieve paginated records |
| GET | /students/sort/name | Sort students by name |
| GET | /courses | Retrieve courses |

The advanced endpoints correspond to their respective
laboratory experiments.

---

## 🗄️ Database Information

| Property | Details |
|----------|---------|
| Database | studentdb |
| Database Server | MySQL |
| Database Port | 3306 |
| Application Port | 8081 |
| Student Table | students |
| Course Table | course |
| Relationship | One-to-Many |

### Student Entity

- Student ID
- Student Name
- Email Address
- Associated Courses

### Course Entity

- Course ID
- Course Name
- Credits
- Student Reference

---

## 🏗️ Application Architecture

Client / Browser
      ↓
Spring Security
      ↓
REST Controller
      ↓
Validation and Exception Handling
      ↓
JPA Repository
      ↓
Hibernate ORM
      ↓
MySQL Database

---

## 📡 HTTP Status Codes

| Status Code | Meaning |
|-------------|---------|
| 200 | OK |
| 201 | Created |
| 400 | Bad Request |
| 401 | Unauthorized |
| 404 | Not Found |
| 500 | Internal Server Error |

---

## ✨ Features Covered

- RESTful API development
- Student record management
- CRUD operations
- Permanent database storage
- Derived query methods
- Pagination and sorting
- Student–Course relationships
- Automatic ID generation
- Input validation
- Centralized exception handling
- Manual API testing
- Automated API testing
- HTTP Basic Authentication

---

## 🎯 Learning Outcomes

- Understand Enterprise Java application architecture.
- Develop REST APIs using Spring Boot.
- Implement CRUD operations.
- Connect Java applications with MySQL.
- Understand JPA and Hibernate ORM.
- Implement relational database mappings.
- Validate incoming API requests.
- Handle application exceptions.
- Perform manual and automated API testing.
- Secure REST APIs using Spring Security.

---

## 📝 Conclusion

The Enterprise Java Laboratory demonstrates the development
of a database-driven REST application using modern Java
technologies.

Through nine laboratory experiments, the project covers
application development, persistence, entity relationships,
validation, testing and authentication, providing practical
knowledge of enterprise application development.

---

<div align="center">

### 🎓 Enterprise Java Laboratory

**Submitted by Manohar Bhukya**

**Roll No: 12411105 | CSE-B**

**Indian Institute of Information Technology, Sonepat**

☕ Java • 🍃 Spring Boot • 🐬 MySQL

⭐ Learn • Build • Test • Secure

</div>

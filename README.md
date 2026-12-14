# CodeCraftHub

CodeCraftHub is a simple personalized learning platform for developers. It allows users to keep track of courses they want to learn, including each course's description, target completion date, and current learning status.

The project is built with **Java** and **Spring Boot**. Course data is stored in a local JSON file, so no database or authentication system is required.

---

## 📑 Table of Contents

1. [Project Overview](#-project-overview)
2. [Features](#-features)
3. [Course Fields](#-course-fields)
4. [Technology Stack](#-technology-stack)
5. [Project Structure](#-project-structure)
6. [Installation](#-installation)
7. [Running the Application](#-running-the-application)
8. [API Documentation](#-api-documentation)
   - [Get All Courses](#1-get-all-courses)
   - [Filter Courses by Status](#2-filter-courses-by-status)
   - [Get a Course by ID](#3-get-a-course-by-id)
   - [Create a Course](#4-create-a-course)
   - [Update a Course](#5-update-a-course)
   - [Update Course Status](#6-update-course-status)
   - [Delete a Course](#7-delete-a-course)
9. [JSON File Storage](#-json-file-storage)
10. [Troubleshooting](#-troubleshooting)
11. [API Testing Tools](#-api-testing-tools)
12. [Future Improvements](#-future-improvements)

---

## 📌 Project Overview

CodeCraftHub provides a simple way for developers to manage their personal learning goals through a RESTful API.

Users can create courses, track their learning progress, update course information, filter courses by status, and delete courses.

The application stores all course information in a local JSON file.

## ✨ Features

- Create learning courses
- View all courses
- View an individual course
- Update course information
- Update course status
- Delete courses
- Filter courses by status
- Store data in a local JSON file
- RESTful API using Spring Boot
- No database required
- No authentication or user management

## 📋 Course Fields

Each course contains the following fields:

| Field                  | Description                                    | Example                            |
| ---------------------- | ---------------------------------------------- | ---------------------------------- |
| `id`                   | Unique course identifier                       | `1`                                |
| `name`                 | Name of the course                             | `"Spring Boot REST APIs"`          |
| `description`          | Description of the course                      | `"Learn how to create REST APIs."` |
| `targetCompletionDate` | Desired completion date in `YYYY-MM-DD` format | `"2026-08-31"`                     |
| `status`               | Current learning status                        | `"IN_PROGRESS"`                    |

### Supported Status Values

The application supports the following course status values:

- `NOT_STARTED`
- `IN_PROGRESS`
- `COMPLETED`

---

## 🛠️ Technology Stack

The project is built using the following technologies and tools:

- Java 17 or later
- Spring Boot
- Spring Web
- Jackson
- Maven
- JSON file storage

---

## 📁 Project Structure

```text
codecrafthub/
├── data/
│   └── courses.json
├── src/
│   └── main/
│       ├── java/com/example/codecrafthub/
│       │   ├── controller/
│       │   │   └── CourseController.java
│       │   ├── model/
│       │   │   ├── Course.java
│       │   │   └── CourseStatus.java
│       │   ├── repository/
│       │   │   └── CourseFileRepository.java
│       │   └── service/
│       │       └── CourseService.java
│       └── resources/
│           └── application.properties
└── pom.xml
```

Course data is stored in:

```text
data/courses.json
```

If the file does not exist, the application creates it automatically with an empty JSON array:

```json
[]
```

---

## ⚙️ Installation

### Prerequisites

Install the following software before running the project:

- Java 17 or later
- Maven 3.8 or later
- Git, optional but recommended
- Postman, `curl`, or another HTTP client for testing the API

### 1. Verify Java Installation

```bash
java -version
```

### 2. Verify Maven Installation

```bash
mvn -version
```

### 3. Clone the Repository

```bash
git clone https://github.com/your-username/codecrafthub.git
cd codecrafthub
```

Replace the repository URL with the actual CodeCraftHub repository URL.

### 4. Install Dependencies

Run the following command from the project root:

```bash
mvn clean install
```

This compiles the project, downloads dependencies, and runs the tests.

---

## ▶️ Running the Application

### 1. Run with Maven

Use the Spring Boot Maven plugin:

```bash
mvn spring-boot:run
```

The application starts on:

```text
http://localhost:8080
```

The REST API base URL is:

```text
http://localhost:8080/api/courses
```

### 2. Run the Packaged JAR

First, build the application:

```bash
mvn clean package
```

Then run the generated JAR file:

```bash
java -jar target/codecrafthub-0.0.1-SNAPSHOT.jar
```

The exact JAR filename may be different depending on the version in `pom.xml`.

### 3. Stop the Application

Press:

```text
Ctrl + C
```

in the terminal where the application is running.

---

# 📚 API Documentation

## Base URL

```text
http://localhost:8080/api/courses
```

All request and response bodies use JSON.

### API Endpoint Summary

| #   | Method   | Endpoint                          | Description               |
| --- | -------- | --------------------------------- | ------------------------- |
| 1   | `GET`    | `/api/courses`                    | Retrieve all courses      |
| 2   | `GET`    | `/api/courses?status=IN_PROGRESS` | Filter courses by status  |
| 3   | `GET`    | `/api/courses/{id}`               | Retrieve a course by ID   |
| 4   | `POST`   | `/api/courses`                    | Create a new course       |
| 5   | `PUT`    | `/api/courses/{id}`               | Update course information |
| 6   | `PATCH`  | `/api/courses/{id}/status`        | Update course status      |
| 7   | `DELETE` | `/api/courses/{id}`               | Delete a course           |

## 1. Get All Courses

Retrieves all courses.

**Request:**

```http
GET /api/courses
```

### cURL Example

```bash
curl http://localhost:8080/api/courses
```

### Example Response

```json
[
  {
    "id": 1,
    "name": "Spring Boot REST APIs",
    "description": "Learn how to create REST APIs with Spring Boot.",
    "targetCompletionDate": "2026-08-31",
    "status": "IN_PROGRESS"
  },
  {
    "id": 2,
    "name": "HTTP Fundamentals",
    "description": "Understand HTTP methods, headers, and status codes.",
    "targetCompletionDate": "2026-07-15",
    "status": "COMPLETED"
  }
]
```

**Response Status:** `200 OK`

## 2. Filter Courses by Status

Retrieves courses with a specific status.

**Request:**

```http
GET /api/courses?status=IN_PROGRESS
```

### cURL Example

```bash
curl "http://localhost:8080/api/courses?status=IN_PROGRESS"
```

### Supported Status Values

- `NOT_STARTED`
- `IN_PROGRESS`
- `COMPLETED`

### Example Response

```json
[
  {
    "id": 1,
    "name": "Spring Boot REST APIs",
    "description": "Learn how to create REST APIs with Spring Boot.",
    "targetCompletionDate": "2026-08-31",
    "status": "IN_PROGRESS"
  }
]
```

## 3. Get a Course by ID

Retrieves one course using its ID.

**Request:**

```http
GET /api/courses/{id}
```

### cURL Example

```bash
curl http://localhost:8080/api/courses/1
```

### Example Response

```json
{
  "id": 1,
  "name": "Spring Boot REST APIs",
  "description": "Learn how to create REST APIs with Spring Boot.",
  "targetCompletionDate": "2026-08-31",
  "status": "IN_PROGRESS"
}
```

### Response Statuses

- `200 OK`
- `404 Not Found`

## 4. Create a Course

Creates a new course.

**Request:**

```http
POST /api/courses
Content-Type: application/json
```

### cURL Example

```bash
curl -X POST http://localhost:8080/api/courses \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Spring Boot REST APIs",
    "description": "Learn how to create REST APIs with Spring Boot.",
    "targetCompletionDate": "2026-08-31",
    "status": "NOT_STARTED"
  }'
```

### Example Response

```json
{
  "id": 1,
  "name": "Spring Boot REST APIs",
  "description": "Learn how to create REST APIs with Spring Boot.",
  "targetCompletionDate": "2026-08-31",
  "status": "NOT_STARTED"
}
```

**Response Status:** `201 Created`

The `id` is generated by the application. Do not include it when creating a course.

## 5. Update a Course

Replaces all editable course information.

**Request:**

```http
PUT /api/courses/{id}
Content-Type: application/json
```

### cURL Example

```bash
curl -X PUT http://localhost:8080/api/courses/1 \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Spring Boot REST APIs - Updated",
    "description": "Build and test REST APIs using Spring Boot.",
    "targetCompletionDate": "2026-09-15",
    "status": "IN_PROGRESS"
  }'
```

### Example Response

```json
{
  "id": 1,
  "name": "Spring Boot REST APIs - Updated",
  "description": "Build and test REST APIs using Spring Boot.",
  "targetCompletionDate": "2026-09-15",
  "status": "IN_PROGRESS"
}
```

### Response Statuses

- `200 OK`
- `404 Not Found`

## 6. Update Course Status

Updates only the status of a course.

**Request:**

```http
PATCH /api/courses/{id}/status
Content-Type: application/json
```

### cURL Example

```bash
curl -X PATCH http://localhost:8080/api/courses/1/status \
  -H "Content-Type: application/json" \
  -d '{
    "status": "COMPLETED"
  }'
```

### Example Response

```json
{
  "id": 1,
  "name": "Spring Boot REST APIs",
  "description": "Learn how to create REST APIs with Spring Boot.",
  "targetCompletionDate": "2026-08-31",
  "status": "COMPLETED"
}
```

### Response Statuses

- `200 OK`
- `404 Not Found`

## 7. Delete a Course

Deletes a course using its ID.

**Request:**

```http
DELETE /api/courses/{id}
```

### cURL Example

```bash
curl -X DELETE http://localhost:8080/api/courses/1
```

### Response Status

`204 No Content`

If the course does not exist:

`404 Not Found`

---

## 💾 JSON File Storage

CodeCraftHub stores courses in:

```text
data/courses.json
```

### Example File

```json
[
  {
    "id": 1,
    "name": "Spring Boot REST APIs",
    "description": "Learn how to create REST APIs with Spring Boot.",
    "targetCompletionDate": "2026-08-31",
    "status": "IN_PROGRESS"
  }
]
```

### How Data Storage Works

The application:

1. Reads the JSON file when retrieving courses.
2. Converts JSON into Java `Course` objects.
3. Updates the course list in memory.
4. Converts the updated list back into JSON.
5. Writes the updated data to the file.

The `data` directory and `courses.json` file should be included in backups if course data needs to be preserved.

This file-based approach is intended for learning and small local projects. It is not recommended for multiple application instances or high-concurrency production systems.

---

## 🔧 Troubleshooting

This section covers common problems you may encounter while setting up or running CodeCraftHub.

### 1. Application Does Not Start

**Problem**

The application fails to start or reports that Java cannot be found.

**Solution**

Check the installed Java version:

```bash
java -version
```

CodeCraftHub requires Java 17 or later. Install Java and make sure `JAVA_HOME` is configured correctly.

On Linux or macOS, verify:

```bash
echo $JAVA_HOME
```

On Windows Command Prompt:

```cmd
echo %JAVA_HOME%
```

### 2. Maven Command Not Found

**Problem**

You see an error similar to:

```text
mvn: command not found
```

**Solution**

Install Maven and add its `bin` directory to your system `PATH`.

Alternatively, if the project includes the Maven Wrapper, use:

```bash
./mvnw spring-boot:run
```

On Windows:

```cmd
mvnw.cmd spring-boot:run
```

### 3. Port 8080 Is Already in Use

**Problem**

The application fails with an error indicating that port `8080` is already in use.

**Solution 1: Stop the Other Application**

Find and stop the process using port 8080.

On macOS or Linux:

```bash
lsof -i :8080
```

On Windows:

```cmd
netstat -ano | findstr :8080
```

**Solution 2: Use a Different Port**

Add the following property to:

```text
src/main/resources/application.properties
```

```properties
server.port=8081
```

Then use:

```text
http://localhost:8081/api/courses
```

### 4. `courses.json` Cannot Be Read

**Problem**

The application reports an error while reading the JSON file.

**Possible Causes**

- The JSON is malformed.
- The file was manually edited incorrectly.
- The application does not have permission to read the file.

**Solution**

Make sure `data/courses.json` contains valid JSON.

An empty course file should contain:

```json
[]
```

You can also temporarily rename the file and restart the application. The application should create a new file automatically:

```bash
mv data/courses.json data/courses.backup.json
```

On Windows, rename the file manually through File Explorer.

### 5. Course Data Is Not Being Saved

**Problem**

A course appears to be created successfully, but it is missing after restarting the application.

**Solution**

Check that:

- The application has write permission for the project directory.
- The `data` directory exists or can be created.
- The application is running from the expected project directory.
- You are checking the correct file: `data/courses.json`.

The relative path is based on the directory from which the application is started.

### 6. Invalid Date Format

**Problem**

A request fails when using a target completion date.

**Solution**

Use the ISO date format:

```text
YYYY-MM-DD
```

**Correct:**

```json
{
  "targetCompletionDate": "2026-08-31"
}
```

**Incorrect:**

```json
{
  "targetCompletionDate": "31/08/2026"
}
```

### 7. Invalid Course Status

**Problem**

The API rejects a status value.

**Solution**

Use one of the supported values exactly:

- `NOT_STARTED`
- `IN_PROGRESS`
- `COMPLETED`

**Example:**

```json
{
  "status": "IN_PROGRESS"
}
```

Values such as `"In Progress"` or `"started"` may not be accepted unless custom enum handling has been added.

### 8. 404 Not Found for a Course

**Problem**

An API request returns:

```text
404 Not Found
```

**Solution**

The course ID may not exist. First retrieve all courses:

```bash
curl http://localhost:8080/api/courses
```

Then use an ID from the response.

### 9. 400 Bad Request

**Problem**

The API returns:

```text
400 Bad Request
```

**Possible Causes**

- Invalid JSON syntax
- Missing `Content-Type: application/json` header
- Invalid date format
- Invalid course status
- Missing required request fields

**Example Correct Request**

```bash
curl -X POST http://localhost:8080/api/courses \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Java Fundamentals",
    "description": "Learn the basics of Java.",
    "targetCompletionDate": "2026-12-31",
    "status": "NOT_STARTED"
  }'
```

### 10. Changes Are Not Visible in the API

**Problem**

The application appears to return old data.

**Solution**

Check whether:

- You are calling the correct port.
- You are calling the correct endpoint.
- The request was sent using the correct HTTP method.
- The JSON file was modified by another running instance.
- You are using a browser or client cache.

Restarting the application and checking `data/courses.json` can help identify the problem.

---

## 🧪 API Testing Tools

You can test CodeCraftHub using:

- `curl`
- Postman
- Insomnia
- IntelliJ HTTP Client
- VS Code REST Client

### Basic Health Check

```bash
curl http://localhost:8080/api/courses
```

If the application is running and there are no courses, the expected response is:

```json
[]
```

---

## 🚀 Future Improvements

Possible future features include:

- Input validation
- Pagination
- Sorting by target completion date
- Search by course name
- A web-based frontend
- Automated tests
- Database storage
- User accounts and authentication
- Course progress percentages
- Notes and learning resources

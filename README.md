# Student Management System (Spring Boot + REST API + MySQL)

A complete starter backend project for managing students with CRUD endpoints.

## Features
- Create, read, update, and delete students.
- Input validation for request payloads.
- Duplicate email detection.
- Global exception handling with structured error responses.

## Tech stack
- Java 17
- Spring Boot 3
- Spring Web
- Spring Data JPA
- MySQL
- Maven

## API Endpoints
Base URL: `/api/students`

- `POST /api/students` - create student
- `GET /api/students` - list all students
- `GET /api/students/{id}` - get student by id
- `PUT /api/students/{id}` - update student by id
- `DELETE /api/students/{id}` - delete student by id

## Example Request JSON
```json
{
  "firstName": "John",
  "lastName": "Doe",
  "email": "john.doe@example.com",
  "course": "Computer Science"
}
```

## Run locally
1. Start MySQL and create a user/database or use the defaults in `application.properties`.
2. Update DB credentials in `src/main/resources/application.properties` if needed.
3. Run:
   ```bash
   mvn spring-boot:run
   ```

## Build and test
```bash
mvn clean test
```

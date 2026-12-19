# Student Lab & Project Tracker

A complete Java Full Stack CRUD project built with **Spring Boot 3**, **MySQL**, and **HTML/CSS/JavaScript**.

## Features
- Add, view, edit, and delete project tasks
- Filter by status (`PENDING`, `IN_PROGRESS`, `DONE`)
- Search by student name or module name
- Quick inline status update (`PATCH /api/tasks/{id}/status`)
- Centralized error handling (`@RestControllerAdvice`)

## Prerequisites
- Java 17+
- Maven 3.8+
- MySQL 8+

## How to Run

1. **Setup MySQL**
   Run `database/schema.sql` in MySQL Workbench or CLI (or let Spring Boot auto-create the database).

2. **Configure Password**
   Open `src/main/resources/application.properties` and replace `YOUR_MYSQL_PASSWORD` with your MySQL root password.

3. **Start Backend**
   ```bash
   mvn spring-boot:run
   ```
   Backend runs at `http://localhost:8080`.

4. **Open Frontend**
   Double-click `frontend/index.html` to open it in your browser.

## REST API Endpoints
- `GET /api/tasks?status=PENDING&search=auth`
- `POST /api/tasks`
- `PUT /api/tasks/{id}`
- `PATCH /api/tasks/{id}/status`
- `DELETE /api/tasks/{id}`

## Quick Viva / Demo Points
- **Layering:** Controller handles HTTP requests, Service holds validation & business logic, Repository communicates with MySQL via Spring Data JPA.
- **Exception Handling:** `GlobalExceptionHandler` returns clean `400` / `404` JSON responses instead of stack traces.
- **Frontend:** Uses the browser `fetch()` API with query parameters and JSON payloads.

# Attendance Tracker (Spring Boot)

This is a simple backend project built using **Java** and **Spring Boot** to manage student attendance records.
The main goal of this project was to understand how a real-world backend application is structured using controllers, services, repositories, DTOs, and proper exception handling.

It supports basic CRUD operations like adding, updating, deleting, and fetching attendance data.

---

## Tech Stack

* Java
* Spring Boot
* Spring Data JPA
* MySQL
* Maven

---

## What This Project Can Do

* Add a new attendance record
* View all records
* Search by ID
* Filter by date
* Filter by student name
* Update existing records
* Delete records

All API responses are sent using **DTOs** instead of directly exposing database entities.

---

## Project Structure (Simplified)

```
controller  -> Handles API requests  
service     -> Business logic  
repository  -> Database operations  
model       -> Entity classes  
dto          -> Request/Response + Mapper  
exception   -> Custom error handling  
```

---

## How the Data Flows

```
Client -> Controller -> Service -> Repository -> Database  
Database -> Repository -> Service -> Mapper -> Response -> Client
```

This keeps the code clean and easy to maintain.

---

## How to Run the Project

### 1. Clone the Repo

```bash
git clone https://github.com/RAVITEJABOLLINA/AttendanceTracker.git
cd AttendanceTracker
```

### 2. Set Up MySQL

Create a database:

```sql
CREATE DATABASE attendance_db;
```

Update `application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/attendance_db
spring.datasource.username=root
spring.datasource.password=your_password
```

### 3. Run the App

```bash
mvn spring-boot:run
```

Or run the main class from IntelliJ.

---

## API Endpoints (Examples)

| Method | URL                        | Purpose         |
| ------ | -------------------------- | --------------- |
| POST   | /attendance                | Add a record    |
| GET    | /attendance                | Get all records |
| GET    | /attendance/{id}           | Get by ID       |
| GET    | /attendance/date/{date}    | Get by date     |
| GET    | /attendance/student/{name} | Get by name     |
| PUT    | /attendance/{id}           | Update          |
| DELETE | /attendance/{id}           | Delete          |

---

## Error Handling

If a record is not found, the API returns:

```json
{
  "message": "Attendance record not found with the id: 5"
}
```

Status Code: **404**

---

## What I Learned From This Project

* How to structure a Spring Boot backend
* Using DTOs and Mappers
* Writing clean service-layer logic
* Working with JPA repositories
* Handling exceptions properly
* Using Git and GitHub correctly

---

## Future Improvements

* Add login with JWT
* Role-based access
* Swagger API docs
* Pagination and sorting
* Connect with a frontend

---

## Author

**Ravi Teja Bollina**
B.Tech Computer Science
Aspiring Java Backend Developer

---

Thanks for checking out this project!

<p align="center">
  <img src="./assets/banner.svg" width="100%" alt="Student Record Management: a Spring Boot REST service" />
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Java_17-08070D?style=for-the-badge&logo=openjdk&logoColor=FBBF24" alt="Java 17" />
  <img src="https://img.shields.io/badge/Spring_Boot_4-08070D?style=for-the-badge&logo=springboot&logoColor=6DB33F" alt="Spring Boot 4" />
  <img src="https://img.shields.io/badge/Spring_Data_JPA-08070D?style=for-the-badge&logo=hibernate&logoColor=BCAE79" alt="Spring Data JPA" />
  <img src="https://img.shields.io/badge/MySQL-08070D?style=for-the-badge&logo=mysql&logoColor=4479A1" alt="MySQL" />
  <img src="https://img.shields.io/badge/Postman-08070D?style=for-the-badge&logo=postman&logoColor=FF6C37" alt="Postman" />
</p>

A backend-only **Spring Boot REST API** for managing student records. It exposes CRUD endpoints, stores data in **MySQL** through **Spring Data JPA**, and was tested with **Postman**. There is no frontend.

## ✨ Features

- **REST endpoints** to list, fetch, create, update and delete students
- **Spring Data JPA** repository (`JpaRepository<student, Integer>`), so there is no hand-written SQL
- **Auto-generated schema:** Hibernate creates and updates the `student` table (`ddl-auto=update`)
- **JSON** request and response bodies

## 🏗️ Architecture

```mermaid
flowchart LR
    C["Client<br/>(Postman)"] -- "HTTP + JSON" --> RC["studentController<br/>@RestController"]
    RC --> R["studentRepository<br/>JpaRepository"]
    R -- "Hibernate" --> DB[("MySQL<br/>studentDatabase")]
```

## 🗃️ Data model

`student` table:

| Field | Column | Type | Notes |
|---|---|---|---|
| `rollNo` | `roll_no` | `int` | Primary key, auto-increment |
| `name` | `student_name` | `String` | |
| `percentage` | `percentage` | `float` | |
| `branch` | `branch` | `String` | |

## 🔌 API endpoints

Base URL: `http://localhost:5689`

| Method | Endpoint | Description | Response |
|---|---|---|---|
| `GET` | `/student` | List all students | `200` + JSON array |
| `GET` | `/student/{id}` | Get one student by roll number | `200` + JSON object |
| `POST` | `/student/add` | Create a student from the JSON body | `201 Created` |
| `PUT` | `/student/update/{id}` | Update a student *(currently sets demo values, see roadmap)* | `200` + JSON object |
| `DELETE` | `/student/delete/{id}` | Delete a student by roll number | `200` |

**Example: create a student**

```bash
curl -X POST http://localhost:5689/student/add \
  -H "Content-Type: application/json" \
  -d '{"name": "Aman", "percentage": 82.5, "branch": "ECE"}'
```

**Example: list students**

```bash
curl http://localhost:5689/student
```

```json
[
  { "rollNo": 1, "name": "Aman", "percentage": 82.5, "branch": "ECE" }
]
```

## 🚀 Run locally

**You need:** JDK 17+ and MySQL 8.

1. Create the database:
   ```sql
   CREATE DATABASE studentDatabase;
   ```
2. Put your MySQL username and password in `springbootrestapi/src/main/resources/application.properties`.
3. Start the app:
   ```bash
   git clone https://github.com/deepak5671/Student-Record-Management-Backend-using-Spring-Boot-REST-API.git
   cd Student-Record-Management-Backend-using-Spring-Boot-REST-API/springbootrestapi
   ./mvnw spring-boot:run        # on Windows: mvnw.cmd spring-boot:run
   ```
4. The API runs on **http://localhost:5689**.

## 📁 Project structure

```
springbootrestapi/
├── pom.xml
└── src/main/
    ├── java/com/example/restapi/springbootrestapi/
    │   ├── SpringbootrestapiApplication.java   # entry point
    │   ├── controller/studentController.java   # REST endpoints
    │   ├── entity/student.java                 # JPA entity
    │   └── repository/studentRepository.java   # Spring Data repository
    └── resources/application.properties        # DB + server config
```

## 🛣️ Roadmap

- [ ] Make `PUT /student/update/{id}` read the new values from the request body
- [ ] Return `404 Not Found` for unknown IDs instead of a server error
- [ ] Add request validation (`@Valid`) and DTOs
- [ ] Add unit and integration tests
- [ ] Add API docs with Swagger / OpenAPI

---

<p align="center">
  Made by <a href="https://github.com/deepak5671"><b>Deepak Kumar</b></a> ·
  <a href="https://www.linkedin.com/in/deepak-kumar-937166269/">LinkedIn</a> ·
  <a href="mailto:deepak183654@gmail.com">Email</a>
</p>

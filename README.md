# 🧩 Spring Boot REST API — User Management System

This project demonstrates a **RESTful API** built using **Spring Boot** that performs CRUD (Create, Read, Update, Delete) operations on a simple `User` entity. It uses layered architecture with **Controller**, **Service**, and **Repository** components.

---

## 📂 Project Structure

```
REST_DEMO/
├── src/main/java/com/example/REST_DEMO/
│   ├── controller/
│   │   └── UserController.java
│   ├── entity/
│   │   └── User.java
│   ├── repository/
│   │   └── UserRepository.java
│   ├── service/
│   │   └── UserService.java
│   └── RestDemoApplication.java
└── src/main/resources/
    ├── application.properties
```

---

## ⚙️ Tech Stack

- **Java 17+**
- **Spring Boot 3+**
- **Spring Web (REST API)**
- **Spring Data JPA**
- **H2 Database** (in-memory)
- **Maven** (build tool)

---

## 🚀 API Endpoints

| Method | Endpoint             | Description              |
|:-------:|:--------------------|:--------------------------|
| GET     | `/api/users`         | Get all users             |
| GET     | `/api/users/{id}`    | Get user by ID            |
| POST    | `/api/users`         | Create a new user         |
| PUT     | `/api/users/{id}`    | Update an existing user   |
| DELETE  | `/api/users/{id}`    | Delete a user by ID       |

---

## 🧠 How It Works

1. **Controller Layer** → Handles HTTP requests and maps them to service methods.
2. **Service Layer** → Contains business logic and communicates with the repository.
3. **Repository Layer** → Interacts with the database using Spring Data JPA.
4. **Entity Layer** → Defines the `User` model with attributes like `id`, `name`, and `email`.

---

## ▶️ Running the Application

1. Clone the repository:
   ```bash
   git clone https://github.com/yourusername/REST_DEMO.git
   ```
2. Navigate to the project directory:
   ```bash
   cd REST_DEMO
   ```
3. Build and run using Maven:
   ```bash
   mvn spring-boot:run
   ```
4. Access the application at:
   ```
   http://localhost:8080/api/users
   ```

---

## 🧪 Testing with Postman

- **GET** → `http://localhost:8080/api/users`
- **POST** → `http://localhost:8080/api/users`
  ```json
  {
    "name": "John Doe",
    "email": "john@example.com"
  }
  ```
- **PUT** → `http://localhost:8080/api/users/1`
  ```json
  {
    "name": "Jane Doe",
    "email": "jane@example.com"
  }
  ```
- **DELETE** → `http://localhost:8080/api/users/1`

---

## 🧰 Example Response

```json
[
  {
    "id": 1,
    "name": "John Doe",
    "email": "john@example.com"
  }
]
```

---

## 📜 License

This project is licensed under the **MIT License**.

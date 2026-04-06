# Finance Dashboard — Spring Boot Backend

A role-based finance dashboard REST API built with Spring Boot 3, Spring Security 6, JWT, and **H2 Database**.

---

## 🚀 Live Demo

* **Backend (Render):**
  https://zorvyn-assessment-backend-2.onrender.com

* **Frontend (Vercel):**
  https://zorvyn-assessment-frontend-bqse.vercel.app/

---

## 🔐 Demo Credentials

| Role  | Email                                                           | Password  |
| ----- | --------------------------------------------------------------- | --------- |
| Admin | [vishalvana592003@gmail.com](mailto:vishalvana592003@gmail.com) | vishu@123 |

⚠️ Note:

* Only the above **Admin account is working**.
* Other seeded/test users are not functional in the deployed version.

---

## 🛠 Tech Stack

| Layer      | Technology                            |
| ---------- | ------------------------------------- |
| Language   | Java 17                               |
| Framework  | Spring Boot 3.2                       |
| Security   | Spring Security 6 + JWT (jjwt 0.11.5) |
| Database   | **H2 (In-Memory)**                    |
| ORM        | Spring Data JPA / Hibernate           |
| Validation | Jakarta Validation                    |
| Docs       | SpringDoc OpenAPI (Swagger UI)        |
| Utilities  | Lombok                                |

---

## 📦 Database

* Uses **H2 in-memory database**
* No external database setup required
* Data resets on every restart (important!)

---

## ⚙️ Setup & Run (Local)

### 1. Clone the repository

```bash
git clone <your-repo-url>
cd finance-dashboard
```

### 2. Run the application

```bash
mvn spring-boot:run
```

App will start at:

```
http://localhost:8080
```

---

## 📄 Swagger UI

Access API documentation here:

```
http://localhost:8080/swagger-ui.html
```

### How to use:

1. Login using `/api/auth/login`
2. Copy the JWT token
3. Click **Authorize**
4. Paste:

```
Bearer <your_token>
```

---

## 🔑 Authentication

### Login Request

```http
POST /api/auth/login
Content-Type: application/json

{
  "email": "vishalvana592003@gmail.com",
  "password": "vishu@123"
}
```

---

## 📌 API Endpoints

### Auth — Public

| Method | Endpoint             | Description                     |
| ------ | -------------------- | ------------------------------- |
| POST   | `/api/auth/register` | Register (default role: VIEWER) |
| POST   | `/api/auth/login`    | Login, returns JWT token        |

---

### Users — Admin only

| Method | Endpoint                 | Description           |
| ------ | ------------------------ | --------------------- |
| GET    | `/api/users`             | List users            |
| GET    | `/api/users/{id}`        | Get user              |
| POST   | `/api/users`             | Create user           |
| PUT    | `/api/users/{id}`        | Update user           |
| PATCH  | `/api/users/{id}/role`   | Change role           |
| PATCH  | `/api/users/{id}/status` | Activate / deactivate |

---

### Transactions

| Method | Endpoint                 | Roles          |
| ------ | ------------------------ | -------------- |
| GET    | `/api/transactions`      | Admin, Analyst |
| GET    | `/api/transactions/{id}` | Admin, Analyst |
| POST   | `/api/transactions`      | Admin          |
| PUT    | `/api/transactions/{id}` | Admin          |
| DELETE | `/api/transactions/{id}` | Admin          |

---

### Dashboard

| Method | Endpoint                            | Access         |
| ------ | ----------------------------------- | -------------- |
| GET    | `/api/dashboard/summary`            | All            |
| GET    | `/api/dashboard/category-breakdown` | All            |
| GET    | `/api/dashboard/trends`             | All            |
| GET    | `/api/dashboard/recent`             | Admin, Analyst |

---

## 📊 Features

* 🔐 JWT Authentication & Authorization
* 👥 Role-based access (ADMIN / ANALYST / VIEWER)
* 📈 Dashboard analytics (summary, trends, categories)
* 💸 Transaction management with filters
* 🗑 Soft delete support
* 📄 Swagger API documentation
* 🌐 Full-stack demo (Frontend + Backend deployed)

---

## ⚠️ Important Notes

* Uses **H2 in-memory DB**, so:

  * Data is **not persistent**
  * Server restart = data reset
* Only **Admin login works in production**
* Frontend is for **demo purposes only**

---

## 📁 Project Structure

```
src/main/java/com/finance/dashboard/
├── config/
├── controller/
├── service/
├── repository/
├── entity/
├── dto/
├── enums/
├── exception/
└── security/
```

---

## 🧠 Design Decisions

* Stateless JWT authentication
* Clean layered architecture
* Consistent API response structure
* Role-based authorization
* Pagination support for scalability

---

## 📬 Future Improvements

* Switch H2 → PostgreSQL (persistent DB)
* Add refresh tokens
* Improve frontend UX
* Add test coverage
* Dockerize deployment

---

## 👨‍💻 Author

**Vishal Vana**

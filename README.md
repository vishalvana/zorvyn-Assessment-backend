# Finance Dashboard — Spring Boot Backend

A role-based finance dashboard REST API built with Spring Boot 3, Spring Security 6, JWT, and PostgreSQL.

---

## Tech Stack

| Layer | Technology |
|---|---|
| Language | Java 17 |
| Framework | Spring Boot 3.2 |
| Security | Spring Security 6 + JWT (jjwt 0.11.5) |
| Database | PostgreSQL |
| ORM | Spring Data JPA / Hibernate |
| Validation | Jakarta Validation |
| Docs | SpringDoc OpenAPI (Swagger UI) |
| Utilities | Lombok |

---

## Prerequisites

- Java 17+
- Maven 3.8+
- PostgreSQL running locally

---

## Setup & Run

### 1. Create the database
```sql
CREATE DATABASE finance_db;
```

### 2. Configure credentials
Edit `src/main/resources/application.yml`:
```yaml
spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/finance_db
    username: postgres       # your PostgreSQL username
    password: postgres       # your PostgreSQL password
```

### 3. Run the application
```bash
mvn spring-boot:run
```

The app starts on `http://localhost:8080`

Tables are auto-created by Hibernate (`ddl-auto: update`) and seed data is inserted from `data.sql` on first run.

---

## Swagger UI

Visit: [http://localhost:8080/swagger-ui.html](http://localhost:8080/swagger-ui.html)

Click **Authorize** and paste your JWT token (from login) to test protected endpoints.

---

## Test Users (seeded automatically)

| Role | Email | Password |
|---|---|---|
| Admin | admin@finance.com | password |
| Analyst | analyst@finance.com | password |
| Viewer | viewer@finance.com | password |

---

## API Endpoints

### Auth — Public
| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/auth/register` | Register (default role: VIEWER) |
| POST | `/api/auth/login` | Login, returns JWT token |

### Users — Admin only
| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/users?page=0&size=10` | List all users (paginated) |
| GET | `/api/users/{id}` | Get user by ID |
| POST | `/api/users` | Create user with specific role |
| PUT | `/api/users/{id}` | Update name and email |
| PATCH | `/api/users/{id}/role?role=ANALYST` | Change user role |
| PATCH | `/api/users/{id}/status?status=INACTIVE` | Activate / deactivate user |

### Transactions
| Method | Endpoint | Roles | Description |
|---|---|---|---|
| GET | `/api/transactions` | Analyst, Admin | List with filters + pagination |
| GET | `/api/transactions/{id}` | Analyst, Admin | Get single transaction |
| POST | `/api/transactions` | Admin | Create transaction |
| PUT | `/api/transactions/{id}` | Admin | Update transaction |
| DELETE | `/api/transactions/{id}` | Admin | Soft delete |

**Filter params for GET /api/transactions:**
```
?type=INCOME&category=SALARY&from=2024-01-01&to=2024-12-31&page=0&size=10
```

### Dashboard — All authenticated roles
| Method | Endpoint | Roles | Description |
|---|---|---|---|
| GET | `/api/dashboard/summary` | All | Total income, expenses, net balance |
| GET | `/api/dashboard/category-breakdown` | All | Per-category totals with % |
| GET | `/api/dashboard/trends` | All | Monthly income vs expense trends |
| GET | `/api/dashboard/recent` | Analyst, Admin | Last 10 transactions |

---

## Role Permission Matrix

| Endpoint Group | VIEWER | ANALYST | ADMIN |
|---|:---:|:---:|:---:|
| Auth (login/register) | ✓ | ✓ | ✓ |
| Dashboard summary, trends, categories | ✓ | ✓ | ✓ |
| View transactions | ✗ | ✓ | ✓ |
| Dashboard recent activity | ✗ | ✓ | ✓ |
| Create / edit / delete transactions | ✗ | ✗ | ✓ |
| User management | ✗ | ✗ | ✓ |

---

## Sample API Request / Response

### Login
```http
POST /api/auth/login
Content-Type: application/json

{
  "email": "admin@finance.com",
  "password": "password"
}
```

Response:
```json
{
  "success": true,
  "message": "Login successful",
  "data": {
    "token": "eyJhbGciOiJIUzI1NiJ9...",
    "type": "Bearer",
    "email": "admin@finance.com",
    "name": "Amit Kapoor",
    "role": "ADMIN"
  }
}
```

### Create Transaction (Admin)
```http
POST /api/transactions
Authorization: Bearer <token>
Content-Type: application/json

{
  "amount": 85000.00,
  "type": "INCOME",
  "category": "SALARY",
  "date": "2024-04-01",
  "notes": "April salary"
}
```

### Get Transactions with Filters
```http
GET /api/transactions?type=EXPENSE&category=FOOD&from=2024-01-01&to=2024-12-31&page=0&size=10
Authorization: Bearer <token>
```

### Dashboard Summary
```http
GET /api/dashboard/summary
Authorization: Bearer <token>
```

Response:
```json
{
  "success": true,
  "message": "Success",
  "data": {
    "totalIncome": 200000.00,
    "totalExpenses": 78800.00,
    "netBalance": 121200.00,
    "totalTransactions": 12
  }
}
```

---

## Project Structure

```
src/main/java/com/finance/dashboard/
├── config/
│   ├── SecurityConfig.java       — Spring Security 6 filter chain
│   └── SwaggerConfig.java        — OpenAPI / Swagger setup
├── controller/
│   ├── AuthController.java
│   ├── UserController.java
│   ├── TransactionController.java
│   └── DashboardController.java
├── service/
│   ├── AuthService.java
│   ├── UserService.java
│   ├── TransactionService.java
│   └── DashboardService.java
├── repository/
│   ├── UserRepository.java       — findByEmail, existsByEmail
│   └── TransactionRepository.java — filters + aggregation @Query
├── entity/
│   ├── User.java                 — UUID PK, role, status, timestamps
│   └── Transaction.java          — soft delete via @Where
├── dto/
│   ├── request/                  — LoginRequest, RegisterRequest, etc.
│   └── response/                 — ApiResponse<T>, PageResponse<T>, etc.
├── enums/
│   ├── Role.java                 — VIEWER, ANALYST, ADMIN
│   ├── TransactionType.java      — INCOME, EXPENSE
│   ├── TransactionCategory.java  — SALARY, FOOD, RENT, etc.
│   └── UserStatus.java           — ACTIVE, INACTIVE
├── exception/
│   ├── GlobalExceptionHandler.java
│   ├── ResourceNotFoundException.java
│   └── DuplicateResourceException.java
└── security/
    ├── JwtUtil.java              — token generation and validation
    ├── JwtAuthFilter.java        — OncePerRequestFilter
    └── CustomUserDetailsService.java
```

---

## Design Decisions & Assumptions

- **Soft delete** — transactions are never permanently removed; `deleted = true` hides them via `@Where`
- **Default role** — self-registered users always get VIEWER; only Admin can create higher-privileged users
- **JWT stateless** — no session state; every request carries the token in `Authorization: Bearer`
- **Pagination** — all list endpoints return `PageResponse<T>` with metadata
- **Consistent response** — every endpoint returns `ApiResponse<T>` with `success`, `message`, and `data`
- **BCrypt passwords** — all passwords encoded at rest; plaintext never stored

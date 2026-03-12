# Personal Finance Tracker

A RESTful API for tracking personal income and expenses, built with Spring Boot and secured with JWT authentication.

## Tech Stack

- **Java 21**
- **Spring Boot 3.4.3**
- **Spring Security 6** — JWT-based stateless authentication
- **Spring Data JPA / Hibernate** — ORM with PostgreSQL
- **PostgreSQL 16**
- **OpenCSV** — CSV export
- **SpringDoc OpenAPI 2.3.0** — Swagger UI
- **Docker & Docker Compose**
- **Lombok**

## Features

- User registration and login with JWT tokens
- Create, view, and delete transactions (income / expense)
- Custom category per transaction (free text)
- Financial reports: total income, total expenses, balance — filtered by date range
- Export transactions to CSV
- All endpoints (except auth) are protected — user can only access their own data

## Project Structure

```
src/main/java/com/example/personal_finance_tracker/
├── config/          # SecurityConfig, SwaggerConfig
├── controller/      # AuthController, TransactionController, ReportController, CsvExportController
├── dto/
│   ├── request/     # RegisterRequest, LoginRequest, TransactionRequest
│   └── response/    # AuthResponse, TransactionResponse, ReportResponse
├── entity/          # User, Transaction, TransactionType, Role
├── exception/       # GlobalExceptionHandler, NotFoundException, ConflictException
├── repository/      # UserRepository, TransactionRepository
├── security/        # JwtService, JwtAuthFilter, UserDetailsServiceImpl
└── service/         # AuthService, TransactionService, ReportService, CsvExportService
```

## API Endpoints

### Auth
| Method | Endpoint | Description | Auth required |
|--------|----------|-------------|---------------|
| POST | `/api/auth/register` | Register a new user | No |
| POST | `/api/auth/login` | Login and get JWT token | No |

### Transactions
| Method | Endpoint | Description | Auth required |
|--------|----------|-------------|---------------|
| GET | `/api/transactions/me` | Get all your transactions | Yes |
| POST | `/api/transactions/me` | Create a new transaction | Yes |
| DELETE | `/api/transactions/me/{id}` | Delete a transaction | Yes |

### Reports
| Method | Endpoint | Description | Auth required |
|--------|----------|-------------|---------------|
| GET | `/api/reports/me?from=YYYY-MM-DD&to=YYYY-MM-DD` | Get income/expense report | Yes |

### Export
| Method | Endpoint | Description | Auth required |
|--------|----------|-------------|---------------|
| GET | `/api/export/csv/me?from=YYYY-MM-DD&to=YYYY-MM-DD` | Download transactions as CSV | Yes |

## Running with Docker

### Requirements
- [Docker Desktop](https://www.docker.com/products/docker-desktop/) — that's all, no need to install Java, Maven, or PostgreSQL

### Steps

**1. Clone the repository:**
```bash
git clone https://github.com/abisheff/finance-tracker.git
cd finance-tracker
```

**2. Create a `.env` file in the project root:**
```env
SPRING_DATASOURCE_URL=jdbc:postgresql://db:5432/finance_tracker
SPRING_DATASOURCE_USERNAME=postgres
SPRING_DATASOURCE_PASSWORD=your_db_password
JWT_SECRET=your_jwt_secret_key
```

**3. Build and start the containers:**
```bash
docker-compose up --build
```

**4. Open Swagger UI:**
```
http://localhost:8080/swagger-ui/index.html
```

### Useful Docker commands
```bash
# Start without rebuilding
docker-compose up

# Stop
docker-compose down

# Rebuild after code changes
docker-compose up --build
```

## Testing the API via Swagger UI

1. **Register** — `POST /api/auth/register`
2. **Login** — `POST /api/auth/login` → copy the `token` from the response
3. **Authorize** — click the 🔒 **Authorize** button at the top, paste the token
4. **Use any protected endpoint** — all requests will include your JWT automatically

### Example: Create a transaction
```json
{
  "type": "EXPENSE",
  "category": "Food",
  "amount": 25.50,
  "description": "Groceries",
  "transactionDate": "2026-03-11"
}
```

`type` can be `INCOME` or `EXPENSE`

## Security

- Passwords are hashed with **BCrypt**
- JWT tokens are signed with a secret key stored in environment variables
- Each user can only access their own transactions — user identity is taken from the JWT token, not from the URL
- `.env` file is excluded from git via `.gitignore`

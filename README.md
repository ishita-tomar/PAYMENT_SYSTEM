# Payment System

A Banking Payment System built with Java Spring Boot.

## Architecture

The application follows a layered architecture:

- **Controller Layer** - Handles incoming HTTP requests and returns responses
- **Service Layer** - Contains all business logic like balance checks, transfers
- **Repository Layer** - Communicates with the database using Spring Data JPA
- **Security Layer** - Every request passes through JWT filter for authentication

Request flow: Client → JWT Filter → Controller → Service → Repository → Database

## Tech Stack

- Java 23 with Spring Boot 3.5
- MySQL 8 for database
- Redis 7 for caching
- Spring Security with JWT for authentication
- Docker for running MySQL and Redis containers
- Swagger UI for API documentation and testing

## APIs Exposed

### Public APIs (no login required)
- POST /api/auth/register - Register a new user
- POST /api/auth/login - Login and get JWT token

### Protected APIs (JWT token required)
- POST /api/accounts - Create a bank account
- GET /api/accounts - View all your accounts
- POST /api/transactions/deposit - Deposit money into account
- POST /api/transactions/withdraw - Withdraw money from account
- POST /api/transactions/transfer - Transfer money between accounts
- GET /api/transactions/history/{accountNumber} - View transaction history

## How to Run

1. Start Docker Desktop
2. Run `docker compose up -d` to start MySQL and Redis
3. Run the Spring Boot application from IntelliJ
4. Open Swagger UI at http://localhost:8080/swagger-ui/index.html
5. Register, login, copy the JWT token, click Authorize and start testing

## Author
Ishita Tomar

# Expense Tracker API

A simple REST API to track personal expenses, built with Spring Boot and MySQL.

## Tech stack

- Java 17
- Spring Boot 3.2
- Spring Data JPA
- MySQL
- Maven

## Setup

1. Make sure MySQL is running. The app will create the `expense_tracker` database automatically on first run.
2. Update DB username/password in `src/main/resources/application.properties` if yours are different.
3. Run the app:

```
.\mvnw.cmd spring-boot:run
```

On Linux/Mac:

```
./mvnw spring-boot:run
```

The server starts on `http://localhost:8080`.

## API endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET    | /api/expenses | Get all expenses |
| GET    | /api/expenses/{id} | Get one expense |
| POST   | /api/expenses | Add a new expense |
| PUT    | /api/expenses/{id} | Update an expense |
| DELETE | /api/expenses/{id} | Delete an expense |
| GET    | /api/expenses/category/{category} | Filter by category |
| GET    | /api/expenses/summary?year=2026&month=5 | Monthly summary |

## Sample request

Create an expense:

```
POST /api/expenses
Content-Type: application/json

{
  "title": "Groceries",
  "amount": 1250.50,
  "category": "Food",
  "date": "2026-05-18",
  "note": "weekly shopping"
}
```

Monthly summary response:

```
{
  "year": 2026,
  "month": 5,
  "totalExpenses": 12,
  "totalAmount": 8420.75,
  "byCategory": {
    "Food": 3200.50,
    "Travel": 4200.00,
    "Bills": 1020.25
  }
}
```

## Project structure

```
src/main/java/com/example/expense/
├── ExpenseTrackerApplication.java
├── controller/    # REST endpoints
├── service/       # business logic
├── repository/    # JPA repository
└── entity/        # Expense entity
```

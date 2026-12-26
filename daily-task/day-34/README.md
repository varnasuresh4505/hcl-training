# Day 34 - Employee CRUD REST API

## Objective

To develop a complete CRUD-based REST API using AI-assisted code generation and learn how to review, identify, and fix common mistakes in AI-generated Spring Boot code.


## Endpoints

| Method | URL | Purpose |
|---|---|---|
| POST | `/api/v1/employees` | Create employee |
| GET | `/api/v1/employees` | List employees (paginated) |
| GET | `/api/v1/employees/{id}` | Get one employee |
| PUT | `/api/v1/employees/{id}` | Replace employee details |
| DELETE | `/api/v1/employees/{id}` | Delete employee |

Pagination example: `GET /api/v1/employees?page=0&size=5&sort=name,asc`

## Example POST body
```json
{
  "name": "Varna",
  "email": "varna@example.com",
  "department": "Engineering",
  "salary": 60000.00
}
```



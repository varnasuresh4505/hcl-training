# Day 27 – School Library REST API Design

## Objective
To design RESTful APIs for a School Library Management System using HTTP methods, resource-based URLs, appropriate status codes, and REST design principles.

## 1. Resources

The main resources used in the School Library Management System are:

- Books
- Students
- Categories
- Borrowings

## 2. REST API Design

### A. Book APIs

| HTTP Method | Endpoint | Purpose | Request | Response | Status Code |
|---|---|---|---|---|---|
| GET | `/api/v1/books` | Retrieve all books | No body | List of books | 200 |
| GET | `/api/v1/books/5` | Retrieve a book by ID | No body | Book details | 200, 404 |
| POST | `/api/v1/books` | Add a new book | Title, author, category | Created book details | 201, 400 |
| PUT | `/api/v1/books/5` | Update entire book details | Complete book details | Updated book | 200, 400, 404 |
| PATCH | `/api/v1/books/5` | Update selected book fields | Fields to update | Updated book | 200, 400, 404 |
| DELETE | `/api/v1/books/5` | Delete a book | No body | No response body | 204, 404 |

### B. Student APIs

| HTTP Method | Endpoint | Purpose | Request | Response | Status Code |
|---|---|---|---|---|---|
| GET | `/api/v1/students` | Retrieve all students | No body | List of students | 200 |
| GET | `/api/v1/students/10` | Retrieve a student by ID | No body | Student details | 200, 404 |
| POST | `/api/v1/students` | Register a new student | Name, email, class | Created student details | 201, 400 |
| PUT | `/api/v1/students/10` | Update student details | Complete student details | Updated student | 200, 400, 404 |

### C. Category APIs

| HTTP Method | Endpoint | Purpose | Request | Response | Status Code |
|---|---|---|---|---|---|
| GET | `/api/v1/categories` | Retrieve all book categories | No body | List of categories | 200 |
| POST | `/api/v1/categories` | Create a new category | Category name | Created category | 201, 400 |

### D. Borrowing APIs

| HTTP Method | Endpoint | Purpose | Request | Response | Status Code |
|---|---|---|---|---|---|
| POST | `/api/v1/borrowings` | Borrow a book | Student ID, book ID | Borrowing details | 201, 400, 409 |
| GET | `/api/v1/borrowings/15` | Retrieve borrowing details | No body | Borrowing information | 200, 404 |
| GET | `/api/v1/students/10/borrowings` | Retrieve borrowing history of a student | No body | List of borrowings | 200, 404 |
| PATCH | `/api/v1/borrowings/15/return` | Mark a borrowed book as returned | Return date | Updated borrowing details | 200, 404, 409 |

## 3. Important REST Design Principles

1. **Resource-based URLs:** URLs represent resources such as books, students, and borrowings.
2. **Plural Nouns:** Use plural names like `/books` and `/students`.
3. **HTTP Methods:** Use GET for retrieval, POST for creation, PUT for complete updates, PATCH for partial updates, and DELETE for deletion.
4. **API Versioning:** Use `/api/v1/` to identify the API version.
5. **Statelessness:** Every request must contain the necessary information for the server to process it independently.
6. **Idempotency:** Repeating an idempotent request should produce the same intended result.
7. **Status Codes:** Return appropriate HTTP status codes to indicate the result of each request.
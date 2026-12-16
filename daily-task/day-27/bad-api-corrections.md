# Day 27 – Bad REST API Endpoints: Critique and Correction

## Objective

To identify common mistakes in REST API design and correct them using proper HTTP methods, resource-based URLs, plural nouns, and REST conventions.

## 1. Endpoint Corrections

| No. | Badly Designed Endpoint | Correct REST Endpoint | HTTP Method |
|---|---|---|---|
| 1 | `GET /deleteBook?id=5` | `/api/v1/books/5` | DELETE |
| 2 | `GET /getAllStudents` | `/api/v1/students` | GET |
| 3 | `POST /createBook` | `/api/v1/books` | POST |
| 4 | `GET /updateStudent/5` | `/api/v1/students/5` | PUT |
| 5 | `POST /getBooks` | `/api/v1/books` | GET |
| 6 | `GET /students/delete/5` | `/api/v1/students/5` | DELETE |
| 7 | `POST /api/v1/updateBook/5` | `/api/v1/books/5` | PATCH |
| 8 | `GET /api/v1/student?id=5` | `/api/v1/students/5` | GET |
| 9 | `GET /api/v1/removeCategory/3` | `/api/v1/categories/3` | DELETE |
| 10 | `POST /api/v1/createBorrowing` | `/api/v1/borrowings` | POST |

## 2. Explanation of Corrections

### 1. GET /deleteBook?id=5
**Problem:** GET is used for deleting a book, which violates HTTP method conventions.

**Correction:** DELETE `/api/v1/books/5`

**Reason:** DELETE is the appropriate HTTP method for deleting a resource.

### 2. GET /getAllStudents
**Problem:** The URL contains an unnecessary action name.

**Correction:** GET `/api/v1/students`

**Reason:** REST URLs should represent resources using nouns instead of action names.

### 3. POST /createBook
**Problem:** The URL contains the action name createBook.

**Correction:** POST `/api/v1/books`

**Reason:** POST is already used to create a resource, so the URL only needs the resource name.

### 4. GET /updateStudent/5
**Problem:** GET is incorrectly used to update student information.

**Correction:** PUT `/api/v1/students/5`

**Reason:** PUT is used to replace or completely update an existing resource.

### 5. POST /getBooks
**Problem:** POST is used to retrieve book information.

**Correction:** GET `/api/v1/books`

**Reason:** GET should be used to retrieve resources without modifying server data.

### 6. GET /students/delete/5
**Problem:** The URL contains an action, and GET is incorrectly used for deletion.

**Correction:** DELETE `/api/v1/students/5`

**Reason:** DELETE is used to remove a student resource.

### 7. POST /api/v1/updateBook/5
**Problem:** The URL uses an action name and POST instead of an appropriate update method.

**Correction:** PATCH `/api/v1/books/5`

**Reason:** PATCH is used when only selected fields of a resource need to be updated.

### 8. GET /api/v1/student?id=5
**Problem:** The URL uses a singular resource name and an unnecessary query parameter for identifying one resource.

**Correction:** GET `/api/v1/students/5`

**Reason:** Use plural resource names and path parameters to identify individual resources.

### 9. GET /api/v1/removeCategory/3
**Problem:** GET is used to delete a category, and the URL contains an action name.

**Correction:** DELETE `/api/v1/categories/3`

**Reason:** DELETE should be used for resource deletion.

### 10. POST /api/v1/createBorrowing
**Problem:** The URL contains an unnecessary action name.

**Correction:** POST `/api/v1/borrowings`

**Reason:** POST to the borrowing collection creates a new borrowing resource.

## 3. Common REST API Design Mistakes

1. Using action names instead of resource names in URLs.
2. Using GET for creating, updating, or deleting resources.
3. Using singular nouns instead of plural resource names.
4. Ignoring API versioning.
5. Using incorrect HTTP methods.
6. Not following standard HTTP status codes.
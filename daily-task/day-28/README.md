# Day 28 – RESTful API Development (Part 1)

## Objective
To understand and implement RESTful APIs using Spring Boot, including controllers, request and response DTOs, path variables, query parameters, and HTTP status codes.

## Task: Books REST API

Developed a REST API for managing books using Spring Boot.

### Features Implemented
- Add a new book.
- Retrieve all books.
- Retrieve a book by ID.
- Update an existing book.
- Delete a book.
- Search books by title using query parameters.

### API Endpoints

| HTTP Method | Endpoint | Description | Status Code |
|---|---|---|---|
| POST | `/api/v1/books` | Add a book | 201 Created |
| GET | `/api/v1/books` | Get all books | 200 OK |
| GET | `/api/v1/books/{id}` | Get book by ID | 200 OK |
| PUT | `/api/v1/books/{id}` | Update a book | 200 OK |
| DELETE | `/api/v1/books/{id}` | Delete a book | 204 No Content |
| GET | `/api/v1/books/search?title=Java` | Search books by title | 200 OK |

### Concepts Practiced
- `@RestController`
- `@RequestMapping`
- `@GetMapping`
- `@PostMapping`
- `@PutMapping`
- `@DeleteMapping`
- `@PathVariable`
- `@RequestParam`
- `@RequestBody`
- `ResponseEntity`
- Request and Response DTOs
- Constructor Dependency Injection
- HTTP status codes
- Location header in POST response

## Testing
Tested the API endpoints using ThunderClient.

Verified:
- Successful book creation with 201 Created and Location header.
- Successful retrieval and update of books.
- Successful deletion with 204 No Content.
- 404 Not Found for unavailable book IDs.
- Book search using query parameters.
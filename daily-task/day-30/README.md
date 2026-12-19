# Day 30 – Validation & Error Handling

## Objective
To implement request validation and global exception handling in the Books REST API using Spring Boot.

## Task: Books API Validation

Extended the existing Books API by adding built-in validation, custom validation, and global exception handling.

### 1. Built-in Validation

Added validation annotations to the Book request DTOs.

- `@NotBlank` – Prevents empty title and author fields.
- `@Size` – Restricts title and author length.
- `@Positive` – Ensures the book price is greater than zero.

### 2. Enable Validation

Used `@Valid` in the controller request body parameters to trigger validation for POST, PUT, and PATCH requests.

### 3. Global Exception Handling

Created `GlobalExceptionHandler` using:

- `@RestControllerAdvice`
- `@ExceptionHandler`

This handles validation errors centrally.

### 4. ProblemDetail Error Response

Used Spring Boot's `ProblemDetail` to return standardized error responses.

Invalid requests return HTTP `400 Bad Request` with details about the invalid fields.

Example:

```json
{
    "title": "Validation Failed",
    "status": 400,
    "detail": "Your request contains invalid fields.",
    "fieldErrors": {
        "price": "Price must be greater than zero"
    }
}
```

### 5. Custom ISBN Validation

Created a custom validation annotation named `@ValidIsbn`.

Implemented:
- `ValidIsbn.java` – Defines the custom annotation.
- `IsbnValidator.java` – Contains ISBN validation logic.

The validator checks ISBN-10 and ISBN-13 numbers using checksum calculations.

Added ISBN support to the Book model and request/response DTOs.

## Testing

Tested using Postman:

| Test Case | Expected Result |
|---|---|
| Valid book details | 201 Created |
| Empty title | 400 Bad Request |
| Invalid price | 400 Bad Request |
| Invalid ISBN | 400 Bad Request |
| Valid ISBN | 201 Created |


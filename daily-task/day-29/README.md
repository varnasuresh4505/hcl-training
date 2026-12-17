# Day 29 – RESTful API Development (Part 2)

## Objective
To extend the existing Books REST API by implementing content negotiation, partial updates using PATCH, and nested REST resources.

## Task: Extend Books REST API

Extended the Day 28 Books API with additional REST API features.

### 1. Content Negotiation
Implemented support for JSON and XML response formats using the HTTP Accept header.

- `Accept: application/json` – Returns JSON response.
- `Accept: application/xml` – Returns XML response.

Used:
- `produces`
- `MediaType.APPLICATION_JSON_VALUE`
- `MediaType.APPLICATION_XML_VALUE`
- `@JacksonXmlRootElement`

### 2. Partial Update Using PATCH
Implemented a PATCH endpoint to update selected book details without modifying the remaining fields.

**Endpoint:**

`PATCH /api/v1/books/{id}`

Example request:

```json
{
    "price": 750
}
```

Only the price is updated. The title and author remain unchanged.

Created a separate `BookPatchRequest` DTO to handle partial update requests.

### 3. Nested Author Resource
Planned nested resource endpoint:

`GET /api/v1/authors/{id}/books`

This endpoint is intended to retrieve all books belonging to a particular author.


## Testing
Tested the following features using Postman:

- JSON response format.
- XML response format.
- Partial book update using PATCH.
- Successful update and invalid book ID handling.


# Day 31 – API Documentation

## Objective
To understand API documentation using OpenAPI 3.0 and Swagger and generate, read, and validate API specifications.


## Topics Covered
- OpenAPI and Swagger
- Springdoc OpenAPI integration
- `@Operation` annotation
- `@ApiResponse` annotation
- `@Schema` annotation
- Request and response examples
- Reading OpenAPI JSON
- Code-first API documentation
- OpenAPI specification validation

## Implementation

Integrated Swagger UI into the existing Books REST API using the Springdoc OpenAPI dependency.

Added API documentation using annotations.

### Documentation Features
- Added descriptions for API endpoints.
- Documented HTTP response codes such as 200, 201, 204, 400 and 404.
- Added request body examples.
- Added response examples.
- Added descriptions and examples for BookRequest and BookResponse fields.
- Documented validation error responses.

## Swagger URLs

**Swagger UI:**
http://localhost:8080/swagger-ui/index.html

**OpenAPI JSON:**
http://localhost:8080/v3/api-docs

## OpenAPI Specification

Exported the generated OpenAPI specification and saved it as:

`openapi.json`


## Validation

Validated the exported `openapi.json` file using Swagger Editor.

Website: https://editor.swagger.io/

Imported the JSON file into Swagger Editor and checked the specification for validation errors and warnings.


## Outcome

Successfully integrated Swagger UI into the Books API, documented endpoints and request/response schemas, exported the OpenAPI specification, and validated the generated JSON file using Swagger Editor.
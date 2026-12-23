# Day 32 – Spring Data JPA (Part 1)

## Objective

Integrate Spring Data JPA with MySQL in the existing Books API application to perform database operations, implement derived query methods, execute custom JPQL and native SQL queries, and manage database schema changes using Flyway.

## Technologies Used

- Java 24
- Spring Boot 4.2.0
- Spring Data JPA
- Hibernate
- MySQL 8
- Flyway
- Maven
- Swagger UI

## Tasks Completed

### 1. JPA Entity Configuration

- Converted the Book model into a JPA entity using `@Entity`.
- Mapped the entity to the `books` table using `@Table`.
- Configured the primary key using `@Id`.
- Used `@GeneratedValue(strategy = GenerationType.IDENTITY)` for automatic ID generation.
- Configured database columns using `@Column`.

### 2. MySQL Configuration

- Connected the Spring Boot application to MySQL.
- Configured datasource URL, username and password.
- Set Hibernate DDL mode to `validate`.
- Enabled SQL logging for debugging.

### 3. Spring Data JPA Repository

Created `BookRepository` by extending `JpaRepository<Book, Long>`.

Used built-in repository methods for CRUD operations:

- `save()`
- `findAll()`
- `findById()`
- `existsById()`
- `deleteById()`

### 4. Derived Query Methods

Implemented query methods using Spring Data JPA method naming conventions.

```java
List<Book> findByAuthorContainingIgnoreCase(String author);
```

This method searches books by partial author name without considering uppercase or lowercase differences.

### 5. Custom JPQL Query

Implemented a custom JPQL query to retrieve books above a specified price.

```java
@Query("SELECT b FROM Book b WHERE b.price > :price")
List<Book> findBooksAbovePrice(@Param("price") double price);
```

### 6. Native SQL Query

Implemented a native SQL query to retrieve books by exact author name.

```java
@Query(value = "SELECT * FROM books WHERE author = :author", nativeQuery = true)
List<Book> findBooksByAuthorNative(@Param("author") String author);
```

### 7. Flyway Database Migration

Integrated Flyway to manage database schema changes.

- `V1__create_books_table.sql` – Created the books table.
- `V2__change_price_to_double.sql` – Modified the price column to DOUBLE.

Flyway automatically validates and applies pending migrations when the application starts.

## Database Configuration

Database: `books_db`

Table: `books`

The application uses MySQL for persistent data storage.

**Note:** Configure your own MySQL username and password in `application.properties`. Do not commit database passwords to GitHub.

## API Testing

All API endpoints were tested using Swagger UI.

Swagger URL:

```text
http://localhost:8080/swagger-ui/index.html
```

### Testing Results

| Operation | Result |
|---|---|
| Create a book (POST) | Passed |
| Retrieve all books (GET) | Passed |
| Retrieve book by ID | Passed |
| Search by author | Passed |
| Search books above price using JPQL | Passed |
| Search books by author using native SQL | Passed |
| Verify data persistence after restart | Passed |

## Learnings

- Understanding JPA and Hibernate integration.
- Mapping Java entities to database tables.
- Using Spring Data JPA repositories.
- Performing CRUD operations with JpaRepository.
- Implementing derived query methods.
- Writing custom JPQL and native SQL queries.
- Managing database schema changes using Flyway.
- Verifying persistent data in MySQL.

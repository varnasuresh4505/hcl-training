# Books API — Day 33: Spring Data JPA Part 2

This is the Day 33 update of the existing Books API project. It adds entity relationships, pagination and sorting, a fetch join to avoid the N+1 query pattern in the main listing, a transactional borrow operation, and optimistic locking.

## Requirements

- Java 21
- Maven (or the included Maven wrapper)
- MySQL
- A MySQL database named `books_db`

## Database configuration

The application reads its connection details from environment variables:

- `DB_URL` (default: `jdbc:mysql://localhost:3306/books_db`)
- `DB_USERNAME` (default: `root`)
- `DB_PASSWORD` (no default password)

Set `DB_PASSWORD` in your operating-system environment or configure a private local run configuration in IntelliJ. Do not commit database passwords to Git.

Flyway applies V3 and V4 after the existing V1 and V2 migrations. V1 and V2 are intentionally unchanged. V4 migrates existing author names from `books.author` into `authors`, links the existing books, then removes the old column. Back up your database before applying migrations to important data.

## Main additions

- `Author` has a `@OneToMany` relationship with `Book`.
- `Book.author` is the owning `@ManyToOne` side and stores `author_id`.
- `Author.books` uses limited cascade (`PERSIST`, `MERGE`) and defaults to lazy loading.
- `Book.author` is lazy-loaded; the main listing uses `JOIN FETCH` for the author.
- `BookRepository.findAllWithAuthor(Pageable)` returns a `Page<Book>` with a count query.
- `Book.version` uses `@Version` for optimistic locking.
- `BorrowService.borrowBook` updates book availability and inserts a borrow record in one transaction.

## Run

Create the database if it does not exist:

```sql
CREATE DATABASE books_db;
```

Set `DB_PASSWORD` and then run:

```bash
./mvnw spring-boot:run
```

On Windows:

```bat
mvnw.cmd spring-boot:run
```

Swagger UI is available at `http://localhost:8080/swagger-ui/index.html`.

## API examples

### Create a book

`POST /api/v1/books`

```json
{
  "title": "Effective Java",
  "author": "Joshua Bloch",
  "price": 650.00,
  "isbn": "9780134685991"
}
```

The service reuses an author with the same name (case-insensitive) or creates a new author.

### Paginated and sorted main listing

`GET /api/v1/books?page=0&size=5&sort=price,asc`

Other examples:

- `GET /api/v1/books?page=1&size=5&sort=title,desc`
- `GET /api/v1/books?page=0&size=10&sort=author.name,asc`

The response is a Spring `Page` with `content`, `totalElements`, `totalPages`, `number`, and other page metadata. The JPQL fetch join retrieves the to-one author in the page query rather than issuing one author query per book.

### Borrow a book

`POST /api/v1/borrowings`

```json
{
  "bookId": 1,
  "borrowerName": "Arun",
  "simulateFailure": false
}
```

The service marks the book unavailable and inserts a borrowing record in one transaction.

### Prove rollback

Use the same endpoint with `simulateFailure` set to `true`:

```json
{
  "bookId": 1,
  "borrowerName": "Test User",
  "simulateFailure": true
}
```

The service deliberately throws an unchecked exception after flushing both database changes. `@Transactional(rollbackFor = Exception.class)` rolls back both changes. Verify that the book is still available and no borrowing record was committed. Use a book that is currently available for this test.

### Demonstrate a stale-version conflict

The book response includes its `version`. Suppose the current version is `0`. Send:

`PUT /api/v1/books/1/availability`

```json
{
  "available": false,
  "expectedVersion": 0
}
```

The successful update increments the version. Repeat the request with the old `expectedVersion: 0`; the API responds with HTTP 409 because the client is using stale data. The explicit check makes the stale-client example easy to reproduce. Hibernate's `@Version` additionally protects the database update when two transactions race after reading the same version; that conflict is also translated to HTTP 409.

## Existing endpoints retained

- `POST /api/v1/books`
- `GET /api/v1/books` (now paginated)
- `GET /api/v1/books/{id}`
- `PUT /api/v1/books/{id}`
- `PATCH /api/v1/books/{id}`
- `DELETE /api/v1/books/{id}`
- `GET /api/v1/books/search?title=...`
- `GET /api/v1/books/search/author?author=...`
- `GET /api/v1/books/search/price?price=...`
- `GET /api/v1/books/search/author/native?author=...`

## Learning notes

- `@ManyToOne` is the owning side here because `books.author_id` stores the foreign key.
- `mappedBy = "author"` on `Author.books` points to the field name in `Book`, not the database column name.
- `@ManyToMany` is not required by this Author–Book domain model: a book has one author and an author can write many books. A many-to-many relationship would be appropriate for a separate concept such as books and tags/categories.
- `@Transactional` uses `Propagation.REQUIRED` by default: join an existing transaction or start one if needed.
- By default, Spring rolls back for unchecked exceptions (`RuntimeException` and `Error`), not checked exceptions; `rollbackFor = Exception.class` also requests rollback for checked exceptions.
- `Pageable` carries page, size and sort; `Page` carries the content plus total-count/page metadata; `Sort` describes ordering.

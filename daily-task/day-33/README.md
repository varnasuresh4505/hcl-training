# Day 33 – Spring Data JPA Part 2

## Objective

The main objective of Day 33 was to understand entity relationships, pagination, sorting, fetch joins, transaction management, and optimistic locking.

## Concepts Implemented

### 1. Entity Relationships

Implemented a relationship between Author and Book.

- `@OneToMany` – One author can have multiple books.
- `@ManyToOne` – Multiple books can belong to one author.
- `@JoinColumn` – Defines the foreign key relationship.
- `FetchType.LAZY` – Loads related data only when required.

### 2. Pagination and Sorting

Implemented pagination and sorting using Spring Data JPA.

- `Pageable` – Defines page number, page size, and sorting.
- `Page` – Provides paginated results and page information.
- Sorting by book title.


### 3. N+1 Query Problem

Used JPQL `JOIN FETCH` to retrieve books and their associated authors in a single query.

This helps avoid unnecessary additional queries when accessing author details.

### 4. Transaction Management

Implemented a book borrowing feature using `@Transactional`.

The borrowing process:
1. Checks whether the requested book is available.
2. Marks the book as unavailable.
3. Saves the borrowing record.
4. Rolls back the transaction if an error occurs.


### 5. Optimistic Locking

Used the `@Version` annotation in the Book entity.

Optimistic locking helps prevent lost updates when multiple transactions try to update the same record.

The version field is maintained by JPA/Hibernate.

## Database Migrations

Flyway manages database schema changes.

- V1 – Created the books table.
- V2 – Changed the book price column to DOUBLE.
- V3 – Created the authors table.
- V4 – Added the author relationship, availability, version, and borrowing records.

## Testing and Verification

The following features were tested successfully:

| Feature | Result |
|---|---|
| Author–Book relationship | Passed |
| Pagination | Passed |
| Sorting | Passed |
| Fetch Join | Passed |
| Successful book borrowing | Passed |
| Transaction rollback demonstration | Passed |
| Optimistic locking configuration | Implemented |

### Transaction Rollback Verification

A simulated failure was triggered after saving the borrowing record.

The API returned HTTP 500 with the simulated failure message.

Database verification confirmed that:
- The book remained available.
- No borrowing record was saved for the failed transaction.

This demonstrated that the transaction was rolled back successfully.


---

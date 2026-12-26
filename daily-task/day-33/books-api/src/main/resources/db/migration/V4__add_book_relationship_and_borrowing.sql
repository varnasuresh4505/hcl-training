-- Add the foreign-key column first so existing book rows can be migrated safely.
ALTER TABLE books
    ADD COLUMN author_id BIGINT NULL;

-- Create one author row for each distinct author name already stored in books.
INSERT INTO authors (name)
SELECT MIN(TRIM(author))
FROM books
GROUP BY LOWER(TRIM(author));

-- Link each existing book to its author.
UPDATE books b
JOIN authors a ON LOWER(TRIM(b.author)) = LOWER(TRIM(a.name))
SET b.author_id = a.id;

ALTER TABLE books
    MODIFY COLUMN author_id BIGINT NOT NULL;

ALTER TABLE books
    ADD CONSTRAINT fk_books_author
    FOREIGN KEY (author_id) REFERENCES authors(id);

-- The author name is now stored in the authors table.
ALTER TABLE books
    DROP COLUMN author;

ALTER TABLE books
    ADD COLUMN available BOOLEAN NOT NULL DEFAULT TRUE,
    ADD COLUMN version BIGINT NOT NULL DEFAULT 0;

CREATE TABLE borrow_records (
    id BIGINT NOT NULL AUTO_INCREMENT,
    book_id BIGINT NOT NULL,
    borrower_name VARCHAR(100) NOT NULL,
    borrowed_at DATETIME(6) NOT NULL,
    returned BOOLEAN NOT NULL DEFAULT FALSE,
    PRIMARY KEY (id),
    CONSTRAINT fk_borrow_records_book
        FOREIGN KEY (book_id) REFERENCES books(id)
);

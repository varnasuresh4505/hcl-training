CREATE TABLE authors (
    id BIGINT NOT NULL AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(150),
    PRIMARY KEY (id),
    CONSTRAINT uk_authors_email UNIQUE (email)
);

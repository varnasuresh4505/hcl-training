
CREATE TABLE books (

                       id BIGINT NOT NULL AUTO_INCREMENT,

                       title VARCHAR(100) NOT NULL,

                       author VARCHAR(100) NOT NULL,

                       price DECIMAL(10,2) NOT NULL,

                       isbn VARCHAR(20),

                       PRIMARY KEY (id)

);

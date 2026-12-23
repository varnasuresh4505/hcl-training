
package com.example.books.repository;

import com.example.books.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface BookRepository extends JpaRepository<Book, Long> {

    // Derived query method
    List<Book> findByAuthorContainingIgnoreCase(String author);

    // Derived query for searching by title
    List<Book> findByTitleContainingIgnoreCase(String title);

    // JPQL query
    @Query("SELECT b FROM Book b WHERE b.price > :price")
    List<Book> findBooksAbovePrice(@Param("price") double price);

    // Native SQL query
    @Query(value = "SELECT * FROM books WHERE author = :author",
            nativeQuery = true)
    List<Book> findBooksByAuthorNative(@Param("author") String author);
}

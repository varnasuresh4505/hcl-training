package com.example.books.repository;

import com.example.books.model.Book;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface BookRepository extends JpaRepository<Book, Long> {

    @EntityGraph(attributePaths = "author")
    List<Book> findByTitleContainingIgnoreCase(String title);

    @EntityGraph(attributePaths = "author")
    List<Book> findByAuthor_NameContainingIgnoreCase(String authorName);

    @EntityGraph(attributePaths = "author")
    Optional<Book> findById(Long id);

    @Query("SELECT b FROM Book b WHERE b.price > :price")
    @EntityGraph(attributePaths = "author")
    List<Book> findBooksAbovePrice(@Param("price") double price);

    @EntityGraph(attributePaths = "author")
    @Query(value = """
            SELECT b.* FROM books b
            JOIN authors a ON b.author_id = a.id
            WHERE LOWER(a.name) = LOWER(:author)
            """, nativeQuery = true)
    List<Book> findBooksByAuthorNative(@Param("author") String author);

    // Fetch the to-one author relationship in the page query (avoids N+1).
    @Query(value = "SELECT b FROM Book b JOIN FETCH b.author",
            countQuery = "SELECT COUNT(b) FROM Book b")
    Page<Book> findAllWithAuthor(Pageable pageable);
}

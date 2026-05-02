package com.example.book_manager.repository;

import com.example.book_manager.model.Author;
import com.example.book_manager.model.Book;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
public class BookRepositoryTest {

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private AuthorRepository authorRepository;

    @Test
    void testFindAllBooksWithAuthors() {
        Author author = new Author("Jane Doe", "jane@example.com");
        authorRepository.save(author);

        Book book = new Book("Data JPA Book", "0987654321", author);
        bookRepository.save(book);

        List<Book> books = bookRepository.findAllBooksWithAuthors();

        assertFalse(books.isEmpty());
        assertTrue(books.stream().anyMatch(b -> b.getTitle().equals("Data JPA Book")));
    }
}

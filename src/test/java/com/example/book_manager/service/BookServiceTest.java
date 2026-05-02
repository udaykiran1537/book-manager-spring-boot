package com.example.book_manager.service;

import com.example.book_manager.model.Author;
import com.example.book_manager.model.Book;
import com.example.book_manager.repository.BookRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class BookServiceTest {

    @Mock
    private BookRepository bookRepository;

    @InjectMocks
    private BookService bookService;

    private Book book;
    private Author author;

    @BeforeEach
    void setUp() {
        author = new Author("John Doe", "john@example.com");
        author.setId(1L);

        book = new Book("Sample Book", "1234567890", author);
        book.setId(1L);
    }

    @Test
    void testFindAllWithAuthors() {
        when(bookRepository.findAllBooksWithAuthors()).thenReturn(Arrays.asList(book));

        List<Book> result = bookService.findAllWithAuthors();

        assertEquals(1, result.size());
        assertEquals("Sample Book", result.get(0).getTitle());
        assertEquals("John Doe", result.get(0).getAuthor().getName());
        verify(bookRepository, times(1)).findAllBooksWithAuthors();
    }

    @Test
    void testFindById() {
        when(bookRepository.findById(1L)).thenReturn(Optional.of(book));

        Optional<Book> result = bookService.findById(1L);

        assertTrue(result.isPresent());
        assertEquals("1234567890", result.get().getIsbn());
        verify(bookRepository, times(1)).findById(1L);
    }

    @Test
    void testSave() {
        when(bookRepository.save(any(Book.class))).thenReturn(book);

        Book savedBook = bookService.save(book);

        assertNotNull(savedBook);
        assertEquals("Sample Book", savedBook.getTitle());
        verify(bookRepository, times(1)).save(book);
    }
}

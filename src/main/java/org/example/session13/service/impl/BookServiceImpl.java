package org.example.session13.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.example.session13.entity.Book;
import org.example.session13.exception.BookNotFoundException;
import org.example.session13.repository.BookRepository;
import org.example.session13.service.BookService;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BookServiceImpl implements BookService {

    private final BookRepository bookRepository;

    @Override
    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    @Override
    public Book getBookById(Long id) {
        return bookRepository.findById(id)
                .orElseThrow(() -> new BookNotFoundException("Không tìm thấy sách với ID: " + id));
    }

    @Override
    @Transactional
    public Book createBook(Book book) {
        return bookRepository.save(book);
    }

    @Override
    @Transactional
    public Book updateBook(Long id, Book bookDetails) {
        Book book = getBookById(id);

        book.setTitle(bookDetails.getTitle());
        book.setAuthor(bookDetails.getAuthor());
        book.setCategory(bookDetails.getCategory());
        book.setQuantity(bookDetails.getQuantity());

        return bookRepository.save(book);
    }

    @Override
    @Transactional
    public Book patchBook(Long id, Book bookDetails) {
        Book book = getBookById(id);

        if (bookDetails.getTitle() != null && !bookDetails.getTitle().isBlank()) {
            book.setTitle(bookDetails.getTitle());
        }
        if (bookDetails.getAuthor() != null && !bookDetails.getAuthor().isBlank()) {
            book.setAuthor(bookDetails.getAuthor());
        }
        if (bookDetails.getCategory() != null && !bookDetails.getCategory().isBlank()) {
            book.setCategory(bookDetails.getCategory());
        }
        if (bookDetails.getQuantity() != null) {
            if (bookDetails.getQuantity() < 0) {
                throw new IllegalArgumentException("Số lượng sách không được âm");
            }
            book.setQuantity(bookDetails.getQuantity());
        }

        return bookRepository.save(book);
    }

    @Override
    @Transactional
    public void deleteBook(Long id) {
        if (!bookRepository.existsById(id)) {
            throw new BookNotFoundException("Không tìm thấy sách với ID: " + id);
        }
        bookRepository.deleteById(id);
    }
}
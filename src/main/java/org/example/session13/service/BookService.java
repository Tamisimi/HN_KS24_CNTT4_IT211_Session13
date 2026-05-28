package org.example.session13.service;


import org.example.session13.entity.Book;

import java.util.List;

public interface BookService {
    List<Book> getAllBooks();

    Book getBookById(Long id);

    Book createBook(Book book);

    Book updateBook(Long id, Book bookDetails);

    Book patchBook(Long id, Book bookDetails);

    void deleteBook(Long id);

}


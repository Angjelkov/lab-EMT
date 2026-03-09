package mk.ukim.finki.wp.laba.service.domain;

import mk.ukim.finki.wp.laba.model.domain.Book;

public interface BookService {
    Book findById(Long id);
    Book addBook(Book book);
    Book editBook(Long id, Book book);
    Book deleteBook(Long id);
    Book makeBookUnavailable(Long id);
}

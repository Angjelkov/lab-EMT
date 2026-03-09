package mk.ukim.finki.wp.laba.service.domain.impl;

import lombok.RequiredArgsConstructor;
import mk.ukim.finki.wp.laba.model.domain.Book;
import mk.ukim.finki.wp.laba.model.enums.State;
import mk.ukim.finki.wp.laba.model.exception.BookNotFoundException;
import mk.ukim.finki.wp.laba.model.exception.InvalidOperationBookException;
import mk.ukim.finki.wp.laba.repository.BookRepository;
import mk.ukim.finki.wp.laba.service.domain.BookService;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class BookServiceImpl implements BookService {

    private final BookRepository bookRepository;

    @Override
    public Book findById(Long id) {
        Optional<Book> optionalBook = bookRepository.findById(id);

        if (optionalBook.isPresent()) {
            return optionalBook.get();
        } else {
            throw new BookNotFoundException("Book not found");
        }
    }

    @Override
    public Book addBook(Book book) {
        return bookRepository.save(book);
    }

    @Override
    public Book editBook(Long id, Book book) {
        Book databaseBook = findById(id);

        if (book.getName() != null) {
            databaseBook.setName(book.getName());
        }

        if (book.getCategory() != null) {
            databaseBook.setCategory(book.getCategory());
        }

        if (book.getAuthor() != null) {
            databaseBook.setAuthor(book.getAuthor());
        }

        if (book.getState() != null) {
            databaseBook.setState(book.getState());
        }

        if (book.getAvailableCopies() != null) {
            databaseBook.setAvailableCopies(book.getAvailableCopies());
        }

        return bookRepository.save(databaseBook);
    }

    @Override
    public Book deleteBook(Long id) {
        Book book = findById(id);

        if (book.getState().equals(State.BAD)) {
            bookRepository.delete(book);
            return book;
        } else {
            throw new InvalidOperationBookException("Book State not BAD");
        }
    }

    @Override
    public Book makeBookUnavailable(Long id) {
        Book book = findById(id);
        book.setAvailableCopies(0);
        return bookRepository.save(book);
    }
}

package mk.ukim.finki.wp.laba.service.application.impl;

import lombok.RequiredArgsConstructor;
import mk.ukim.finki.wp.laba.model.domain.Author;
import mk.ukim.finki.wp.laba.model.domain.Book;
import mk.ukim.finki.wp.laba.model.dto.CreateBookDto;
import mk.ukim.finki.wp.laba.model.dto.DisplayBookDto;
import mk.ukim.finki.wp.laba.service.application.BookApplicationService;
import mk.ukim.finki.wp.laba.service.domain.AuthorService;
import mk.ukim.finki.wp.laba.service.domain.BookService;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class BookApplicationServiceImpl implements BookApplicationService {

    private final BookService bookService;
    private final AuthorService authorService;

    @Override
    public DisplayBookDto addBook(CreateBookDto createBookDto) {
        Author author = authorService.getAuthorById(createBookDto.authorId());
        Book book = createBookDto.createBook(author);
        Book newBook = bookService.addBook(book);
        return DisplayBookDto.createBookDto(newBook);
    }

    @Override
    public DisplayBookDto editBook(Long id, CreateBookDto createBookDto) {
        Author author = authorService.getAuthorById(createBookDto.authorId());
        Book book = createBookDto.createBook(author);
        Book newBook = bookService.editBook(id, book);
        return DisplayBookDto.createBookDto(newBook);
    }

    @Override
    public DisplayBookDto deleteBook(Long id) {
        Book book = bookService.deleteBook(id);
        return DisplayBookDto.createBookDto(book);
    }

    @Override
    public DisplayBookDto makeBookUnavailable(Long id) {
        Book book = bookService.makeBookUnavailable(id);
        return DisplayBookDto.createBookDto(book);
    }
}

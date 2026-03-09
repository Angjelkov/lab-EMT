package mk.ukim.finki.wp.laba.service.application;

import mk.ukim.finki.wp.laba.model.dto.CreateBookDto;
import mk.ukim.finki.wp.laba.model.dto.DisplayBookDto;

public interface BookApplicationService {
    DisplayBookDto addBook(CreateBookDto createBookDto);
    DisplayBookDto editBook(Long id, CreateBookDto createBookDto);
    DisplayBookDto deleteBook(Long id);
    DisplayBookDto makeBookUnavailable(Long id);
}

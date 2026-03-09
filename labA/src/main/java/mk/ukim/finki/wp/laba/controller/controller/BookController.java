package mk.ukim.finki.wp.laba.controller.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import mk.ukim.finki.wp.laba.model.dto.CreateBookDto;
import mk.ukim.finki.wp.laba.model.dto.DisplayBookDto;
import mk.ukim.finki.wp.laba.service.application.BookApplicationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
public class BookController {

    private final BookApplicationService bookApplicationService;

    @PostMapping("/book")
    public ResponseEntity<DisplayBookDto> addBook(@RequestBody @Valid CreateBookDto createBookDto) {
        DisplayBookDto book = bookApplicationService.addBook(createBookDto);
        return ResponseEntity.ok(book);
    }

    @PutMapping("/{id}/book")
    public ResponseEntity<DisplayBookDto> editBook(@PathVariable Long id, @RequestBody @Valid CreateBookDto createBookDto) {
        DisplayBookDto book = bookApplicationService.editBook(id, createBookDto);
        return ResponseEntity.ok(book);
    }

    @DeleteMapping("/{id}/book")
    public ResponseEntity<DisplayBookDto> deleteBook(@PathVariable Long id) {
        DisplayBookDto book = bookApplicationService.deleteBook(id);
        return ResponseEntity.ok(book);
    }


    @PutMapping("/{id}/book/unavailable")
    public ResponseEntity<DisplayBookDto> makeBookUnavailable(@PathVariable Long id) {
        DisplayBookDto book = bookApplicationService.makeBookUnavailable(id);
        return ResponseEntity.ok(book);
    }
}

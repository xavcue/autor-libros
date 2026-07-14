package org.cat.autorlibros.infrastructure.adapters.input;

import org.cat.autorlibros.application.ports.input.IBookUseCase;
import org.cat.autorlibros.domain.model.Book;
import org.cat.autorlibros.infrastructure.adapters.input.dto.BookRequest;
import org.cat.autorlibros.infrastructure.adapters.input.dto.BookResponse;
import org.cat.autorlibros.infrastructure.adapters.input.mapper.BookRequestMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/books")
public class BookController {

    private final IBookUseCase bookUseCase;

    public BookController(IBookUseCase bookUseCase) {
        this.bookUseCase = bookUseCase;
    }

    @PostMapping
    public ResponseEntity<BookResponse> create(@RequestBody BookRequest request) {
        Book book = bookUseCase.create(
                BookRequestMapper.INSTANCE.toBook(request),
                request.getAuthorId()
        );

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(BookRequestMapper.INSTANCE.toBookResponse(book));
    }
}
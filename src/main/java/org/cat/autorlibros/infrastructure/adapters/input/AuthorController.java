package org.cat.autorlibros.infrastructure.adapters.input;

import org.cat.autorlibros.application.ports.input.IAuthorUseCase;
import org.cat.autorlibros.domain.model.Author;
import org.cat.autorlibros.domain.model.Book;
import org.cat.autorlibros.infrastructure.adapters.input.dto.AuthorRequest;
import org.cat.autorlibros.infrastructure.adapters.input.dto.AuthorResponse;
import org.cat.autorlibros.infrastructure.adapters.input.dto.BookResponse;
import org.cat.autorlibros.infrastructure.adapters.input.mapper.AuthorRequestMapper;
import org.cat.autorlibros.infrastructure.adapters.input.mapper.BookRequestMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/authors")
public class AuthorController {

    private final IAuthorUseCase authorUseCase;

    public AuthorController(IAuthorUseCase authorUseCase) {
        this.authorUseCase = authorUseCase;
    }

    @PostMapping
    public ResponseEntity<AuthorResponse> create(@RequestBody AuthorRequest request) {
        Author author = authorUseCase.create(
                AuthorRequestMapper.INSTANCE.toAuthor(request)
        );

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(AuthorRequestMapper.INSTANCE.toAuthorResponse(author));
    }

    @GetMapping
    public ResponseEntity<List<BookResponse>> getBooksByAuthorNameAndYear(
            @RequestParam String name,
            @RequestParam Integer year
    ) {
        List<Book> books = authorUseCase.getBooksByAuthorNameAndYear(name, year);

        List<BookResponse> response = books.stream()
                .map(BookRequestMapper.INSTANCE::toBookResponse)
                .toList();

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(response);
    }
}